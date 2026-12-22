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

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<DigitalProjectorRecipe>> DIGITAL_PROJECTOR_SERIALIZER =
            SERIALIZERS.register("digital_projector", DigitalProjectorRecipe.Serializer::new);

    public static final DeferredHolder<RecipeType<?>, RecipeType<DigitalProjectorRecipe>> DIGITAL_PROJECTOR_TYPE =
            TYPES.register("digital_projector", () -> new RecipeType<DigitalProjectorRecipe>() {
                @Override
                public String toString() {
                    return "digital_projector";
                }
            });

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<MechanicalProjectorRecipe>> MECHANICAL_PROJECTOR_SERIALIZER =
            SERIALIZERS.register("mechanical_projector", MechanicalProjectorRecipe.Serializer::new);

    public static final DeferredHolder<RecipeType<?>, RecipeType<MechanicalProjectorRecipe>> MECHANICAL_PROJECTOR_TYPE =
            TYPES.register("mechanical_projector", () -> new RecipeType<MechanicalProjectorRecipe>() {
                @Override
                public String toString() {
                    return "mechanical_projector";
                }
            });

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<MagicalProjectorRecipe>> MAGICAL_PROJECTOR_SERIALIZER =
            SERIALIZERS.register("magical_projector", MagicalProjectorRecipe.Serializer::new);

    public static final DeferredHolder<RecipeType<?>, RecipeType<MagicalProjectorRecipe>> MAGICAL_PROJECTOR_TYPE =
            TYPES.register("magical_projector", () -> new RecipeType<MagicalProjectorRecipe>() {
                @Override
                public String toString() {
                    return "magical_projector";
                }
            });

    public static void register(IEventBus eventBus){
        SERIALIZERS.register(eventBus);
        TYPES.register(eventBus);
    }
}
