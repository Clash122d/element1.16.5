// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntFunction;
import com.viaversion.viaversion.api.type.types.misc.HolderType;
import com.viaversion.viaversion.api.minecraft.SoundEvent;
import com.viaversion.viaversion.api.minecraft.Holder;

record Instrument1_20_5(Holder<SoundEvent> soundEvent, int useDuration, float range) {
    public static final HolderType<Instrument1_20_5> TYPE;
    
    public Instrument1_20_5 rewrite(final Int2IntFunction soundIdRewriteFunction) {
        final Holder<SoundEvent> soundEvent = this.soundEvent.updateId(soundIdRewriteFunction);
        return (soundEvent == this.soundEvent) ? this : new Instrument1_20_5(soundEvent, this.useDuration, this.range);
    }
    
    static {
        TYPE = new HolderType<Instrument1_20_5>() {
            @Override
            public Instrument1_20_5 readDirect(final ByteBuf buffer) {
                final Holder<SoundEvent> soundEvent = Types.SOUND_EVENT.read(buffer);
                final int useDuration = Types.VAR_INT.readPrimitive(buffer);
                final float range = Types.FLOAT.readPrimitive(buffer);
                return new Instrument1_20_5(soundEvent, useDuration, range);
            }
            
            @Override
            public void writeDirect(final ByteBuf buffer, final Instrument1_20_5 value) {
                Types.SOUND_EVENT.write(buffer, value.soundEvent());
                Types.VAR_INT.writePrimitive(buffer, value.useDuration());
                Types.FLOAT.writePrimitive(buffer, value.range());
            }
        };
    }
}
