// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import kotlin.jvm.functions.Function2;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonElementSerializer;
import kotlinx.serialization.SerializationStrategy;
import kotlin.KotlinNothingValueException;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonElement;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.modules.SerializersModule;
import org.jetbrains.annotations.Nullable;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import kotlinx.serialization.json.JsonEncoder;
import kotlinx.serialization.encoding.AbstractEncoder;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\f\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fB1\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n¢\u0006\u0004\b\u000b\u0010\u000fJ\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0016J\u0018\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0016J)\u0010'\u001a\u00020\u001f\"\u0004\b\u0000\u0010(2\f\u0010)\u001a\b\u0012\u0004\u0012\u0002H(0*2\u0006\u0010+\u001a\u0002H(H\u0016¢\u0006\u0002\u0010,J\u0018\u0010-\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020\u001cH\u0002J\u0010\u00100\u001a\u0002012\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u00102\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020$H\u0016J\u0018\u00103\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0016J?\u00104\u001a\u00020\u001f\"\b\b\u0000\u0010(*\u0002052\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\f\u0010)\u001a\b\u0012\u0004\u0012\u0002H(0*2\b\u0010+\u001a\u0004\u0018\u0001H(H\u0016¢\u0006\u0002\u00106J\u0010\u00107\u001a\u0002082\u0006\u0010#\u001a\u00020$H\u0016JR\u00109\u001a\u0002H(\"\n\b\u0000\u0010(\u0018\u0001*\u00020\u000426\u0010:\u001a2\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(>\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u0002H(0;H\u0082\b¢\u0006\u0002\u0010?J\b\u0010@\u001a\u00020\u001fH\u0016J\u0010\u0010A\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020\u001aH\u0016J\u0010\u0010B\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020CH\u0016J\u0010\u0010D\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020EH\u0016J\u0010\u0010F\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020&H\u0016J\u0010\u0010G\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020HH\u0016J\u0010\u0010I\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020JH\u0016J\u0010\u0010K\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020LH\u0016J\u0010\u0010M\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020NH\u0016J\u0010\u0010O\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020\u001cH\u0016J\u0018\u0010P\u001a\u00020\u001f2\u0006\u0010Q\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006R" }, d2 = { "Lkotlinx/serialization/json/internal/StreamingJsonEncoder;", "Lkotlinx/serialization/json/JsonEncoder;", "Lkotlinx/serialization/encoding/AbstractEncoder;", "composer", "Lkotlinx/serialization/json/internal/Composer;", "json", "Lkotlinx/serialization/json/Json;", "mode", "Lkotlinx/serialization/json/internal/WriteMode;", "modeReuseCache", "", "<init>", "(Lkotlinx/serialization/json/internal/Composer;Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/internal/WriteMode;[Lkotlinx/serialization/json/JsonEncoder;)V", "output", "Lkotlinx/serialization/json/internal/InternalJsonWriter;", "(Lkotlinx/serialization/json/internal/InternalJsonWriter;Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/internal/WriteMode;[Lkotlinx/serialization/json/JsonEncoder;)V", "getJson", "()Lkotlinx/serialization/json/Json;", "[Lkotlinx/serialization/json/JsonEncoder;", "serializersModule", "Lkotlinx/serialization/modules/SerializersModule;", "getSerializersModule", "()Lkotlinx/serialization/modules/SerializersModule;", "configuration", "Lkotlinx/serialization/json/JsonConfiguration;", "forceQuoting", "", "polymorphicDiscriminator", "", "polymorphicSerialName", "encodeJsonElement", "", "element", "Lkotlinx/serialization/json/JsonElement;", "shouldEncodeElementDefault", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "index", "", "encodeSerializableValue", "T", "serializer", "Lkotlinx/serialization/SerializationStrategy;", "value", "(Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)V", "encodeTypeInfo", "discriminator", "serialName", "beginStructure", "Lkotlinx/serialization/encoding/CompositeEncoder;", "endStructure", "encodeElement", "encodeNullableSerializableElement", "", "(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)V", "encodeInline", "Lkotlinx/serialization/encoding/Encoder;", "composerAs", "composerCreator", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "writer", "(Lkotlin/jvm/functions/Function2;)Lkotlinx/serialization/json/internal/Composer;", "encodeNull", "encodeBoolean", "encodeByte", "", "encodeShort", "", "encodeInt", "encodeLong", "", "encodeFloat", "", "encodeDouble", "", "encodeChar", "", "encodeString", "encodeEnum", "enumDescriptor", "kotlinx-serialization-json" })
@SourceDebugExtension({ "SMAP\nStreamingJsonEncoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StreamingJsonEncoder.kt\nkotlinx/serialization/json/internal/StreamingJsonEncoder\n+ 2 Polymorphic.kt\nkotlinx/serialization/json/internal/PolymorphicKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,232:1\n178#1,2:259\n178#1,2:261\n21#2,12:233\n35#2,13:246\n1#3:245\n1#3:263\n*S KotlinDebug\n*F\n+ 1 StreamingJsonEncoder.kt\nkotlinx/serialization/json/internal/StreamingJsonEncoder\n*L\n168#1:259,2\n169#1:261,2\n68#1:233,12\n68#1:246,13\n68#1:245\n*E\n" })
public final class StreamingJsonEncoder extends AbstractEncoder implements JsonEncoder
{
    @NotNull
    private final Composer composer;
    @NotNull
    private final Json json;
    @NotNull
    private final WriteMode mode;
    @Nullable
    private final JsonEncoder[] modeReuseCache;
    @NotNull
    private final SerializersModule serializersModule;
    @NotNull
    private final JsonConfiguration configuration;
    private boolean forceQuoting;
    @Nullable
    private String polymorphicDiscriminator;
    @Nullable
    private String polymorphicSerialName;
    
    public StreamingJsonEncoder(@NotNull final Composer composer, @NotNull final Json json, @NotNull final WriteMode mode, @Nullable final JsonEncoder[] modeReuseCache) {
        Intrinsics.checkNotNullParameter(composer, "composer");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.composer = composer;
        this.json = json;
        this.mode = mode;
        this.modeReuseCache = modeReuseCache;
        this.serializersModule = this.getJson().getSerializersModule();
        this.configuration = this.getJson().getConfiguration();
        final int i = this.mode.ordinal();
        if (this.modeReuseCache != null && (this.modeReuseCache[i] != null || this.modeReuseCache[i] != this)) {
            this.modeReuseCache[i] = this;
        }
    }
    
    @NotNull
    @Override
    public Json getJson() {
        return this.json;
    }
    
    public StreamingJsonEncoder(@NotNull final InternalJsonWriter output, @NotNull final Json json, @NotNull final WriteMode mode, @NotNull final JsonEncoder[] modeReuseCache) {
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(modeReuseCache, "modeReuseCache");
        this(ComposersKt.Composer(output, json), json, mode, modeReuseCache);
    }
    
    @NotNull
    @Override
    public SerializersModule getSerializersModule() {
        return this.serializersModule;
    }
    
    @Override
    public void encodeJsonElement(@NotNull final JsonElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        if (this.polymorphicDiscriminator != null && !(element instanceof JsonObject)) {
            PolymorphicKt.throwJsonElementPolymorphicException(this.polymorphicSerialName, element);
            throw new KotlinNothingValueException();
        }
        this.encodeSerializableValue(JsonElementSerializer.INSTANCE, element);
    }
    
    @Override
    public boolean shouldEncodeElementDefault(@NotNull final SerialDescriptor descriptor, final int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.configuration.getEncodeDefaults();
    }
    
    @Override
    public <T> void encodeSerializableValue(@NotNull final SerializationStrategy<? super T> serializer, final T value) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "serializer"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: checkcast       Lkotlinx/serialization/json/JsonEncoder;
        //    10: astore_3        /* $this$encodePolymorphically$iv */
        //    11: iconst_0       
        //    12: istore          $i$f$encodePolymorphically
        //    14: aload_3         /* $this$encodePolymorphically$iv */
        //    15: invokeinterface kotlinx/serialization/json/JsonEncoder.getJson:()Lkotlinx/serialization/json/Json;
        //    20: invokevirtual   kotlinx/serialization/json/Json.getConfiguration:()Lkotlinx/serialization/json/JsonConfiguration;
        //    23: invokevirtual   kotlinx/serialization/json/JsonConfiguration.getUseArrayPolymorphism:()Z
        //    26: ifeq            43
        //    29: aload_1         /* serializer */
        //    30: aload_3         /* $this$encodePolymorphically$iv */
        //    31: checkcast       Lkotlinx/serialization/encoding/Encoder;
        //    34: aload_2         /* value */
        //    35: invokeinterface kotlinx/serialization/SerializationStrategy.serialize:(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V
        //    40: goto            391
        //    43: aload_1         /* serializer */
        //    44: instanceof      Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;
        //    47: istore          isPolymorphicSerializer$iv
        //    49: iload           isPolymorphicSerializer$iv
        //    51: ifeq            80
        //    54: aload_3         /* $this$encodePolymorphically$iv */
        //    55: invokeinterface kotlinx/serialization/json/JsonEncoder.getJson:()Lkotlinx/serialization/json/Json;
        //    60: invokevirtual   kotlinx/serialization/json/Json.getConfiguration:()Lkotlinx/serialization/json/JsonConfiguration;
        //    63: invokevirtual   kotlinx/serialization/json/JsonConfiguration.getClassDiscriminatorMode:()Lkotlinx/serialization/json/ClassDiscriminatorMode;
        //    66: getstatic       kotlinx/serialization/json/ClassDiscriminatorMode.NONE:Lkotlinx/serialization/json/ClassDiscriminatorMode;
        //    69: if_acmpeq       76
        //    72: iconst_1       
        //    73: goto            186
        //    76: iconst_0       
        //    77: goto            186
        //    80: aload_3         /* $this$encodePolymorphically$iv */
        //    81: invokeinterface kotlinx/serialization/json/JsonEncoder.getJson:()Lkotlinx/serialization/json/Json;
        //    86: invokevirtual   kotlinx/serialization/json/Json.getConfiguration:()Lkotlinx/serialization/json/JsonConfiguration;
        //    89: invokevirtual   kotlinx/serialization/json/JsonConfiguration.getClassDiscriminatorMode:()Lkotlinx/serialization/json/ClassDiscriminatorMode;
        //    92: getstatic       kotlinx/serialization/json/internal/PolymorphicKt$WhenMappings.$EnumSwitchMapping$0:[I
        //    95: swap           
        //    96: invokevirtual   kotlinx/serialization/json/ClassDiscriminatorMode.ordinal:()I
        //    99: iaload         
        //   100: tableswitch {
        //                2: 128
        //                3: 128
        //                4: 132
        //          default: 178
        //        }
        //   128: iconst_0       
        //   129: goto            186
        //   132: aload_1         /* serializer */
        //   133: invokeinterface kotlinx/serialization/SerializationStrategy.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   138: invokeinterface kotlinx/serialization/descriptors/SerialDescriptor.getKind:()Lkotlinx/serialization/descriptors/SerialKind;
        //   143: astore          it$iv
        //   145: iconst_0       
        //   146: istore          $i$a$-let-PolymorphicKt$encodePolymorphically$needDiscriminator$1$iv
        //   148: aload           it$iv
        //   150: getstatic       kotlinx/serialization/descriptors/StructureKind$CLASS.INSTANCE:Lkotlinx/serialization/descriptors/StructureKind$CLASS;
        //   153: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   156: ifne            170
        //   159: aload           it$iv
        //   161: getstatic       kotlinx/serialization/descriptors/StructureKind$OBJECT.INSTANCE:Lkotlinx/serialization/descriptors/StructureKind$OBJECT;
        //   164: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   167: ifeq            174
        //   170: iconst_1       
        //   171: goto            175
        //   174: iconst_0       
        //   175: goto            186
        //   178: new             Lkotlin/NoWhenBranchMatchedException;
        //   181: dup            
        //   182: invokespecial   kotlin/NoWhenBranchMatchedException.<init>:()V
        //   185: athrow         
        //   186: istore          needDiscriminator$iv
        //   188: iload           needDiscriminator$iv
        //   190: ifeq            211
        //   193: aload_1         /* serializer */
        //   194: invokeinterface kotlinx/serialization/SerializationStrategy.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   199: aload_3         /* $this$encodePolymorphically$iv */
        //   200: invokeinterface kotlinx/serialization/json/JsonEncoder.getJson:()Lkotlinx/serialization/json/Json;
        //   205: invokestatic    kotlinx/serialization/json/internal/PolymorphicKt.classDiscriminator:(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/json/Json;)Ljava/lang/String;
        //   208: goto            212
        //   211: aconst_null    
        //   212: astore          baseClassDiscriminator$iv
        //   214: iload           isPolymorphicSerializer$iv
        //   216: ifeq            335
        //   219: aload_1         /* serializer */
        //   220: checkcast       Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;
        //   223: astore          casted$iv
        //   225: aload_2         /* value */
        //   226: dup            
        //   227: ifnonnull       281
        //   230: pop            
        //   231: iconst_0       
        //   232: istore          $i$a$-requireNotNull-PolymorphicKt$encodePolymorphically$actualSerializer$1$iv
        //   234: new             Ljava/lang/StringBuilder;
        //   237: dup            
        //   238: invokespecial   java/lang/StringBuilder.<init>:()V
        //   241: ldc_w           "Value for serializer "
        //   244: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   247: aload_1         /* serializer */
        //   248: checkcast       Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;
        //   251: invokevirtual   kotlinx/serialization/internal/AbstractPolymorphicSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   254: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   257: ldc_w           " should always be non-null. Please report issue to the kotlinx.serialization tracker."
        //   260: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   263: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   266: astore          null
        //   268: new             Ljava/lang/IllegalArgumentException;
        //   271: dup            
        //   272: aload           6
        //   274: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   277: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   280: athrow         
        //   281: pop            
        //   282: aload           casted$iv
        //   284: aload_3         /* $this$encodePolymorphically$iv */
        //   285: checkcast       Lkotlinx/serialization/encoding/Encoder;
        //   288: aload_2         /* value */
        //   289: invokestatic    kotlinx/serialization/PolymorphicSerializerKt.findPolymorphicSerializer:(Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)Lkotlinx/serialization/SerializationStrategy;
        //   292: astore          actual$iv
        //   294: aload           baseClassDiscriminator$iv
        //   296: ifnull          307
        //   299: aload_1         /* serializer */
        //   300: aload           actual$iv
        //   302: aload           baseClassDiscriminator$iv
        //   304: invokestatic    kotlinx/serialization/json/internal/PolymorphicKt.access$validateIfSealed:(Lkotlinx/serialization/SerializationStrategy;Lkotlinx/serialization/SerializationStrategy;Ljava/lang/String;)V
        //   307: aload           actual$iv
        //   309: invokeinterface kotlinx/serialization/SerializationStrategy.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   314: invokeinterface kotlinx/serialization/descriptors/SerialDescriptor.getKind:()Lkotlinx/serialization/descriptors/SerialKind;
        //   319: invokestatic    kotlinx/serialization/json/internal/PolymorphicKt.checkKind:(Lkotlinx/serialization/descriptors/SerialKind;)V
        //   322: aload           actual$iv
        //   324: ldc_w           "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.encodePolymorphically>"
        //   327: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   330: aload           actual$iv
        //   332: goto            336
        //   335: aload_1         /* serializer */
        //   336: astore          actualSerializer$iv
        //   338: aload           baseClassDiscriminator$iv
        //   340: ifnull          378
        //   343: aload           baseClassDiscriminator$iv
        //   345: aload           actualSerializer$iv
        //   347: invokeinterface kotlinx/serialization/SerializationStrategy.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   352: invokeinterface kotlinx/serialization/descriptors/SerialDescriptor.getSerialName:()Ljava/lang/String;
        //   357: astore          12
        //   359: astore          discriminatorName
        //   361: iconst_0       
        //   362: istore          $i$a$-encodePolymorphically-StreamingJsonEncoder$encodeSerializableValue$1
        //   364: aload_0         /* this */
        //   365: aload           discriminatorName
        //   367: putfield        kotlinx/serialization/json/internal/StreamingJsonEncoder.polymorphicDiscriminator:Ljava/lang/String;
        //   370: aload_0         /* this */
        //   371: aload           serialName
        //   373: putfield        kotlinx/serialization/json/internal/StreamingJsonEncoder.polymorphicSerialName:Ljava/lang/String;
        //   376: nop            
        //   377: nop            
        //   378: aload           actualSerializer$iv
        //   380: aload_3         /* $this$encodePolymorphically$iv */
        //   381: checkcast       Lkotlinx/serialization/encoding/Encoder;
        //   384: aload_2         /* value */
        //   385: invokeinterface kotlinx/serialization/SerializationStrategy.serialize:(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V
        //   390: nop            
        //   391: return         
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lkotlinx/serialization/SerializationStrategy<-TT;>;TT;)V
        //    StackMapTable: 00 12 FD 00 2B 07 00 06 01 FC 00 20 01 03 2F 03 FD 00 25 07 00 F7 01 03 40 01 F9 00 02 47 01 FE 00 18 00 00 01 40 07 01 00 FF 00 44 00 0B 07 00 02 07 00 B4 07 01 17 07 00 06 01 01 00 00 01 07 01 00 07 00 CC 00 01 07 01 17 FF 00 19 00 0B 07 00 02 07 00 B4 07 01 17 07 00 06 01 01 07 00 B4 00 01 07 01 00 07 00 CC 00 00 FF 00 1B 00 0A 07 00 02 07 00 B4 07 01 17 07 00 06 01 01 00 00 01 07 01 00 00 00 40 07 00 B4 FD 00 29 00 07 00 B4 FF 00 0C 00 05 07 00 02 07 00 B4 07 01 17 07 00 06 01 00 00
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
    
    private final void encodeTypeInfo(final String discriminator, final String serialName) {
        this.composer.nextItem();
        this.encodeString(discriminator);
        this.composer.print(':');
        this.composer.space();
        this.encodeString(serialName);
    }
    
    @NotNull
    @Override
    public CompositeEncoder beginStructure(@NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        final WriteMode newMode = WriteModeKt.switchMode(this.getJson(), descriptor);
        if (newMode.begin != '\0') {
            this.composer.print(newMode.begin);
            this.composer.indent();
        }
        final String discriminator = this.polymorphicDiscriminator;
        if (discriminator != null) {
            final String discriminator2 = discriminator;
            String serialName;
            if ((serialName = this.polymorphicSerialName) == null) {
                serialName = descriptor.getSerialName();
            }
            this.encodeTypeInfo(discriminator2, serialName);
            this.polymorphicDiscriminator = null;
            this.polymorphicSerialName = null;
        }
        if (this.mode == newMode) {
            return this;
        }
        final JsonEncoder[] modeReuseCache = this.modeReuseCache;
        if (modeReuseCache != null) {
            final JsonEncoder jsonEncoder = modeReuseCache[newMode.ordinal()];
            if (jsonEncoder != null) {
                return jsonEncoder;
            }
        }
        return new StreamingJsonEncoder(this.composer, this.getJson(), newMode, this.modeReuseCache);
    }
    
    @Override
    public void endStructure(@NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (this.mode.end != '\0') {
            this.composer.unIndent();
            this.composer.nextItemIfNotFirst();
            this.composer.print(this.mode.end);
        }
    }
    
    @Override
    public boolean encodeElement(@NotNull final SerialDescriptor descriptor, final int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        switch (WhenMappings.$EnumSwitchMapping$0[this.mode.ordinal()]) {
            case 1: {
                if (!this.composer.getWritingFirst()) {
                    this.composer.print(',');
                }
                this.composer.nextItem();
                break;
            }
            case 2: {
                if (!this.composer.getWritingFirst()) {
                    boolean forceQuoting;
                    if (index % 2 == 0) {
                        this.composer.print(',');
                        this.composer.nextItem();
                        forceQuoting = true;
                    }
                    else {
                        this.composer.print(':');
                        this.composer.space();
                        forceQuoting = false;
                    }
                    this.forceQuoting = forceQuoting;
                    break;
                }
                this.forceQuoting = true;
                this.composer.nextItem();
                break;
            }
            case 3: {
                if (index == 0) {
                    this.forceQuoting = true;
                }
                if (index == 1) {
                    this.composer.print(',');
                    this.composer.space();
                    this.forceQuoting = false;
                    break;
                }
                break;
            }
            default: {
                if (!this.composer.getWritingFirst()) {
                    this.composer.print(',');
                }
                this.composer.nextItem();
                this.encodeString(JsonNamesMapKt.getJsonElementName(descriptor, this.getJson(), index));
                this.composer.print(':');
                this.composer.space();
                break;
            }
        }
        return true;
    }
    
    @Override
    public <T> void encodeNullableSerializableElement(@NotNull final SerialDescriptor descriptor, final int index, @NotNull final SerializationStrategy<? super T> serializer, @Nullable final T value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (value != null || this.configuration.getExplicitNulls()) {
            super.encodeNullableSerializableElement(descriptor, index, serializer, value);
        }
    }
    
    @NotNull
    @Override
    public Encoder encodeInline(@NotNull final SerialDescriptor descriptor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "descriptor"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: nop            
        //     7: aload_1         /* descriptor */
        //     8: invokestatic    kotlinx/serialization/json/internal/StreamingJsonEncoderKt.isUnsignedNumber:(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z
        //    11: ifeq            106
        //    14: aload_0         /* this */
        //    15: astore_2        /* this_$iv */
        //    16: iconst_0       
        //    17: istore_3        /* $i$f$composerAs */
        //    18: aload_2         /* this_$iv */
        //    19: getfield        kotlinx/serialization/json/internal/StreamingJsonEncoder.composer:Lkotlinx/serialization/json/internal/Composer;
        //    22: instanceof      Lkotlinx/serialization/json/internal/ComposerForUnsignedNumbers;
        //    25: ifeq            35
        //    28: aload_2         /* this_$iv */
        //    29: getfield        kotlinx/serialization/json/internal/StreamingJsonEncoder.composer:Lkotlinx/serialization/json/internal/Composer;
        //    32: goto            67
        //    35: aload_2         /* this_$iv */
        //    36: getfield        kotlinx/serialization/json/internal/StreamingJsonEncoder.composer:Lkotlinx/serialization/json/internal/Composer;
        //    39: getfield        kotlinx/serialization/json/internal/Composer.writer:Lkotlinx/serialization/json/internal/InternalJsonWriter;
        //    42: aload_2         /* this_$iv */
        //    43: getfield        kotlinx/serialization/json/internal/StreamingJsonEncoder.forceQuoting:Z
        //    46: istore          4
        //    48: astore          p0
        //    50: iconst_0       
        //    51: istore          $i$a$-composerAs-StreamingJsonEncoder$encodeInline$1
        //    53: new             Lkotlinx/serialization/json/internal/ComposerForUnsignedNumbers;
        //    56: dup            
        //    57: aload           p0
        //    59: iload           p1
        //    61: invokespecial   kotlinx/serialization/json/internal/ComposerForUnsignedNumbers.<init>:(Lkotlinx/serialization/json/internal/InternalJsonWriter;Z)V
        //    64: checkcast       Lkotlinx/serialization/json/internal/Composer;
        //    67: nop            
        //    68: aload_0         /* this */
        //    69: invokevirtual   kotlinx/serialization/json/internal/StreamingJsonEncoder.getJson:()Lkotlinx/serialization/json/Json;
        //    72: aload_0         /* this */
        //    73: getfield        kotlinx/serialization/json/internal/StreamingJsonEncoder.mode:Lkotlinx/serialization/json/internal/WriteMode;
        //    76: aconst_null    
        //    77: astore          7
        //    79: astore          8
        //    81: astore          9
        //    83: astore          10
        //    85: new             Lkotlinx/serialization/json/internal/StreamingJsonEncoder;
        //    88: dup            
        //    89: aload           10
        //    91: aload           9
        //    93: aload           8
        //    95: aload           7
        //    97: invokespecial   kotlinx/serialization/json/internal/StreamingJsonEncoder.<init>:(Lkotlinx/serialization/json/internal/Composer;Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/internal/WriteMode;[Lkotlinx/serialization/json/JsonEncoder;)V
        //   100: checkcast       Lkotlinx/serialization/encoding/Encoder;
        //   103: goto            244
        //   106: aload_1         /* descriptor */
        //   107: invokestatic    kotlinx/serialization/json/internal/StreamingJsonEncoderKt.isUnquotedLiteral:(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z
        //   110: ifeq            205
        //   113: aload_0         /* this */
        //   114: astore_2        /* this_$iv */
        //   115: iconst_0       
        //   116: istore_3        /* $i$f$composerAs */
        //   117: aload_2         /* this_$iv */
        //   118: getfield        kotlinx/serialization/json/internal/StreamingJsonEncoder.composer:Lkotlinx/serialization/json/internal/Composer;
        //   121: instanceof      Lkotlinx/serialization/json/internal/ComposerForUnquotedLiterals;
        //   124: ifeq            134
        //   127: aload_2         /* this_$iv */
        //   128: getfield        kotlinx/serialization/json/internal/StreamingJsonEncoder.composer:Lkotlinx/serialization/json/internal/Composer;
        //   131: goto            166
        //   134: aload_2         /* this_$iv */
        //   135: getfield        kotlinx/serialization/json/internal/StreamingJsonEncoder.composer:Lkotlinx/serialization/json/internal/Composer;
        //   138: getfield        kotlinx/serialization/json/internal/Composer.writer:Lkotlinx/serialization/json/internal/InternalJsonWriter;
        //   141: aload_2         /* this_$iv */
        //   142: getfield        kotlinx/serialization/json/internal/StreamingJsonEncoder.forceQuoting:Z
        //   145: istore          4
        //   147: astore          p0
        //   149: iconst_0       
        //   150: istore          $i$a$-composerAs-StreamingJsonEncoder$encodeInline$2
        //   152: new             Lkotlinx/serialization/json/internal/ComposerForUnquotedLiterals;
        //   155: dup            
        //   156: aload           p0
        //   158: iload           p1
        //   160: invokespecial   kotlinx/serialization/json/internal/ComposerForUnquotedLiterals.<init>:(Lkotlinx/serialization/json/internal/InternalJsonWriter;Z)V
        //   163: checkcast       Lkotlinx/serialization/json/internal/Composer;
        //   166: nop            
        //   167: aload_0         /* this */
        //   168: invokevirtual   kotlinx/serialization/json/internal/StreamingJsonEncoder.getJson:()Lkotlinx/serialization/json/Json;
        //   171: aload_0         /* this */
        //   172: getfield        kotlinx/serialization/json/internal/StreamingJsonEncoder.mode:Lkotlinx/serialization/json/internal/WriteMode;
        //   175: aconst_null    
        //   176: astore          11
        //   178: astore          12
        //   180: astore          13
        //   182: astore          14
        //   184: new             Lkotlinx/serialization/json/internal/StreamingJsonEncoder;
        //   187: dup            
        //   188: aload           14
        //   190: aload           13
        //   192: aload           12
        //   194: aload           11
        //   196: invokespecial   kotlinx/serialization/json/internal/StreamingJsonEncoder.<init>:(Lkotlinx/serialization/json/internal/Composer;Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/internal/WriteMode;[Lkotlinx/serialization/json/JsonEncoder;)V
        //   199: checkcast       Lkotlinx/serialization/encoding/Encoder;
        //   202: goto            244
        //   205: aload_0         /* this */
        //   206: getfield        kotlinx/serialization/json/internal/StreamingJsonEncoder.polymorphicDiscriminator:Ljava/lang/String;
        //   209: ifnull          239
        //   212: aload_0         /* this */
        //   213: astore_2       
        //   214: aload_2        
        //   215: checkcast       Lkotlinx/serialization/json/internal/StreamingJsonEncoder;
        //   218: astore_3        /* $this$encodeInline_u24lambda_u242 */
        //   219: iconst_0       
        //   220: istore          $i$a$-apply-StreamingJsonEncoder$encodeInline$3
        //   222: aload_3         /* $this$encodeInline_u24lambda_u242 */
        //   223: aload_1         /* descriptor */
        //   224: invokeinterface kotlinx/serialization/descriptors/SerialDescriptor.getSerialName:()Ljava/lang/String;
        //   229: putfield        kotlinx/serialization/json/internal/StreamingJsonEncoder.polymorphicSerialName:Ljava/lang/String;
        //   232: aload_2        
        //   233: checkcast       Lkotlinx/serialization/encoding/Encoder;
        //   236: goto            244
        //   239: aload_0         /* this */
        //   240: aload_1         /* descriptor */
        //   241: invokespecial   kotlinx/serialization/encoding/AbstractEncoder.encodeInline:(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Encoder;
        //   244: areturn        
        //    StackMapTable: 00 08 FD 00 23 07 00 02 01 5F 07 00 8D F9 00 26 FD 00 1B 07 00 02 01 5F 07 00 8D F9 00 26 21 44 07 00 C6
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
    public void encodeNull() {
        this.composer.print("null");
    }
    
    @Override
    public void encodeBoolean(final boolean value) {
        if (this.forceQuoting) {
            this.encodeString(String.valueOf(value));
        }
        else {
            this.composer.print(value);
        }
    }
    
    @Override
    public void encodeByte(final byte value) {
        if (this.forceQuoting) {
            this.encodeString(String.valueOf(value));
        }
        else {
            this.composer.print(value);
        }
    }
    
    @Override
    public void encodeShort(final short value) {
        if (this.forceQuoting) {
            this.encodeString(String.valueOf(value));
        }
        else {
            this.composer.print(value);
        }
    }
    
    @Override
    public void encodeInt(final int value) {
        if (this.forceQuoting) {
            this.encodeString(String.valueOf(value));
        }
        else {
            this.composer.print(value);
        }
    }
    
    @Override
    public void encodeLong(final long value) {
        if (this.forceQuoting) {
            this.encodeString(String.valueOf(value));
        }
        else {
            this.composer.print(value);
        }
    }
    
    @Override
    public void encodeFloat(final float value) {
        if (this.forceQuoting) {
            this.encodeString(String.valueOf(value));
        }
        else {
            this.composer.print(value);
        }
        if (!this.configuration.getAllowSpecialFloatingPointValues() && (Float.isInfinite(value) || Float.isNaN(value))) {
            throw JsonExceptionsKt.InvalidFloatingPointEncoded(value, this.composer.writer.toString());
        }
    }
    
    @Override
    public void encodeDouble(final double value) {
        if (this.forceQuoting) {
            this.encodeString(String.valueOf(value));
        }
        else {
            this.composer.print(value);
        }
        if (!this.configuration.getAllowSpecialFloatingPointValues() && (Double.isInfinite(value) || Double.isNaN(value))) {
            throw JsonExceptionsKt.InvalidFloatingPointEncoded(value, this.composer.writer.toString());
        }
    }
    
    @Override
    public void encodeChar(final char value) {
        this.encodeString(String.valueOf(value));
    }
    
    @Override
    public void encodeString(@NotNull final String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.composer.printQuoted(value);
    }
    
    @Override
    public void encodeEnum(@NotNull final SerialDescriptor enumDescriptor, final int index) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        this.encodeString(enumDescriptor.getElementName(index));
    }
}
