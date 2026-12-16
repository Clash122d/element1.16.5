// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json;

import kotlinx.serialization.modules.SerializersModuleBuildersKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.json.internal.TreeJsonDecoderKt;
import kotlinx.serialization.json.internal.TreeJsonEncoderKt;
import kotlinx.serialization.json.internal.StringJsonLexer;
import kotlinx.serialization.json.internal.StreamingJsonDecoder;
import kotlinx.serialization.json.internal.AbstractJsonLexer;
import kotlinx.serialization.json.internal.WriteMode;
import kotlinx.serialization.json.internal.StringJsonLexerKt;
import kotlin.reflect.KType;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.DeserializationStrategy;
import kotlin.jvm.internal.MagicApiIntrinsics;
import org.intellij.lang.annotations.Language;
import kotlinx.serialization.json.internal.JsonStreamsKt;
import kotlinx.serialization.json.internal.InternalJsonWriter;
import kotlinx.serialization.json.internal.JsonToStringWriter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationStrategy;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import kotlinx.serialization.json.internal.DescriptorSchemaCache;
import kotlinx.serialization.modules.SerializersModule;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import kotlinx.serialization.StringFormat;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 &2\u00020\u0001:\u0001&B\u0019\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u0012\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00140\u00162\u0006\u0010\u0017\u001a\u0002H\u0014¢\u0006\u0002\u0010\u0018J \u0010\u0019\u001a\u0002H\u0014\"\u0006\b\u0000\u0010\u0014\u0018\u00012\b\b\u0001\u0010\u001a\u001a\u00020\u0013H\u0086\b¢\u0006\u0002\u0010\u001bJ)\u0010\u0019\u001a\u0002H\u0014\"\u0004\b\u0000\u0010\u00142\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u00140\u001d2\b\b\u0001\u0010\u001a\u001a\u00020\u0013¢\u0006\u0002\u0010\u001eJ'\u0010\u001f\u001a\u00020 \"\u0004\b\u0000\u0010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00140\u00162\u0006\u0010\u0017\u001a\u0002H\u0014¢\u0006\u0002\u0010!J'\u0010\"\u001a\u0002H\u0014\"\u0004\b\u0000\u0010\u00142\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u00140\u001d2\u0006\u0010#\u001a\u00020 ¢\u0006\u0002\u0010$J\u0010\u0010%\u001a\u00020 2\b\b\u0001\u0010\u001a\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u00020\r8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u0082\u0001\u0002'(¨\u0006)" }, d2 = { "Lkotlinx/serialization/json/Json;", "Lkotlinx/serialization/StringFormat;", "configuration", "Lkotlinx/serialization/json/JsonConfiguration;", "serializersModule", "Lkotlinx/serialization/modules/SerializersModule;", "<init>", "(Lkotlinx/serialization/json/JsonConfiguration;Lkotlinx/serialization/modules/SerializersModule;)V", "getConfiguration", "()Lkotlinx/serialization/json/JsonConfiguration;", "getSerializersModule", "()Lkotlinx/serialization/modules/SerializersModule;", "_schemaCache", "Lkotlinx/serialization/json/internal/DescriptorSchemaCache;", "get_schemaCache$kotlinx_serialization_json$annotations", "()V", "get_schemaCache$kotlinx_serialization_json", "()Lkotlinx/serialization/json/internal/DescriptorSchemaCache;", "encodeToString", "", "T", "serializer", "Lkotlinx/serialization/SerializationStrategy;", "value", "(Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)Ljava/lang/String;", "decodeFromString", "string", "(Ljava/lang/String;)Ljava/lang/Object;", "deserializer", "Lkotlinx/serialization/DeserializationStrategy;", "(Lkotlinx/serialization/DeserializationStrategy;Ljava/lang/String;)Ljava/lang/Object;", "encodeToJsonElement", "Lkotlinx/serialization/json/JsonElement;", "(Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)Lkotlinx/serialization/json/JsonElement;", "decodeFromJsonElement", "element", "(Lkotlinx/serialization/DeserializationStrategy;Lkotlinx/serialization/json/JsonElement;)Ljava/lang/Object;", "parseToJsonElement", "Default", "Lkotlinx/serialization/json/Json$Default;", "Lkotlinx/serialization/json/JsonImpl;", "kotlinx-serialization-json" })
public abstract class Json implements StringFormat
{
    @NotNull
    public static final Default Default;
    @NotNull
    private final JsonConfiguration configuration;
    @NotNull
    private final SerializersModule serializersModule;
    @NotNull
    @java.lang.Deprecated
    private final DescriptorSchemaCache _schemaCache;
    
    private Json(final JsonConfiguration configuration, final SerializersModule serializersModule) {
        this.configuration = configuration;
        this.serializersModule = serializersModule;
        this._schemaCache = new DescriptorSchemaCache();
    }
    
    @NotNull
    public final JsonConfiguration getConfiguration() {
        return this.configuration;
    }
    
    @NotNull
    @Override
    public SerializersModule getSerializersModule() {
        return this.serializersModule;
    }
    
    @NotNull
    @java.lang.Deprecated
    public final DescriptorSchemaCache get_schemaCache$kotlinx_serialization_json() {
        return this._schemaCache;
    }
    
    @NotNull
    @Override
    public final <T> String encodeToString(@NotNull final SerializationStrategy<? super T> serializer, final T value) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        final JsonToStringWriter result = new JsonToStringWriter();
        try {
            JsonStreamsKt.encodeByWriter(this, result, serializer, value);
            return result.toString();
        }
        finally {
            result.release();
        }
    }
    
    @Override
    public final <T> T decodeFromString(@NotNull final DeserializationStrategy<? extends T> deserializer, @Language(value = "json", prefix = "", suffix = "") @NotNull final String string) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(string, "string");
        final StringJsonLexer lexer = StringJsonLexerKt.StringJsonLexer(this, string);
        final StreamingJsonDecoder input = new StreamingJsonDecoder(this, WriteMode.OBJ, lexer, deserializer.getDescriptor(), null);
        final Object result = input.decodeSerializableValue((DeserializationStrategy<?>)deserializer);
        lexer.expectEof();
        return (T)result;
    }
    
    @NotNull
    public final <T> JsonElement encodeToJsonElement(@NotNull final SerializationStrategy<? super T> serializer, final T value) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        return TreeJsonEncoderKt.writeJson(this, value, serializer);
    }
    
    public final <T> T decodeFromJsonElement(@NotNull final DeserializationStrategy<? extends T> deserializer, @NotNull final JsonElement element) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(element, "element");
        return TreeJsonDecoderKt.readJson(this, element, deserializer);
    }
    
    @NotNull
    public final JsonElement parseToJsonElement(@Language(value = "json", prefix = "", suffix = "") @NotNull final String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return this.decodeFromString((DeserializationStrategy<? extends JsonElement>)JsonElementSerializer.INSTANCE, string);
    }
    
    static {
        Default = new Default(null);
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004" }, d2 = { "Lkotlinx/serialization/json/Json$Default;", "Lkotlinx/serialization/json/Json;", "<init>", "()V", "kotlinx-serialization-json" })
    public static final class Default extends Json
    {
        private Default() {
            super(new JsonConfiguration(false, false, false, false, false, false, null, false, false, null, false, false, null, false, false, false, null, 131071, null), SerializersModuleBuildersKt.EmptySerializersModule(), null);
        }
    }
}
