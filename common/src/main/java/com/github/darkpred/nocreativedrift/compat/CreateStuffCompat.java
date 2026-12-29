package com.github.darkpred.nocreativedrift.compat;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

/**
 * Create Stuff'N Additions
 */
public abstract class CreateStuffCompat implements JetpackCompat {

    @Override
    public boolean isJetpackOn(LocalPlayer player) {
        if (player.isFallFlying() || player.isSwimming()) {
            return false;
        }
        return isChestJetpackOn(player) || isBackJetpackOn(player);
    }

    private static boolean isChestJetpackOn(LocalPlayer player) {
        ItemStack itemStack = player.getItemBySlot(EquipmentSlot.CHEST);
        return itemStack.getTag() != null && itemStack.getTag().getBoolean("isFlying") && BuiltInRegistries.ITEM.getKey(itemStack.getItem()).getNamespace().equals("create_sa");
    }

    protected abstract boolean isBackJetpackOn(LocalPlayer player);
}
