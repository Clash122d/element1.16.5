// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.serializer;

import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_3.json.JsonTextSerializer_v1_20_3;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_3.json.JsonStyleSerializer_v1_20_3;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_3.json.JsonHoverEventSerializer_v1_20_3;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.subtypes.IStyleSerializer;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_3.nbt.NbtTextSerializer_v1_20_3;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_3.nbt.NbtStyleSerializer_v1_20_3;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_3.nbt.NbtHoverEventSerializer_v1_20_3;
import com.viaversion.viaversion.libs.gson.JsonSerializationContext;
import com.viaversion.viaversion.libs.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.viaversion.viaversion.libs.gson.GsonBuilder;
import com.viaversion.viaversion.libs.mcstructs.snbt.exceptions.SNbtSerializeException;
import javax.annotation.Nullable;
import com.viaversion.viaversion.libs.mcstructs.snbt.exceptions.SNbtDeserializeException;
import com.viaversion.viaversion.libs.gson.JsonParseException;
import com.viaversion.viaversion.libs.gson.internal.Streams;
import java.io.Reader;
import com.viaversion.viaversion.libs.gson.stream.JsonReader;
import java.io.StringReader;
import com.viaversion.viaversion.libs.gson.JsonParser;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.subtypes.ITextComponentSerializer;
import java.util.function.BiFunction;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.libs.mcstructs.snbt.SNbtSerializer;
import java.util.function.Supplier;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_21_4.TextComponentCodec_v1_21_4;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_21_2.TextComponentCodec_v1_21_2;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_5.TextComponentCodec_v1_20_5;
import com.viaversion.viaversion.libs.gson.Gson;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class TextComponentCodec
{
    private static final Gson GSON;
    public static final TextComponentCodec V1_20_3;
    public static final TextComponentCodec_v1_20_5 V1_20_5;
    public static final TextComponentCodec_v1_21_2 V1_21_2;
    public static final TextComponentCodec_v1_21_4 V1_21_4;
    public static final TextComponentCodec LATEST;
    private final Supplier<SNbtSerializer<CompoundTag>> sNbtSerializerSupplier;
    private final BiFunction<TextComponentCodec, SNbtSerializer<CompoundTag>, ITextComponentSerializer<JsonElement>> jsonSerializerSupplier;
    private final BiFunction<TextComponentCodec, SNbtSerializer<CompoundTag>, ITextComponentSerializer<Tag>> nbtSerializerSupplier;
    private SNbtSerializer<CompoundTag> sNbtSerializer;
    private ITextComponentSerializer<JsonElement> jsonSerializer;
    private ITextComponentSerializer<Tag> nbtSerializer;
    
    public TextComponentCodec(final Supplier<SNbtSerializer<CompoundTag>> sNbtSerializerSupplier, final BiFunction<TextComponentCodec, SNbtSerializer<CompoundTag>, ITextComponentSerializer<JsonElement>> jsonSerializerSupplier, final BiFunction<TextComponentCodec, SNbtSerializer<CompoundTag>, ITextComponentSerializer<Tag>> nbtSerializerSupplier) {
        this.sNbtSerializerSupplier = sNbtSerializerSupplier;
        this.jsonSerializerSupplier = jsonSerializerSupplier;
        this.nbtSerializerSupplier = nbtSerializerSupplier;
    }
    
    private SNbtSerializer<CompoundTag> getSNbtSerializer() {
        if (this.sNbtSerializer == null) {
            this.sNbtSerializer = this.sNbtSerializerSupplier.get();
        }
        return this.sNbtSerializerSupplier.get();
    }
    
    public ITextComponentSerializer<JsonElement> getJsonSerializer() {
        if (this.jsonSerializer == null) {
            this.jsonSerializer = this.jsonSerializerSupplier.apply(this, this.getSNbtSerializer());
        }
        return this.jsonSerializer;
    }
    
    public ITextComponentSerializer<Tag> getNbtSerializer() {
        if (this.nbtSerializer == null) {
            this.nbtSerializer = this.nbtSerializerSupplier.apply(this, this.getSNbtSerializer());
        }
        return this.nbtSerializer;
    }
    
    public ATextComponent deserializeJson(final String json) {
        return this.deserializeJsonTree(JsonParser.parseString(json));
    }
    
    public ATextComponent deserializeJsonReader(final String json) {
        final JsonReader reader = new JsonReader(new StringReader(json));
        reader.setLenient(false);
        try {
            return this.deserialize(Streams.parse(reader));
        }
        catch (final StackOverflowError e) {
            throw new JsonParseException("Failed parsing JSON source: " + reader + " to Json", e);
        }
    }
    
    public ATextComponent deserializeLenientJson(final String json) {
        final JsonReader reader = new JsonReader(new StringReader(json));
        reader.setLenient(true);
        return this.deserializeJsonTree(JsonParser.parseReader(reader));
    }
    
    public ATextComponent deserializeNbt(final String nbt) {
        try {
            return this.deserialize(this.getSNbtSerializer().getDeserializer().deserializeValue(nbt));
        }
        catch (final SNbtDeserializeException e) {
            throw new RuntimeException("Failed to deserialize SNbt", e);
        }
    }
    
    public ATextComponent deserializeJsonTree(@Nullable final JsonElement element) {
        if (element == null) {
            return null;
        }
        return this.deserialize(element);
    }
    
    public ATextComponent deserializeNbtTree(@Nullable final Tag nbt) {
        if (nbt == null) {
            return null;
        }
        return this.deserialize(nbt);
    }
    
    public ATextComponent deserialize(final JsonElement json) {
        return this.getJsonSerializer().deserialize(json);
    }
    
    public ATextComponent deserialize(final Tag nbt) {
        return this.getNbtSerializer().deserialize(nbt);
    }
    
    public JsonElement serializeJsonTree(final ATextComponent component) {
        return this.getJsonSerializer().serialize(component);
    }
    
    public Tag serializeNbt(final ATextComponent component) {
        return this.getNbtSerializer().serialize(component);
    }
    
    public String serializeJsonString(final ATextComponent component) {
        return TextComponentCodec.GSON.toJson(this.serializeJsonTree(component));
    }
    
    public String serializeNbtString(final ATextComponent component) {
        try {
            return this.getSNbtSerializer().serialize(this.serializeNbt(component));
        }
        catch (final SNbtSerializeException e) {
            throw new RuntimeException("Failed to serialize SNbt", e);
        }
    }
    
    public TextComponentSerializer asSerializer() {
        return new TextComponentSerializer(this, () -> new GsonBuilder().registerTypeHierarchyAdapter(ATextComponent.class, (src, typeOfSrc, context) -> this.serializeJsonTree(src)).registerTypeHierarchyAdapter(ATextComponent.class, (src, typeOfSrc, context) -> this.deserializeJsonTree(src)).disableHtmlEscaping().create());
    }
    
    static {
        GSON = new GsonBuilder().disableHtmlEscaping().create();
        V1_20_3 = new TextComponentCodec(() -> SNbtSerializer.V1_14, (codec, sNbtSerializer) -> new JsonTextSerializer_v1_20_3(textSerializer -> new JsonStyleSerializer_v1_20_3(styleSerializer -> new JsonHoverEventSerializer_v1_20_3(codec, textSerializer, sNbtSerializer))), (codec, sNbtSerializer) -> new NbtTextSerializer_v1_20_3(textSerializer -> new NbtStyleSerializer_v1_20_3(styleSerializer -> new NbtHoverEventSerializer_v1_20_3(codec, textSerializer, sNbtSerializer))));
        V1_20_5 = new TextComponentCodec_v1_20_5();
        V1_21_2 = new TextComponentCodec_v1_21_2();
        V1_21_4 = new TextComponentCodec_v1_21_4();
        LATEST = TextComponentCodec.V1_21_4;
    }
}
