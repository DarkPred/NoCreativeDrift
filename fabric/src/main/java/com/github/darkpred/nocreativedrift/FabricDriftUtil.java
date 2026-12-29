package com.github.darkpred.nocreativedrift;

import com.github.darkpred.nocreativedrift.compat.BuildersJetpackCompat;
import com.github.darkpred.nocreativedrift.compat.FabricCreateStuffCompat;
import com.github.darkpred.nocreativedrift.compat.FlightLibCompat;
import com.github.darkpred.nocreativedrift.compat.ModernIndustrializationCompat;
import com.github.darkpred.nocreativedrift.compat.PoweredJetpacksCompat;
import com.google.auto.service.AutoService;
import net.fabricmc.loader.api.FabricLoader;

@AutoService(DriftUtil.class)
public class FabricDriftUtil extends DriftUtil {

    public FabricDriftUtil() {
        addJetpackCompat("flightlib", FlightLibCompat::new);
        addJetpackCompat("builders_jetpack", BuildersJetpackCompat::new);
        addJetpackCompat("powered_jetpacks", PoweredJetpacksCompat::new);
        addJetpackCompat("create_sa", FabricCreateStuffCompat::new);
        addJetpackCompat("modern_industrialization", ModernIndustrializationCompat::new);
    }

    @Override
    protected boolean isModLoaded(String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }
}
