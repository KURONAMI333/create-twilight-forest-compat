package com.kuronami.createtwilightforestcompat.fan;

import java.util.List;
import java.util.Optional;

import org.jetbrains.annotations.Nullable;

import com.kuronami.createtwilightforestcompat.block.TorchberryCampfireBlock;
import com.kuronami.createtwilightforestcompat.registry.CTCBlockTags;
import com.simibubi.create.content.kinetics.fan.processing.FanProcessingType;
import com.simibubi.create.foundation.recipe.RecipeApplier;

import net.createmod.catnip.theme.Color;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import twilightforest.init.TFRecipes;
import twilightforest.item.recipe.DryingRecipe;

/**
 * Turns Twilight Forest's {@code twilightforest:drying} recipes into a fan processing
 * type. Recipes are looked up from the {@code RecipeManager} every time, so recipe
 * packs and other addons that add drying recipes are honored without copying data.
 */
public class DryingFanProcessingType implements FanProcessingType {

    /**
     * Addon band above Create's built-ins (100-400) and the catalyst mods that sit
     * between them, below the automation-oriented addons at 2000+.
     */
    public static final int PRIORITY = 1600;

    @Override
    public boolean isValidAt(Level level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        if (!state.is(CTCBlockTags.FAN_PROCESSING_CATALYSTS_DRYING)) {
            return false;
        }
        if (state.hasProperty(TorchberryCampfireBlock.WATERLOGGED) && state.getValue(TorchberryCampfireBlock.WATERLOGGED)) {
            return false;
        }
        return !state.hasProperty(TorchberryCampfireBlock.LIT) || state.getValue(TorchberryCampfireBlock.LIT);
    }

    @Override
    public int getPriority() {
        return PRIORITY;
    }

    @Override
    public boolean canProcess(ItemStack stack, Level level) {
        return findRecipe(stack, level).isPresent();
    }

    @Override
    @Nullable
    public List<ItemStack> process(ItemStack stack, Level level) {
        return findRecipe(stack, level)
                .map(RecipeHolder::value)
                .map(recipe -> RecipeApplier.applyRecipeOn(level, stack, recipe, false))
                .orElse(null);
    }

    private static Optional<RecipeHolder<DryingRecipe>> findRecipe(ItemStack stack, Level level) {
        return level.getRecipeManager()
                .getRecipeFor(TFRecipes.DRYING_RECIPE.get(), new SingleRecipeInput(stack), level);
    }

    @Override
    public void spawnProcessingParticles(Level level, Vec3 pos) {
        if (level.random.nextInt(8) != 0) {
            return;
        }
        level.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, pos.x, pos.y + 0.25F, pos.z, 0, 1 / 16F, 0);
    }

    @Override
    public void morphAirFlow(AirFlowParticleAccess particleAccess, RandomSource random) {
        particleAccess.setColor(Color.mixColors(0xFFAA55, 0xFFDD88, random.nextFloat()));
        particleAccess.setAlpha(0.6F);
        if (random.nextFloat() < 1 / 32F) {
            particleAccess.spawnExtraParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, 0.25F);
        }
    }

    @Override
    public void affectEntity(Entity entity, Level level) {
        // Drying is a gentle process; it does not burn or otherwise affect entities.
    }
}
