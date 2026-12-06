package com.kuronami.createtwilightforestcompat.compat.jei;

import com.kuronami.createtwilightforestcompat.CreateTwilightForestCompat;
import com.kuronami.createtwilightforestcompat.registry.CTCBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.compat.jei.category.CreateRecipeCategory;
import com.simibubi.create.compat.jei.category.ProcessingViaFanCategory;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.resources.ResourceLocation;
import twilightforest.init.TFRecipes;
import twilightforest.item.recipe.DryingRecipe;

@JeiPlugin
public class CTCJeiPlugin implements IModPlugin {

    private static final ResourceLocation UID =
            ResourceLocation.fromNamespaceAndPath(CreateTwilightForestCompat.MODID, "jei_plugin");

    private CreateRecipeCategory<DryingRecipe> dryingCategory;

    @Override
    public ResourceLocation getPluginUid() {
        return UID;
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        dryingCategory = new CreateRecipeCategory.Builder<DryingRecipe>(DryingRecipe.class)
                .addTypedRecipes(TFRecipes.DRYING_RECIPE::get)
                .catalystStack(ProcessingViaFanCategory.getFan("fan_drying"))
                .catalyst(CTCBlocks.TORCHBERRY_CAMPFIRE::get)
                .doubleItemIcon(AllItems.PROPELLER.get(), CTCBlocks.TORCHBERRY_CAMPFIRE.get())
                .emptyBackground(178, 72)
                .build(ResourceLocation.fromNamespaceAndPath(CreateTwilightForestCompat.MODID, "fan_drying"),
                        FanDryingCategory::new);
        registration.addRecipeCategories(dryingCategory);
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        if (dryingCategory != null) {
            dryingCategory.registerRecipes(registration);
        }
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        if (dryingCategory != null) {
            dryingCategory.registerCatalysts(registration);
        }
    }
}
