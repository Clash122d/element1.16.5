// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntFunction;
import com.viaversion.viaversion.api.type.types.misc.HolderType;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.api.minecraft.SoundEvent;
import com.viaversion.viaversion.api.minecraft.Holder;

record Instrument1_21_2(Holder<SoundEvent> soundEvent, float useDuration, float range, Tag description) {
    public static final HolderType<Instrument1_21_2> TYPE;
    
    public Instrument1_21_2 rewrite(final Int2IntFunction soundIdRewriteFunction) {
        final Holder<SoundEvent> soundEvent = this.soundEvent.updateId(soundIdRewriteFunction);
        return (soundEvent == this.soundEvent) ? this : new Instrument1_21_2(soundEvent, this.useDuration, this.range, this.description);
    }
    
    static {
        TYPE = new HolderType<Instrument1_21_2>() {
            @Override
            public Instrument1_21_2 readDirect(final ByteBuf buffer) {
                final Holder<SoundEvent> soundEvent = Types.SOUND_EVENT.read(buffer);
                final float useDuration = Types.FLOAT.readPrimitive(buffer);
                final float range = Types.FLOAT.readPrimitive(buffer);
                final Tag description = Types.TAG.read(buffer);
                return new Instrument1_21_2(soundEvent, useDuration, range, description);
            }
            
            @Override
            public void writeDirect(final ByteBuf buffer, final Instrument1_21_2 value) {
                Types.SOUND_EVENT.write(buffer, value.soundEvent());
                Types.FLOAT.writePrimitive(buffer, value.useDuration());
                Types.FLOAT.writePrimitive(buffer, value.range());
                Types.TAG.write(buffer, value.description());
            }
        };
    }
}
