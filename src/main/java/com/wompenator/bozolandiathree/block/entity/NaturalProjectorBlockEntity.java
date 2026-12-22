package com.wompenator.bozolandiathree.block.entity;

import com.wompenator.bozolandiathree.item.ModItems;
import com.wompenator.bozolandiathree.recipe.ModRecipes;
import com.wompenator.bozolandiathree.recipe.NaturalProjectorRecipe;
import com.wompenator.bozolandiathree.recipe.NaturalProjectorRecipeInput;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Containers;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;

import javax.swing.text.html.Option;
import java.util.Optional;

public class NaturalProjectorBlockEntity extends BlockEntity {
    private static final int INPUT_SLOT = 0;
    private float ITEM_ROTATION = 90.0f;

    public final ItemStackHandler inventory = new ItemStackHandler(1){

        @Override
        protected int getStackLimit(int slot, ItemStack stack) {
            return 1;
        }

        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
            if(!level.isClientSide()){
                level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), 3);
            }
        }
    };



    public NaturalProjectorBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.NATURAL_PROJECTOR_BE.get(), pos, blockState);
    }

    public float getRenderingRotation() {
        return ITEM_ROTATION;
    }

    public void clearContents(){
        inventory.setStackInSlot(INPUT_SLOT, ItemStack.EMPTY);
    }

    public void drops(){
        SimpleContainer inv = new SimpleContainer(inventory.getSlots());
        for(int i=0; i<inventory.getSlots(); i++){
            inv.setItem(i, inventory.getStackInSlot(i));
        }

        Containers.dropContents(this.level, this.worldPosition, inv);
    }

    public ItemStack craftItem() {
        Optional<RecipeHolder<NaturalProjectorRecipe>> recipe = getCurrentRecipe();

        return recipe.get().value().output().copy();
    }

    public boolean hasRecipe(){
        Optional<RecipeHolder<NaturalProjectorRecipe>> recipe = getCurrentRecipe();
        return !recipe.isEmpty();
    }

    private Optional<RecipeHolder<NaturalProjectorRecipe>> getCurrentRecipe() {

        return this.level.getRecipeManager().getRecipeFor(ModRecipes.NATURAL_PROJECTOR_TYPE.get(), new NaturalProjectorRecipeInput(inventory.getStackInSlot(INPUT_SLOT)), level);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("inventory", inventory.serializeNBT(registries));
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        inventory.deserializeNBT(registries, tag.getCompound("inventory"));
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithoutMetadata(registries);
    }

    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}
