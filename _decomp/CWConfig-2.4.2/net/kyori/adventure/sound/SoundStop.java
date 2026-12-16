// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.sound;

import java.util.function.Supplier;
import java.util.Objects;
import net.kyori.adventure.key.Key;
import org.jetbrains.annotations.ApiStatus;
import net.kyori.examination.Examinable;

@ApiStatus.NonExtendable
public interface SoundStop extends Examinable
{
    default SoundStop all() {
        return SoundStopImpl.ALL;
    }
    
    default SoundStop named(final Key sound) {
        Objects.requireNonNull(sound, "sound");
        return new SoundStopImpl(null) {
            @Override
            public Key sound() {
                return sound;
            }
        };
    }
    
    default SoundStop named(final Sound.Type sound) {
        Objects.requireNonNull(sound, "sound");
        return new SoundStopImpl(null) {
            @Override
            public Key sound() {
                return sound.key();
            }
        };
    }
    
    default SoundStop named(final Supplier<? extends Sound.Type> sound) {
        Objects.requireNonNull(sound, "sound");
        return new SoundStopImpl(null) {
            @Override
            public Key sound() {
                return sound.get().key();
            }
        };
    }
    
    default SoundStop source(final Sound.Source source) {
        Objects.requireNonNull(source, "source");
        return new SoundStopImpl(source) {
            @Override
            public Key sound() {
                return null;
            }
        };
    }
    
    default SoundStop namedOnSource(final Key sound, final Sound.Source source) {
        Objects.requireNonNull(sound, "sound");
        Objects.requireNonNull(source, "source");
        return new SoundStopImpl(source) {
            @Override
            public Key sound() {
                return sound;
            }
        };
    }
    
    default SoundStop namedOnSource(final Sound.Type sound, final Sound.Source source) {
        Objects.requireNonNull(sound, "sound");
        return namedOnSource(sound.key(), source);
    }
    
    default SoundStop namedOnSource(final Supplier<? extends Sound.Type> sound, final Sound.Source source) {
        Objects.requireNonNull(sound, "sound");
        Objects.requireNonNull(source, "source");
        return new SoundStopImpl(source) {
            @Override
            public Key sound() {
                return sound.get().key();
            }
        };
    }
    
    Key sound();
    
    Sound.Source source();
}
