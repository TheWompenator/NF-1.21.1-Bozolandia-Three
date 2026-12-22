package com.wompenator.bozolandiathree;

import com.wompenator.bozolandiathree.block.ModBlocks;
import com.wompenator.bozolandiathree.block.entity.EssenceProjectorBlockEntity;
import com.wompenator.bozolandiathree.block.entity.ModBlockEntities;
import com.wompenator.bozolandiathree.block.entity.renderer.*;
import com.wompenator.bozolandiathree.item.ModCreativeModsTabs;
import com.wompenator.bozolandiathree.item.ModItems;
import com.wompenator.bozolandiathree.recipe.ModRecipes;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(BozolandiaThree.MODID)
public class BozolandiaThree {

    public static final String MODID = "bozolandiathree";
    public static final Logger LOGGER = LogUtils.getLogger();

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public BozolandiaThree(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        NeoForge.EVENT_BUS.register(this);

        ModCreativeModsTabs.register(modEventBus);

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModRecipes.register(modEventBus);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {

    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {

    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    @EventBusSubscriber(modid = MODID, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {

        }

        @SubscribeEvent
        public static void registerParticleFactories(RegisterParticleProvidersEvent event) {

        }

        @SubscribeEvent
        public static void registerBER(EntityRenderersEvent.RegisterRenderers event) {
            event.registerBlockEntityRenderer(ModBlockEntities.ESSENCE_PROJECTOR_BE.get(), EssenceProjectorBlockEntityRenderer::new);
            event.registerBlockEntityRenderer(ModBlockEntities.NATURAL_PROJECTOR_BE.get(), NaturalProjectorBlockEntityRenderer::new);
            event.registerBlockEntityRenderer(ModBlockEntities.DIGITAL_PROJECTOR_BE.get(), DigitalProjectorBlockEntityRenderer::new);
            event.registerBlockEntityRenderer(ModBlockEntities.MECHANICAL_PROJECTOR_BE.get(), MechanicalProjectorBlockEntityRenderer::new);
            event.registerBlockEntityRenderer(ModBlockEntities.MAGICAL_PROJECTOR_BE.get(), MagicalProjectorBlockEntityRenderer::new);
        }
    }
}
