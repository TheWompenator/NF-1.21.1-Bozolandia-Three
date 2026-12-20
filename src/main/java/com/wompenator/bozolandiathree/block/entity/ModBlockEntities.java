package com.wompenator.bozolandiathree.block.entity;

import com.wompenator.bozolandiathree.BozolandiaThree;
import com.wompenator.bozolandiathree.block.ModBlocks;
import com.wompenator.bozolandiathree.block.custom.EssenceProjectorBlock;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, BozolandiaThree.MODID);

    public static final Supplier<BlockEntityType<EssenceProjectorBlockEntity>> ESSENCE_PROJECTOR_BE = BLOCK_ENTITIES.register("essence_projector_be", () -> BlockEntityType.Builder.of(
            EssenceProjectorBlockEntity::new,
            ModBlocks.ESSENCE_PROJECTOR.get()
    ).build(null));
    public static final Supplier<BlockEntityType<NaturalProjectorBlockEntity>> NATURAL_PROJECTOR_BE = BLOCK_ENTITIES.register("natural_projector_be", () -> BlockEntityType.Builder.of(
            NaturalProjectorBlockEntity::new,
            ModBlocks.NATURAL_PROJECTOR.get()
    ).build(null));

    public static void register(IEventBus eventBus){
        BLOCK_ENTITIES.register(eventBus);
    }
}
