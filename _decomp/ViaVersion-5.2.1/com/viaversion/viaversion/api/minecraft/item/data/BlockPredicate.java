// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.types.ArrayType;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntFunction;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.minecraft.HolderSet;

record BlockPredicate(HolderSet holderSet, StatePropertyMatcher[] propertyMatchers, CompoundTag tag) {
    public static final Type<BlockPredicate> TYPE;
    public static final Type<BlockPredicate[]> ARRAY_TYPE;
    
    public BlockPredicate rewrite(final Int2IntFunction blockIdRewriter) {
        if (this.holderSet == null || this.holderSet.hasTagKey()) {
            return this;
        }
        final HolderSet updatedHolders = this.holderSet.rewrite(blockIdRewriter);
        return new BlockPredicate(updatedHolders, this.propertyMatchers, this.tag);
    }
    
    static {
        TYPE = new Type<BlockPredicate>() {
            @Override
            public BlockPredicate read(final ByteBuf buffer) {
                final HolderSet holders = Types.OPTIONAL_HOLDER_SET.read(buffer);
                final StatePropertyMatcher[] propertyMatchers = (StatePropertyMatcher[])(buffer.readBoolean() ? ((StatePropertyMatcher[])StatePropertyMatcher.ARRAY_TYPE.read(buffer)) : null);
                final CompoundTag tag = Types.OPTIONAL_COMPOUND_TAG.read(buffer);
                return new BlockPredicate(holders, propertyMatchers, tag);
            }
            
            @Override
            public void write(final ByteBuf buffer, final BlockPredicate value) {
                Types.OPTIONAL_HOLDER_SET.write(buffer, value.holderSet);
                buffer.writeBoolean(value.propertyMatchers != null);
                if (value.propertyMatchers != null) {
                    StatePropertyMatcher.ARRAY_TYPE.write(buffer, value.propertyMatchers);
                }
                Types.OPTIONAL_COMPOUND_TAG.write(buffer, value.tag);
            }
        };
        ARRAY_TYPE = new ArrayType((Type<Object>)BlockPredicate.TYPE);
    }
}
