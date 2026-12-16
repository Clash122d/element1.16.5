// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types;

import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.util.Unit;
import com.viaversion.viaversion.api.type.Type;

public final class EmptyType extends Type<Unit>
{
    public EmptyType() {
        super(Unit.class);
    }
    
    @Override
    public Unit read(final ByteBuf buffer) {
        return Unit.INSTANCE;
    }
    
    @Override
    public void write(final ByteBuf buffer, final Unit value) {
    }
}
