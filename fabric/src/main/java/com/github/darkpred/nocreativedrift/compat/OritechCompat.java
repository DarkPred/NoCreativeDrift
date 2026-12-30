package com.github.darkpred.nocreativedrift.compat;

import dev.architectury.fluid.FluidStack;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import rearth.oritech.item.tools.armor.BaseJetpackItem;
import rearth.oritech.item.tools.armor.JetpackItem;

public class OritechCompat implements JetpackCompat {

    @Override
    public boolean isJetpackOn(LocalPlayer player) {
        if (!player.input.jumping || player.onGround() || player.isUnderWater() || player.isFallFlying()) {
            return false;
        }
        ItemStack itemStack = player.getItemBySlot(EquipmentSlot.CHEST);
        return itemStack.getItem() instanceof BaseJetpackItem jetpackItem && (!jetpackItem.requireTakeoff() || JetpackItem.PRESSED_SPACE) && hasFuel(jetpackItem, itemStack);
    }

    private static boolean hasFuel(BaseJetpackItem jetpackItem, ItemStack itemStack) {
        FluidStack fluidStack = jetpackItem.getStoredFluid(itemStack);
        return fluidStack.getAmount() >= jetpackItem.getFuelUsage() && jetpackItem.isValidFuel(fluidStack.getFluid()) || jetpackItem.getStoredEnergy(itemStack) >= jetpackItem.getRfUsage();
    }
}
