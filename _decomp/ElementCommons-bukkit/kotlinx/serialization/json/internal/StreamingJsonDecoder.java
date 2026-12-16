// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import kotlinx.serialization.encoding.Decoder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.descriptors.SerialKind;
import kotlin.KotlinNothingValueException;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.json.JsonElement;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonConfiguration;
import org.jetbrains.annotations.Nullable;
import kotlinx.serialization.modules.SerializersModule;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.json.Json;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import kotlinx.serialization.encoding.ChunkedDecoder;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.encoding.AbstractDecoder;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u000e\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001UB1\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0012\u001a\u00020\u0013*\u0004\u0018\u00010\r2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010 \u001a\u00020!H\u0016J!\u0010\"\u001a\u0002H#\"\u0004\b\u0000\u0010#2\f\u0010$\u001a\b\u0012\u0004\u0012\u0002H#0%H\u0016¢\u0006\u0002\u0010&J\u0010\u0010'\u001a\u00020(2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010)\u001a\u00020*2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010+\u001a\u00020*2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010,\u001a\u00020\u0013H\u0016J\n\u0010-\u001a\u0004\u0018\u00010.H\u0016J\b\u0010/\u001a\u00020*H\u0002J;\u00100\u001a\u0002H#\"\u0004\b\u0000\u0010#2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u001b2\f\u0010$\u001a\b\u0012\u0004\u0012\u0002H#0%2\b\u00102\u001a\u0004\u0018\u0001H#H\u0016¢\u0006\u0002\u00103J\u0010\u00104\u001a\u00020\u001b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u00105\u001a\u00020\u001bH\u0002J\u0018\u00106\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u001bH\u0002J\u0010\u00107\u001a\u00020\u001b2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u00108\u001a\u00020\u00132\u0006\u00109\u001a\u00020\u0015H\u0002J\b\u0010:\u001a\u00020\u001bH\u0002J\b\u0010;\u001a\u00020\u0013H\u0016J\b\u0010<\u001a\u00020=H\u0016J\b\u0010>\u001a\u00020?H\u0016J\b\u0010@\u001a\u00020\u001bH\u0016J\b\u0010A\u001a\u00020BH\u0016J\b\u0010C\u001a\u00020DH\u0016J\b\u0010E\u001a\u00020FH\u0016J\b\u0010G\u001a\u00020HH\u0016J\b\u0010I\u001a\u00020\u0015H\u0002J\b\u0010J\u001a\u00020\u0015H\u0016J+\u0010K\u001a\u00020*2!\u0010L\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b(P\u0012\u0004\u0012\u00020*0MH\u0016J\u0010\u0010Q\u001a\u00020R2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010S\u001a\u00020\u001b2\u0006\u0010T\u001a\u00020\u000bH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\t8\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006V" }, d2 = { "Lkotlinx/serialization/json/internal/StreamingJsonDecoder;", "Lkotlinx/serialization/json/JsonDecoder;", "Lkotlinx/serialization/encoding/ChunkedDecoder;", "Lkotlinx/serialization/encoding/AbstractDecoder;", "json", "Lkotlinx/serialization/json/Json;", "mode", "Lkotlinx/serialization/json/internal/WriteMode;", "lexer", "Lkotlinx/serialization/json/internal/AbstractJsonLexer;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "discriminatorHolder", "Lkotlinx/serialization/json/internal/StreamingJsonDecoder$DiscriminatorHolder;", "<init>", "(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/internal/WriteMode;Lkotlinx/serialization/json/internal/AbstractJsonLexer;Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/json/internal/StreamingJsonDecoder$DiscriminatorHolder;)V", "getJson", "()Lkotlinx/serialization/json/Json;", "trySkip", "", "unknownKey", "", "serializersModule", "Lkotlinx/serialization/modules/SerializersModule;", "getSerializersModule", "()Lkotlinx/serialization/modules/SerializersModule;", "currentIndex", "", "configuration", "Lkotlinx/serialization/json/JsonConfiguration;", "elementMarker", "Lkotlinx/serialization/json/internal/JsonElementMarker;", "decodeJsonElement", "Lkotlinx/serialization/json/JsonElement;", "decodeSerializableValue", "T", "deserializer", "Lkotlinx/serialization/DeserializationStrategy;", "(Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "beginStructure", "Lkotlinx/serialization/encoding/CompositeDecoder;", "endStructure", "", "skipLeftoverElements", "decodeNotNullMark", "decodeNull", "", "checkLeadingComma", "decodeSerializableElement", "index", "previousValue", "(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/DeserializationStrategy;Ljava/lang/Object;)Ljava/lang/Object;", "decodeElementIndex", "decodeMapIndex", "coerceInputValue", "decodeObjectIndex", "handleUnknown", "key", "decodeListIndex", "decodeBoolean", "decodeByte", "", "decodeShort", "", "decodeInt", "decodeLong", "", "decodeFloat", "", "decodeDouble", "", "decodeChar", "", "decodeStringKey", "decodeString", "decodeStringChunked", "consumeChunk", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "chunk", "decodeInline", "Lkotlinx/serialization/encoding/Decoder;", "decodeEnum", "enumDescriptor", "DiscriminatorHolder", "kotlinx-serialization-json" })
@SourceDebugExtension({ "SMAP\nStreamingJsonDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StreamingJsonDecoder.kt\nkotlinx/serialization/json/internal/StreamingJsonDecoder\n+ 2 Polymorphic.kt\nkotlinx/serialization/json/internal/PolymorphicKt\n+ 3 TreeJsonEncoder.kt\nkotlinx/serialization/json/internal/TreeJsonEncoderKt\n+ 4 AbstractJsonLexer.kt\nkotlinx/serialization/json/internal/AbstractJsonLexer\n+ 5 JsonNamesMap.kt\nkotlinx/serialization/json/internal/JsonNamesMapKt\n+ 6 StreamingJsonDecoder.kt\nkotlinx/serialization/json/internal/StreamingJsonDecoderKt\n*L\n1#1,391:1\n76#2,6:392\n82#2,9:406\n271#3,8:398\n513#4,3:415\n513#4,3:418\n133#5,18:421\n384#6,5:439\n384#6,5:444\n*S KotlinDebug\n*F\n+ 1 StreamingJsonDecoder.kt\nkotlinx/serialization/json/internal/StreamingJsonDecoder\n*L\n75#1:392,6\n75#1:406,9\n75#1:398,8\n202#1:415,3\n203#1:418,3\n215#1:421,18\n308#1:439,5\n315#1:444,5\n*E\n" })
public class StreamingJsonDecoder extends AbstractDecoder implements JsonDecoder, ChunkedDecoder
{
    @NotNull
    private final Json json;
    @NotNull
    private final WriteMode mode;
    @JvmField
    @NotNull
    public final AbstractJsonLexer lexer;
    @NotNull
    private final SerializersModule serializersModule;
    private int currentIndex;
    @Nullable
    private DiscriminatorHolder discriminatorHolder;
    @NotNull
    private final JsonConfiguration configuration;
    @Nullable
    private final JsonElementMarker elementMarker;
    
    public StreamingJsonDecoder(@NotNull final Json json, @NotNull final WriteMode mode, @NotNull final AbstractJsonLexer lexer, @NotNull final SerialDescriptor descriptor, @Nullable final DiscriminatorHolder discriminatorHolder) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.json = json;
        this.mode = mode;
        this.lexer = lexer;
        this.serializersModule = this.json.getSerializersModule();
        this.currentIndex = -1;
        this.discriminatorHolder = discriminatorHolder;
        this.configuration = this.json.getConfiguration();
        this.elementMarker = (this.configuration.getExplicitNulls() ? null : new JsonElementMarker(descriptor));
    }
    
    @NotNull
    @Override
    public final Json getJson() {
        return this.json;
    }
    
    private final boolean trySkip(final DiscriminatorHolder $this$trySkip, final String unknownKey) {
        if ($this$trySkip == null) {
            return false;
        }
        if (Intrinsics.areEqual($this$trySkip.discriminatorToSkip, unknownKey)) {
            $this$trySkip.discriminatorToSkip = null;
            return true;
        }
        return false;
    }
    
    @NotNull
    @Override
    public SerializersModule getSerializersModule() {
        return this.serializersModule;
    }
    
    @NotNull
    @Override
    public JsonElement decodeJsonElement() {
        return new JsonTreeReader(this.json.getConfiguration(), this.lexer).read();
    }
    
    @Override
    public <T> T decodeSerializableValue(@NotNull final DeserializationStrategy<? extends T> deserializer) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "deserializer"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: nop            
        //     7: aload_1         /* deserializer */
        //     8: instanceof      Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;
        //    11: ifeq            27
        //    14: aload_0         /* this */
        //    15: getfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.json:Lkotlinx/serialization/json/Json;
        //    18: invokevirtual   kotlinx/serialization/json/Json.getConfiguration:()Lkotlinx/serialization/json/JsonConfiguration;
        //    21: invokevirtual   kotlinx/serialization/json/JsonConfiguration.getUseArrayPolymorphism:()Z
        //    24: ifeq            38
        //    27: aload_1         /* deserializer */
        //    28: aload_0         /* this */
        //    29: checkcast       Lkotlinx/serialization/encoding/Decoder;
        //    32: invokeinterface kotlinx/serialization/DeserializationStrategy.deserialize:(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;
        //    37: areturn        
        //    38: aload_1         /* deserializer */
        //    39: checkcast       Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;
        //    42: invokevirtual   kotlinx/serialization/internal/AbstractPolymorphicSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //    45: aload_0         /* this */
        //    46: getfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.json:Lkotlinx/serialization/json/Json;
        //    49: invokestatic    kotlinx/serialization/json/internal/PolymorphicKt.classDiscriminator:(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/json/Json;)Ljava/lang/String;
        //    52: astore_2        /* discriminator */
        //    53: aload_0         /* this */
        //    54: getfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //    57: aload_2         /* discriminator */
        //    58: aload_0         /* this */
        //    59: getfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.configuration:Lkotlinx/serialization/json/JsonConfiguration;
        //    62: invokevirtual   kotlinx/serialization/json/JsonConfiguration.isLenient:()Z
        //    65: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonLexer.peekLeadingMatchingValue:(Ljava/lang/String;Z)Ljava/lang/String;
        //    68: dup            
        //    69: ifnonnull       402
        //    72: pop            
        //    73: aload_0         /* this */
        //    74: checkcast       Lkotlinx/serialization/json/JsonDecoder;
        //    77: astore          5
        //    79: aload_1         /* deserializer */
        //    80: astore          deserializer$iv
        //    82: iconst_0       
        //    83: istore          $i$f$decodeSerializableValuePolymorphic
        //    85: aload           deserializer$iv
        //    87: instanceof      Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;
        //    90: ifeq            109
        //    93: aload           $this$decodeSerializableValuePolymorphic$iv
        //    95: invokeinterface kotlinx/serialization/json/JsonDecoder.getJson:()Lkotlinx/serialization/json/Json;
        //   100: invokevirtual   kotlinx/serialization/json/Json.getConfiguration:()Lkotlinx/serialization/json/JsonConfiguration;
        //   103: invokevirtual   kotlinx/serialization/json/JsonConfiguration.getUseArrayPolymorphism:()Z
        //   106: ifeq            124
        //   109: aload           deserializer$iv
        //   111: aload           $this$decodeSerializableValuePolymorphic$iv
        //   113: checkcast       Lkotlinx/serialization/encoding/Decoder;
        //   116: invokeinterface kotlinx/serialization/DeserializationStrategy.deserialize:(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;
        //   121: goto            401
        //   124: aload           deserializer$iv
        //   126: checkcast       Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;
        //   129: invokevirtual   kotlinx/serialization/internal/AbstractPolymorphicSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   132: aload           $this$decodeSerializableValuePolymorphic$iv
        //   134: invokeinterface kotlinx/serialization/json/JsonDecoder.getJson:()Lkotlinx/serialization/json/Json;
        //   139: invokestatic    kotlinx/serialization/json/internal/PolymorphicKt.classDiscriminator:(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/json/Json;)Ljava/lang/String;
        //   142: astore          discriminator$iv
        //   144: aload           $this$decodeSerializableValuePolymorphic$iv
        //   146: invokeinterface kotlinx/serialization/json/JsonDecoder.decodeJsonElement:()Lkotlinx/serialization/json/JsonElement;
        //   151: astore          9
        //   153: aload           deserializer$iv
        //   155: checkcast       Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;
        //   158: invokevirtual   kotlinx/serialization/internal/AbstractPolymorphicSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   161: invokeinterface kotlinx/serialization/descriptors/SerialDescriptor.getSerialName:()Ljava/lang/String;
        //   166: astore          serialName$iv$iv
        //   168: iconst_0       
        //   169: istore          $i$f$cast
        //   171: aload           value$iv$iv
        //   173: instanceof      Lkotlinx/serialization/json/JsonObject;
        //   176: ifne            286
        //   179: iconst_m1      
        //   180: new             Ljava/lang/StringBuilder;
        //   183: dup            
        //   184: invokespecial   java/lang/StringBuilder.<init>:()V
        //   187: ldc             "Expected "
        //   189: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   192: ldc             Lkotlinx/serialization/json/JsonObject;.class
        //   194: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //   197: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //   202: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   205: ldc             ", but had "
        //   207: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   210: aload           value$iv$iv
        //   212: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   215: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //   218: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //   223: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   226: ldc_w           " as the serialized body of "
        //   229: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   232: aload           serialName$iv$iv
        //   234: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   237: ldc_w           " at element: "
        //   240: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   243: astore          16
        //   245: istore          15
        //   247: iconst_0       
        //   248: istore          $i$a$-decodeSerializableValuePolymorphic-StreamingJsonDecoder$decodeSerializableValue$type$1
        //   250: aload_0         /* this */
        //   251: getfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //   254: getfield        kotlinx/serialization/json/internal/AbstractJsonLexer.path:Lkotlinx/serialization/json/internal/JsonPath;
        //   257: invokevirtual   kotlinx/serialization/json/internal/JsonPath.getPath:()Ljava/lang/String;
        //   260: astore          17
        //   262: iload           15
        //   264: aload           16
        //   266: aload           17
        //   268: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   271: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   274: aload           value$iv$iv
        //   276: invokevirtual   kotlinx/serialization/json/JsonElement.toString:()Ljava/lang/String;
        //   279: checkcast       Ljava/lang/CharSequence;
        //   282: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.JsonDecodingException:(ILjava/lang/String;Ljava/lang/CharSequence;)Lkotlinx/serialization/json/internal/JsonDecodingException;
        //   285: athrow         
        //   286: aload           value$iv$iv
        //   288: checkcast       Lkotlinx/serialization/json/JsonObject;
        //   291: astore          jsonTree$iv
        //   293: aload           jsonTree$iv
        //   295: aload           discriminator$iv
        //   297: invokevirtual   kotlinx/serialization/json/JsonObject.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   300: checkcast       Lkotlinx/serialization/json/JsonElement;
        //   303: dup            
        //   304: ifnull          320
        //   307: invokestatic    kotlinx/serialization/json/JsonElementKt.getJsonPrimitive:(Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;
        //   310: dup            
        //   311: ifnull          320
        //   314: invokestatic    kotlinx/serialization/json/JsonElementKt.getContentOrNull:(Lkotlinx/serialization/json/JsonPrimitive;)Ljava/lang/String;
        //   317: goto            322
        //   320: pop            
        //   321: aconst_null    
        //   322: astore          type$iv
        //   324: nop            
        //   325: aload           deserializer$iv
        //   327: checkcast       Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;
        //   330: aload           $this$decodeSerializableValuePolymorphic$iv
        //   332: checkcast       Lkotlinx/serialization/encoding/CompositeDecoder;
        //   335: aload           type$iv
        //   337: invokestatic    kotlinx/serialization/PolymorphicSerializerKt.findPolymorphicSerializer:(Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;Lkotlinx/serialization/encoding/CompositeDecoder;Ljava/lang/String;)Lkotlinx/serialization/DeserializationStrategy;
        //   340: astore          14
        //   342: goto            369
        //   345: astore          it$iv
        //   347: iconst_m1      
        //   348: aload           it$iv
        //   350: invokevirtual   kotlinx/serialization/SerializationException.getMessage:()Ljava/lang/String;
        //   353: dup            
        //   354: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   357: aload           jsonTree$iv
        //   359: invokevirtual   kotlinx/serialization/json/JsonObject.toString:()Ljava/lang/String;
        //   362: checkcast       Ljava/lang/CharSequence;
        //   365: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.JsonDecodingException:(ILjava/lang/String;Ljava/lang/CharSequence;)Lkotlinx/serialization/json/internal/JsonDecodingException;
        //   368: athrow         
        //   369: aload           14
        //   371: astore          11
        //   373: aload           11
        //   375: ldc_w           "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.decodeSerializableValuePolymorphic>"
        //   378: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   381: aload           11
        //   383: astore          actualSerializer$iv
        //   385: aload           $this$decodeSerializableValuePolymorphic$iv
        //   387: invokeinterface kotlinx/serialization/json/JsonDecoder.getJson:()Lkotlinx/serialization/json/Json;
        //   392: aload           discriminator$iv
        //   394: aload           jsonTree$iv
        //   396: aload           actualSerializer$iv
        //   398: invokestatic    kotlinx/serialization/json/internal/TreeJsonDecoderKt.readPolymorphicJson:(Lkotlinx/serialization/json/Json;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;
        //   401: areturn        
        //   402: astore_3        /* type */
        //   403: nop            
        //   404: aload_1         /* deserializer */
        //   405: checkcast       Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;
        //   408: aload_0         /* this */
        //   409: checkcast       Lkotlinx/serialization/encoding/CompositeDecoder;
        //   412: aload_3         /* type */
        //   413: invokestatic    kotlinx/serialization/PolymorphicSerializerKt.findPolymorphicSerializer:(Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;Lkotlinx/serialization/encoding/CompositeDecoder;Ljava/lang/String;)Lkotlinx/serialization/DeserializationStrategy;
        //   416: astore          6
        //   418: goto            493
        //   421: astore          it
        //   423: aload           it
        //   425: invokevirtual   kotlinx/serialization/SerializationException.getMessage:()Ljava/lang/String;
        //   428: dup            
        //   429: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   432: bipush          10
        //   434: aconst_null    
        //   435: iconst_2       
        //   436: aconst_null    
        //   437: invokestatic    kotlin/text/StringsKt.substringBefore$default:(Ljava/lang/String;CLjava/lang/String;ILjava/lang/Object;)Ljava/lang/String;
        //   440: ldc_w           "."
        //   443: checkcast       Ljava/lang/CharSequence;
        //   446: invokestatic    kotlin/text/StringsKt.removeSuffix:(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;
        //   449: astore          message
        //   451: aload           it
        //   453: invokevirtual   kotlinx/serialization/SerializationException.getMessage:()Ljava/lang/String;
        //   456: dup            
        //   457: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   460: bipush          10
        //   462: ldc_w           ""
        //   465: invokestatic    kotlin/text/StringsKt.substringAfter:(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String;
        //   468: astore          hint
        //   470: aload_0         /* this */
        //   471: getfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //   474: aload           message
        //   476: iconst_0       
        //   477: aload           hint
        //   479: iconst_2       
        //   480: aconst_null    
        //   481: invokestatic    kotlinx/serialization/json/internal/AbstractJsonLexer.fail$default:(Lkotlinx/serialization/json/internal/AbstractJsonLexer;Ljava/lang/String;ILjava/lang/String;ILjava/lang/Object;)Ljava/lang/Void;
        //   484: pop            
        //   485: new             Lkotlin/KotlinNothingValueException;
        //   488: dup            
        //   489: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //   492: athrow         
        //   493: aload           6
        //   495: astore          5
        //   497: aload           5
        //   499: ldc_w           "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.StreamingJsonDecoder.decodeSerializableValue>"
        //   502: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   505: aload           5
        //   507: astore          actualSerializer
        //   509: aload_0         /* this */
        //   510: new             Lkotlinx/serialization/json/internal/StreamingJsonDecoder$DiscriminatorHolder;
        //   513: dup            
        //   514: aload_2         /* discriminator */
        //   515: invokespecial   kotlinx/serialization/json/internal/StreamingJsonDecoder$DiscriminatorHolder.<init>:(Ljava/lang/String;)V
        //   518: putfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.discriminatorHolder:Lkotlinx/serialization/json/internal/StreamingJsonDecoder$DiscriminatorHolder;
        //   521: aload           actualSerializer
        //   523: aload_0         /* this */
        //   524: checkcast       Lkotlinx/serialization/encoding/Decoder;
        //   527: invokeinterface kotlinx/serialization/DeserializationStrategy.deserialize:(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;
        //   532: areturn        
        //   533: astore_3        /* type */
        //   534: aload_3         /* e */
        //   535: invokevirtual   kotlinx/serialization/MissingFieldException.getMessage:()Ljava/lang/String;
        //   538: dup            
        //   539: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   542: checkcast       Ljava/lang/CharSequence;
        //   545: ldc_w           "at path"
        //   548: checkcast       Ljava/lang/CharSequence;
        //   551: iconst_0       
        //   552: iconst_2       
        //   553: aconst_null    
        //   554: invokestatic    kotlin/text/StringsKt.contains$default:(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
        //   557: ifeq            562
        //   560: aload_3         /* e */
        //   561: athrow         
        //   562: new             Lkotlinx/serialization/MissingFieldException;
        //   565: dup            
        //   566: aload_3         /* e */
        //   567: invokevirtual   kotlinx/serialization/MissingFieldException.getMissingFields:()Ljava/util/List;
        //   570: new             Ljava/lang/StringBuilder;
        //   573: dup            
        //   574: invokespecial   java/lang/StringBuilder.<init>:()V
        //   577: aload_3         /* e */
        //   578: invokevirtual   kotlinx/serialization/MissingFieldException.getMessage:()Ljava/lang/String;
        //   581: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   584: ldc_w           " at path: "
        //   587: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   590: aload_0         /* this */
        //   591: getfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //   594: getfield        kotlinx/serialization/json/internal/AbstractJsonLexer.path:Lkotlinx/serialization/json/internal/JsonPath;
        //   597: invokevirtual   kotlinx/serialization/json/internal/JsonPath.getPath:()Ljava/lang/String;
        //   600: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   603: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   606: aload_3         /* e */
        //   607: checkcast       Ljava/lang/Throwable;
        //   610: invokespecial   kotlinx/serialization/MissingFieldException.<init>:(Ljava/util/List;Ljava/lang/String;Ljava/lang/Throwable;)V
        //   613: athrow         
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lkotlinx/serialization/DeserializationStrategy<+TT;>;)TT;
        //    StackMapTable: 00 0F 1B 0A FF 00 46 00 08 07 00 02 07 00 C6 07 00 DF 00 00 07 00 06 07 00 C6 01 00 00 0E FF 00 A1 00 0C 07 00 02 07 00 C6 07 00 DF 00 00 07 00 06 07 00 C6 01 07 00 DF 07 01 15 07 00 DF 01 00 00 FF 00 21 00 0E 07 00 02 07 00 C6 07 00 DF 00 00 07 00 06 07 00 C6 01 07 00 DF 07 01 15 07 00 DF 01 00 07 00 E7 00 01 07 00 FF 41 07 00 DF FF 00 16 00 0E 07 00 02 07 00 C6 07 00 DF 00 00 07 00 06 07 00 C6 01 07 00 DF 07 00 DF 07 00 DF 01 00 07 00 E7 00 01 07 00 BA FC 00 17 07 00 C6 FF 00 1F 00 08 07 00 02 07 00 C6 07 00 DF 00 00 07 00 06 07 00 C6 01 00 01 07 00 FF FF 00 00 00 03 07 00 02 07 00 C6 07 00 DF 00 01 07 00 DF FF 00 12 00 04 07 00 02 07 00 C6 07 00 DF 07 00 DF 00 01 07 00 BA FE 00 47 00 00 07 00 C6 FF 00 27 00 02 07 00 02 07 00 C6 00 01 07 00 BC FD 00 1C 00 07 00 BC
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                          
        //  -----  -----  -----  -----  ----------------------------------------------
        //  324    342    345    369    Lkotlinx/serialization/SerializationException;
        //  403    418    421    493    Lkotlinx/serialization/SerializationException;
        //  6      533    533    614    Lkotlinx/serialization/MissingFieldException;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public CompositeDecoder beginStructure(@NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        final WriteMode newMode = WriteModeKt.switchMode(this.json, descriptor);
        this.lexer.path.pushDescriptor(descriptor);
        this.lexer.consumeNextToken(newMode.begin);
        this.checkLeadingComma();
        return switch (WhenMappings.$EnumSwitchMapping$0[newMode.ordinal()]) {
            case 1,  2,  3 -> new StreamingJsonDecoder(this.json, newMode, this.lexer, descriptor, this.discriminatorHolder);
            default -> (this.mode == newMode && this.json.getConfiguration().getExplicitNulls()) ? this : new StreamingJsonDecoder(this.json, newMode, this.lexer, descriptor, this.discriminatorHolder);
        };
    }
    
    @Override
    public void endStructure(@NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (this.json.getConfiguration().getIgnoreUnknownKeys() && descriptor.getElementsCount() == 0) {
            this.skipLeftoverElements(descriptor);
        }
        if (this.lexer.tryConsumeComma() && !this.json.getConfiguration().getAllowTrailingComma()) {
            JsonExceptionsKt.invalidTrailingComma(this.lexer, "");
            throw new KotlinNothingValueException();
        }
        this.lexer.consumeNextToken(this.mode.end);
        this.lexer.path.popDescriptor();
    }
    
    private final void skipLeftoverElements(final SerialDescriptor descriptor) {
        while (this.decodeElementIndex(descriptor) != -1) {}
    }
    
    @Override
    public boolean decodeNotNullMark() {
        final JsonElementMarker elementMarker = this.elementMarker;
        return (elementMarker == null || !elementMarker.isUnmarkedNull$kotlinx_serialization_json()) && !AbstractJsonLexer.tryConsumeNull$default(this.lexer, false, 1, null);
    }
    
    @Nullable
    @Override
    public Void decodeNull() {
        return null;
    }
    
    private final void checkLeadingComma() {
        if (this.lexer.peekNextToken() == 4) {
            AbstractJsonLexer.fail$default(this.lexer, "Unexpected leading comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }
    
    @Override
    public <T> T decodeSerializableElement(@NotNull final SerialDescriptor descriptor, final int index, @NotNull final DeserializationStrategy<? extends T> deserializer, @Nullable final T previousValue) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        final boolean isMapKey = this.mode == WriteMode.MAP && (index & 0x1) == 0x0;
        if (isMapKey) {
            this.lexer.path.resetCurrentMapKey();
        }
        final Object value = super.decodeSerializableElement(descriptor, index, deserializer, previousValue);
        if (isMapKey) {
            this.lexer.path.updateCurrentMapKey(value);
        }
        return (T)value;
    }
    
    @Override
    public int decodeElementIndex(@NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        final int index = switch (WhenMappings.$EnumSwitchMapping$0[this.mode.ordinal()]) {
            case 4 -> this.decodeObjectIndex(descriptor);
            case 2 -> this.decodeMapIndex();
            default -> this.decodeListIndex();
        };
        if (this.mode != WriteMode.MAP) {
            this.lexer.path.updateDescriptorIndex(index);
        }
        return index;
    }
    
    private final int decodeMapIndex() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore_1        /* hasComma */
        //     2: aload_0         /* this */
        //     3: getfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.currentIndex:I
        //     6: iconst_2       
        //     7: irem           
        //     8: ifeq            15
        //    11: iconst_1       
        //    12: goto            16
        //    15: iconst_0       
        //    16: istore_2        /* decodingKey */
        //    17: iload_2         /* decodingKey */
        //    18: ifeq            40
        //    21: aload_0         /* this */
        //    22: getfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.currentIndex:I
        //    25: iconst_m1      
        //    26: if_icmpeq       49
        //    29: aload_0         /* this */
        //    30: getfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //    33: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonLexer.tryConsumeComma:()Z
        //    36: istore_1        /* hasComma */
        //    37: goto            49
        //    40: aload_0         /* this */
        //    41: getfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //    44: bipush          58
        //    46: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonLexer.consumeNextToken:(C)V
        //    49: aload_0         /* this */
        //    50: getfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //    53: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonLexer.canConsumeValue:()Z
        //    56: ifeq            199
        //    59: iload_2         /* decodingKey */
        //    60: ifeq            182
        //    63: aload_0         /* this */
        //    64: getfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.currentIndex:I
        //    67: iconst_m1      
        //    68: if_icmpne       134
        //    71: aload_0         /* this */
        //    72: getfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //    75: astore_3       
        //    76: iload_1         /* hasComma */
        //    77: ifne            84
        //    80: iconst_1       
        //    81: goto            85
        //    84: iconst_0       
        //    85: istore          condition$iv
        //    87: aload_3         /* $this$iv */
        //    88: getfield        kotlinx/serialization/json/internal/AbstractJsonLexer.currentPosition:I
        //    91: istore          position$iv
        //    93: iconst_0       
        //    94: istore          $i$f$require$kotlinx_serialization_json
        //    96: iload           condition$iv
        //    98: ifne            130
        //   101: aload_3         /* $this$iv */
        //   102: astore          8
        //   104: iconst_0       
        //   105: istore          $i$a$-require$kotlinx_serialization_json$default-StreamingJsonDecoder$decodeMapIndex$1
        //   107: ldc_w           "Unexpected leading comma"
        //   110: aload           8
        //   112: swap           
        //   113: iload           position$iv
        //   115: aconst_null    
        //   116: iconst_4       
        //   117: aconst_null    
        //   118: invokestatic    kotlinx/serialization/json/internal/AbstractJsonLexer.fail$default:(Lkotlinx/serialization/json/internal/AbstractJsonLexer;Ljava/lang/String;ILjava/lang/String;ILjava/lang/Object;)Ljava/lang/Void;
        //   121: pop            
        //   122: new             Lkotlin/KotlinNothingValueException;
        //   125: dup            
        //   126: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //   129: athrow         
        //   130: nop            
        //   131: goto            182
        //   134: aload_0         /* this */
        //   135: getfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //   138: astore_3        /* $this$iv */
        //   139: aload_3         /* $this$iv */
        //   140: getfield        kotlinx/serialization/json/internal/AbstractJsonLexer.currentPosition:I
        //   143: istore          position$iv
        //   145: iconst_0       
        //   146: istore          $i$f$require$kotlinx_serialization_json
        //   148: iload_1         /* hasComma */
        //   149: ifne            181
        //   152: aload_3         /* $this$iv */
        //   153: astore          8
        //   155: iconst_0       
        //   156: istore          $i$a$-require$kotlinx_serialization_json$default-StreamingJsonDecoder$decodeMapIndex$2
        //   158: ldc_w           "Expected comma after the key-value pair"
        //   161: aload           8
        //   163: swap           
        //   164: iload           position$iv
        //   166: aconst_null    
        //   167: iconst_4       
        //   168: aconst_null    
        //   169: invokestatic    kotlinx/serialization/json/internal/AbstractJsonLexer.fail$default:(Lkotlinx/serialization/json/internal/AbstractJsonLexer;Ljava/lang/String;ILjava/lang/String;ILjava/lang/Object;)Ljava/lang/Void;
        //   172: pop            
        //   173: new             Lkotlin/KotlinNothingValueException;
        //   176: dup            
        //   177: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //   180: athrow         
        //   181: nop            
        //   182: aload_0         /* this */
        //   183: aload_0         /* this */
        //   184: getfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.currentIndex:I
        //   187: iconst_1       
        //   188: iadd           
        //   189: putfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.currentIndex:I
        //   192: aload_0         /* this */
        //   193: getfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.currentIndex:I
        //   196: goto            236
        //   199: iload_1         /* hasComma */
        //   200: ifeq            235
        //   203: aload_0         /* this */
        //   204: getfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.json:Lkotlinx/serialization/json/Json;
        //   207: invokevirtual   kotlinx/serialization/json/Json.getConfiguration:()Lkotlinx/serialization/json/JsonConfiguration;
        //   210: invokevirtual   kotlinx/serialization/json/JsonConfiguration.getAllowTrailingComma:()Z
        //   213: ifne            235
        //   216: aload_0         /* this */
        //   217: getfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //   220: aconst_null    
        //   221: iconst_1       
        //   222: aconst_null    
        //   223: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.invalidTrailingComma$default:(Lkotlinx/serialization/json/internal/AbstractJsonLexer;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/Void;
        //   226: pop            
        //   227: new             Lkotlin/KotlinNothingValueException;
        //   230: dup            
        //   231: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //   234: athrow         
        //   235: iconst_m1      
        //   236: ireturn        
        //    StackMapTable: 00 0D FC 00 0F 01 40 01 FC 00 17 01 08 FC 00 22 07 00 9A 40 01 FE 00 2C 01 01 01 FF 00 03 00 03 07 00 02 01 01 00 00 FE 00 2E 07 00 9A 01 01 F8 00 00 10 23 40 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final boolean coerceInputValue(final SerialDescriptor descriptor, final int index) {
        final Json $this$tryCoerceValue$iv = this.json;
        final int $i$f$tryCoerceValue = 0;
        final boolean isOptional$iv = descriptor.isElementOptional(index);
        final SerialDescriptor elementDescriptor$iv = descriptor.getElementDescriptor(index);
        if (isOptional$iv && !elementDescriptor$iv.isNullable()) {
            final boolean it = true;
            final int n = 0;
            if (this.lexer.tryConsumeNull(it)) {
                return true;
            }
        }
        if (Intrinsics.areEqual(elementDescriptor$iv.getKind(), SerialKind.ENUM.INSTANCE)) {
            if (elementDescriptor$iv.isNullable()) {
                final boolean it = false;
                final int n = 0;
                if (this.lexer.tryConsumeNull(it)) {
                    return false;
                }
            }
            final int n2 = 0;
            final String peekString = this.lexer.peekString(this.configuration.isLenient());
            if (peekString == null) {
                return false;
            }
            final String enumValue$iv = peekString;
            final int enumIndex$iv = JsonNamesMapKt.getJsonNameIndex(elementDescriptor$iv, $this$tryCoerceValue$iv, enumValue$iv);
            final boolean coerceToNull$iv = !$this$tryCoerceValue$iv.getConfiguration().getExplicitNulls() && elementDescriptor$iv.isNullable();
            if (enumIndex$iv == -3 && (isOptional$iv || coerceToNull$iv)) {
                final int n3 = 0;
                this.lexer.consumeString();
                return true;
            }
        }
        return false;
    }
    
    private final int decodeObjectIndex(final SerialDescriptor descriptor) {
        boolean hasComma = this.lexer.tryConsumeComma();
        while (this.lexer.canConsumeValue()) {
            hasComma = false;
            final String key = this.decodeStringKey();
            this.lexer.consumeNextToken(':');
            final int index = JsonNamesMapKt.getJsonNameIndex(descriptor, this.json, key);
            boolean b;
            if (index != -3) {
                if (!this.configuration.getCoerceInputValues() || !this.coerceInputValue(descriptor, index)) {
                    final JsonElementMarker elementMarker = this.elementMarker;
                    if (elementMarker != null) {
                        elementMarker.mark$kotlinx_serialization_json(index);
                    }
                    return index;
                }
                hasComma = this.lexer.tryConsumeComma();
                b = false;
            }
            else {
                b = true;
            }
            final boolean isUnknown = b;
            if (isUnknown) {
                hasComma = this.handleUnknown(key);
            }
        }
        if (hasComma && !this.json.getConfiguration().getAllowTrailingComma()) {
            JsonExceptionsKt.invalidTrailingComma$default(this.lexer, null, 1, null);
            throw new KotlinNothingValueException();
        }
        final JsonElementMarker elementMarker2 = this.elementMarker;
        return (elementMarker2 != null) ? elementMarker2.nextUnmarkedIndex$kotlinx_serialization_json() : -1;
    }
    
    private final boolean handleUnknown(final String key) {
        if (this.configuration.getIgnoreUnknownKeys() || this.trySkip(this.discriminatorHolder, key)) {
            this.lexer.skipElement(this.configuration.isLenient());
        }
        else {
            this.lexer.failOnUnknownKey(key);
        }
        return this.lexer.tryConsumeComma();
    }
    
    private final int decodeListIndex() {
        final boolean hasComma = this.lexer.tryConsumeComma();
        int currentIndex;
        if (this.lexer.canConsumeValue()) {
            if (this.currentIndex != -1 && !hasComma) {
                AbstractJsonLexer.fail$default(this.lexer, "Expected end of the array or comma", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            ++this.currentIndex;
            currentIndex = this.currentIndex;
        }
        else {
            if (hasComma && !this.json.getConfiguration().getAllowTrailingComma()) {
                JsonExceptionsKt.invalidTrailingComma(this.lexer, "array");
                throw new KotlinNothingValueException();
            }
            currentIndex = -1;
        }
        return currentIndex;
    }
    
    @Override
    public boolean decodeBoolean() {
        return this.lexer.consumeBooleanLenient();
    }
    
    @Override
    public byte decodeByte() {
        final long value = this.lexer.consumeNumericLiteral();
        if (value != (byte)value) {
            AbstractJsonLexer.fail$default(this.lexer, "Failed to parse byte for input '" + value + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        return (byte)value;
    }
    
    @Override
    public short decodeShort() {
        final long value = this.lexer.consumeNumericLiteral();
        if (value != (short)value) {
            AbstractJsonLexer.fail$default(this.lexer, "Failed to parse short for input '" + value + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        return (short)value;
    }
    
    @Override
    public int decodeInt() {
        final long value = this.lexer.consumeNumericLiteral();
        if (value != (int)value) {
            AbstractJsonLexer.fail$default(this.lexer, "Failed to parse int for input '" + value + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        return (int)value;
    }
    
    @Override
    public long decodeLong() {
        return this.lexer.consumeNumericLiteral();
    }
    
    @Override
    public float decodeFloat() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //     4: astore_2       
        //     5: ldc_w           "float"
        //     8: astore_3        /* expectedType$iv */
        //     9: iconst_0       
        //    10: istore          $i$f$parseString
        //    12: aload_2         /* $this$parseString$iv */
        //    13: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonLexer.consumeStringLenient:()Ljava/lang/String;
        //    16: astore          input$iv
        //    18: nop            
        //    19: aload           input$iv
        //    21: astore          $this$decodeFloat_u24lambda_u246
        //    23: iconst_0       
        //    24: istore          $i$a$-parseString-StreamingJsonDecoder$decodeFloat$result$1
        //    26: aload           $this$decodeFloat_u24lambda_u246
        //    28: invokestatic    java/lang/Float.parseFloat:(Ljava/lang/String;)F
        //    31: nop            
        //    32: goto            91
        //    35: astore          e$iv
        //    37: aload_2         /* $this$parseString$iv */
        //    38: new             Ljava/lang/StringBuilder;
        //    41: dup            
        //    42: invokespecial   java/lang/StringBuilder.<init>:()V
        //    45: ldc_w           "Failed to parse type '"
        //    48: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    51: aload_3         /* expectedType$iv */
        //    52: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    55: ldc_w           "' for input '"
        //    58: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    61: aload           input$iv
        //    63: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    66: bipush          39
        //    68: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    71: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    74: iconst_0       
        //    75: aconst_null    
        //    76: bipush          6
        //    78: aconst_null    
        //    79: invokestatic    kotlinx/serialization/json/internal/AbstractJsonLexer.fail$default:(Lkotlinx/serialization/json/internal/AbstractJsonLexer;Ljava/lang/String;ILjava/lang/String;ILjava/lang/Object;)Ljava/lang/Void;
        //    82: pop            
        //    83: new             Lkotlin/KotlinNothingValueException;
        //    86: dup            
        //    87: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //    90: athrow         
        //    91: fstore_1        /* result */
        //    92: aload_0         /* this */
        //    93: getfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.json:Lkotlinx/serialization/json/Json;
        //    96: invokevirtual   kotlinx/serialization/json/Json.getConfiguration:()Lkotlinx/serialization/json/JsonConfiguration;
        //    99: invokevirtual   kotlinx/serialization/json/JsonConfiguration.getAllowSpecialFloatingPointValues:()Z
        //   102: istore_2        /* specialFp */
        //   103: iload_2         /* specialFp */
        //   104: ifne            131
        //   107: fload_1         /* result */
        //   108: fstore_3       
        //   109: fload_3        
        //   110: invokestatic    java/lang/Float.isInfinite:(F)Z
        //   113: ifne            127
        //   116: fload_3        
        //   117: invokestatic    java/lang/Float.isNaN:(F)Z
        //   120: ifne            127
        //   123: iconst_1       
        //   124: goto            128
        //   127: iconst_0       
        //   128: ifeq            133
        //   131: fload_1         /* result */
        //   132: freturn        
        //   133: aload_0         /* this */
        //   134: getfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //   137: fload_1         /* result */
        //   138: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   141: checkcast       Ljava/lang/Number;
        //   144: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.throwInvalidFloatingPointDecoded:(Lkotlinx/serialization/json/internal/AbstractJsonLexer;Ljava/lang/Number;)Ljava/lang/Void;
        //   147: pop            
        //   148: new             Lkotlin/KotlinNothingValueException;
        //   151: dup            
        //   152: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //   155: athrow         
        //    StackMapTable: 00 06 FF 00 23 00 06 07 00 02 00 07 00 9A 07 00 DF 01 07 00 DF 00 01 07 02 67 FF 00 37 00 08 07 00 02 00 07 00 9A 07 00 DF 01 07 00 DF 07 00 DF 01 00 01 02 FF 00 23 00 08 07 00 02 02 01 02 01 07 00 DF 07 00 DF 01 00 00 40 01 FF 00 02 00 08 07 00 02 02 01 00 01 07 00 DF 07 00 DF 01 00 00 FF 00 01 00 08 07 00 02 02 01 02 01 07 00 DF 07 00 DF 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  18     35     35     91     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public double decodeDouble() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //     4: astore_3       
        //     5: ldc_w           "double"
        //     8: astore          expectedType$iv
        //    10: iconst_0       
        //    11: istore          $i$f$parseString
        //    13: aload_3         /* $this$parseString$iv */
        //    14: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonLexer.consumeStringLenient:()Ljava/lang/String;
        //    17: astore          input$iv
        //    19: nop            
        //    20: aload           input$iv
        //    22: astore          $this$decodeDouble_u24lambda_u247
        //    24: iconst_0       
        //    25: istore          $i$a$-parseString-StreamingJsonDecoder$decodeDouble$result$1
        //    27: aload           $this$decodeDouble_u24lambda_u247
        //    29: invokestatic    java/lang/Double.parseDouble:(Ljava/lang/String;)D
        //    32: nop            
        //    33: goto            93
        //    36: astore          e$iv
        //    38: aload_3         /* $this$parseString$iv */
        //    39: new             Ljava/lang/StringBuilder;
        //    42: dup            
        //    43: invokespecial   java/lang/StringBuilder.<init>:()V
        //    46: ldc_w           "Failed to parse type '"
        //    49: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    52: aload           expectedType$iv
        //    54: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    57: ldc_w           "' for input '"
        //    60: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    63: aload           input$iv
        //    65: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    68: bipush          39
        //    70: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    73: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    76: iconst_0       
        //    77: aconst_null    
        //    78: bipush          6
        //    80: aconst_null    
        //    81: invokestatic    kotlinx/serialization/json/internal/AbstractJsonLexer.fail$default:(Lkotlinx/serialization/json/internal/AbstractJsonLexer;Ljava/lang/String;ILjava/lang/String;ILjava/lang/Object;)Ljava/lang/Void;
        //    84: pop            
        //    85: new             Lkotlin/KotlinNothingValueException;
        //    88: dup            
        //    89: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //    92: athrow         
        //    93: dstore_1        /* result */
        //    94: aload_0         /* this */
        //    95: getfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.json:Lkotlinx/serialization/json/Json;
        //    98: invokevirtual   kotlinx/serialization/json/Json.getConfiguration:()Lkotlinx/serialization/json/JsonConfiguration;
        //   101: invokevirtual   kotlinx/serialization/json/JsonConfiguration.getAllowSpecialFloatingPointValues:()Z
        //   104: istore_3        /* specialFp */
        //   105: iload_3         /* specialFp */
        //   106: ifne            136
        //   109: dload_1         /* result */
        //   110: dstore          4
        //   112: dload           4
        //   114: invokestatic    java/lang/Double.isInfinite:(D)Z
        //   117: ifne            132
        //   120: dload           4
        //   122: invokestatic    java/lang/Double.isNaN:(D)Z
        //   125: ifne            132
        //   128: iconst_1       
        //   129: goto            133
        //   132: iconst_0       
        //   133: ifeq            138
        //   136: dload_1         /* result */
        //   137: dreturn        
        //   138: aload_0         /* this */
        //   139: getfield        kotlinx/serialization/json/internal/StreamingJsonDecoder.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //   142: dload_1         /* result */
        //   143: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   146: checkcast       Ljava/lang/Number;
        //   149: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.throwInvalidFloatingPointDecoded:(Lkotlinx/serialization/json/internal/AbstractJsonLexer;Ljava/lang/Number;)Ljava/lang/Void;
        //   152: pop            
        //   153: new             Lkotlin/KotlinNothingValueException;
        //   156: dup            
        //   157: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //   160: athrow         
        //    StackMapTable: 00 06 FF 00 24 00 07 07 00 02 00 00 07 00 9A 07 00 DF 01 07 00 DF 00 01 07 02 67 FF 00 38 00 09 07 00 02 00 00 07 00 9A 07 00 DF 01 07 00 DF 07 00 DF 01 00 01 03 FF 00 26 00 07 07 00 02 03 01 03 07 00 DF 07 00 DF 01 00 00 40 01 FF 00 02 00 08 07 00 02 03 01 00 00 07 00 DF 07 00 DF 01 00 00 FF 00 01 00 07 07 00 02 03 01 03 07 00 DF 07 00 DF 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  19     36     36     93     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public char decodeChar() {
        final String string = this.lexer.consumeStringLenient();
        if (string.length() != 1) {
            AbstractJsonLexer.fail$default(this.lexer, "Expected single char, but got '" + string + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        return string.charAt(0);
    }
    
    private final String decodeStringKey() {
        return this.configuration.isLenient() ? this.lexer.consumeStringLenientNotNull() : this.lexer.consumeKeyString();
    }
    
    @NotNull
    @Override
    public String decodeString() {
        return this.configuration.isLenient() ? this.lexer.consumeStringLenientNotNull() : this.lexer.consumeString();
    }
    
    @Override
    public void decodeStringChunked(@NotNull final Function1<? super String, Unit> consumeChunk) {
        Intrinsics.checkNotNullParameter(consumeChunk, "consumeChunk");
        this.lexer.consumeStringChunked(this.configuration.isLenient(), consumeChunk);
    }
    
    @NotNull
    @Override
    public Decoder decodeInline(@NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return StreamingJsonEncoderKt.isUnsignedNumber(descriptor) ? new JsonDecoderForUnsignedTypes(this.lexer, this.json) : super.decodeInline(descriptor);
    }
    
    @Override
    public int decodeEnum(@NotNull final SerialDescriptor enumDescriptor) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        return JsonNamesMapKt.getJsonNameIndexOrThrow(enumDescriptor, this.json, this.decodeString(), " at path " + this.lexer.path.getPath());
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006" }, d2 = { "Lkotlinx/serialization/json/internal/StreamingJsonDecoder$DiscriminatorHolder;", "", "discriminatorToSkip", "", "<init>", "(Ljava/lang/String;)V", "kotlinx-serialization-json" })
    public static final class DiscriminatorHolder
    {
        @JvmField
        @Nullable
        public String discriminatorToSkip;
        
        public DiscriminatorHolder(@Nullable final String discriminatorToSkip) {
            this.discriminatorToSkip = discriminatorToSkip;
        }
    }
}
