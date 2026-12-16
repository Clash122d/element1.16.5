// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.misc;

import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.SoundEvent;

public final class SoundEventType extends HolderType<SoundEvent>
{
    @Override
    public SoundEvent readDirect(final ByteBuf buffer) {
        final String resourceLocation = Types.STRING.read(buffer);
        final Float fixedRange = Types.OPTIONAL_FLOAT.read(buffer);
        return new SoundEvent(resourceLocation, fixedRange);
    }
    
    @Override
    public void writeDirect(final ByteBuf buffer, final SoundEvent value) {
        Types.STRING.write(buffer, value.identifier());
        Types.OPTIONAL_FLOAT.write(buffer, value.fixedRange());
    }
}
