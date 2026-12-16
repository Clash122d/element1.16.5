// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntFunction;
import com.viaversion.viaversion.api.type.Type;

record AdventureModePredicate(BlockPredicate[] predicates, boolean showInTooltip) {
    public static final Type<AdventureModePredicate> TYPE;
    
    public AdventureModePredicate rewrite(final Int2IntFunction blockIdRewriter) {
        final BlockPredicate[] predicates = new BlockPredicate[this.predicates.length];
        for (int i = 0; i < predicates.length; ++i) {
            predicates[i] = this.predicates[i].rewrite(blockIdRewriter);
        }
        return new AdventureModePredicate(predicates, this.showInTooltip);
    }
    
    static {
        TYPE = new Type<AdventureModePredicate>() {
            @Override
            public AdventureModePredicate read(final ByteBuf buffer) {
                final BlockPredicate[] predicates = BlockPredicate.ARRAY_TYPE.read(buffer);
                final boolean showInTooltip = buffer.readBoolean();
                return new AdventureModePredicate(predicates, showInTooltip);
            }
            
            @Override
            public void write(final ByteBuf buffer, final AdventureModePredicate value) {
                BlockPredicate.ARRAY_TYPE.write(buffer, value.predicates);
                buffer.writeBoolean(value.showInTooltip);
            }
        };
    }
}
