package com.github.darkpred.nocreativedrift.compat;

import com.blakebr0.ironjetpacks.util.JetpackUtils;
import net.minecraft.client.player.LocalPlayer;

public class IronJetpacksCompat implements JetpackCompat {

    @Override
    public boolean isJetpackOn(LocalPlayer player) {
        return !player.isFallFlying() && JetpackUtils.isFlying(player);
    }
}
