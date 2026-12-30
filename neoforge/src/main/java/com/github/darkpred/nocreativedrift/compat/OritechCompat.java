package com.github.darkpred.nocreativedrift.compat;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import rearth.oritech.item.tools.armor.BaseJetpackItem;
import rearth.oritech.item.tools.armor.JetpackItem;

public class OritechCompat implements JetpackCompat {

    @Override
    public boolean isJetpackOn(LocalPlayer player) {
        if (!player.input.keyPresses.jump() || player.onGround() || player.isUnderWater() || player.isFallFlying()) {
            return false;
        }
        ItemStack itemStack = player.getItemBySlot(EquipmentSlot.CHEST);
        return itemStack.getItem() instanceof BaseJetpackItem jetpackItem && jetpackItem.canUseJetpack(player) && (!jetpackItem.requireTakeoff() || JetpackItem.PRESSED_SPACE) && hasFuel(jetpackItem, itemStack);
    }

    private static boolean hasFuel(BaseJetpackItem jetpack, ItemStack itemStack) {
        FluidStack fluidStack = jetpack.getStoredFluid(itemStack);
        return fluidStack.getAmount() >= jetpack.getFuelUsage() && jetpack.isValidFuel(fluidStack.getFluid()) || jetpack.getStoredEnergy(itemStack, ItemAccess.forStack(itemStack)) >= jetpack.getRfUsage();
    }
}
