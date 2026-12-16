// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.serializer.configurate4;

import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.TypeSerializerCollection;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.ComponentSerializer;

public interface ConfigurateComponentSerializer extends ComponentSerializer<Component, Component, ConfigurationNode>
{
    @NotNull
    default ConfigurateComponentSerializer configurate() {
        return ConfigurateComponentSerializerImpl.INSTANCE;
    }
    
    @NotNull
    default Builder builder() {
        return new ConfigurateComponentSerializerImpl.Builder();
    }
    
    @NotNull
    TypeSerializerCollection serializers();
    
    public interface Builder
    {
        @NotNull
        Builder scalarSerializer(@NotNull final ComponentSerializer<Component, ?, String> stringSerializer);
        
        @NotNull
        Builder outputStringComponents(final boolean stringComponents);
        
        @NotNull
        ConfigurateComponentSerializer build();
    }
}
