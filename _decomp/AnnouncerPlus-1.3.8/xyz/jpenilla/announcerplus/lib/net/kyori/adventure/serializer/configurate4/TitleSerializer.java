// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.serializer.configurate4;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.SerializationException;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Type;
import java.time.Duration;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.title.Title;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.TypeSerializer;

final class TitleSerializer implements TypeSerializer<Title>
{
    static final TitleSerializer INSTANCE;
    static final Duration KEEP;
    static final String TITLE = "title";
    static final String SUBTITLE = "subtitle";
    static final String TIMES = "times";
    static final String FADE_IN = "fade-in";
    static final String STAY = "stay";
    static final String FADE_OUT = "fade-out";
    
    private TitleSerializer() {
    }
    
    @Nullable
    @Override
    public Title deserialize(@NotNull final Type type, @NotNull final ConfigurationNode value) throws SerializationException {
        if (value.empty()) {
            return null;
        }
        final Component title = value.node("title").get(Component.class, Component.empty());
        final Component subtitle = value.node("subtitle").get(Component.class, Component.empty());
        final Duration fadeIn = value.node("times", "fade-in").get(Duration.class, TitleSerializer.KEEP);
        final Duration stay = value.node("times", "stay").get(Duration.class, TitleSerializer.KEEP);
        final Duration fadeOut = value.node("times", "fade-out").get(Duration.class, TitleSerializer.KEEP);
        if (!Objects.equals(fadeIn, TitleSerializer.KEEP) || !Objects.equals(stay, TitleSerializer.KEEP) || !Objects.equals(fadeOut, TitleSerializer.KEEP)) {
            return Title.title(title, subtitle, Title.Times.times(fadeIn, stay, fadeOut));
        }
        return Title.title(title, subtitle);
    }
    
    @Override
    public void serialize(@NotNull final Type type, @Nullable final Title obj, @NotNull final ConfigurationNode value) throws SerializationException {
        if (obj == null) {
            value.set(null);
            return;
        }
        value.node("title").set(Component.class, obj.title());
        value.node("subtitle").set(Component.class, obj.subtitle());
        final Title.Times times = obj.times();
        value.node("times", "fade-in").set(Duration.class, (times == null || times == Title.DEFAULT_TIMES) ? null : times.fadeIn());
        value.node("times", "stay").set(Duration.class, (times == null || times == Title.DEFAULT_TIMES) ? null : times.stay());
        value.node("times", "fade-out").set(Duration.class, (times == null || times == Title.DEFAULT_TIMES) ? null : times.fadeOut());
    }
    
    static {
        INSTANCE = new TitleSerializer();
        KEEP = Duration.ofSeconds(-1L);
    }
}
