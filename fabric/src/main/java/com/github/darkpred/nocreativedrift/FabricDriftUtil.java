package com.github.darkpred.nocreativedrift;

import aztech.modern_industrialization.items.FluidFuelItemHelper;
import aztech.modern_industrialization.items.armor.JetpackItem;
import aztech.modern_industrialization.items.armor.MIArmorEffects;
import com.google.auto.service.AutoService;
import com.possible_triangle.flightlib.api.FlyingPose;
import com.possible_triangle.flightlib.api.IFlightApi;
import com.possible_triangle.flightlib.api.IJetpack;
import konhaiii.powered_jetpacks.PoweredJetpacks;
import konhaiii.powered_jetpacks.compat.TrinketsServer;
import net.fabricmc.loader.api.FabricLoader;
import net.furtitwo.createstuffadditions.compat.BackSlot;
import net.furtitwo.createstuffadditions.fuel.FuelStorage;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

@AutoService(DriftUtil.class)
public class FabricDriftUtil extends DriftUtil {
    private final boolean flightLibLoaded;
    private final boolean buildersJetpackLoaded;
    private final boolean poweredJetpacksLoaded;
    private final boolean createStuffLoaded;
    private final boolean createStuffBackSlotSupported;
    private final boolean modernIndustrializationLoaded;

    public FabricDriftUtil() {
        FabricLoader loader = FabricLoader.getInstance();
        //Create Jetpack handles its flight with flightLib
        flightLibLoaded = loader.isModLoaded("flightlib");
        buildersJetpackLoaded = loader.isModLoaded("builders_jetpack");
        poweredJetpacksLoaded = loader.isModLoaded("powered_jetpacks");
        createStuffLoaded = loader.isModLoaded("create_sa");
        createStuffBackSlotSupported = loader.getModContainer("create_sa").flatMap(mod -> mod.findPath("net/furtitwo/createstuffadditions/compat/BackSlot.class")).isPresent();
        modernIndustrializationLoaded = loader.isModLoaded("modern_industrialization");
    }

    @Override
    protected boolean isJetpackOn(Player player) {
        return isFlightLibJetpackOn(player) || isBuildersJetpackOn(player) || isPoweredJetpackOn(player) || isCreateStuffJetpackOn(player) || isModernIndustrializationJetpackOn(player);
    }

    private boolean isFlightLibJetpackOn(Player player) {
        if (flightLibLoaded) {
            IJetpack.Context context = IFlightApi.Companion.getINSTANCE().findActiveJetpack(player);
            return context != null && context.getPose() == FlyingPose.UPRIGHT && context.getJetpack().isThrusting(context);
        }
        return false;
    }

    private boolean isBuildersJetpackOn(Player player) {
        //the jetpack uses creative flight
        return buildersJetpackLoaded && player.getAbilities().flying && player.getItemBySlot(EquipmentSlot.CHEST).getItem() instanceof io.github.mrstickypiston.buildersjetpack.items.JetpackItem;
    }

    private boolean isPoweredJetpackOn(Player player) {
        if (!poweredJetpacksLoaded || !isJumpHeld(player) || player.isFallFlying()) {
            return false;
        }
        return isPoweredJetpackUsable(player.getItemBySlot(EquipmentSlot.CHEST)) || PoweredJetpacks.isTrinketsLoaded && isPoweredJetpackUsable(TrinketsServer.getBackStack(player));
    }

    private static boolean isPoweredJetpackUsable(ItemStack itemStack) {
        return itemStack.getItem() instanceof konhaiii.powered_jetpacks.item.special.JetpackItem jetpackItem && (jetpackItem.getEnergyCost() <= 0 || jetpackItem.getStoredEnergy(itemStack) > 0);
    }

    private boolean isCreateStuffJetpackOn(Player player) {
        if (!createStuffLoaded || player.isFallFlying() || player.isSwimming()) {
            return false;
        }
        return isCreateStuffJetpackFlying(player) || createStuffBackSlotSupported && !BackSlot.findFirst(player, FuelStorage::isFlying).isEmpty();
    }

    private boolean isModernIndustrializationJetpackOn(Player player) {
        if (!modernIndustrializationLoaded || player.isFallFlying()) {
            return false;
        }
        //The gravichestplate and quantum chestplate use creative flight
        if (player.getAbilities().flying) {
            return MIArmorEffects.allowFlight(player);
        }
        ItemStack itemStack = player.getItemBySlot(EquipmentSlot.CHEST);
        return itemStack.getItem() instanceof JetpackItem jetpackItem && jetpackItem.isActivated(itemStack) && FluidFuelItemHelper.getAmount(itemStack) > 0 && !player.onGround() && isJumpHeld(player);
    }

    private boolean isJumpHeld(Player player) {
        return player instanceof LocalPlayer localPlayer && isJumpPressed(localPlayer);
    }
}
