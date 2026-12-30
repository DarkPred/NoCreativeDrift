package com.github.darkpred.nocreativedrift.compat;

import com.fej1fun.potentials.fluid.UniversalFluidItemStorage;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import org.exodusstudio.stellaris.common.items.space_suit.SpaceSuitBoots;
import org.exodusstudio.stellaris.common.items.space_suit.SpaceSuitChestplate;
import org.exodusstudio.stellaris.common.modules.space_suit.SpaceSuitModule;
import org.exodusstudio.stellaris.common.utils.ModuleUtils;
import org.exodusstudio.stellaris.common.utils.Utils;

public class StellarisCompat implements JetpackCompat {

    @Override
    public boolean isJetpackOn(LocalPlayer player) {
        if (player.isPassenger() || player.isFallFlying() || !Utils.isLivingInSpaceSuit(player) || !hasFuel(player)) {
            return false;
        }
        ItemStack boots = player.getItemBySlot(EquipmentSlot.FEET);
        if (ModuleUtils.getSpaceSuitModule(boots, SpaceSuitModule.JetModule.class) == null) {
            return false;
        }
        return switch (SpaceSuitBoots.getModeType(boots)) {
            case NORMAL -> player.getAbilities().flying && !player.isCreative();
            case HOVER -> player.input.keyPresses.jump() && !player.onGround() && !player.isInWater() && !player.isInLava();
            default -> false;
        };
    }

    private static boolean hasFuel(LocalPlayer player) {
        ItemStack itemStack = player.getItemBySlot(EquipmentSlot.CHEST);
        if (!(itemStack.getItem() instanceof SpaceSuitChestplate chestplate)) {
            return false;
        }
        UniversalFluidItemStorage fluidTank = chestplate.getFluidTank(itemStack);
        return fluidTank != null && !fluidTank.getFluidInTank(0).isEmpty();
    }
}
