// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.serializer.gson;

import org.jetbrains.annotations.ApiStatus;
import net.kyori.adventure.util.PlatformAPI;
import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.serializer.json.JSONOptions;
import java.util.function.Consumer;
import net.kyori.option.OptionState;
import net.kyori.adventure.builder.AbstractBuilder;
import net.kyori.adventure.text.Component;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.com.google.gson.GsonBuilder;
import java.util.function.UnaryOperator;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import org.jetbrains.annotations.NotNull;
import net.kyori.adventure.util.Buildable;
import net.kyori.adventure.text.serializer.json.JSONComponentSerializer;

public interface GsonComponentSerializer extends JSONComponentSerializer, Buildable<GsonComponentSerializer, Builder>
{
    @NotNull
    default GsonComponentSerializer gson() {
        return GsonComponentSerializerImpl.Instances.INSTANCE;
    }
    
    @NotNull
    default GsonComponentSerializer colorDownsamplingGson() {
        return GsonComponentSerializerImpl.Instances.LEGACY_INSTANCE;
    }
    
    default Builder builder() {
        return new GsonComponentSerializerImpl.BuilderImpl();
    }
    
    @NotNull
    Gson serializer();
    
    @NotNull
    UnaryOperator<GsonBuilder> populator();
    
    @NotNull
    Component deserializeFromTree(@NotNull final JsonElement input);
    
    @NotNull
    JsonElement serializeToTree(@NotNull final Component component);
    
    public interface Builder extends AbstractBuilder<GsonComponentSerializer>, Buildable.Builder<GsonComponentSerializer>, JSONComponentSerializer.Builder
    {
        @NotNull
        Builder options(@NotNull final OptionState flags);
        
        @NotNull
        Builder editOptions(@NotNull final Consumer<OptionState.Builder> optionEditor);
        
        @NotNull
        default Builder downsampleColors() {
            return this.editOptions(features -> features.value(JSONOptions.EMIT_RGB, false));
        }
        
        @Deprecated
        @NotNull
        default Builder legacyHoverEventSerializer(@Nullable final LegacyHoverEventSerializer serializer) {
            return this.legacyHoverEventSerializer((net.kyori.adventure.text.serializer.json.LegacyHoverEventSerializer)serializer);
        }
        
        @NotNull
        Builder legacyHoverEventSerializer(final net.kyori.adventure.text.serializer.json.LegacyHoverEventSerializer serializer);
        
        @Deprecated
        @NotNull
        default Builder emitLegacyHoverEvent() {
            return this.editOptions(b -> b.value(JSONOptions.EMIT_HOVER_EVENT_TYPE, JSONOptions.HoverEventValueMode.BOTH));
        }
        
        @NotNull
        GsonComponentSerializer build();
    }
    
    @PlatformAPI
    @ApiStatus.Internal
    public interface Provider
    {
        @PlatformAPI
        @ApiStatus.Internal
        @NotNull
        GsonComponentSerializer gson();
        
        @PlatformAPI
        @ApiStatus.Internal
        @NotNull
        GsonComponentSerializer gsonLegacy();
        
        @PlatformAPI
        @ApiStatus.Internal
        @NotNull
        Consumer<Builder> builder();
    }
}
