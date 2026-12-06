package com.kuronami.createtwilightforestcompat.registry;

import com.kuronami.createtwilightforestcompat.CreateTwilightForestCompat;

import net.minecraft.world.item.BlockItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class CTCItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CreateTwilightForestCompat.MODID);

    public static final DeferredItem<BlockItem> TORCHBERRY_CAMPFIRE =
            ITEMS.registerSimpleBlockItem(CTCBlocks.TORCHBERRY_CAMPFIRE);

    private CTCItems() {
    }
}
