// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.plain;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.flattener.ComponentFlattener;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.builder.AbstractBuilder;
import java.util.function.Consumer;
import org.jetbrains.annotations.ApiStatus;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.util.PlatformAPI;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.util.Buildable;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.TextComponent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.ComponentSerializer;

public interface PlainTextComponentSerializer extends ComponentSerializer<Component, TextComponent, String>, Buildable<PlainTextComponentSerializer, Builder>
{
    @NotNull
    default PlainTextComponentSerializer plainText() {
        return PlainTextComponentSerializerImpl.Instances.INSTANCE;
    }
    
    default Builder builder() {
        return new PlainTextComponentSerializerImpl.BuilderImpl();
    }
    
    @NotNull
    default TextComponent deserialize(@NotNull final String input) {
        return Component.text(input);
    }
    
    @NotNull
    default String serialize(@NotNull final Component component) {
        final StringBuilder sb = new StringBuilder();
        this.serialize(sb, component);
        return sb.toString();
    }
    
    void serialize(@NotNull final StringBuilder sb, @NotNull final Component component);
    
    @PlatformAPI
    @ApiStatus.Internal
    public interface Provider
    {
        @PlatformAPI
        @ApiStatus.Internal
        @NotNull
        PlainTextComponentSerializer plainTextSimple();
        
        @PlatformAPI
        @ApiStatus.Internal
        @NotNull
        Consumer<Builder> plainText();
    }
    
    public interface Builder extends AbstractBuilder<PlainTextComponentSerializer>, Buildable.Builder<PlainTextComponentSerializer>
    {
        @NotNull
        Builder flattener(@NotNull final ComponentFlattener flattener);
    }
}
