// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.plain;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.flattener.ComponentFlattener;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.builder.AbstractBuilder;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.TranslatableComponent;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.KeybindComponent;
import java.util.function.Function;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.util.Buildable;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.TextComponent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.ComponentSerializer;

@Deprecated
@ApiStatus.ScheduledForRemoval(inVersion = "5.0.0")
public class PlainComponentSerializer implements ComponentSerializer<Component, TextComponent, String>, Buildable<PlainComponentSerializer, Builder>
{
    @Deprecated
    final PlainTextComponentSerializer serializer;
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "5.0.0")
    @NotNull
    public static PlainComponentSerializer plain() {
        return PlainComponentSerializerImpl.INSTANCE;
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "5.0.0")
    public static Builder builder() {
        return new PlainComponentSerializerImpl.BuilderImpl();
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "5.0.0")
    public PlainComponentSerializer() {
        this(PlainTextComponentSerializer.plainText());
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "5.0.0")
    public PlainComponentSerializer(@Nullable final Function<KeybindComponent, String> keybind, @Nullable final Function<TranslatableComponent, String> translatable) {
        this(PlainComponentSerializerImpl.createRealSerializerFromLegacyFunctions(keybind, translatable));
    }
    
    @Deprecated
    PlainComponentSerializer(@NotNull final PlainTextComponentSerializer serializer) {
        this.serializer = serializer;
    }
    
    @NotNull
    @Override
    public TextComponent deserialize(@NotNull final String input) {
        return this.serializer.deserialize(input);
    }
    
    @NotNull
    @Override
    public String serialize(@NotNull final Component component) {
        return this.serializer.serialize(component);
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "5.0.0")
    public void serialize(@NotNull final StringBuilder sb, @NotNull final Component component) {
        this.serializer.serialize(sb, component);
    }
    
    @Override
    public Builder toBuilder() {
        return new PlainComponentSerializerImpl.BuilderImpl(this);
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "5.0.0")
    public interface Builder extends AbstractBuilder<PlainComponentSerializer>, Buildable.Builder<PlainComponentSerializer>
    {
        @Deprecated
        @ApiStatus.ScheduledForRemoval(inVersion = "5.0.0")
        @NotNull
        Builder flattener(@NotNull final ComponentFlattener flattener);
    }
}
