package com.github.darkpred.nocreativedrift.compat;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;
import tomson124.simplyjetpacks.item.JetpackItem;
import tomson124.simplyjetpacks.util.JetpackUtil;

/**
 * Simply Jetpacks 2
 */
public class SimplyJetpacksCompat implements JetpackCompat {

    @Override
    public boolean isJetpackOn(LocalPlayer player) {
        ItemStack itemStack = JetpackUtil.getFromBothSlots(player);
        return itemStack.getItem() instanceof JetpackItem jetpackItem && jetpackItem.isEngineOn(itemStack) && (jetpackItem.getEnergy(itemStack) > 0 || player.isCreative());
    }
}
