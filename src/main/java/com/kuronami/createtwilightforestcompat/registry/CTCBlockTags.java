package com.kuronami.createtwilightforestcompat.registry;

import com.kuronami.createtwilightforestcompat.CreateTwilightForestCompat;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public final class CTCBlockTags {

    /**
     * Full-strength campfire blocks the Bulk Drying fan type accepts as a catalyst.
     * Kept separate from vanilla's {@code minecraft:campfires} so the block is not
     * picked up by campfire-based recipes or other mods' catalyst lists.
     */
    public static final TagKey<Block> FAN_PROCESSING_CATALYSTS_DRYING = TagKey.create(
            Registries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(CreateTwilightForestCompat.MODID, "fan_processing_catalysts/drying"));

    private CTCBlockTags() {
    }
}
