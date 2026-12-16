// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit;

import com.sk89q.worldedit.blocks.BaseItem;
import com.sk89q.worldedit.util.Location;
import com.fastasyncworldedit.core.util.TaskManager;
import com.sk89q.worldedit.extent.inventory.OutOfSpaceException;
import com.sk89q.worldedit.blocks.BaseItemStack;
import com.sk89q.worldedit.extent.inventory.BlockBagException;
import com.sk89q.worldedit.extent.inventory.OutOfBlocksException;
import com.sk89q.worldedit.world.block.BlockState;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import com.fastasyncworldedit.core.extent.inventory.SlottableBlockBag;
import com.sk89q.worldedit.extent.inventory.BlockBag;

public class BukkitPlayerBlockBag extends BlockBag implements SlottableBlockBag
{
    private final Player player;
    private ItemStack[] items;
    
    public BukkitPlayerBlockBag(final Player player) {
        this.player = player;
    }
    
    private void loadInventory() {
        if (this.items == null) {
            this.items = this.player.getInventory().getContents();
        }
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    @Override
    public void fetchBlock(final BlockState blockState) throws BlockBagException {
        if (blockState.getBlockType().getMaterial().isAir()) {
            throw new IllegalArgumentException("Can't fetch air block");
        }
        this.loadInventory();
        boolean found = false;
        for (int slot = 0; slot < this.items.length; ++slot) {
            final ItemStack bukkitItem = this.items[slot];
            if (bukkitItem != null) {
                if (BukkitAdapter.equals(blockState.getBlockType(), bukkitItem.getType())) {
                    final int currentAmount = bukkitItem.getAmount();
                    if (currentAmount < 0) {
                        return;
                    }
                    if (currentAmount > 1) {
                        bukkitItem.setAmount(currentAmount - 1);
                        found = true;
                        break;
                    }
                    this.items[slot] = null;
                    found = true;
                    break;
                }
            }
        }
        if (!found) {
            throw new OutOfBlocksException();
        }
    }
    
    @Override
    public void storeBlock(final BlockState blockState, int amount) throws BlockBagException {
        if (blockState.getBlockType().getMaterial().isAir()) {
            throw new IllegalArgumentException("Can't store air block");
        }
        if (!blockState.getBlockType().hasItemType()) {
            throw new IllegalArgumentException("This block cannot be stored");
        }
        this.loadInventory();
        int freeSlot = -1;
        for (int slot = 0; slot < this.items.length; ++slot) {
            final ItemStack bukkitItem = this.items[slot];
            if (bukkitItem == null) {
                if (freeSlot == -1) {
                    freeSlot = slot;
                }
            }
            else if (BukkitAdapter.equals(blockState.getBlockType(), bukkitItem.getType())) {
                final int currentAmount = bukkitItem.getAmount();
                if (currentAmount < 0) {
                    return;
                }
                if (currentAmount < 64) {
                    final int spaceLeft = 64 - currentAmount;
                    if (spaceLeft >= amount) {
                        bukkitItem.setAmount(currentAmount + amount);
                        return;
                    }
                    bukkitItem.setAmount(64);
                    amount -= spaceLeft;
                }
            }
        }
        if (freeSlot > -1) {
            this.items[freeSlot] = BukkitAdapter.adapt(new BaseItemStack(blockState.getBlockType().getItemType(), amount));
            return;
        }
        throw new OutOfSpaceException(blockState.getBlockType());
    }
    
    @Override
    public void flushChanges() {
        if (this.items != null) {
            TaskManager.taskManager().sync(() -> {
                this.player.getInventory().setContents(this.items);
                return null;
            });
            this.items = null;
        }
    }
    
    @Override
    public void addSourcePosition(final Location pos) {
    }
    
    @Override
    public void addSingleSourcePosition(final Location pos) {
    }
    
    @Override
    public BaseItem getItem(final int slot) {
        this.loadInventory();
        return BukkitAdapter.adapt(this.items[slot]);
    }
    
    @Override
    public void setItem(final int slot, final BaseItem block) {
        this.loadInventory();
        final BaseItemStack stack = (BaseItemStack)((block instanceof BaseItemStack) ? block : new BaseItemStack(block.getType(), block.getNbtData(), 1));
        this.items[slot] = BukkitAdapter.adapt(stack);
    }
}
