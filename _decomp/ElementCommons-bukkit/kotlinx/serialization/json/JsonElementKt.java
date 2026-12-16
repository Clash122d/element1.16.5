// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json;

import kotlinx.serialization.internal.InlineClassDescriptorKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.PublishedApi;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.json.internal.StringOpsKt;
import kotlinx.serialization.json.internal.JsonDecodingException;
import kotlinx.serialization.json.internal.StringJsonLexer;
import kotlin.KotlinNothingValueException;
import kotlinx.serialization.json.internal.JsonEncodingException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.SuppressAnimalSniffer;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000\u008a\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0015\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004\u001a\u0010\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0005\u001a\u0017\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0010\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0012\u001a\u0012\u0010\u0000\u001a\u00020\u00132\b\u0010\u0002\u001a\u0004\u0018\u00010\u0014H\u0007\u001a\u0012\u0010\u0015\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0012H\u0007\u001a\u0014\u0010N\u001a\u00020\u0014*\u00020\u001b2\u0006\u0010O\u001a\u00020\u0012H\u0002\u001a$\u0010P\u001a\u0004\u0018\u0001HQ\"\u0004\b\u0000\u0010Q2\f\u0010R\u001a\b\u0012\u0004\u0012\u0002HQ0SH\u0082\b¢\u0006\u0002\u0010T\u001a\"\u0010U\u001a\u0002HQ\"\u0004\b\u0000\u0010Q2\f\u0010R\u001a\b\u0012\u0004\u0012\u0002HQ0SH\u0082\b¢\u0006\u0002\u0010T\u001a\u0018\u0010V\u001a\u00020\u00142\u0006\u0010W\u001a\u00020\u00122\u0006\u0010X\u001a\u00020\u0012H\u0001\"\u0014\u0010\u0016\u001a\u00020\u0017X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0015\u0010\u001a\u001a\u00020\u0001*\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\"\u0015\u0010\u001e\u001a\u00020\u001f*\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b \u0010!\"\u0015\u0010\"\u001a\u00020#*\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b$\u0010%\"\u0015\u0010&\u001a\u00020\u0013*\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b'\u0010(\"\u0015\u0010)\u001a\u00020**\u00020\u00018F¢\u0006\u0006\u001a\u0004\b+\u0010,\"\u0017\u0010-\u001a\u0004\u0018\u00010**\u00020\u00018F¢\u0006\u0006\u001a\u0004\b.\u0010/\"\u0015\u00100\u001a\u000201*\u00020\u00018F¢\u0006\u0006\u001a\u0004\b2\u00103\"\u0017\u00104\u001a\u0004\u0018\u000101*\u00020\u00018F¢\u0006\u0006\u001a\u0004\b5\u00106\"\u0015\u00107\u001a\u000208*\u00020\u00018F¢\u0006\u0006\u001a\u0004\b9\u0010:\"\u0017\u0010;\u001a\u0004\u0018\u000108*\u00020\u00018F¢\u0006\u0006\u001a\u0004\b<\u0010=\"\u0015\u0010>\u001a\u00020?*\u00020\u00018F¢\u0006\u0006\u001a\u0004\b@\u0010A\"\u0017\u0010B\u001a\u0004\u0018\u00010?*\u00020\u00018F¢\u0006\u0006\u001a\u0004\bC\u0010D\"\u0015\u0010E\u001a\u00020\u0003*\u00020\u00018F¢\u0006\u0006\u001a\u0004\bF\u0010G\"\u0017\u0010H\u001a\u0004\u0018\u00010\u0003*\u00020\u00018F¢\u0006\u0006\u001a\u0004\bI\u0010J\"\u0017\u0010K\u001a\u0004\u0018\u00010\u0012*\u00020\u00018F¢\u0006\u0006\u001a\u0004\bL\u0010M¨\u0006Y" }, d2 = { "JsonPrimitive", "Lkotlinx/serialization/json/JsonPrimitive;", "value", "", "(Ljava/lang/Boolean;)Lkotlinx/serialization/json/JsonPrimitive;", "", "Lkotlin/UByte;", "JsonPrimitive-7apg3OU", "(B)Lkotlinx/serialization/json/JsonPrimitive;", "Lkotlin/UShort;", "JsonPrimitive-xj2QHRw", "(S)Lkotlinx/serialization/json/JsonPrimitive;", "Lkotlin/UInt;", "JsonPrimitive-WZ4Q5Ns", "(I)Lkotlinx/serialization/json/JsonPrimitive;", "Lkotlin/ULong;", "JsonPrimitive-VKZWuLQ", "(J)Lkotlinx/serialization/json/JsonPrimitive;", "", "Lkotlinx/serialization/json/JsonNull;", "", "JsonUnquotedLiteral", "jsonUnquotedLiteralDescriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getJsonUnquotedLiteralDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "jsonPrimitive", "Lkotlinx/serialization/json/JsonElement;", "getJsonPrimitive", "(Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;", "jsonObject", "Lkotlinx/serialization/json/JsonObject;", "getJsonObject", "(Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonObject;", "jsonArray", "Lkotlinx/serialization/json/JsonArray;", "getJsonArray", "(Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonArray;", "jsonNull", "getJsonNull", "(Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonNull;", "int", "", "getInt", "(Lkotlinx/serialization/json/JsonPrimitive;)I", "intOrNull", "getIntOrNull", "(Lkotlinx/serialization/json/JsonPrimitive;)Ljava/lang/Integer;", "long", "", "getLong", "(Lkotlinx/serialization/json/JsonPrimitive;)J", "longOrNull", "getLongOrNull", "(Lkotlinx/serialization/json/JsonPrimitive;)Ljava/lang/Long;", "double", "", "getDouble", "(Lkotlinx/serialization/json/JsonPrimitive;)D", "doubleOrNull", "getDoubleOrNull", "(Lkotlinx/serialization/json/JsonPrimitive;)Ljava/lang/Double;", "float", "", "getFloat", "(Lkotlinx/serialization/json/JsonPrimitive;)F", "floatOrNull", "getFloatOrNull", "(Lkotlinx/serialization/json/JsonPrimitive;)Ljava/lang/Float;", "boolean", "getBoolean", "(Lkotlinx/serialization/json/JsonPrimitive;)Z", "booleanOrNull", "getBooleanOrNull", "(Lkotlinx/serialization/json/JsonPrimitive;)Ljava/lang/Boolean;", "contentOrNull", "getContentOrNull", "(Lkotlinx/serialization/json/JsonPrimitive;)Ljava/lang/String;", "error", "element", "mapExceptionsToNull", "T", "f", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "mapExceptions", "unexpectedJson", "key", "expected", "kotlinx-serialization-json" })
@SourceDebugExtension({ "SMAP\nJsonElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonElement.kt\nkotlinx/serialization/json/JsonElementKt\n*L\n1#1,348:1\n338#1,4:349\n330#1,4:353\n338#1,4:357\n330#1,4:361\n*S KotlinDebug\n*F\n+ 1 JsonElement.kt\nkotlinx/serialization/json/JsonElementKt\n*L\n259#1:349,4\n269#1:353,4\n278#1:357,4\n285#1:361,4\n*E\n" })
public final class JsonElementKt
{
    @NotNull
    private static final SerialDescriptor jsonUnquotedLiteralDescriptor;
    
    @NotNull
    public static final JsonPrimitive JsonPrimitive(@Nullable final Boolean value) {
        if (value == null) {
            return JsonNull.INSTANCE;
        }
        return new JsonLiteral(value, false, null, 4, null);
    }
    
    @NotNull
    public static final JsonPrimitive JsonPrimitive(@Nullable final Number value) {
        if (value == null) {
            return JsonNull.INSTANCE;
        }
        return new JsonLiteral(value, false, null, 4, null);
    }
    
    @ExperimentalSerializationApi
    @NotNull
    public static final JsonPrimitive JsonPrimitive-7apg3OU(final byte value) {
        return JsonPrimitive-VKZWuLQ(ULong.constructor-impl((long)value & 0xFFL));
    }
    
    @ExperimentalSerializationApi
    @NotNull
    public static final JsonPrimitive JsonPrimitive-xj2QHRw(final short value) {
        return JsonPrimitive-VKZWuLQ(ULong.constructor-impl((long)value & 0xFFFFL));
    }
    
    @ExperimentalSerializationApi
    @NotNull
    public static final JsonPrimitive JsonPrimitive-WZ4Q5Ns(final int value) {
        return JsonPrimitive-VKZWuLQ(ULong.constructor-impl((long)value & 0xFFFFFFFFL));
    }
    
    @ExperimentalSerializationApi
    @SuppressAnimalSniffer
    @NotNull
    public static final JsonPrimitive JsonPrimitive-VKZWuLQ(final long value) {
        return JsonUnquotedLiteral(Long.toUnsignedString(value));
    }
    
    @NotNull
    public static final JsonPrimitive JsonPrimitive(@Nullable final String value) {
        if (value == null) {
            return JsonNull.INSTANCE;
        }
        return new JsonLiteral(value, true, null, 4, null);
    }
    
    @ExperimentalSerializationApi
    @NotNull
    public static final JsonNull JsonPrimitive(@Nullable final Void value) {
        return JsonNull.INSTANCE;
    }
    
    @ExperimentalSerializationApi
    @NotNull
    public static final JsonPrimitive JsonUnquotedLiteral(@Nullable final String value) {
        JsonPrimitive jsonPrimitive;
        if (value == null) {
            jsonPrimitive = JsonNull.INSTANCE;
        }
        else {
            if (Intrinsics.areEqual(value, JsonNull.INSTANCE.getContent())) {
                throw new JsonEncodingException("Creating a literal unquoted value of 'null' is forbidden. If you want to create JSON null literal, use JsonNull object, otherwise, use JsonPrimitive");
            }
            jsonPrimitive = new JsonLiteral(value, false, JsonElementKt.jsonUnquotedLiteralDescriptor);
        }
        return jsonPrimitive;
    }
    
    @NotNull
    public static final SerialDescriptor getJsonUnquotedLiteralDescriptor() {
        return JsonElementKt.jsonUnquotedLiteralDescriptor;
    }
    
    @NotNull
    public static final JsonPrimitive getJsonPrimitive(@NotNull final JsonElement $this$jsonPrimitive) {
        Intrinsics.checkNotNullParameter($this$jsonPrimitive, "<this>");
        final JsonPrimitive jsonPrimitive = ($this$jsonPrimitive instanceof JsonPrimitive) ? ((JsonPrimitive)$this$jsonPrimitive) : null;
        if (jsonPrimitive == null) {
            error($this$jsonPrimitive, "JsonPrimitive");
            throw new KotlinNothingValueException();
        }
        return jsonPrimitive;
    }
    
    @NotNull
    public static final JsonObject getJsonObject(@NotNull final JsonElement $this$jsonObject) {
        Intrinsics.checkNotNullParameter($this$jsonObject, "<this>");
        final JsonObject jsonObject = ($this$jsonObject instanceof JsonObject) ? ((JsonObject)$this$jsonObject) : null;
        if (jsonObject == null) {
            error($this$jsonObject, "JsonObject");
            throw new KotlinNothingValueException();
        }
        return jsonObject;
    }
    
    @NotNull
    public static final JsonArray getJsonArray(@NotNull final JsonElement $this$jsonArray) {
        Intrinsics.checkNotNullParameter($this$jsonArray, "<this>");
        final JsonArray jsonArray = ($this$jsonArray instanceof JsonArray) ? ((JsonArray)$this$jsonArray) : null;
        if (jsonArray == null) {
            error($this$jsonArray, "JsonArray");
            throw new KotlinNothingValueException();
        }
        return jsonArray;
    }
    
    @NotNull
    public static final JsonNull getJsonNull(@NotNull final JsonElement $this$jsonNull) {
        Intrinsics.checkNotNullParameter($this$jsonNull, "<this>");
        final JsonNull jsonNull = ($this$jsonNull instanceof JsonNull) ? ((JsonNull)$this$jsonNull) : null;
        if (jsonNull == null) {
            error($this$jsonNull, "JsonNull");
            throw new KotlinNothingValueException();
        }
        return jsonNull;
    }
    
    public static final int getInt(@NotNull final JsonPrimitive $this$int) {
        Intrinsics.checkNotNullParameter($this$int, "<this>");
        final int $i$f$mapExceptions = 0;
        long consumeNumericLiteral;
        try {
            final int n = 0;
            consumeNumericLiteral = new StringJsonLexer($this$int.getContent()).consumeNumericLiteral();
        }
        catch (final JsonDecodingException e$iv) {
            throw new NumberFormatException(e$iv.getMessage());
        }
        final long result = consumeNumericLiteral;
        if (-2147483648L > result || result > 2147483647L) {
            throw new NumberFormatException($this$int.getContent() + " is not an Int");
        }
        return (int)result;
    }
    
    @Nullable
    public static final Integer getIntOrNull(@NotNull final JsonPrimitive $this$intOrNull) {
        Intrinsics.checkNotNullParameter($this$intOrNull, "<this>");
        final int $i$f$mapExceptionsToNull = 0;
        Long value;
        try {
            final int n = 0;
            value = new StringJsonLexer($this$intOrNull.getContent()).consumeNumericLiteral();
        }
        catch (final JsonDecodingException e$iv) {
            value = null;
        }
        final Long n2 = value;
        if (n2 == null) {
            return null;
        }
        final long result = n2;
        if (-2147483648L > result || result > 2147483647L) {
            return null;
        }
        return (int)result;
    }
    
    public static final long getLong(@NotNull final JsonPrimitive $this$long) {
        Intrinsics.checkNotNullParameter($this$long, "<this>");
        final int $i$f$mapExceptions = 0;
        long consumeNumericLiteral;
        try {
            final int n = 0;
            consumeNumericLiteral = new StringJsonLexer($this$long.getContent()).consumeNumericLiteral();
        }
        catch (final JsonDecodingException e$iv) {
            throw new NumberFormatException(e$iv.getMessage());
        }
        return consumeNumericLiteral;
    }
    
    @Nullable
    public static final Long getLongOrNull(@NotNull final JsonPrimitive $this$longOrNull) {
        Intrinsics.checkNotNullParameter($this$longOrNull, "<this>");
        final int $i$f$mapExceptionsToNull = 0;
        Long value;
        try {
            final int n = 0;
            value = new StringJsonLexer($this$longOrNull.getContent()).consumeNumericLiteral();
        }
        catch (final JsonDecodingException e$iv) {
            value = null;
        }
        return value;
    }
    
    public static final double getDouble(@NotNull final JsonPrimitive $this$double) {
        Intrinsics.checkNotNullParameter($this$double, "<this>");
        return Double.parseDouble($this$double.getContent());
    }
    
    @Nullable
    public static final Double getDoubleOrNull(@NotNull final JsonPrimitive $this$doubleOrNull) {
        Intrinsics.checkNotNullParameter($this$doubleOrNull, "<this>");
        return StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull($this$doubleOrNull.getContent());
    }
    
    public static final float getFloat(@NotNull final JsonPrimitive $this$float) {
        Intrinsics.checkNotNullParameter($this$float, "<this>");
        return Float.parseFloat($this$float.getContent());
    }
    
    @Nullable
    public static final Float getFloatOrNull(@NotNull final JsonPrimitive $this$floatOrNull) {
        Intrinsics.checkNotNullParameter($this$floatOrNull, "<this>");
        return StringsKt__StringNumberConversionsJVMKt.toFloatOrNull($this$floatOrNull.getContent());
    }
    
    public static final boolean getBoolean(@NotNull final JsonPrimitive $this$boolean) {
        Intrinsics.checkNotNullParameter($this$boolean, "<this>");
        final Boolean booleanStrictOrNull = StringOpsKt.toBooleanStrictOrNull($this$boolean.getContent());
        if (booleanStrictOrNull != null) {
            return booleanStrictOrNull;
        }
        throw new IllegalStateException($this$boolean + " does not represent a Boolean");
    }
    
    @Nullable
    public static final Boolean getBooleanOrNull(@NotNull final JsonPrimitive $this$booleanOrNull) {
        Intrinsics.checkNotNullParameter($this$booleanOrNull, "<this>");
        return StringOpsKt.toBooleanStrictOrNull($this$booleanOrNull.getContent());
    }
    
    @Nullable
    public static final String getContentOrNull(@NotNull final JsonPrimitive $this$contentOrNull) {
        Intrinsics.checkNotNullParameter($this$contentOrNull, "<this>");
        return ($this$contentOrNull instanceof JsonNull) ? null : $this$contentOrNull.getContent();
    }
    
    private static final Void error(final JsonElement $this$error, final String element) {
        throw new IllegalArgumentException("Element " + Reflection.getOrCreateKotlinClass($this$error.getClass()) + " is not a " + element);
    }
    
    private static final <T> T mapExceptionsToNull(final Function0<? extends T> f) {
        final int $i$f$mapExceptionsToNull = 0;
        T invoke;
        try {
            invoke = (T)f.invoke();
        }
        catch (final JsonDecodingException e) {
            invoke = null;
        }
        return invoke;
    }
    
    private static final <T> T mapExceptions(final Function0<? extends T> f) {
        final int $i$f$mapExceptions = 0;
        T invoke;
        try {
            invoke = (T)f.invoke();
        }
        catch (final JsonDecodingException e) {
            throw new NumberFormatException(e.getMessage());
        }
        return invoke;
    }
    
    @PublishedApi
    @NotNull
    public static final Void unexpectedJson(@NotNull final String key, @NotNull final String expected) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(expected, "expected");
        throw new IllegalArgumentException("Element " + key + " is not a " + expected);
    }
    
    static {
        jsonUnquotedLiteralDescriptor = InlineClassDescriptorKt.InlinePrimitiveDescriptor("kotlinx.serialization.json.JsonUnquotedLiteral", BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE));
    }
}
