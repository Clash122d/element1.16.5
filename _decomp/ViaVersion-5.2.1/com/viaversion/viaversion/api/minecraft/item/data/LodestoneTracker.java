// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.minecraft.GlobalBlockPosition;

record LodestoneTracker(GlobalBlockPosition position, boolean tracked) {
    public static final Type<LodestoneTracker> TYPE;
    
    static {
        TYPE = new Type<LodestoneTracker>() {
            @Override
            public LodestoneTracker read(final ByteBuf buffer) {
                final GlobalBlockPosition position = Types.OPTIONAL_GLOBAL_POSITION.read(buffer);
                final boolean tracked = buffer.readBoolean();
                return new LodestoneTracker(position, tracked);
            }
            
            @Override
            public void write(final ByteBuf buffer, final LodestoneTracker value) {
                Types.OPTIONAL_GLOBAL_POSITION.write(buffer, value.position);
                buffer.writeBoolean(value.tracked);
            }
        };
    }
}
