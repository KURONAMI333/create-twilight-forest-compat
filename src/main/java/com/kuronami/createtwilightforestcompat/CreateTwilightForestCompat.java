package com.kuronami.createtwilightforestcompat;

import com.kuronami.createtwilightforestcompat.registry.CTCBlocks;
import com.kuronami.createtwilightforestcompat.registry.CTCFanProcessingTypes;
import com.kuronami.createtwilightforestcompat.registry.CTCItems;
import com.mojang.logging.LogUtils;

import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import org.slf4j.Logger;

@Mod(CreateTwilightForestCompat.MODID)
public final class CreateTwilightForestCompat {

    public static final String MODID = "create_twilight_forest_compat";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CreateTwilightForestCompat(IEventBus modBus) {
        CTCBlocks.BLOCKS.register(modBus);
        CTCItems.ITEMS.register(modBus);
        CTCFanProcessingTypes.FAN_PROCESSING_TYPES.register(modBus);

        modBus.addListener(this::addCreative);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            event.accept(CTCItems.TORCHBERRY_CAMPFIRE);
        }
    }
}
