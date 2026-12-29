package com.github.darkpred.nocreativedrift.compat;

import mekanism.common.item.interfaces.IJetpackItem;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;

public class MekanismCompat implements JetpackCompat {

    @Override
    public boolean isJetpackOn(LocalPlayer player) {
        ItemStack itemStack = IJetpackItem.getPrimaryJetpack(player);
        if (itemStack.isEmpty()) {
            return false;
        }
        IJetpackItem.JetpackMode mode = ((IJetpackItem) itemStack.getItem()).getJetpackMode(itemStack);
        return mode == IJetpackItem.JetpackMode.NORMAL || mode == IJetpackItem.JetpackMode.HOVER;
    }
}
