package com.wompenator.bozolandiathree.block;

import com.wompenator.bozolandiathree.BozolandiaThree;
import com.wompenator.bozolandiathree.block.custom.*;
import com.wompenator.bozolandiathree.block.entity.NaturalProjectorBlockEntity;
import com.wompenator.bozolandiathree.item.ModItems;
import com.wompenator.bozolandiathree.item.custom.NaturalEssenceItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(BozolandiaThree.MODID);

    // Block entries \/
    public static final DeferredBlock<Block> ESSENCE_PROJECTOR = registerBlock("essence_projector", () -> new EssenceProjectorBlock(BlockBehaviour.Properties.of()
            .strength(2f)
            .sound(SoundType.STONE)
            .noOcclusion()
    ));
    public static final DeferredBlock<Block> NATURAL_PROJECTOR = registerBlock("natural_projector", () -> new NaturalProjectorBlock(BlockBehaviour.Properties.of()
            .strength(2f)
            .sound(SoundType.FROGLIGHT)
            .noOcclusion()
    ));
    public static final DeferredBlock<Block> DIGITAL_PROJECTOR = registerBlock("digital_projector", () -> new DigitalProjectorBlock(BlockBehaviour.Properties.of()
            .strength(2f)
            .sound(SoundType.FROGLIGHT)
            .noOcclusion()
    ));
    public static final DeferredBlock<Block> MECHANICAL_PROJECTOR = registerBlock("mechanical_projector", () -> new MechanicalProjectorBlock(BlockBehaviour.Properties.of()
            .strength(2f)
            .sound(SoundType.FROGLIGHT)
            .noOcclusion()
    ));
    public static final DeferredBlock<Block> MAGICAL_PROJECTOR = registerBlock("magical_projector", () -> new MagicalProjectorBlock(BlockBehaviour.Properties.of()
            .strength(2f)
            .sound(SoundType.FROGLIGHT)
            .noOcclusion()
    ));


    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block){
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block){
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus){
        BLOCKS.register(eventBus);
    }
}
