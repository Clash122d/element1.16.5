// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.serializer.configurate4;

import java.util.Collections;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.SerializationException;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.sound.Sound;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.key.Key;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.sound.SoundStop;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.TypeSerializer;

final class SoundStopSerializer implements TypeSerializer<SoundStop>
{
    static final SoundStopSerializer INSTANCE;
    static final String SOUND = "sound";
    static final String SOURCE = "source";
    
    private SoundStopSerializer() {
    }
    
    @Override
    public SoundStop deserialize(@NotNull final Type type, @NotNull final ConfigurationNode value) throws SerializationException {
        if (value.empty()) {
            return SoundStop.all();
        }
        final Key sound = value.node("sound").get(Key.class);
        final Sound.Source source = value.node("source").get(Sound.Source.class);
        if (sound == null) {
            return (source == null) ? SoundStop.all() : SoundStop.source(source);
        }
        return (source == null) ? SoundStop.named(sound) : SoundStop.namedOnSource(sound, source);
    }
    
    @Override
    public void serialize(@NotNull final Type type, @Nullable final SoundStop obj, @NotNull final ConfigurationNode value) throws SerializationException {
        value.node("sound").set(Key.class, (obj == null) ? null : obj.sound());
        value.node("source").set(Sound.Source.class, (obj == null) ? null : obj.source());
        if (value.empty()) {
            value.set(Collections.emptyMap());
        }
    }
    
    static {
        INSTANCE = new SoundStopSerializer();
    }
}
