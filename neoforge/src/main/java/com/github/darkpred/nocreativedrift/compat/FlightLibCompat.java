package com.github.darkpred.nocreativedrift.compat;

import com.possible_triangle.flightlib.api.FlyingPose;
import com.possible_triangle.flightlib.api.IFlightApi;
import com.possible_triangle.flightlib.api.IJetpack;
import net.minecraft.client.player.LocalPlayer;

/**
 * FlightLib used by Create Jetpack
 */
public class FlightLibCompat implements JetpackCompat {

    @Override
    public boolean isJetpackOn(LocalPlayer player) {
        IJetpack.Context context = IFlightApi.Companion.getINSTANCE().findActiveJetpack(player);
        return context != null && context.getPose() == FlyingPose.UPRIGHT && context.getJetpack().isThrusting(context);
    }
}
