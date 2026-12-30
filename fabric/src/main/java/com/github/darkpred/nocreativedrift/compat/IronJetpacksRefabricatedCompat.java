package com.github.darkpred.nocreativedrift.compat;

import ironjetpacks.client.ClientFlight;
import net.minecraft.client.player.LocalPlayer;

public class IronJetpacksRefabricatedCompat implements JetpackCompat {

    @Override
    public boolean isJetpackOn(LocalPlayer player) {
        return ClientFlight.isThrusting(player);
    }
}
