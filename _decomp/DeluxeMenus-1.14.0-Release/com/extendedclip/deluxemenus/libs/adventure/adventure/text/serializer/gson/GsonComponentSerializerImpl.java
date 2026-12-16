// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.text.serializer.gson;

import com.extendedclip.deluxemenus.libs.adventure.adventure.text.serializer.json.JSONComponentSerializer;
import java.util.function.Function;
import com.extendedclip.deluxemenus.libs.adventure.adventure.util.Services;
import com.extendedclip.deluxemenus.libs.adventure.adventure.util.Buildable;
import com.google.gson.JsonElement;
import org.jetbrains.annotations.Nullable;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import com.google.gson.TypeAdapterFactory;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.serializer.json.LegacyHoverEventSerializer;
import com.google.gson.GsonBuilder;
import java.util.function.UnaryOperator;
import com.google.gson.Gson;
import java.util.function.Consumer;
import java.util.Optional;

final class GsonComponentSerializerImpl implements GsonComponentSerializer
{
    private static final Optional<Provider> SERVICE;
    static final Consumer<Builder> BUILDER;
    private final Gson serializer;
    private final UnaryOperator<GsonBuilder> populator;
    private final boolean downsampleColor;
    private final LegacyHoverEventSerializer legacyHoverSerializer;
    private final boolean emitLegacyHover;
    
    GsonComponentSerializerImpl(final boolean downsampleColor, final LegacyHoverEventSerializer legacyHoverSerializer, final boolean emitLegacyHover) {
        this.downsampleColor = downsampleColor;
        this.legacyHoverSerializer = legacyHoverSerializer;
        this.emitLegacyHover = emitLegacyHover;
        this.populator = (UnaryOperator<GsonBuilder>)(builder -> {
            builder.registerTypeAdapterFactory((TypeAdapterFactory)new SerializerFactory(downsampleColor, legacyHoverSerializer, emitLegacyHover));
            return builder;
        });
        this.serializer = this.populator.apply(new GsonBuilder().disableHtmlEscaping()).create();
    }
    
    @NotNull
    @Override
    public Gson serializer() {
        return this.serializer;
    }
    
    @NotNull
    @Override
    public UnaryOperator<GsonBuilder> populator() {
        return this.populator;
    }
    
    @NotNull
    @Override
    public Component deserialize(@NotNull final String string) {
        final Component component = (Component)this.serializer().fromJson(string, (Class)Component.class);
        if (component == null) {
            throw ComponentSerializerImpl.notSureHowToDeserialize(string);
        }
        return component;
    }
    
    @Nullable
    @Override
    public Component deserializeOr(@Nullable final String input, @Nullable final Component fallback) {
        if (input == null) {
            return fallback;
        }
        final Component component = (Component)this.serializer().fromJson(input, (Class)Component.class);
        if (component == null) {
            return fallback;
        }
        return component;
    }
    
    @NotNull
    @Override
    public String serialize(@NotNull final Component component) {
        return this.serializer().toJson((Object)component);
    }
    
    @NotNull
    @Override
    public Component deserializeFromTree(@NotNull final JsonElement input) {
        final Component component = (Component)this.serializer().fromJson(input, (Class)Component.class);
        if (component == null) {
            throw ComponentSerializerImpl.notSureHowToDeserialize(input);
        }
        return component;
    }
    
    @NotNull
    @Override
    public JsonElement serializeToTree(@NotNull final Component component) {
        return this.serializer().toJsonTree((Object)component);
    }
    
    @NotNull
    @Override
    public Builder toBuilder() {
        return new BuilderImpl(this);
    }
    
    static {
        SERVICE = Services.service(Provider.class);
        BUILDER = GsonComponentSerializerImpl.SERVICE.map((Function<? super Provider, ? extends Consumer<Builder>>)Provider::builder).orElseGet(() -> builder -> {});
    }
    
    static final class Instances
    {
        static final GsonComponentSerializer INSTANCE;
        static final GsonComponentSerializer LEGACY_INSTANCE;
        
        static {
            INSTANCE = GsonComponentSerializerImpl.SERVICE.map(Provider::gson).orElseGet(() -> new GsonComponentSerializerImpl(false, null, false));
            LEGACY_INSTANCE = GsonComponentSerializerImpl.SERVICE.map(Provider::gsonLegacy).orElseGet(() -> new GsonComponentSerializerImpl(true, null, true));
        }
    }
    
    static final class BuilderImpl implements Builder
    {
        private boolean downsampleColor;
        private LegacyHoverEventSerializer legacyHoverSerializer;
        private boolean emitLegacyHover;
        
        BuilderImpl() {
            this.downsampleColor = false;
            this.emitLegacyHover = false;
            GsonComponentSerializerImpl.BUILDER.accept(this);
        }
        
        BuilderImpl(final GsonComponentSerializerImpl serializer) {
            this();
            this.downsampleColor = serializer.downsampleColor;
            this.emitLegacyHover = serializer.emitLegacyHover;
            this.legacyHoverSerializer = serializer.legacyHoverSerializer;
        }
        
        @NotNull
        @Override
        public Builder downsampleColors() {
            this.downsampleColor = true;
            return this;
        }
        
        @NotNull
        @Override
        public Builder legacyHoverEventSerializer(final LegacyHoverEventSerializer serializer) {
            this.legacyHoverSerializer = serializer;
            return this;
        }
        
        @NotNull
        @Override
        public Builder emitLegacyHoverEvent() {
            this.emitLegacyHover = true;
            return this;
        }
        
        @NotNull
        @Override
        public GsonComponentSerializer build() {
            if (this.legacyHoverSerializer == null) {
                return this.downsampleColor ? Instances.LEGACY_INSTANCE : Instances.INSTANCE;
            }
            return new GsonComponentSerializerImpl(this.downsampleColor, this.legacyHoverSerializer, this.emitLegacyHover);
        }
    }
}
