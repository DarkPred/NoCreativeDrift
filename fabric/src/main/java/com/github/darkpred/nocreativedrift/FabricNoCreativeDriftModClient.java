package com.github.darkpred.nocreativedrift;

import com.github.darkpred.nocreativedrift.platform.Services;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;

public class FabricNoCreativeDriftModClient implements ClientModInitializer {
    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(Identifier.fromNamespaceAndPath(NoCreativeDriftMod.MOD_ID, "main"));
    private static final KeyMapping toggleDrift = new KeyMapping(
            "key.nocreativedrift.toggle_drift", InputConstants.KEY_C, CATEGORY);

    @Override
    public void onInitializeClient() {

        if (Services.CONFIG.enableToggleKeyBind()) {
            KeyMappingHelper.registerKeyMapping(toggleDrift);
        }
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            LocalPlayer player = client.player;
            if (player == null) {
                return;
            }
            if (Services.CONFIG.enableToggleKeyBind()) {
                Services.DRIFT_UTIL.toggleDrift(toggleDrift.isDown());
            }
            Services.DRIFT_UTIL.onClientPlayerTick(player);
        });

        HudElementRegistry.attachElementAfter(VanillaHudElements.HOTBAR, Identifier.fromNamespaceAndPath(NoCreativeDriftMod.MOD_ID, "drift_hud"), Services.DRIFT_UTIL::render);
    }
}
