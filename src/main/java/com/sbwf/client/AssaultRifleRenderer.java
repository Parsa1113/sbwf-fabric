package com.sbwf.client;

import com.sbwf.item.AssaultRifleItem;
import software.bernie.geckolib.model.DefaultedItemGeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;
import com.sbwf.SBWF;
import net.minecraft.util.Identifier;

public class AssaultRifleRenderer extends GeoItemRenderer<AssaultRifleItem> {
    public AssaultRifleRenderer() {
        super(new DefaultedItemGeoModel<>(Identifier.of(SBWF.MOD_ID, "assault_rifle")));
    }
}
