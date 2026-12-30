package com.github.darkpred.nocreativedrift.compat;

import mekanism.client.ClientTickHandler;
import mekanism.common.item.interfaces.IJetpackItem;
import net.minecraft.client.player.LocalPlayer;

public class MekanismCompat implements JetpackCompat {

    @Override
    public boolean isJetpackOn(LocalPlayer player) {
        return !player.isFallFlying() && ClientTickHandler.isJetpackInUse(player, IJetpackItem.getActiveJetpack(player));
    }
}
