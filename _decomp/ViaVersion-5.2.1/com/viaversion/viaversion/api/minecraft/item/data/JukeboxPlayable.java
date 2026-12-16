// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.types.misc.HolderType;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.api.minecraft.SoundEvent;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntFunction;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.minecraft.Holder;
import com.viaversion.viaversion.util.Either;

record JukeboxPlayable(Either<Holder<JukeboxSong>, String> song, boolean showInTooltip) {
    public static final Type<JukeboxPlayable> TYPE;
    
    public JukeboxPlayable(final Holder<JukeboxSong> song, final boolean showInTooltip) {
        this(Either.left(song), showInTooltip);
    }
    
    public JukeboxPlayable(final String resourceKey, final boolean showInTooltip) {
        this(Either.right(resourceKey), showInTooltip);
    }
    
    public JukeboxPlayable rewrite(final Int2IntFunction soundIdRewriteFunction) {
        if (this.song.isRight()) {
            return this;
        }
        final Holder<JukeboxSong> songHolder = this.song.left();
        if (songHolder.hasId()) {
            return this;
        }
        final JukeboxSong rewrittenSong = songHolder.value().rewrite(soundIdRewriteFunction);
        return (rewrittenSong == songHolder.value()) ? this : new JukeboxPlayable(Holder.of(rewrittenSong), this.showInTooltip);
    }
    
    static {
        TYPE = new Type<JukeboxPlayable>() {
            @Override
            public JukeboxPlayable read(final ByteBuf buffer) {
                final Either<Holder<JukeboxSong>, String> position = Type.readEither(buffer, (Type<Holder<JukeboxSong>>)JukeboxSong.TYPE, Types.STRING);
                final boolean showInTooltip = buffer.readBoolean();
                return new JukeboxPlayable(position, showInTooltip);
            }
            
            @Override
            public void write(final ByteBuf buffer, final JukeboxPlayable value) {
                Type.writeEither(buffer, (Either<Object, String>)value.song, (Type<Object>)JukeboxSong.TYPE, Types.STRING);
                buffer.writeBoolean(value.showInTooltip);
            }
        };
    }
    
    record JukeboxSong(Holder<SoundEvent> soundEvent, Tag description, float lengthInSeconds, int comparatorOutput) {
        public static final HolderType<JukeboxSong> TYPE;
        
        public JukeboxSong rewrite(final Int2IntFunction soundIdRewriteFunction) {
            final Holder<SoundEvent> soundEvent = this.soundEvent.updateId(soundIdRewriteFunction);
            return (soundEvent == this.soundEvent) ? this : new JukeboxSong(soundEvent, this.description, this.lengthInSeconds, this.comparatorOutput);
        }
        
        static {
            TYPE = new HolderType<JukeboxSong>() {
                @Override
                public JukeboxSong readDirect(final ByteBuf buffer) {
                    final Holder<SoundEvent> soundEvent = Types.SOUND_EVENT.read(buffer);
                    final Tag description = Types.TAG.read(buffer);
                    final float lengthInSeconds = buffer.readFloat();
                    final int useDuration = Types.VAR_INT.readPrimitive(buffer);
                    return new JukeboxSong(soundEvent, description, lengthInSeconds, useDuration);
                }
                
                @Override
                public void writeDirect(final ByteBuf buffer, final JukeboxSong value) {
                    Types.SOUND_EVENT.write(buffer, value.soundEvent);
                    Types.TAG.write(buffer, value.description);
                    buffer.writeFloat(value.lengthInSeconds);
                    Types.VAR_INT.writePrimitive(buffer, value.comparatorOutput);
                }
            };
        }
    }
}
