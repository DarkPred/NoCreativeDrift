package com.github.darkpred.nocreativedrift;

import com.github.darkpred.nocreativedrift.compat.BuildersJetpackModCompat;
import com.github.darkpred.nocreativedrift.compat.IronJetpacksCompat;
import com.github.darkpred.nocreativedrift.compat.OritechCompat;
import com.github.darkpred.nocreativedrift.compat.StellarisCompat;
import com.github.darkpred.nocreativedrift.compat.WoodenJetpackCompat;
import com.google.auto.service.AutoService;
import net.neoforged.fml.ModList;

@AutoService(DriftUtil.class)
public class NeoForgeDriftUtil extends DriftUtil {

    public NeoForgeDriftUtil() {
        addJetpackCompat("ironjetpacks", IronJetpacksCompat::new);
        addJetpackCompat("woodenjetpack", WoodenJetpackCompat::new);
        addJetpackCompat("buildersjetpackmod", BuildersJetpackModCompat::new);
        addJetpackCompat("stellaris", StellarisCompat::new);
        addJetpackCompat("oritech", OritechCompat::new);
    }

    @Override
    protected boolean isModLoaded(String modId) {
        return ModList.get().getModFileById(modId) != null;
    }
}
