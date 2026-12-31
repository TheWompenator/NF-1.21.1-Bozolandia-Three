package com.wompenator.bozolandiathree.compat;

import com.wompenator.bozolandiathree.BozolandiaThree;
import com.wompenator.bozolandiathree.block.ModBlocks;
import com.wompenator.bozolandiathree.recipe.*;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;

import java.util.List;

@JeiPlugin
public class JEIBozolandiaThreePlugin implements IModPlugin {
    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(BozolandiaThree.MODID, "jei_plugin");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(new NaturalProjectorRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new DigitalProjectorRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new MechanicalProjectorRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new MagicalProjectorRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        RecipeManager recipeManager = Minecraft.getInstance().level.getRecipeManager();

        List<NaturalProjectorRecipe> naturalProjectorRecipes = recipeManager.getAllRecipesFor(ModRecipes.NATURAL_PROJECTOR_TYPE.get()).stream().map(RecipeHolder::value).toList();
        registration.addRecipes(NaturalProjectorRecipeCategory.NATURAL_PROJECTOR_RECIPE_RECIPE_TYPE, naturalProjectorRecipes);
        
        List<DigitalProjectorRecipe> digitalProjectorRecipes = recipeManager.getAllRecipesFor(ModRecipes.DIGITAL_PROJECTOR_TYPE.get()).stream().map(RecipeHolder::value).toList();
        registration.addRecipes(DigitalProjectorRecipeCategory.DIGITAL_PROJECTOR_RECIPE_RECIPE_TYPE, digitalProjectorRecipes);

        List<MechanicalProjectorRecipe> mechanicalProjectorRecipes = recipeManager.getAllRecipesFor(ModRecipes.MECHANICAL_PROJECTOR_TYPE.get()).stream().map(RecipeHolder::value).toList();
        registration.addRecipes(MechanicalProjectorRecipeCategory.MECHANICAL_PROJECTOR_RECIPE_RECIPE_TYPE, mechanicalProjectorRecipes);

        List<MagicalProjectorRecipe> magicalProjectorRecipes = recipeManager.getAllRecipesFor(ModRecipes.MAGICAL_PROJECTOR_TYPE.get()).stream().map(RecipeHolder::value).toList();
        registration.addRecipes(MagicalProjectorRecipeCategory.MAGICAL_PROJECTOR_RECIPE_RECIPE_TYPE, magicalProjectorRecipes);
    }
    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {

        registration.addRecipeCatalyst(new ItemStack(ModBlocks.NATURAL_PROJECTOR),
                NaturalProjectorRecipeCategory.NATURAL_PROJECTOR_RECIPE_RECIPE_TYPE);

        registration.addRecipeCatalyst(new ItemStack(ModBlocks.DIGITAL_PROJECTOR),
                DigitalProjectorRecipeCategory.DIGITAL_PROJECTOR_RECIPE_RECIPE_TYPE);

        registration.addRecipeCatalyst(new ItemStack(ModBlocks.MECHANICAL_PROJECTOR),
                MechanicalProjectorRecipeCategory.MECHANICAL_PROJECTOR_RECIPE_RECIPE_TYPE);

        registration.addRecipeCatalyst(new ItemStack(ModBlocks.MAGICAL_PROJECTOR),
                MagicalProjectorRecipeCategory.MAGICAL_PROJECTOR_RECIPE_RECIPE_TYPE);
    }
}
