package com.github.darkpred.nocreativedrift.compat;

import aztech.modern_industrialization.items.FluidFuelItemHelper;
import aztech.modern_industrialization.items.armor.GraviChestPlateItem;
import aztech.modern_industrialization.items.armor.JetpackItem;
import aztech.modern_industrialization.items.armor.QuantumArmorItem;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.NeoForgeMod;

public class ModernIndustrializationCompat implements JetpackCompat {

    @Override
    public boolean isJetpackOn(LocalPlayer player) {
        if (player.isFallFlying()) {
            return false;
        }
        ItemStack itemStack = player.getItemBySlot(EquipmentSlot.CHEST);
        //The gravichestplate and quantum chestplate use creative flight
        if (player.getAbilities().flying) {
            return allowsFlight(itemStack);
        }
        return itemStack.getItem() instanceof JetpackItem jetpackItem && jetpackItem.isActivated(itemStack)
                && FluidFuelItemHelper.getAmount(itemStack) > 0 && !player.onGround() && player.input.jumping;
    }

    private static boolean allowsFlight(ItemStack itemStack) {
        return (itemStack.getItem() instanceof GraviChestPlateItem || itemStack.getItem() instanceof QuantumArmorItem)
                && itemStack.getAttributeModifiers().modifiers().stream().anyMatch(entry -> entry.attribute().is(NeoForgeMod.CREATIVE_FLIGHT));
    }
}
