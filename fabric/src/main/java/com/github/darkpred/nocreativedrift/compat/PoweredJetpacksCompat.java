package com.github.darkpred.nocreativedrift.compat;

import konhaiii.powered_jetpacks.PoweredJetpacks;
import konhaiii.powered_jetpacks.compat.TrinketsServer;
import konhaiii.powered_jetpacks.item.special.JetpackItem;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

public class PoweredJetpacksCompat implements JetpackCompat {

    @Override
    public boolean isJetpackOn(LocalPlayer player) {
        if (!player.input.jumping || player.isFallFlying()) {
            return false;
        }
        return isUsable(player.getItemBySlot(EquipmentSlot.CHEST)) || PoweredJetpacks.isTrinketsLoaded && isUsable(TrinketsServer.getBackStack(player));
    }

    private static boolean isUsable(ItemStack itemStack) {
        return itemStack.getItem() instanceof JetpackItem jetpackItem && (jetpackItem.getEnergyCost() <= 0 || jetpackItem.getStoredEnergy(itemStack) > 0);
    }
}
