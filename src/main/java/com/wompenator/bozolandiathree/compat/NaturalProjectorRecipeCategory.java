package com.wompenator.bozolandiathree.compat;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethodStage;
import com.wompenator.bozolandiathree.BozolandiaThree;
import com.wompenator.bozolandiathree.block.ModBlocks;
import com.wompenator.bozolandiathree.recipe.NaturalProjectorRecipe;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public class NaturalProjectorRecipeCategory implements IRecipeCategory<NaturalProjectorRecipe> {
    public static final ResourceLocation UID = ResourceLocation.fromNamespaceAndPath(BozolandiaThree.MODID, "natural_projector");
    public static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(BozolandiaThree.MODID,
            "textures/gui/natural_projector/natural_projector_gui.png");

    public static final RecipeType<NaturalProjectorRecipe> NATURAL_PROJECTOR_RECIPE_RECIPE_TYPE = new RecipeType<>(UID, NaturalProjectorRecipe.class);

    private final IDrawable background;
    private final IDrawable icon;

    public NaturalProjectorRecipeCategory(IGuiHelper helper) {
        this.background = helper.createDrawable(TEXTURE, 0, 0, 176, 85);
        this.icon = helper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(ModBlocks.NATURAL_PROJECTOR));
    }

    @Override
    public RecipeType<NaturalProjectorRecipe> getRecipeType() {
        return NATURAL_PROJECTOR_RECIPE_RECIPE_TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("block.bozolandiathree.natural_projector");
    }

    @Override
    public @Nullable IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, NaturalProjectorRecipe recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, 44, 30).addIngredients(recipe.getIngredients().get(0));
        builder.addSlot(RecipeIngredientRole.OUTPUT, 116, 30).addItemStack(recipe.getResultItem(null));
    }

    @Override
    public void draw(NaturalProjectorRecipe recipe, IRecipeSlotsView recipeSlotsView, GuiGraphics guiGraphics, double mouseX, double mouseY) {
        IRecipeCategory.super.draw(recipe, recipeSlotsView, guiGraphics, mouseX, mouseY);

        background.draw(guiGraphics);
    }

    @Override
    public int getWidth() {
        return 176;
    }

    @Override
    public int getHeight() {
        return 80;
    }


}
