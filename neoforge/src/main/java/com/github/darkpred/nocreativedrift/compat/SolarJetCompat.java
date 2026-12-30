package com.github.darkpred.nocreativedrift.compat;

import com.isaac.solarjet.jetpack.JetpackFlightHandler;
import net.minecraft.client.player.LocalPlayer;

public class SolarJetCompat implements JetpackCompat {

    @Override
    public boolean isJetpackOn(LocalPlayer player) {
        if (player.getAbilities().flying || player.isFallFlying() || player.isInWater()) {
            return false;
        }
        return JetpackFlightHandler.isPlayerThrusting(player);
    }
}
