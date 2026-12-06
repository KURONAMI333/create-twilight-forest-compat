package com.kuronami.createtwilightforestcompat.registry;

import com.kuronami.createtwilightforestcompat.CreateTwilightForestCompat;
import com.kuronami.createtwilightforestcompat.block.TorchberryCampfireBlock;

import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class CTCBlocks {

    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(CreateTwilightForestCompat.MODID);

    public static final DeferredBlock<TorchberryCampfireBlock> TORCHBERRY_CAMPFIRE = BLOCKS.registerBlock(
            "torchberry_campfire",
            TorchberryCampfireBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PODZOL)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .sound(SoundType.WOOD)
                    .lightLevel(state -> state.getValue(TorchberryCampfireBlock.LIT) ? 15 : 0)
                    .noOcclusion()
                    .ignitedByLava());

    private CTCBlocks() {
    }
}
