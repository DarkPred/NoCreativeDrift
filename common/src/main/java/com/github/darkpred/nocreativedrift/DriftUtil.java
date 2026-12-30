package com.github.darkpred.nocreativedrift;

import com.github.darkpred.nocreativedrift.compat.JetpackCompat;
import com.github.darkpred.nocreativedrift.platform.Services;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

import static com.github.darkpred.nocreativedrift.platform.Services.CONFIG;

public abstract class DriftUtil {
    private final Deque<Drift> driftDeque = new ArrayDeque<>();
    private final Map<String, JetpackCompat> jetpackCompats = new LinkedHashMap<>();
    protected boolean keyJumpPressed = false;
    protected boolean keySneakPressed = false;
    protected boolean keyToggleDriftPressed = false;
    protected float hudOpacity = 5.0f;

    protected DriftUtil() {
        //Init drift strength order
        int curDrift = CONFIG.driftStrength();
        Drift[] drifts = Drift.values();
        while (driftDeque.size() < drifts.length) {
            driftDeque.add(drifts[curDrift % drifts.length]);
            curDrift++;
        }
    }

    public void toggleDrift(boolean toggleDown) {
        if (!CONFIG.enableToggleKeyBind()) {
            return;
        }
        if (keyToggleDriftPressed != toggleDown) {
            if (!keyToggleDriftPressed) {
                driftDeque.add(driftDeque.pop());
                hudOpacity = 5.0f;
                CONFIG.setDriftStrength(driftDeque.peek().ordinal());
            }
            keyToggleDriftPressed = toggleDown;
        }
    }

    public void onClientPlayerTick(LocalPlayer player) {
        hudOpacity = Math.max(hudOpacity - 0.05f, 0);
        // Making sure that the player is creative flying
        boolean isFlying = (CONFIG.disableNonCreativeDrift() || player.isCreative()) && player.getAbilities().flying;
        if (isFlying || CONFIG.disableJetpackDrift() && isJetpackOn(player)) {
            stopDrift(player);
        }
    }

    private void stopDrift(LocalPlayer player) {
        //If no movement keys are pressed slow down player. Seems to work fine with pistons and stuff
        stopHorizontalDrift(player);
        if (!CONFIG.disableVerticalDrift()) {
            return;
        }
        if (!CONFIG.disableJetpackDrift() && isJetpackOn(player)) {
            return;
        }

        if (keyJumpPressed && !isJumpPressed(player)) {
            //Multiplier only applied once but that's fine because there is barely any drift anyway
            stopVerticalDrift(player);
            keyJumpPressed = false;
        } else if (isJumpPressed(player)) {
            keyJumpPressed = true;
        }
        if (keySneakPressed && !isSneakPressed(player)) {
            stopVerticalDrift(player);
            keySneakPressed = false;
        } else if (isSneakPressed(player)) {
            keySneakPressed = true;
        }
    }

    private void stopHorizontalDrift(LocalPlayer player) {
        if (!horizontalControlsUsed(player)) {
            // Sets the players horizontal motion to current * drift multiplier
            Vec3 motion = player.getDeltaMovement();
            player.setDeltaMovement(motion.x * getCurDrift().getMulti(), motion.y, motion.z * getCurDrift().getMulti());
        }
    }

    private void stopVerticalDrift(LocalPlayer player) {
        Vec3 motion = player.getDeltaMovement();
        player.setDeltaMovement(motion.x, motion.y * getCurDrift().getMulti(), motion.z);
    }

    protected boolean horizontalControlsUsed(LocalPlayer player) {
        return Math.abs(player.input.getMoveVector().y) > Mth.EPSILON || Math.abs(player.input.getMoveVector().x) > Mth.EPSILON;
    }

    protected boolean isJumpPressed(LocalPlayer player) {
        return player.input.keyPresses.jump();
    }

    protected boolean isSneakPressed(LocalPlayer player) {
        return player.input.keyPresses.shift();
    }

    protected abstract boolean isModLoaded(String modId);

    protected void addJetpackCompat(String modId, Supplier<JetpackCompat> compat) {
        if (isModLoaded(modId)) {
            jetpackCompats.put(modId, compat.get());
        }
    }

    private boolean isJetpackOn(LocalPlayer player) {
        Iterator<Map.Entry<String, JetpackCompat>> iterator = jetpackCompats.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, JetpackCompat> entry = iterator.next();
            try {
                if (entry.getValue().isJetpackOn(player)) {
                    return true;
                }
            } catch (LinkageError | RuntimeException e) {
                NoCreativeDriftMod.LOGGER.error("Disabling jetpack support for {} because of an error", entry.getKey(), e);
                iterator.remove();
            }
        }
        return false;
    }

    public Drift getCurDrift() {
        Drift ret = driftDeque.peek();
        if (ret == null) {
            ret = Drift.DISABLED;
        }
        return ret;
    }

    public void render(GuiGraphicsExtractor guiGraphics, DeltaTracker partialTick) {
        if (!Services.CONFIG.enableHudMessage()) {
            return;
        }
        if (Services.CONFIG.enableHudFading() && hudOpacity <= 0) {
            return;
        }
        Minecraft mc = Minecraft.getInstance();
        int yPosition = (int) (CONFIG.hudOffset() * mc.getWindow().getGuiScaledHeight());
        int color = addOpacityToColor(CONFIG.enableHudFading() ? hudOpacity : 1, "EEEBF0");
        MutableComponent text = Component.translatable("hud.nocreativedrift.drift_strength", getCurDrift().getText());
        guiGraphics.text(mc.font, text, 2, yPosition, color);
    }

    /**
     * Adds opacity to a given hex color. Does not work with opacity of 0
     */
    private static int addOpacityToColor(float opacity, String hexColor) {
        return Integer.parseUnsignedInt(Integer.toHexString((int) (Math.min(opacity, 1) * 255)) + hexColor, 16);
    }

}
