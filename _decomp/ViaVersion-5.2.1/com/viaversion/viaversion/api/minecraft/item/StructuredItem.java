// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item;

import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.minecraft.data.StructuredDataContainer;

public class StructuredItem implements Item
{
    private final StructuredDataContainer data;
    private int identifier;
    private int amount;
    
    public StructuredItem(final int identifier, final int amount) {
        this(identifier, amount, new StructuredDataContainer());
    }
    
    public StructuredItem(final int identifier, final int amount, final StructuredDataContainer data) {
        this.identifier = identifier;
        this.amount = amount;
        this.data = data;
    }
    
    public static StructuredItem empty() {
        return new StructuredItem(0, 0);
    }
    
    public static Item[] emptyArray(final int size) {
        final Item[] items = new Item[size];
        for (int i = 0; i < items.length; ++i) {
            items[i] = empty();
        }
        return items;
    }
    
    @Override
    public int identifier() {
        return this.identifier;
    }
    
    @Override
    public void setIdentifier(final int identifier) {
        this.identifier = identifier;
    }
    
    @Override
    public int amount() {
        return this.amount;
    }
    
    @Override
    public void setAmount(final int amount) {
        this.amount = amount;
    }
    
    @Override
    public CompoundTag tag() {
        return null;
    }
    
    @Override
    public void setTag(final CompoundTag tag) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public StructuredDataContainer dataContainer() {
        return this.data;
    }
    
    @Override
    public StructuredItem copy() {
        return new StructuredItem(this.identifier, this.amount, this.data.copy());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StructuredItem that = (StructuredItem)o;
        return this.identifier == that.identifier && this.amount == that.amount && this.data.equals(that.data);
    }
    
    @Override
    public int hashCode() {
        int result = this.data.hashCode();
        result = 31 * result + this.identifier;
        result = 31 * result + this.amount;
        return result;
    }
    
    @Override
    public String toString() {
        return "StructuredItem{data=" + this.data + ", identifier=" + this.identifier + ", amount=" + this.amount;
    }
}
