package com.wompenator.bozolandiathree.recipe;

import com.wompenator.bozolandiathree.BozolandiaThree;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS = DeferredRegister.create(Registries.RECIPE_SERIALIZER, BozolandiaThree.MODID);
    public static final DeferredRegister<RecipeType<?>> TYPES = DeferredRegister.create(Registries.RECIPE_TYPE, BozolandiaThree.MODID);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<NaturalProjectorRecipe>> NATURAL_PROJECTOR_SERIALIZER =
            SERIALIZERS.register("natural_projector", NaturalProjectorRecipe.Serializer::new);

    public static final DeferredHolder<RecipeType<?>, RecipeType<NaturalProjectorRecipe>> NATURAL_PROJECTOR_TYPE =
            TYPES.register("natural_projector", () -> new RecipeType<NaturalProjectorRecipe>() {
                @Override
                public String toString() {
                    return "natural_projector";
                }
            });

    public static void register(IEventBus eventBus){
        SERIALIZERS.register(eventBus);
        TYPES.register(eventBus);
    }
}
