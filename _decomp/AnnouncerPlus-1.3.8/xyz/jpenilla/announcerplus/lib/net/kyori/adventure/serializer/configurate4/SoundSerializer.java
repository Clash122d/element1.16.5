// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.serializer.configurate4;

import org.jetbrains.annotations.Nullable;
import java.util.OptionalLong;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.SerializationException;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.key.Key;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.sound.Sound;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.TypeSerializer;

final class SoundSerializer implements TypeSerializer<Sound>
{
    static final SoundSerializer INSTANCE;
    static final String NAME = "name";
    static final String SOURCE = "source";
    static final String PITCH = "pitch";
    static final String VOLUME = "volume";
    static final String SEED = "seed";
    
    private SoundSerializer() {
    }
    
    @Nullable
    @Override
    public Sound deserialize(@NotNull final Type type, @NotNull final ConfigurationNode value) throws SerializationException {
        if (value.empty()) {
            return null;
        }
        final Sound.Builder builder = Sound.sound();
        final Key name = value.node("name").get(Key.class);
        final Sound.Source source = value.node("source").get(Sound.Source.class);
        if (name == null || source == null) {
            throw new SerializationException("A name and source are required to deserialize a Sound");
        }
        builder.type(name).source(source).volume(value.node("volume").getFloat(1.0f)).pitch(value.node("pitch").getFloat(1.0f));
        final ConfigurationNode seed = value.node("seed");
        if (!seed.virtual()) {
            builder.seed(OptionalLong.of(seed.getLong()));
        }
        return builder.build();
    }
    
    @Override
    public void serialize(@NotNull final Type type, @Nullable final Sound obj, @NotNull final ConfigurationNode value) throws SerializationException {
        if (obj == null) {
            value.set(null);
            return;
        }
        value.node("name").set(Key.class, obj.name());
        value.node("source").set(Sound.Source.class, obj.source());
        value.node("volume").set(obj.volume());
        value.node("pitch").set(obj.pitch());
        if (obj.seed().isPresent()) {
            value.node("seed").set(obj.seed().getAsLong());
        }
        else {
            value.node("seed").set(null);
        }
    }
    
    static {
        INSTANCE = new SoundSerializer();
    }
}
