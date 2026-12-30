package com.github.darkpred.nocreativedrift;

import com.github.darkpred.nocreativedrift.compat.BuildersJetpackCompat;
import com.github.darkpred.nocreativedrift.compat.IronJetpacksRefabricatedCompat;
import com.github.darkpred.nocreativedrift.compat.OritechCompat;
import com.github.darkpred.nocreativedrift.compat.PoweredJetpacksCompat;
import com.github.darkpred.nocreativedrift.compat.StellarisCompat;
import com.github.darkpred.nocreativedrift.compat.WoodenJetpackCompat;
import com.google.auto.service.AutoService;
import net.fabricmc.loader.api.FabricLoader;

@AutoService(DriftUtil.class)
public class FabricDriftUtil extends DriftUtil {

    public FabricDriftUtil() {
        addJetpackCompat("powered_jetpacks", PoweredJetpacksCompat::new);
        addJetpackCompat("ironjetpacks", IronJetpacksRefabricatedCompat::new);
        addJetpackCompat("builders_jetpack", BuildersJetpackCompat::new);
        addJetpackCompat("woodenjetpack", WoodenJetpackCompat::new);
        addJetpackCompat("stellaris", StellarisCompat::new);
        addJetpackCompat("oritech", OritechCompat::new);
    }

    @Override
    protected boolean isModLoaded(String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }
}
