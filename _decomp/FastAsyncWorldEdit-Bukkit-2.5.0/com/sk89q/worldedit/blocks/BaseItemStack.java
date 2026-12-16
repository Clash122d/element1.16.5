// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.blocks;

import com.sk89q.worldedit.util.nbt.CompoundBinaryTag;
import com.sk89q.worldedit.util.concurrency.LazyReference;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.world.item.ItemType;

public class BaseItemStack extends BaseItem
{
    private int amount;
    
    public BaseItemStack(final ItemType itemType) {
        super(itemType);
        this.amount = 1;
    }
    
    public BaseItemStack(final ItemType itemType, final int amount) {
        super(itemType);
        this.amount = 1;
        this.amount = amount;
    }
    
    @Deprecated
    public BaseItemStack(final ItemType id, final CompoundTag tag, final int amount) {
        super(id, tag);
        this.amount = 1;
        this.amount = amount;
    }
    
    public int getAmount() {
        return this.amount;
    }
    
    public void setAmount(final int amount) {
        this.amount = amount;
    }
    
    public Component getRichName() {
        return WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.GAME_HOOKS).getRegistries().getItemRegistry().getRichName(this);
    }
    
    public BaseItemStack(final ItemType id, final LazyReference<CompoundBinaryTag> tag, final int amount) {
        super(id, tag);
        this.amount = 1;
        this.amount = amount;
    }
}
