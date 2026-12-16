// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.types.ArrayType;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntFunction;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.minecraft.HolderSet;

record ToolRule(HolderSet blocks, Float speed, Boolean correctForDrops) {
    public static final Type<ToolRule> TYPE;
    public static final Type<ToolRule[]> ARRAY_TYPE;
    
    public ToolRule rewrite(final Int2IntFunction blockIdRewriter) {
        return this.blocks.hasIds() ? new ToolRule(this.blocks.rewrite(blockIdRewriter), this.speed, this.correctForDrops) : this;
    }
    
    static {
        TYPE = new Type<ToolRule>() {
            @Override
            public ToolRule read(final ByteBuf buffer) {
                final HolderSet blocks = Types.HOLDER_SET.read(buffer);
                final Float speed = Types.OPTIONAL_FLOAT.read(buffer);
                final Boolean correctForDrops = Types.OPTIONAL_BOOLEAN.read(buffer);
                return new ToolRule(blocks, speed, correctForDrops);
            }
            
            @Override
            public void write(final ByteBuf buffer, final ToolRule value) {
                Types.HOLDER_SET.write(buffer, value.blocks);
                Types.OPTIONAL_FLOAT.write(buffer, value.speed);
                Types.OPTIONAL_BOOLEAN.write(buffer, value.correctForDrops);
            }
        };
        ARRAY_TYPE = new ArrayType((Type<Object>)ToolRule.TYPE);
    }
}
