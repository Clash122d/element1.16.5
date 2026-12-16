// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.serializer;

import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_6.TextDeserializer_v1_6;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_6.TextSerializer_v1_6;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_7.StyleSerializer_v1_7;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_7.StyleDeserializer_v1_7;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_7.TextDeserializer_v1_7;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_7.TextSerializer_v1_7;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_8.TextSerializer_v1_8;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_8.TextDeserializer_v1_8;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_9.TextSerializer_v1_9;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_12.TextDeserializer_v1_12;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_12.TextSerializer_v1_12;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_14.TextDeserializer_v1_14;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_14.TextSerializer_v1_14;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_8.StyleSerializer_v1_8;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_8.StyleDeserializer_v1_8;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_15.TextDeserializer_v1_15;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_15.TextSerializer_v1_15;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_16.TextDeserializer_v1_16;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_16.TextSerializer_v1_16;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_16.HoverEventDeserializer_v1_16;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_17.TextDeserializer_v1_17;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_17.TextSerializer_v1_17;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_16.HoverEventSerializer_v1_16;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_18.HoverEventDeserializer_v1_18;
import com.viaversion.viaversion.libs.mcstructs.snbt.SNbtSerializer;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.AHoverEvent;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_16.StyleSerializer_v1_16;
import java.lang.reflect.Type;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_16.StyleDeserializer_v1_16;
import com.viaversion.viaversion.libs.mcstructs.text.Style;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_19_4.TextDeserializer_v1_19_4;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_19_4.TextSerializer_v1_19_4;
import com.viaversion.viaversion.libs.gson.GsonBuilder;
import java.io.IOException;
import com.viaversion.viaversion.libs.gson.JsonParseException;
import java.io.Reader;
import com.viaversion.viaversion.libs.gson.stream.JsonReader;
import java.io.StringReader;
import com.viaversion.viaversion.libs.gson.JsonParser;
import com.viaversion.viaversion.libs.mcstructs.text.utils.LegacyGson;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import javax.annotation.Nullable;
import com.viaversion.viaversion.libs.gson.Gson;
import java.util.function.Supplier;

public class TextComponentSerializer
{
    public static final TextComponentSerializer V1_6;
    public static final TextComponentSerializer V1_7;
    public static final TextComponentSerializer V1_8;
    public static final TextComponentSerializer V1_9;
    public static final TextComponentSerializer V1_12;
    public static final TextComponentSerializer V1_14;
    public static final TextComponentSerializer V1_15;
    public static final TextComponentSerializer V1_16;
    public static final TextComponentSerializer V1_17;
    public static final TextComponentSerializer V1_18;
    public static final TextComponentSerializer V1_19_4;
    public static final TextComponentSerializer V1_20_3;
    public static final TextComponentSerializer V1_20_5;
    public static final TextComponentSerializer V1_21_2;
    public static final TextComponentSerializer V1_21_4;
    public static final TextComponentSerializer LATEST;
    private final TextComponentCodec parentCodec;
    private final Supplier<Gson> gsonSupplier;
    private final boolean legacyGson;
    private Gson gson;
    
    public TextComponentSerializer(final Supplier<Gson> gsonSupplier) {
        this(gsonSupplier, false);
    }
    
    public TextComponentSerializer(final Supplier<Gson> gsonSupplier, final boolean legacyGson) {
        this.parentCodec = null;
        this.gsonSupplier = gsonSupplier;
        this.legacyGson = legacyGson;
    }
    
    public TextComponentSerializer(final TextComponentCodec parentCodec, final Supplier<Gson> gsonSupplier) {
        this.parentCodec = parentCodec;
        this.gsonSupplier = gsonSupplier;
        this.legacyGson = false;
    }
    
    @Nullable
    public TextComponentCodec getParentCodec() {
        return this.parentCodec;
    }
    
    public boolean isCodec() {
        return this.parentCodec != null;
    }
    
    public Gson getGson() {
        if (this.gson == null) {
            this.gson = this.gsonSupplier.get();
        }
        return this.gson;
    }
    
    public String serialize(final ATextComponent component) {
        return this.getGson().toJson(component);
    }
    
    public JsonElement serializeJson(final ATextComponent component) {
        return this.getGson().toJsonTree(component);
    }
    
    public ATextComponent deserialize(String json) {
        if (this.legacyGson) {
            LegacyGson.checkStartingType(json, true);
            json = LegacyGson.fixInvalidEscapes(json);
        }
        return this.getGson().fromJson(json, ATextComponent.class);
    }
    
    public ATextComponent deserialize(final JsonElement element) {
        return this.getGson().fromJson(element, ATextComponent.class);
    }
    
    public ATextComponent deserializeReader(final String json) {
        return this.deserializeReader(json, false);
    }
    
    public ATextComponent deserializeParser(String json) {
        if (this.legacyGson) {
            LegacyGson.checkStartingType(json, true);
            json = LegacyGson.fixInvalidEscapes(json);
        }
        if (this.parentCodec != null) {
            return this.parentCodec.deserializeJson(json);
        }
        return this.getGson().fromJson(JsonParser.parseString(json), ATextComponent.class);
    }
    
    public ATextComponent deserializeLenientReader(final String json) {
        if (this.parentCodec != null) {
            return this.parentCodec.deserializeLenientJson(json);
        }
        return this.deserializeReader(json, true);
    }
    
    public ATextComponent deserializeReader(String json, final boolean lenient) {
        if (this.legacyGson) {
            LegacyGson.checkStartingType(json, lenient);
            json = LegacyGson.fixInvalidEscapes(json);
        }
        if (this.parentCodec != null) {
            if (lenient) {
                return this.parentCodec.deserializeLenientJson(json);
            }
            return this.parentCodec.deserializeJsonReader(json);
        }
        else {
            try {
                final JsonReader reader = new JsonReader(new StringReader(json));
                reader.setLenient(lenient);
                return this.getGson().getAdapter(ATextComponent.class).read(reader);
            }
            catch (final IOException e) {
                throw new JsonParseException("Failed to parse json", e);
            }
        }
    }
    
    static {
        V1_6 = new TextComponentSerializer(() -> new GsonBuilder().registerTypeHierarchyAdapter(ATextComponent.class, new TextSerializer_v1_6()).registerTypeHierarchyAdapter(ATextComponent.class, new TextDeserializer_v1_6()).create(), true);
        V1_7 = new TextComponentSerializer(() -> new GsonBuilder().registerTypeHierarchyAdapter(ATextComponent.class, new TextSerializer_v1_7()).registerTypeHierarchyAdapter(ATextComponent.class, new TextDeserializer_v1_7()).registerTypeAdapter(Style.class, new StyleDeserializer_v1_7()).registerTypeAdapter(Style.class, new StyleSerializer_v1_7(TextComponentSerializer.V1_7, SNbtSerializer.V1_7)).create(), true);
        V1_8 = new TextComponentSerializer(() -> new GsonBuilder().registerTypeHierarchyAdapter(ATextComponent.class, new TextSerializer_v1_8()).registerTypeHierarchyAdapter(ATextComponent.class, new TextDeserializer_v1_8()).registerTypeAdapter(Style.class, new StyleDeserializer_v1_8()).registerTypeAdapter(Style.class, new StyleSerializer_v1_8(TextComponentSerializer.V1_8, SNbtSerializer.V1_8)).create(), true);
        V1_9 = new TextComponentSerializer(() -> new GsonBuilder().registerTypeHierarchyAdapter(ATextComponent.class, new TextSerializer_v1_9()).registerTypeHierarchyAdapter(ATextComponent.class, new TextDeserializer_v1_8()).registerTypeAdapter(Style.class, new StyleDeserializer_v1_8()).registerTypeAdapter(Style.class, new StyleSerializer_v1_8(TextComponentSerializer.V1_9, SNbtSerializer.V1_8)).create(), true);
        V1_12 = new TextComponentSerializer(() -> new GsonBuilder().registerTypeHierarchyAdapter(ATextComponent.class, new TextSerializer_v1_12()).registerTypeHierarchyAdapter(ATextComponent.class, new TextDeserializer_v1_12()).registerTypeAdapter(Style.class, new StyleDeserializer_v1_8()).registerTypeAdapter(Style.class, new StyleSerializer_v1_8(TextComponentSerializer.V1_12, SNbtSerializer.V1_12)).create());
        V1_14 = new TextComponentSerializer(() -> new GsonBuilder().registerTypeHierarchyAdapter(ATextComponent.class, new TextSerializer_v1_14()).registerTypeHierarchyAdapter(ATextComponent.class, new TextDeserializer_v1_14()).registerTypeAdapter(Style.class, new StyleDeserializer_v1_8()).registerTypeAdapter(Style.class, new StyleSerializer_v1_8(TextComponentSerializer.V1_14, SNbtSerializer.V1_14)).disableHtmlEscaping().create());
        V1_15 = new TextComponentSerializer(() -> new GsonBuilder().registerTypeHierarchyAdapter(ATextComponent.class, new TextSerializer_v1_15()).registerTypeHierarchyAdapter(ATextComponent.class, new TextDeserializer_v1_15()).registerTypeAdapter(Style.class, new StyleDeserializer_v1_8()).registerTypeAdapter(Style.class, new StyleSerializer_v1_8(TextComponentSerializer.V1_15, SNbtSerializer.V1_14)).disableHtmlEscaping().create());
        V1_16 = new TextComponentSerializer(() -> new GsonBuilder().registerTypeHierarchyAdapter(ATextComponent.class, new TextSerializer_v1_16()).registerTypeHierarchyAdapter(ATextComponent.class, new TextDeserializer_v1_16()).registerTypeAdapter(Style.class, new StyleDeserializer_v1_16()).registerTypeAdapter(Style.class, new StyleSerializer_v1_16()).registerTypeHierarchyAdapter(AHoverEvent.class, new HoverEventDeserializer_v1_16(TextComponentSerializer.V1_16, SNbtSerializer.V1_14)).registerTypeHierarchyAdapter(AHoverEvent.class, new HoverEventSerializer_v1_16(TextComponentSerializer.V1_16, SNbtSerializer.V1_14)).disableHtmlEscaping().create());
        V1_17 = new TextComponentSerializer(() -> new GsonBuilder().registerTypeHierarchyAdapter(ATextComponent.class, new TextSerializer_v1_17()).registerTypeHierarchyAdapter(ATextComponent.class, new TextDeserializer_v1_17()).registerTypeAdapter(Style.class, new StyleDeserializer_v1_16()).registerTypeAdapter(Style.class, new StyleSerializer_v1_16()).registerTypeHierarchyAdapter(AHoverEvent.class, new HoverEventDeserializer_v1_16(TextComponentSerializer.V1_17, SNbtSerializer.V1_14)).registerTypeHierarchyAdapter(AHoverEvent.class, new HoverEventSerializer_v1_16(TextComponentSerializer.V1_17, SNbtSerializer.V1_14)).disableHtmlEscaping().create());
        V1_18 = new TextComponentSerializer(() -> new GsonBuilder().registerTypeHierarchyAdapter(ATextComponent.class, new TextSerializer_v1_17()).registerTypeHierarchyAdapter(ATextComponent.class, new TextDeserializer_v1_17()).registerTypeAdapter(Style.class, new StyleDeserializer_v1_16()).registerTypeAdapter(Style.class, new StyleSerializer_v1_16()).registerTypeHierarchyAdapter(AHoverEvent.class, new HoverEventDeserializer_v1_18(TextComponentSerializer.V1_18, SNbtSerializer.V1_14)).registerTypeHierarchyAdapter(AHoverEvent.class, new HoverEventSerializer_v1_16(TextComponentSerializer.V1_18, SNbtSerializer.V1_14)).disableHtmlEscaping().create());
        V1_19_4 = new TextComponentSerializer(() -> new GsonBuilder().registerTypeHierarchyAdapter(ATextComponent.class, new TextSerializer_v1_19_4()).registerTypeHierarchyAdapter(ATextComponent.class, new TextDeserializer_v1_19_4()).registerTypeAdapter(Style.class, new StyleDeserializer_v1_16()).registerTypeAdapter(Style.class, new StyleSerializer_v1_16()).registerTypeHierarchyAdapter(AHoverEvent.class, new HoverEventDeserializer_v1_18(TextComponentSerializer.V1_19_4, SNbtSerializer.V1_14)).registerTypeHierarchyAdapter(AHoverEvent.class, new HoverEventSerializer_v1_16(TextComponentSerializer.V1_19_4, SNbtSerializer.V1_14)).disableHtmlEscaping().create());
        V1_20_3 = TextComponentCodec.V1_20_3.asSerializer();
        V1_20_5 = TextComponentCodec.V1_20_5.asSerializer();
        V1_21_2 = TextComponentCodec.V1_21_2.asSerializer();
        V1_21_4 = TextComponentCodec.V1_21_4.asSerializer();
        LATEST = TextComponentSerializer.V1_21_4;
    }
}
