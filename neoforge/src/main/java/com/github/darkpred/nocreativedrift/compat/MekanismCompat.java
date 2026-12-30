package com.github.darkpred.nocreativedrift.compat;

import mekanism.client.ClientTickHandler;
import mekanism.common.item.interfaces.IJetpackItem;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;

public class MekanismCompat implements JetpackCompat {

    @Override
    public boolean isJetpackOn(LocalPlayer player) {
        ItemStack itemStack = IJetpackItem.getActiveJetpack(player);
        if (player.isFallFlying() || !ClientTickHandler.isJetpackInUse(player, itemStack)) {
            return false;
        }
        return ((IJetpackItem) itemStack.getItem()).getJetpackMode(itemStack) != IJetpackItem.JetpackMode.VECTOR;
    }
}
