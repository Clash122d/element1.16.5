// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntFunction;
import com.viaversion.viaversion.api.type.Type;

public final class PotDecorations
{
    public static final Type<PotDecorations> TYPE;
    private final int[] itemIds;
    
    public PotDecorations(final int[] itemIds) {
        this.itemIds = itemIds;
    }
    
    public PotDecorations(final int backItem, final int leftItem, final int rightItem, final int frontItem) {
        this.itemIds = new int[] { backItem, leftItem, rightItem, frontItem };
    }
    
    public int[] itemIds() {
        return this.itemIds;
    }
    
    public int backItem() {
        return this.item(0);
    }
    
    public int leftItem() {
        return this.item(1);
    }
    
    public int rightItem() {
        return this.item(2);
    }
    
    public int frontItem() {
        return this.item(3);
    }
    
    private int item(final int index) {
        return (index < 0 || index >= this.itemIds.length) ? -1 : this.itemIds[index];
    }
    
    public PotDecorations rewrite(final Int2IntFunction idRewriteFunction) {
        final int[] newItems = new int[this.itemIds.length];
        for (int i = 0; i < this.itemIds.length; ++i) {
            newItems[i] = idRewriteFunction.applyAsInt(this.itemIds[i]);
        }
        return new PotDecorations(newItems);
    }
    
    static {
        TYPE = new Type<PotDecorations>() {
            @Override
            public PotDecorations read(final ByteBuf buffer) {
                return new PotDecorations(Types.VAR_INT_ARRAY_PRIMITIVE.read(buffer));
            }
            
            @Override
            public void write(final ByteBuf buffer, final PotDecorations value) {
                Types.VAR_INT_ARRAY_PRIMITIVE.write(buffer, value.itemIds());
            }
        };
    }
}
