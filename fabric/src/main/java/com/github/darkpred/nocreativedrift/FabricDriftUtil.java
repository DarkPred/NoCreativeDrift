package com.github.darkpred.nocreativedrift;

import com.github.darkpred.nocreativedrift.compat.PoweredJetpacksCompat;
import com.google.auto.service.AutoService;
import net.fabricmc.loader.api.FabricLoader;

@AutoService(DriftUtil.class)
public class FabricDriftUtil extends DriftUtil {

    public FabricDriftUtil() {
        addJetpackCompat("powered_jetpacks", PoweredJetpacksCompat::new);
    }

    @Override
    protected boolean isModLoaded(String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }
}
