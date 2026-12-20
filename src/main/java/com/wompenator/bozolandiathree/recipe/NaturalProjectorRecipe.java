package com.wompenator.bozolandiathree.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

public record NaturalProjectorRecipe (Ingredient inputItem, ItemStack output) implements Recipe<NaturalProjectorRecipeInput> {

    @Override
    public NonNullList<Ingredient> getIngredients() {
        NonNullList<Ingredient> list = NonNullList.create();
        list.add(inputItem);
        return list;
    }

    @Override
    public boolean matches(NaturalProjectorRecipeInput naturalProjectorRecipeInput, Level level) {
        if(level.isClientSide()) return false;

        return inputItem.test(naturalProjectorRecipeInput.getItem(0));
    }

    @Override
    public ItemStack assemble(NaturalProjectorRecipeInput naturalProjectorRecipeInput, HolderLookup.Provider provider) {
        return output.copy();
    }

    @Override
    public boolean canCraftInDimensions(int i, int i1) {
        return true;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider provider) {
        return output;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipes.NATURAL_PROJECTOR_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return ModRecipes.NATURAL_PROJECTOR_TYPE.get();
    }

    public static class Serializer implements RecipeSerializer<NaturalProjectorRecipe> {
        public static final MapCodec<NaturalProjectorRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                Ingredient.CODEC_NONEMPTY.fieldOf("ingredient").forGetter(NaturalProjectorRecipe::inputItem),
                ItemStack.CODEC.fieldOf("result").forGetter(NaturalProjectorRecipe::output)
        ).apply(inst, NaturalProjectorRecipe::new));

        public static final StreamCodec<RegistryFriendlyByteBuf, NaturalProjectorRecipe> STREAM_CODEC =
                StreamCodec.composite(
                        Ingredient.CONTENTS_STREAM_CODEC, NaturalProjectorRecipe::inputItem,
                        ItemStack.STREAM_CODEC, NaturalProjectorRecipe::output,
                        NaturalProjectorRecipe::new);

        @Override
        public MapCodec<NaturalProjectorRecipe> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, NaturalProjectorRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
