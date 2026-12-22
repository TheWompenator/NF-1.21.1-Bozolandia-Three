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

public record DigitalProjectorRecipe(Ingredient inputItem, ItemStack output) implements Recipe<DigitalProjectorRecipeInput> {

    @Override
    public NonNullList<Ingredient> getIngredients() {
        NonNullList<Ingredient> list = NonNullList.create();
        list.add(inputItem);
        return list;
    }

    @Override
    public boolean matches(DigitalProjectorRecipeInput digitalProjectorRecipeInput, Level level) {
        if(level.isClientSide()) return false;

        return inputItem.test(digitalProjectorRecipeInput.getItem(0));
    }

    @Override
    public ItemStack assemble(DigitalProjectorRecipeInput digitalProjectorRecipeInput, HolderLookup.Provider provider) {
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
        return ModRecipes.DIGITAL_PROJECTOR_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return ModRecipes.DIGITAL_PROJECTOR_TYPE.get();
    }

    public static class Serializer implements RecipeSerializer<DigitalProjectorRecipe> {
        public static final MapCodec<DigitalProjectorRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                Ingredient.CODEC_NONEMPTY.fieldOf("ingredient").forGetter(DigitalProjectorRecipe::inputItem),
                ItemStack.CODEC.fieldOf("result").forGetter(DigitalProjectorRecipe::output)
        ).apply(inst, DigitalProjectorRecipe::new));

        public static final StreamCodec<RegistryFriendlyByteBuf, DigitalProjectorRecipe> STREAM_CODEC =
                StreamCodec.composite(
                        Ingredient.CONTENTS_STREAM_CODEC, DigitalProjectorRecipe::inputItem,
                        ItemStack.STREAM_CODEC, DigitalProjectorRecipe::output,
                        DigitalProjectorRecipe::new);

        @Override
        public MapCodec<DigitalProjectorRecipe> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, DigitalProjectorRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
