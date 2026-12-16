// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.serializer.configurate4;

import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.TextDecoration;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.event.HoverEvent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.util.Index;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.event.ClickEvent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.TranslationArgument;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.Style;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.ScalarSerializer;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.sound.SoundStop;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.sound.Sound;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.title.Title;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.TypeSerializer;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.inventory.Book;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.BasicConfigurationNode;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.SerializationException;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.util.UnmodifiableCollections;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.ComponentSerializer;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationOptions;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.TypeSerializerCollection;

final class ConfigurateComponentSerializerImpl implements ConfigurateComponentSerializer
{
    static final ConfigurateComponentSerializer INSTANCE;
    private final TypeSerializerCollection serializers;
    private final ConfigurationOptions ownNodeOptions;
    @Nullable
    private final ComponentSerializer<Component, ?, String> stringSerializer;
    private final boolean serializeStringComponents;
    
    private ConfigurateComponentSerializerImpl(@NotNull final Builder builder) {
        this.stringSerializer = builder.stringSerializer;
        this.serializeStringComponents = builder.outputStringComponents;
        this.serializers = this.makeSerializers(TypeSerializerCollection.defaults().childBuilder());
        this.ownNodeOptions = ConfigurationOptions.defaults().serializers(this.serializers).nativeTypes((Set<Class<?>>)UnmodifiableCollections.toSet(String.class, Integer.class, Boolean.class, Double.class, Float.class));
    }
    
    @NotNull
    @Override
    public Component deserialize(@NotNull final ConfigurationNode input) {
        try {
            final Component deserialized = input.get(Component.class);
            if (deserialized != null) {
                return deserialized;
            }
        }
        catch (final SerializationException e) {
            throw new IllegalArgumentException(e);
        }
        throw new IllegalArgumentException("No value present");
    }
    
    @NotNull
    @Override
    public ConfigurationNode serialize(@NotNull final Component component) {
        final ConfigurationNode base = BasicConfigurationNode.root(this.ownNodeOptions);
        try {
            base.set(Component.class, component);
        }
        catch (final SerializationException e) {
            throw new IllegalStateException("Unable to serialize component " + component, e);
        }
        return base;
    }
    
    @NotNull
    private TypeSerializerCollection makeSerializers(final TypeSerializerCollection.Builder serializers) {
        return serializers.register(Book.class, BookTypeSerializer.INSTANCE).register(Title.class, TitleSerializer.INSTANCE).register(Sound.class, SoundSerializer.INSTANCE).register(SoundStop.class, SoundStopSerializer.INSTANCE).register(Component.class, new ComponentTypeSerializer((ComponentSerializer<Component, ? extends Component, String>)this.stringSerializer, this.serializeStringComponents)).register((ScalarSerializer<Object>)KeySerializer.INSTANCE).register((ScalarSerializer<Object>)DurationSerializer.INSTANCE).register(Style.class, StyleSerializer.INSTANCE).register((ScalarSerializer<Object>)TextColorSerializer.INSTANCE).register((ScalarSerializer<Object>)BlockNBTPosSerializer.INSTANCE).register(TranslationArgument.class, TranslationArgumentTypeSerializer.INSTANCE).registerExact(new IndexSerializer<Object>((TypeToken<Object>)TypeToken.get(ClickEvent.Action.class), (Index<String, Object>)ClickEvent.Action.NAMES)).registerExact(new IndexSerializer<Object>((TypeToken<Object>)new TypeToken<HoverEvent.Action<?>>() {}, (Index<String, Object>)HoverEvent.Action.NAMES)).registerExact(new IndexSerializer<Object>((TypeToken<Object>)TypeToken.get(Sound.Source.class), (Index<String, Object>)Sound.Source.NAMES)).registerExact(new IndexSerializer<Object>((TypeToken<Object>)TypeToken.get(TextDecoration.class), (Index<String, Object>)TextDecoration.NAMES)).registerExact(HoverEvent.ShowEntity.class, HoverEventShowEntitySerializer.INSTANCE).registerExact(HoverEvent.ShowItem.class, HoverEventShowItemSerializer.INSTANCE).register(ConfigurateDataComponentValue.class, ConfigurateDataComponentValueTypeSerializer.INSTANCE).build();
    }
    
    @NotNull
    @Override
    public TypeSerializerCollection serializers() {
        return this.serializers;
    }
    
    static {
        INSTANCE = new Builder().build();
    }
    
    static class Builder implements ConfigurateComponentSerializer.Builder
    {
        @Nullable
        private ComponentSerializer<Component, ?, String> stringSerializer;
        private boolean outputStringComponents;
        
        Builder() {
            this.outputStringComponents = false;
        }
        
        @Override
        public ConfigurateComponentSerializer.Builder scalarSerializer(@NotNull final ComponentSerializer<Component, ?, String> stringSerializer) {
            this.stringSerializer = Objects.requireNonNull(stringSerializer, "stringSerializer");
            return this;
        }
        
        @Override
        public ConfigurateComponentSerializer.Builder outputStringComponents(final boolean stringComponents) {
            this.outputStringComponents = stringComponents;
            return this;
        }
        
        @NotNull
        @Override
        public ConfigurateComponentSerializer build() {
            return new ConfigurateComponentSerializerImpl(this, null);
        }
    }
}
