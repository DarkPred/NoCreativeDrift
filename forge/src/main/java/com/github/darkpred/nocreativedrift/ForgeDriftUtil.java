package com.github.darkpred.nocreativedrift;

import com.blakebr0.ironjetpacks.util.JetpackUtils;
import com.google.auto.service.AutoService;
import com.possible_triangle.flightlib.api.FlyingPose;
import com.possible_triangle.flightlib.api.IFlightApi;
import com.possible_triangle.flightlib.api.IJetpack;
import mekanism.common.item.interfaces.IJetpackItem;
import net.furtitwo.createstuffadditions.compat.curios.Curios;
import net.furtitwo.createstuffadditions.fuel.FuelStorage;
import net.marvinluckas.builderjetpackmod.utils.Utils;
import net.messer.woodenjetpack.item.WoodenJetpackItem;
import net.messer.woodenjetpack.network.WoodenjetpackModVariables;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.forgespi.language.IModFileInfo;
import tomson124.simplyjetpacks.item.JetpackItem;
import tomson124.simplyjetpacks.util.JetpackUtil;

import java.nio.file.Files;

@AutoService(DriftUtil.class)
public class ForgeDriftUtil extends DriftUtil {
    private final boolean simplyJetpacksLoaded;
    private final boolean ironJetpacksLoaded;
    private final boolean mekanismLoaded;
    private final boolean flightLibLoaded;
    private final boolean woodenJetpackLoaded;
    private final boolean buildersJetpackLoaded;
    private final boolean createStuffLoaded;
    private final boolean createStuffCuriosSupported;

    public ForgeDriftUtil() {
        simplyJetpacksLoaded = ModList.get().getModFileById("simplyjetpacks") != null;
        ironJetpacksLoaded = ModList.get().getModFileById("ironjetpacks") != null;
        mekanismLoaded = ModList.get().getModFileById("mekanism") != null;
        //Create Jetpack handles its flight with FlightLib
        flightLibLoaded = ModList.get().getModFileById("flightlib") != null;
        woodenJetpackLoaded = ModList.get().getModFileById("woodenjetpack") != null;
        buildersJetpackLoaded = ModList.get().getModFileById("builderjetpackmod") != null;
        IModFileInfo createStuff = ModList.get().getModFileById("create_sa");
        createStuffLoaded = createStuff != null;
        createStuffCuriosSupported = createStuffLoaded && Files.exists(createStuff.getFile().findResource("net/furtitwo/createstuffadditions/compat/curios/Curios.class"));
    }

    @Override
    protected boolean isJetpackOn(Player player) {
        return isMekanismJetpackOn(player) || isIronJetpackOn(player) || isSimplyJetpackOn(player) || isFlightLibJetpackOn(player) || isWoodenJetpackOn(player)
                || isBuildersJetpackOn(player) || isCreateStuffJetpackOn(player);
    }

    private boolean isMekanismJetpackOn(Player player) {
        if (mekanismLoaded) {
            ItemStack itemStack = IJetpackItem.getPrimaryJetpack(player);
            if (!itemStack.isEmpty()) {
                IJetpackItem.JetpackMode mode = ((IJetpackItem) itemStack.getItem()).getJetpackMode(itemStack);
                return mode == IJetpackItem.JetpackMode.NORMAL || mode == IJetpackItem.JetpackMode.HOVER;
            }
        }
        return false;
    }

    private boolean isIronJetpackOn(Player player) {
        if (ironJetpacksLoaded) {
            return JetpackUtils.isFlying(player);
        }
        return false;
    }

    private boolean isSimplyJetpackOn(Player player) {
        if (simplyJetpacksLoaded) {
            ItemStack itemStack = JetpackUtil.getFromBothSlots(player);
            if (itemStack.getItem() instanceof JetpackItem jetpackItem && jetpackItem.isEngineOn(itemStack)) {
                return jetpackItem.getEnergy(itemStack) > 0 || player.isCreative();
            }
        }

        return false;
    }

    private boolean isFlightLibJetpackOn(Player player) {
        if (flightLibLoaded) {
            IJetpack.Context context = IFlightApi.Companion.getINSTANCE().findActiveJetpack(player);
            return context != null && context.getPose() == FlyingPose.UPRIGHT && context.getJetpack().isThrusting(context);
        }
        return false;
    }

    private boolean isWoodenJetpackOn(Player player) {
        if (woodenJetpackLoaded && player.getItemBySlot(EquipmentSlot.CHEST).getItem() instanceof WoodenJetpackItem) {
            return player.getCapability(WoodenjetpackModVariables.PLAYER_VARIABLES_CAPABILITY).map(variables -> variables.isJumping).orElse(false);
        }
        return false;
    }

    private boolean isBuildersJetpackOn(Player player) {
        if (buildersJetpackLoaded) {
            return Utils.isJetpackEquipped(player) && Utils.isFlightEnabled(Utils.getJetpackItemStack(player));
        }
        return false;
    }

    private boolean isCreateStuffJetpackOn(Player player) {
        if (!createStuffLoaded || player.isFallFlying() || player.isSwimming()) {
            return false;
        }
        return isCreateStuffJetpackFlying(player) || createStuffCuriosSupported && !Curios.findFirst(player, FuelStorage::isFlying).isEmpty();
    }
}
