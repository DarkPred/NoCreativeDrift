package com.github.darkpred.nocreativedrift.compat;

import net.messer.woodenjetpack.ModItems;
import net.messer.woodenjetpack.client.WoodenJetpackClient;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.EquipmentSlot;

public class WoodenJetpackCompat implements JetpackCompat {

    @Override
    public boolean isJetpackOn(LocalPlayer player) {
        return player.getItemBySlot(EquipmentSlot.CHEST).is(ModItems.WOODEN_JETPACK_CHESTPLATE.get()) && isJetpackKeyDown();
    }

    private static boolean isJetpackKeyDown() {
        Minecraft mc = Minecraft.getInstance();
        KeyMapping jetpackKey = WoodenJetpackClient.usingJetpackKey;
        if (mc.screen != null || jetpackKey == null) {
            return false;
        }
        //Try to do what wooden jetpack does in isJetpackKeyHeld
        return jetpackKey.isDown() || jetpackKey.same(mc.options.keyJump) && mc.options.keyJump.isDown();
    }
}
