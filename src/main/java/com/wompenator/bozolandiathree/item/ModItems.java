package com.wompenator.bozolandiathree.item;

import com.wompenator.bozolandiathree.BozolandiaThree;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(BozolandiaThree.MODID);

    public static final DeferredItem<Item> ALPHA_FRAME = ITEMS.register("alpha_frame", () -> new Item(new Item.Properties()
            .stacksTo(8)
    ));
    public static final DeferredItem<Item> DIGITAL_FRAME = ITEMS.register("digital_frame", () -> new Item(new Item.Properties()
            .stacksTo(8)
    ));
    public static final DeferredItem<Item> MECHANICAL_FRAME = ITEMS.register("mechanical_frame", () -> new Item(new Item.Properties()
            .stacksTo(8)
    ));
    public static final DeferredItem<Item> NATURAL_FRAME = ITEMS.register("natural_frame", () -> new Item(new Item.Properties()
            .stacksTo(8)
    ));
    public static final DeferredItem<Item> MAGIC_FRAME = ITEMS.register("magic_frame", () -> new Item(new Item.Properties()
            .stacksTo(8)
    ));

    public static final DeferredItem<Item> DIGITAL_ESSENCE = ITEMS.register("digital_essence", () -> new Item(new Item.Properties()
            .stacksTo(64)
    ));
    public static final DeferredItem<Item> MECHANICAL_ESSENCE = ITEMS.register("mechanical_essence", () -> new Item(new Item.Properties()
            .stacksTo(64)
    ));
    public static final DeferredItem<Item> NATURAL_ESSENCE = ITEMS.register("natural_essence", () -> new Item(new Item.Properties()
            .stacksTo(64)
    ));
    public static final DeferredItem<Item> MAGIC_ESSENCE = ITEMS.register("magic_essence", () -> new Item(new Item.Properties()
            .stacksTo(64)
    ));

    public static final DeferredItem<Item> MULCH = ITEMS.register("mulch", () -> new Item(new Item.Properties()
            .stacksTo(64)
    ));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
