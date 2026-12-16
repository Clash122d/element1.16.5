// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.sound;

import net.kyori.adventure.key.Keyed;
import net.kyori.adventure.util.Index;
import java.util.function.Supplier;
import java.util.Objects;
import net.kyori.adventure.key.Key;
import org.jetbrains.annotations.ApiStatus;
import net.kyori.examination.Examinable;

@ApiStatus.NonExtendable
public interface Sound extends Examinable
{
    default Sound sound(final Key name, final Source source, final float volume, final float pitch) {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(source, "source");
        return new SoundImpl(source, volume, pitch) {
            @Override
            public Key name() {
                return name;
            }
        };
    }
    
    default Sound sound(final Type type, final Source source, final float volume, final float pitch) {
        Objects.requireNonNull(type, "type");
        return sound(type.key(), source, volume, pitch);
    }
    
    default Sound sound(final Supplier<? extends Type> type, final Source source, final float volume, final float pitch) {
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(source, "source");
        return new SoundImpl(source, volume, pitch) {
            @Override
            public Key name() {
                return type.get().key();
            }
        };
    }
    
    Key name();
    
    Source source();
    
    float volume();
    
    float pitch();
    
    public enum Source
    {
        MASTER("master"), 
        MUSIC("music"), 
        RECORD("record"), 
        WEATHER("weather"), 
        BLOCK("block"), 
        HOSTILE("hostile"), 
        NEUTRAL("neutral"), 
        PLAYER("player"), 
        AMBIENT("ambient"), 
        VOICE("voice");
        
        public static final Index<String, Source> NAMES;
        private final String name;
        
        private Source(final String name) {
            this.name = name;
        }
        
        static {
            NAMES = Index.create(Source.class, source -> source.name);
        }
    }
    
    public interface Type extends Keyed
    {
        Key key();
    }
}
