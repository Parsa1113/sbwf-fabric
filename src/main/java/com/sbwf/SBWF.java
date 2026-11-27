package com.sbwf;

import com.sbwf.item.ModItems;
import net.fabricmc.api.ModInitializer;

public class SBWF implements ModInitializer {
    public static final String MOD_ID = "sbwf";

    @Override
    public void onInitialize() {
        ModItems.register();
    }
}
