// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.util;

import com.sk89q.jnbt.CompoundTag;
import javax.annotation.Nullable;
import com.fastasyncworldedit.core.Fawe;
import com.fastasyncworldedit.bukkit.FaweBukkit;
import com.sk89q.worldedit.world.item.ItemType;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import org.bukkit.inventory.ItemStack;
import com.sk89q.worldedit.blocks.BaseItemStack;

public class BukkitItemStack extends BaseItemStack
{
    private ItemStack stack;
    private Object nativeItem;
    private boolean loadedNBT;
    
    public BukkitItemStack(final ItemStack stack) {
        super(BukkitAdapter.asItemType(stack.getType()));
        this.stack = stack;
    }
    
    public BukkitItemStack(final ItemType type, final ItemStack stack) {
        super(type);
        this.stack = stack;
    }
    
    @Override
    public int getAmount() {
        return this.stack.getAmount();
    }
    
    @Nullable
    @Override
    public Object getNativeItem() {
        final ItemUtil util = Fawe.platform().getItemUtil();
        if (util != null && this.nativeItem == null) {
            return this.nativeItem = util.getNMSItem(this.stack);
        }
        return this.nativeItem;
    }
    
    public ItemStack getBukkitItemStack() {
        return this.stack;
    }
    
    @Override
    public boolean hasNbtData() {
        if (!this.loadedNBT) {
            return this.stack.hasItemMeta();
        }
        return super.hasNbtData();
    }
    
    @Nullable
    @Override
    public CompoundTag getNbtData() {
        if (!this.loadedNBT) {
            this.loadedNBT = true;
            final ItemUtil util = Fawe.platform().getItemUtil();
            if (util != null) {
                super.setNbtData(util.getNBT(this.stack));
            }
        }
        return super.getNbtData();
    }
    
    @Override
    public void setNbtData(@Nullable final CompoundTag nbtData) {
        final ItemUtil util = Fawe.platform().getItemUtil();
        if (util != null) {
            this.stack = util.setNBT(this.stack, nbtData);
            this.nativeItem = null;
        }
        super.setNbtData(nbtData);
    }
}
