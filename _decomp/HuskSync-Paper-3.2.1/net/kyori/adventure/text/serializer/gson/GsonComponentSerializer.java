// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.serializer.gson;

import java.util.function.Consumer;
import net.william278.husksync.libraries.annotations.ApiStatus;
import net.kyori.adventure.util.PlatformAPI;
import net.william278.husksync.libraries.annotations.Nullable;
import net.kyori.adventure.builder.AbstractBuilder;
import net.kyori.adventure.text.Component;
import net.william278.husksync.libraries.gson.JsonElement;
import net.william278.husksync.libraries.gson.GsonBuilder;
import java.util.function.UnaryOperator;
import net.william278.husksync.libraries.gson.Gson;
import net.william278.husksync.libraries.annotations.NotNull;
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
        Builder downsampleColors();
        
        @Deprecated
        @NotNull
        default Builder legacyHoverEventSerializer(@Nullable final LegacyHoverEventSerializer serializer) {
            return this.legacyHoverEventSerializer((net.kyori.adventure.text.serializer.json.LegacyHoverEventSerializer)serializer);
        }
        
        @NotNull
        Builder legacyHoverEventSerializer(final net.kyori.adventure.text.serializer.json.LegacyHoverEventSerializer serializer);
        
        @NotNull
        Builder emitLegacyHoverEvent();
        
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
