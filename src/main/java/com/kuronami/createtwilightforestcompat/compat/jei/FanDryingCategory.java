package com.kuronami.createtwilightforestcompat.compat.jei;

import com.kuronami.createtwilightforestcompat.registry.CTCBlocks;
import com.simibubi.create.compat.jei.category.ProcessingViaFanCategory;
import com.simibubi.create.compat.jei.category.animations.AnimatedKinetics;
import com.simibubi.create.foundation.gui.AllGuiTextures;

import net.createmod.catnip.gui.element.GuiGameElement;
import net.minecraft.client.gui.GuiGraphics;
import twilightforest.item.recipe.DryingRecipe;

/**
 * JEI presentation for the Bulk Drying fan type: the encased fan, the catalyst
 * campfire, and the drying arrow are all supplied by Create's fan category.
 */
public class FanDryingCategory extends ProcessingViaFanCategory<DryingRecipe> {

    public FanDryingCategory(Info<DryingRecipe> info) {
        super(info);
    }

    @Override
    protected AllGuiTextures getBlockShadow() {
        return AllGuiTextures.JEI_LIGHT;
    }

    @Override
    protected void renderAttachedBlock(GuiGraphics graphics) {
        GuiGameElement.of(CTCBlocks.TORCHBERRY_CAMPFIRE.get().defaultBlockState())
                .scale(SCALE)
                .atLocal(0, 0, 2)
                .lighting(AnimatedKinetics.DEFAULT_LIGHTING)
                .render(graphics);
    }
}
