package com.github.darkpred.nocreativedrift.compat;

import com.github.darkpred.nocreativedrift.DriftUtil;
import net.minecraft.client.player.LocalPlayer;

/**
 * Register with {@link DriftUtil#addJetpackCompat}
 */
public interface JetpackCompat {

    /**
     * @return whether the player is currently flying with a jetpack of this mod
     */
    boolean isJetpackOn(LocalPlayer player);
}
