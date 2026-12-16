// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.sound;

import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.util.function.Supplier;
import java.util.Objects;
import net.skinsrestorer.shadow.kyori.adventure.key.Key;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.jbannotations.ApiStatus;
import net.skinsrestorer.shadow.kyori.examination.Examinable;

@ApiStatus.NonExtendable
public interface SoundStop extends Examinable
{
    @NotNull
    default SoundStop all() {
        return SoundStopImpl.ALL;
    }
    
    @NotNull
    default SoundStop named(@NotNull final Key sound) {
        Objects.requireNonNull(sound, "sound");
        return new SoundStopImpl(null) {
            @NotNull
            @Override
            public Key sound() {
                return sound;
            }
        };
    }
    
    @NotNull
    default SoundStop named(final Sound.Type sound) {
        Objects.requireNonNull(sound, "sound");
        return new SoundStopImpl(null) {
            @NotNull
            @Override
            public Key sound() {
                return sound.key();
            }
        };
    }
    
    @NotNull
    default SoundStop named(@NotNull final Supplier<? extends Sound.Type> sound) {
        Objects.requireNonNull(sound, "sound");
        return new SoundStopImpl(null) {
            @NotNull
            @Override
            public Key sound() {
                return sound.get().key();
            }
        };
    }
    
    @NotNull
    default SoundStop source(final Sound.Source source) {
        Objects.requireNonNull(source, "source");
        return new SoundStopImpl(source) {
            @Nullable
            @Override
            public Key sound() {
                return null;
            }
        };
    }
    
    @NotNull
    default SoundStop namedOnSource(@NotNull final Key sound, final Sound.Source source) {
        Objects.requireNonNull(sound, "sound");
        Objects.requireNonNull(source, "source");
        return new SoundStopImpl(source) {
            @NotNull
            @Override
            public Key sound() {
                return sound;
            }
        };
    }
    
    @NotNull
    default SoundStop namedOnSource(final Sound.Type sound, final Sound.Source source) {
        Objects.requireNonNull(sound, "sound");
        return namedOnSource(sound.key(), source);
    }
    
    @NotNull
    default SoundStop namedOnSource(@NotNull final Supplier<? extends Sound.Type> sound, final Sound.Source source) {
        Objects.requireNonNull(sound, "sound");
        Objects.requireNonNull(source, "source");
        return new SoundStopImpl(source) {
            @NotNull
            @Override
            public Key sound() {
                return sound.get().key();
            }
        };
    }
    
    @Nullable
    Key sound();
    
    Sound.Source source();
}
