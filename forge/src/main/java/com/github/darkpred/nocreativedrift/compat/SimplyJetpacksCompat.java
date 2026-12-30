package com.github.darkpred.nocreativedrift.compat;

import net.minecraft.client.player.LocalPlayer;
import tomson124.simplyjetpacks.handlers.ClientJetpackHandler;

/**
 * Simply Jetpacks 2
 */
public class SimplyJetpacksCompat implements JetpackCompat {

    @Override
    public boolean isJetpackOn(LocalPlayer player) {
        return !player.getAbilities().flying && !player.isFallFlying() && ClientJetpackHandler.isFlying(player);
    }
}
