package com.wompenator.bozolandiathree.item.custom;

import com.simibubi.create.foundation.utility.Debug;
import com.wompenator.bozolandiathree.block.ModBlocks;
import com.wompenator.bozolandiathree.block.custom.NaturalProjectorBlock;
import com.wompenator.bozolandiathree.block.entity.*;
import com.wompenator.bozolandiathree.recipe.NaturalProjectorRecipe;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.fml.common.Mod;
import org.openjdk.nashorn.internal.runtime.logging.DebugLogger;

import java.util.Map;

public class SigilPunchItem extends Item {

    public SigilPunchItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockEntity clickedBlock = level.getBlockEntity(pos);

        if(clickedBlock == null) return InteractionResult.SUCCESS;

        //TODO: Make this code easier to expand, and reduce repetition

        if(clickedBlock.getType() == ModBlockEntities.NATURAL_PROJECTOR_BE.get() && !level.isClientSide()){

            if(((NaturalProjectorBlockEntity) clickedBlock).hasRecipe()){

                ItemStack output = ((NaturalProjectorBlockEntity) clickedBlock).craftItem();
                ((NaturalProjectorBlockEntity) clickedBlock).clearContents();
                level.setBlockAndUpdate(pos, ModBlocks.ESSENCE_PROJECTOR.get().defaultBlockState());
                EssenceProjectorBlockEntity essenceProjectorBlockEntity = (EssenceProjectorBlockEntity) level.getBlockEntity(pos);

                essenceProjectorBlockEntity.inventory.insertItem(0, output, false);

                level.playSound(null, context.getClickedPos(), SoundEvents.ANVIL_LAND, SoundSource.BLOCKS);
                context.getItemInHand().hurtAndBreak(1, ((ServerLevel) level), context.getPlayer(), item -> context.getPlayer().onEquippedItemBroken(item, EquipmentSlot.MAINHAND));
            }
        }

        if(clickedBlock.getType() == ModBlockEntities.DIGITAL_PROJECTOR_BE.get() && !level.isClientSide()){

            if(((DigitalProjectorBlockEntity) clickedBlock).hasRecipe()){

                ItemStack output = ((DigitalProjectorBlockEntity) clickedBlock).craftItem();
                ((DigitalProjectorBlockEntity) clickedBlock).clearContents();
                level.setBlockAndUpdate(pos, ModBlocks.ESSENCE_PROJECTOR.get().defaultBlockState());
                EssenceProjectorBlockEntity essenceProjectorBlockEntity = (EssenceProjectorBlockEntity) level.getBlockEntity(pos);

                essenceProjectorBlockEntity.inventory.insertItem(0, output, false);

                level.playSound(null, context.getClickedPos(), SoundEvents.ANVIL_LAND, SoundSource.BLOCKS);
                context.getItemInHand().hurtAndBreak(1, ((ServerLevel) level), context.getPlayer(), item -> context.getPlayer().onEquippedItemBroken(item, EquipmentSlot.MAINHAND));
            }
        }

        if(clickedBlock.getType() == ModBlockEntities.MECHANICAL_PROJECTOR_BE.get() && !level.isClientSide()){

            if(((MechanicalProjectorBlockEntity) clickedBlock).hasRecipe()){

                ItemStack output = ((MechanicalProjectorBlockEntity) clickedBlock).craftItem();
                ((MechanicalProjectorBlockEntity) clickedBlock).clearContents();
                level.setBlockAndUpdate(pos, ModBlocks.ESSENCE_PROJECTOR.get().defaultBlockState());
                EssenceProjectorBlockEntity essenceProjectorBlockEntity = (EssenceProjectorBlockEntity) level.getBlockEntity(pos);

                essenceProjectorBlockEntity.inventory.insertItem(0, output, false);

                level.playSound(null, context.getClickedPos(), SoundEvents.ANVIL_LAND, SoundSource.BLOCKS);
                context.getItemInHand().hurtAndBreak(1, ((ServerLevel) level), context.getPlayer(), item -> context.getPlayer().onEquippedItemBroken(item, EquipmentSlot.MAINHAND));
            }
        }

        if(clickedBlock.getType() == ModBlockEntities.MAGICAL_PROJECTOR_BE.get() && !level.isClientSide()){

            if(((MagicalProjectorBlockEntity) clickedBlock).hasRecipe()){

                ItemStack output = ((MagicalProjectorBlockEntity) clickedBlock).craftItem();
                ((MagicalProjectorBlockEntity) clickedBlock).clearContents();
                level.setBlockAndUpdate(pos, ModBlocks.ESSENCE_PROJECTOR.get().defaultBlockState());
                EssenceProjectorBlockEntity essenceProjectorBlockEntity = (EssenceProjectorBlockEntity) level.getBlockEntity(pos);

                essenceProjectorBlockEntity.inventory.insertItem(0, output, false);

                level.playSound(null, context.getClickedPos(), SoundEvents.ANVIL_LAND, SoundSource.BLOCKS);
                context.getItemInHand().hurtAndBreak(1, ((ServerLevel) level), context.getPlayer(), item -> context.getPlayer().onEquippedItemBroken(item, EquipmentSlot.MAINHAND));
            }
        }

        return InteractionResult.SUCCESS;
    }
}
