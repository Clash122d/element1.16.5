// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntFunction;
import com.viaversion.viaversion.api.type.Type;

record ToolProperties(ToolRule[] rules, float defaultMiningSpeed, int damagePerBlock) {
    public static final Type<ToolProperties> TYPE;
    
    public ToolProperties rewrite(final Int2IntFunction blockIdRewriter) {
        final ToolRule[] rules = new ToolRule[this.rules.length];
        for (int i = 0; i < rules.length; ++i) {
            rules[i] = this.rules[i].rewrite(blockIdRewriter);
        }
        return new ToolProperties(rules, this.defaultMiningSpeed, this.damagePerBlock);
    }
    
    static {
        TYPE = new Type<ToolProperties>() {
            @Override
            public ToolProperties read(final ByteBuf buffer) {
                final ToolRule[] rules = ToolRule.ARRAY_TYPE.read(buffer);
                final float defaultMiningSpeed = buffer.readFloat();
                final int damagePerBlock = Types.VAR_INT.readPrimitive(buffer);
                return new ToolProperties(rules, defaultMiningSpeed, damagePerBlock);
            }
            
            @Override
            public void write(final ByteBuf buffer, final ToolProperties value) {
                ToolRule.ARRAY_TYPE.write(buffer, value.rules());
                buffer.writeFloat(value.defaultMiningSpeed());
                Types.VAR_INT.writePrimitive(buffer, value.damagePerBlock());
            }
        };
    }
}
