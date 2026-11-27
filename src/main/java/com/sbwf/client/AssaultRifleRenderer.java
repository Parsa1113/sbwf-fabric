package com.sbwf.client;

import com.sbwf.SBWF;
import com.sbwf.item.AssaultRifleItem;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.model.DefaultedItemGeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class AssaultRifleRenderer extends GeoItemRenderer<AssaultRifleItem> {
    public AssaultRifleRenderer() {
        super(new DefaultedItemGeoModel<>(new Identifier(SBWF.MOD_ID, "assault_rifle")));
    }
}
