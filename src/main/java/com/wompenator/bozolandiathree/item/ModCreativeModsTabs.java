package com.wompenator.bozolandiathree.item;

import com.wompenator.bozolandiathree.BozolandiaThree;
import com.wompenator.bozolandiathree.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModsTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, BozolandiaThree.MODID);

    public static final Supplier<CreativeModeTab> BOZOLANDIA_PROGRESSION_ITEMS_TAB = CREATIVE_MODE_TAB.register("bozolandia_items_tab", () -> CreativeModeTab.builder()
            .icon(() -> new ItemStack(ModItems.ALPHA_FRAME.get()))
            .title(Component.translatable("creativetab.bozolandiathree.bozolandia_items_tab"))
            .displayItems((itemDisplayParameters, output) -> {
                output.accept(ModBlocks.ESSENCE_PROJECTOR);
                output.accept(ModBlocks.NATURAL_PROJECTOR);
                output.accept(ModBlocks.DIGITAL_PROJECTOR);
                output.accept(ModBlocks.MECHANICAL_PROJECTOR);
                output.accept(ModBlocks.MAGICAL_PROJECTOR);

                output.accept(ModItems.ALPHA_FRAME);
                output.accept(ModItems.MECHANICAL_FRAME);
                output.accept(ModItems.DIGITAL_FRAME);
                output.accept(ModItems.MAGIC_FRAME);
                output.accept(ModItems.NATURAL_FRAME);

                output.accept(ModItems.MECHANICAL_ESSENCE);
                output.accept(ModItems.DIGITAL_ESSENCE);
                output.accept(ModItems.MAGIC_ESSENCE);
                output.accept(ModItems.NATURAL_ESSENCE);

                output.accept(ModItems.MULCH);

                output.accept(ModItems.SIGIL_PUNCH);
            })
            .build());

    public static void register(IEventBus eventBus){
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
