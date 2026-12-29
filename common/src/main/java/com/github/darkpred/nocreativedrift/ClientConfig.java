package com.github.darkpred.nocreativedrift;

public interface ClientConfig {
    boolean disableVerticalDrift();

    boolean enableToggleKeyBind();

    boolean enableHudMessage();

    boolean enableHudFading();

    double hudOffset();

    boolean disableNonCreativeDrift();

    boolean disableJetpackDrift();

    int driftStrength();

    void setDriftStrength(int driftStrength);
}
