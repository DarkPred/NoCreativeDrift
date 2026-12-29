package com.github.darkpred.nocreativedrift.compat;

import aztech.modern_industrialization.items.FluidFuelItemHelper;
import aztech.modern_industrialization.items.armor.JetpackItem;
import aztech.modern_industrialization.items.armor.MIArmorEffects;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

public class ModernIndustrializationCompat implements JetpackCompat {

    @Override
    public boolean isJetpackOn(LocalPlayer player) {
        if (player.isFallFlying()) {
            return false;
        }
        //The gravichestplate and quantum chestplate use creative flight
        if (player.getAbilities().flying) {
            return MIArmorEffects.allowFlight(player);
        }
        ItemStack itemStack = player.getItemBySlot(EquipmentSlot.CHEST);
        return itemStack.getItem() instanceof JetpackItem jetpackItem && jetpackItem.isActivated(itemStack)
                && FluidFuelItemHelper.getAmount(itemStack) > 0 && !player.onGround() && player.input.jumping;
    }
}
