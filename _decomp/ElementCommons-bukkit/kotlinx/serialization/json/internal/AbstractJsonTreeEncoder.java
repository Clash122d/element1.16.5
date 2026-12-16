// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonElementSerializer;
import kotlinx.serialization.SerializationStrategy;
import kotlin.KotlinNothingValueException;
import kotlinx.serialization.json.JsonObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.modules.SerializersModule;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.JvmField;
import kotlinx.serialization.json.JsonConfiguration;
import kotlin.Unit;
import kotlinx.serialization.json.JsonElement;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.json.Json;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.json.JsonEncoder;
import kotlinx.serialization.internal.NamedValueEncoder;

@ExperimentalSerializationApi
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0002JM\b3\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0014J\u0010\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u0007H\u0016J\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u0016H\u0014J\u0018\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0007H&J\b\u0010&\u001a\u00020\u0007H&J\b\u0010'\u001a\u00020\bH\u0016J\b\u0010(\u001a\u00020\bH\u0016J\u0010\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u0016H\u0014J\u0018\u0010+\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\u001cH\u0014J\u0018\u0010-\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u00162\u0006\u0010,\u001a\u00020.H\u0014J\u0018\u0010/\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u00162\u0006\u0010,\u001a\u000200H\u0014J\u0018\u00101\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u00162\u0006\u0010,\u001a\u000202H\u0014J\u0018\u00103\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u00162\u0006\u0010,\u001a\u000204H\u0014J)\u00105\u001a\u00020\b\"\u0004\b\u0000\u001062\f\u00107\u001a\b\u0012\u0004\u0012\u0002H6082\u0006\u0010,\u001a\u0002H6H\u0016¢\u0006\u0002\u00109J\u0018\u0010:\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u00162\u0006\u0010,\u001a\u00020;H\u0014J\u0018\u0010<\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u00162\u0006\u0010,\u001a\u00020 H\u0014J\u0018\u0010=\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u00162\u0006\u0010,\u001a\u00020>H\u0014J\u0018\u0010?\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\u0016H\u0014J \u0010@\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u00162\u0006\u0010A\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u001cH\u0014J\u0018\u0010C\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u00162\u0006\u0010,\u001a\u00020DH\u0014J\u0018\u0010E\u001a\u00020F2\u0006\u0010*\u001a\u00020\u00162\u0006\u0010G\u001a\u00020\u001aH\u0014J\u0010\u0010H\u001a\u00020F2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0015\u0010I\u001a\u00020J2\u0006\u0010*\u001a\u00020\u0016H\u0003¢\u0006\u0002\u0010KJ\u001d\u0010L\u001a\u00020M2\u0006\u0010*\u001a\u00020\u00162\u0006\u0010G\u001a\u00020\u001aH\u0002¢\u0006\u0002\u0010NJ\u0010\u0010O\u001a\u00020P2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010Q\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0014R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u00020\u00148\u0004X\u0085\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0001\u0003RST¨\u0006U" }, d2 = { "Lkotlinx/serialization/json/internal/AbstractJsonTreeEncoder;", "Lkotlinx/serialization/internal/NamedValueEncoder;", "Lkotlinx/serialization/json/JsonEncoder;", "json", "Lkotlinx/serialization/json/Json;", "nodeConsumer", "Lkotlin/Function1;", "Lkotlinx/serialization/json/JsonElement;", "", "<init>", "(Lkotlinx/serialization/json/Json;Lkotlin/jvm/functions/Function1;)V", "getJson", "()Lkotlinx/serialization/json/Json;", "getNodeConsumer", "()Lkotlin/jvm/functions/Function1;", "serializersModule", "Lkotlinx/serialization/modules/SerializersModule;", "getSerializersModule", "()Lkotlinx/serialization/modules/SerializersModule;", "configuration", "Lkotlinx/serialization/json/JsonConfiguration;", "polymorphicDiscriminator", "", "polymorphicSerialName", "elementName", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "index", "", "encodeJsonElement", "element", "shouldEncodeElementDefault", "", "composeName", "parentName", "childName", "putElement", "key", "getCurrent", "encodeNotNullMark", "encodeNull", "encodeTaggedNull", "tag", "encodeTaggedInt", "value", "encodeTaggedByte", "", "encodeTaggedShort", "", "encodeTaggedLong", "", "encodeTaggedFloat", "", "encodeSerializableValue", "T", "serializer", "Lkotlinx/serialization/SerializationStrategy;", "(Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)V", "encodeTaggedDouble", "", "encodeTaggedBoolean", "encodeTaggedChar", "", "encodeTaggedString", "encodeTaggedEnum", "enumDescriptor", "ordinal", "encodeTaggedValue", "", "encodeTaggedInline", "Lkotlinx/serialization/encoding/Encoder;", "inlineDescriptor", "encodeInline", "inlineUnsignedNumberEncoder", "kotlinx/serialization/json/internal/AbstractJsonTreeEncoder$inlineUnsignedNumberEncoder$1", "(Ljava/lang/String;)Lkotlinx/serialization/json/internal/AbstractJsonTreeEncoder$inlineUnsignedNumberEncoder$1;", "inlineUnquotedLiteralEncoder", "kotlinx/serialization/json/internal/AbstractJsonTreeEncoder$inlineUnquotedLiteralEncoder$1", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/json/internal/AbstractJsonTreeEncoder$inlineUnquotedLiteralEncoder$1;", "beginStructure", "Lkotlinx/serialization/encoding/CompositeEncoder;", "endEncode", "Lkotlinx/serialization/json/internal/JsonPrimitiveEncoder;", "Lkotlinx/serialization/json/internal/JsonTreeEncoder;", "Lkotlinx/serialization/json/internal/JsonTreeListEncoder;", "kotlinx-serialization-json" })
@SourceDebugExtension({ "SMAP\nTreeJsonEncoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TreeJsonEncoder.kt\nkotlinx/serialization/json/internal/AbstractJsonTreeEncoder\n+ 2 Polymorphic.kt\nkotlinx/serialization/json/internal/PolymorphicKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 WriteMode.kt\nkotlinx/serialization/json/internal/WriteModeKt\n*L\n1#1,280:1\n21#2,12:281\n35#2,13:294\n1#3:293\n36#4,9:307\n*S KotlinDebug\n*F\n+ 1 TreeJsonEncoder.kt\nkotlinx/serialization/json/internal/AbstractJsonTreeEncoder\n*L\n84#1:281,12\n84#1:294,13\n84#1:293\n154#1:307,9\n*E\n" })
abstract class AbstractJsonTreeEncoder extends NamedValueEncoder implements JsonEncoder
{
    @NotNull
    private final Json json;
    @NotNull
    private final Function1<JsonElement, Unit> nodeConsumer;
    @JvmField
    @NotNull
    protected final JsonConfiguration configuration;
    @Nullable
    private String polymorphicDiscriminator;
    @Nullable
    private String polymorphicSerialName;
    
    private AbstractJsonTreeEncoder(final Json json, final Function1<? super JsonElement, Unit> nodeConsumer) {
        this.json = json;
        this.nodeConsumer = (Function1<JsonElement, Unit>)nodeConsumer;
        this.configuration = this.json.getConfiguration();
    }
    
    @NotNull
    @Override
    public final Json getJson() {
        return this.json;
    }
    
    @NotNull
    protected final Function1<JsonElement, Unit> getNodeConsumer() {
        return this.nodeConsumer;
    }
    
    @NotNull
    @Override
    public final SerializersModule getSerializersModule() {
        return this.json.getSerializersModule();
    }
    
    @NotNull
    @Override
    protected String elementName(@NotNull final SerialDescriptor descriptor, final int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return JsonNamesMapKt.getJsonElementName(descriptor, this.json, index);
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
    
    @NotNull
    @Override
    protected String composeName(@NotNull final String parentName, @NotNull final String childName) {
        Intrinsics.checkNotNullParameter(parentName, "parentName");
        Intrinsics.checkNotNullParameter(childName, "childName");
        return childName;
    }
    
    public abstract void putElement(@NotNull final String p0, @NotNull final JsonElement p1);
    
    @NotNull
    public abstract JsonElement getCurrent();
    
    @Override
    public void encodeNotNullMark() {
    }
    
    @Override
    public void encodeNull() {
        final String s = this.getCurrentTagOrNull();
        if (s == null) {
            this.nodeConsumer.invoke(JsonNull.INSTANCE);
            return;
        }
        final String tag = s;
        this.encodeTaggedNull(tag);
    }
    
    @Override
    protected void encodeTaggedNull(@NotNull final String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.putElement(tag, JsonNull.INSTANCE);
    }
    
    @Override
    protected void encodeTaggedInt(@NotNull final String tag, final int value) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.putElement(tag, JsonElementKt.JsonPrimitive(value));
    }
    
    @Override
    protected void encodeTaggedByte(@NotNull final String tag, final byte value) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.putElement(tag, JsonElementKt.JsonPrimitive(value));
    }
    
    @Override
    protected void encodeTaggedShort(@NotNull final String tag, final short value) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.putElement(tag, JsonElementKt.JsonPrimitive(value));
    }
    
    @Override
    protected void encodeTaggedLong(@NotNull final String tag, final long value) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.putElement(tag, JsonElementKt.JsonPrimitive(value));
    }
    
    @Override
    protected void encodeTaggedFloat(@NotNull final String tag, final float value) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.putElement(tag, JsonElementKt.JsonPrimitive(value));
        if (!this.configuration.getAllowSpecialFloatingPointValues() && (Float.isInfinite(value) || Float.isNaN(value))) {
            throw JsonExceptionsKt.InvalidFloatingPointEncoded(value, tag, this.getCurrent().toString());
        }
    }
    
    @Override
    public <T> void encodeSerializableValue(@NotNull final SerializationStrategy<? super T> serializer, final T value) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "serializer"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeEncoder.getCurrentTagOrNull:()Ljava/lang/Object;
        //    11: ifnonnull       33
        //    14: aload_1         /* serializer */
        //    15: invokeinterface kotlinx/serialization/SerializationStrategy.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //    20: aload_0         /* this */
        //    21: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeEncoder.getSerializersModule:()Lkotlinx/serialization/modules/SerializersModule;
        //    24: invokestatic    kotlinx/serialization/json/internal/WriteModeKt.carrierDescriptor:(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/modules/SerializersModule;)Lkotlinx/serialization/descriptors/SerialDescriptor;
        //    27: invokestatic    kotlinx/serialization/json/internal/TreeJsonEncoderKt.access$getRequiresTopLevelTag:(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z
        //    30: ifne            418
        //    33: aload_0         /* this */
        //    34: checkcast       Lkotlinx/serialization/json/JsonEncoder;
        //    37: astore_3        /* $this$encodePolymorphically$iv */
        //    38: iconst_0       
        //    39: istore          $i$f$encodePolymorphically
        //    41: aload_3         /* $this$encodePolymorphically$iv */
        //    42: invokeinterface kotlinx/serialization/json/JsonEncoder.getJson:()Lkotlinx/serialization/json/Json;
        //    47: invokevirtual   kotlinx/serialization/json/Json.getConfiguration:()Lkotlinx/serialization/json/JsonConfiguration;
        //    50: invokevirtual   kotlinx/serialization/json/JsonConfiguration.getUseArrayPolymorphism:()Z
        //    53: ifeq            70
        //    56: aload_1         /* serializer */
        //    57: aload_3         /* $this$encodePolymorphically$iv */
        //    58: checkcast       Lkotlinx/serialization/encoding/Encoder;
        //    61: aload_2         /* value */
        //    62: invokeinterface kotlinx/serialization/SerializationStrategy.serialize:(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V
        //    67: goto            449
        //    70: aload_1         /* serializer */
        //    71: instanceof      Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;
        //    74: istore          isPolymorphicSerializer$iv
        //    76: iload           isPolymorphicSerializer$iv
        //    78: ifeq            107
        //    81: aload_3         /* $this$encodePolymorphically$iv */
        //    82: invokeinterface kotlinx/serialization/json/JsonEncoder.getJson:()Lkotlinx/serialization/json/Json;
        //    87: invokevirtual   kotlinx/serialization/json/Json.getConfiguration:()Lkotlinx/serialization/json/JsonConfiguration;
        //    90: invokevirtual   kotlinx/serialization/json/JsonConfiguration.getClassDiscriminatorMode:()Lkotlinx/serialization/json/ClassDiscriminatorMode;
        //    93: getstatic       kotlinx/serialization/json/ClassDiscriminatorMode.NONE:Lkotlinx/serialization/json/ClassDiscriminatorMode;
        //    96: if_acmpeq       103
        //    99: iconst_1       
        //   100: goto            210
        //   103: iconst_0       
        //   104: goto            210
        //   107: aload_3         /* $this$encodePolymorphically$iv */
        //   108: invokeinterface kotlinx/serialization/json/JsonEncoder.getJson:()Lkotlinx/serialization/json/Json;
        //   113: invokevirtual   kotlinx/serialization/json/Json.getConfiguration:()Lkotlinx/serialization/json/JsonConfiguration;
        //   116: invokevirtual   kotlinx/serialization/json/JsonConfiguration.getClassDiscriminatorMode:()Lkotlinx/serialization/json/ClassDiscriminatorMode;
        //   119: getstatic       kotlinx/serialization/json/internal/PolymorphicKt$WhenMappings.$EnumSwitchMapping$0:[I
        //   122: swap           
        //   123: invokevirtual   kotlinx/serialization/json/ClassDiscriminatorMode.ordinal:()I
        //   126: iaload         
        //   127: tableswitch {
        //                2: 152
        //                3: 152
        //                4: 156
        //          default: 202
        //        }
        //   152: iconst_0       
        //   153: goto            210
        //   156: aload_1         /* serializer */
        //   157: invokeinterface kotlinx/serialization/SerializationStrategy.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   162: invokeinterface kotlinx/serialization/descriptors/SerialDescriptor.getKind:()Lkotlinx/serialization/descriptors/SerialKind;
        //   167: astore          it$iv
        //   169: iconst_0       
        //   170: istore          $i$a$-let-PolymorphicKt$encodePolymorphically$needDiscriminator$1$iv
        //   172: aload           it$iv
        //   174: getstatic       kotlinx/serialization/descriptors/StructureKind$CLASS.INSTANCE:Lkotlinx/serialization/descriptors/StructureKind$CLASS;
        //   177: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   180: ifne            194
        //   183: aload           it$iv
        //   185: getstatic       kotlinx/serialization/descriptors/StructureKind$OBJECT.INSTANCE:Lkotlinx/serialization/descriptors/StructureKind$OBJECT;
        //   188: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   191: ifeq            198
        //   194: iconst_1       
        //   195: goto            199
        //   198: iconst_0       
        //   199: goto            210
        //   202: new             Lkotlin/NoWhenBranchMatchedException;
        //   205: dup            
        //   206: invokespecial   kotlin/NoWhenBranchMatchedException.<init>:()V
        //   209: athrow         
        //   210: istore          needDiscriminator$iv
        //   212: iload           needDiscriminator$iv
        //   214: ifeq            235
        //   217: aload_1         /* serializer */
        //   218: invokeinterface kotlinx/serialization/SerializationStrategy.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   223: aload_3         /* $this$encodePolymorphically$iv */
        //   224: invokeinterface kotlinx/serialization/json/JsonEncoder.getJson:()Lkotlinx/serialization/json/Json;
        //   229: invokestatic    kotlinx/serialization/json/internal/PolymorphicKt.classDiscriminator:(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/json/Json;)Ljava/lang/String;
        //   232: goto            236
        //   235: aconst_null    
        //   236: astore          baseClassDiscriminator$iv
        //   238: iload           isPolymorphicSerializer$iv
        //   240: ifeq            359
        //   243: aload_1         /* serializer */
        //   244: checkcast       Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;
        //   247: astore          casted$iv
        //   249: aload_2         /* value */
        //   250: dup            
        //   251: ifnonnull       305
        //   254: pop            
        //   255: iconst_0       
        //   256: istore          $i$a$-requireNotNull-PolymorphicKt$encodePolymorphically$actualSerializer$1$iv
        //   258: new             Ljava/lang/StringBuilder;
        //   261: dup            
        //   262: invokespecial   java/lang/StringBuilder.<init>:()V
        //   265: ldc_w           "Value for serializer "
        //   268: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   271: aload_1         /* serializer */
        //   272: checkcast       Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;
        //   275: invokevirtual   kotlinx/serialization/internal/AbstractPolymorphicSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   278: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   281: ldc_w           " should always be non-null. Please report issue to the kotlinx.serialization tracker."
        //   284: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   287: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   290: astore          null
        //   292: new             Ljava/lang/IllegalArgumentException;
        //   295: dup            
        //   296: aload           6
        //   298: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   301: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   304: athrow         
        //   305: pop            
        //   306: aload           casted$iv
        //   308: aload_3         /* $this$encodePolymorphically$iv */
        //   309: checkcast       Lkotlinx/serialization/encoding/Encoder;
        //   312: aload_2         /* value */
        //   313: invokestatic    kotlinx/serialization/PolymorphicSerializerKt.findPolymorphicSerializer:(Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)Lkotlinx/serialization/SerializationStrategy;
        //   316: astore          actual$iv
        //   318: aload           baseClassDiscriminator$iv
        //   320: ifnull          331
        //   323: aload_1         /* serializer */
        //   324: aload           actual$iv
        //   326: aload           baseClassDiscriminator$iv
        //   328: invokestatic    kotlinx/serialization/json/internal/PolymorphicKt.access$validateIfSealed:(Lkotlinx/serialization/SerializationStrategy;Lkotlinx/serialization/SerializationStrategy;Ljava/lang/String;)V
        //   331: aload           actual$iv
        //   333: invokeinterface kotlinx/serialization/SerializationStrategy.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   338: invokeinterface kotlinx/serialization/descriptors/SerialDescriptor.getKind:()Lkotlinx/serialization/descriptors/SerialKind;
        //   343: invokestatic    kotlinx/serialization/json/internal/PolymorphicKt.checkKind:(Lkotlinx/serialization/descriptors/SerialKind;)V
        //   346: aload           actual$iv
        //   348: ldc_w           "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.encodePolymorphically>"
        //   351: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   354: aload           actual$iv
        //   356: goto            360
        //   359: aload_1         /* serializer */
        //   360: astore          actualSerializer$iv
        //   362: aload           baseClassDiscriminator$iv
        //   364: ifnull          402
        //   367: aload           baseClassDiscriminator$iv
        //   369: aload           actualSerializer$iv
        //   371: invokeinterface kotlinx/serialization/SerializationStrategy.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   376: invokeinterface kotlinx/serialization/descriptors/SerialDescriptor.getSerialName:()Ljava/lang/String;
        //   381: astore          12
        //   383: astore          discriminatorName
        //   385: iconst_0       
        //   386: istore          $i$a$-encodePolymorphically-AbstractJsonTreeEncoder$encodeSerializableValue$1
        //   388: aload_0         /* this */
        //   389: aload           discriminatorName
        //   391: putfield        kotlinx/serialization/json/internal/AbstractJsonTreeEncoder.polymorphicDiscriminator:Ljava/lang/String;
        //   394: aload_0         /* this */
        //   395: aload           serialName
        //   397: putfield        kotlinx/serialization/json/internal/AbstractJsonTreeEncoder.polymorphicSerialName:Ljava/lang/String;
        //   400: nop            
        //   401: nop            
        //   402: aload           actualSerializer$iv
        //   404: aload_3         /* $this$encodePolymorphically$iv */
        //   405: checkcast       Lkotlinx/serialization/encoding/Encoder;
        //   408: aload_2         /* value */
        //   409: invokeinterface kotlinx/serialization/SerializationStrategy.serialize:(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V
        //   414: nop            
        //   415: goto            449
        //   418: new             Lkotlinx/serialization/json/internal/JsonPrimitiveEncoder;
        //   421: dup            
        //   422: aload_0         /* this */
        //   423: getfield        kotlinx/serialization/json/internal/AbstractJsonTreeEncoder.json:Lkotlinx/serialization/json/Json;
        //   426: aload_0         /* this */
        //   427: getfield        kotlinx/serialization/json/internal/AbstractJsonTreeEncoder.nodeConsumer:Lkotlin/jvm/functions/Function1;
        //   430: invokespecial   kotlinx/serialization/json/internal/JsonPrimitiveEncoder.<init>:(Lkotlinx/serialization/json/Json;Lkotlin/jvm/functions/Function1;)V
        //   433: astore_3       
        //   434: aload_3        
        //   435: astore          $this$encodeSerializableValue_u24lambda_u241
        //   437: iconst_0       
        //   438: istore          $i$a$-apply-AbstractJsonTreeEncoder$encodeSerializableValue$2
        //   440: aload           $this$encodeSerializableValue_u24lambda_u241
        //   442: aload_1         /* serializer */
        //   443: aload_2         /* value */
        //   444: invokevirtual   kotlinx/serialization/json/internal/JsonPrimitiveEncoder.encodeSerializableValue:(Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)V
        //   447: nop            
        //   448: nop            
        //   449: return         
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lkotlinx/serialization/SerializationStrategy<-TT;>;TT;)V
        //    StackMapTable: 00 14 21 FD 00 24 07 00 06 01 FC 00 20 01 03 2C 03 FD 00 25 07 01 5E 01 03 40 01 F9 00 02 47 01 FE 00 18 00 00 01 40 07 00 C1 FF 00 44 00 0B 07 00 02 07 00 AD 07 01 79 07 00 06 01 01 00 00 01 07 00 C1 07 01 35 00 01 07 01 79 FF 00 19 00 0B 07 00 02 07 00 AD 07 01 79 07 00 06 01 01 07 00 AD 00 01 07 00 C1 07 01 35 00 00 FF 00 1B 00 0A 07 00 02 07 00 AD 07 01 79 07 00 06 01 01 00 00 01 07 00 C1 00 00 40 07 00 AD FD 00 29 00 07 00 AD FF 00 0F 00 03 07 00 02 07 00 AD 07 01 79 00 00 FC 00 1E 07 01 79
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    protected void encodeTaggedDouble(@NotNull final String tag, final double value) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.putElement(tag, JsonElementKt.JsonPrimitive(value));
        if (!this.configuration.getAllowSpecialFloatingPointValues() && (Double.isInfinite(value) || Double.isNaN(value))) {
            throw JsonExceptionsKt.InvalidFloatingPointEncoded(value, tag, this.getCurrent().toString());
        }
    }
    
    @Override
    protected void encodeTaggedBoolean(@NotNull final String tag, final boolean value) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.putElement(tag, JsonElementKt.JsonPrimitive(value));
    }
    
    @Override
    protected void encodeTaggedChar(@NotNull final String tag, final char value) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.putElement(tag, JsonElementKt.JsonPrimitive(String.valueOf(value)));
    }
    
    @Override
    protected void encodeTaggedString(@NotNull final String tag, @NotNull final String value) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(value, "value");
        this.putElement(tag, JsonElementKt.JsonPrimitive(value));
    }
    
    @Override
    protected void encodeTaggedEnum(@NotNull final String tag, @NotNull final SerialDescriptor enumDescriptor, final int ordinal) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        this.putElement(tag, JsonElementKt.JsonPrimitive(enumDescriptor.getElementName(ordinal)));
    }
    
    @Override
    protected void encodeTaggedValue(@NotNull final String tag, @NotNull final Object value) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(value, "value");
        this.putElement(tag, JsonElementKt.JsonPrimitive(value.toString()));
    }
    
    @NotNull
    @Override
    protected Encoder encodeTaggedInline(@NotNull final String tag, @NotNull final SerialDescriptor inlineDescriptor) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        return (Encoder)(StreamingJsonEncoderKt.isUnsignedNumber(inlineDescriptor) ? this.inlineUnsignedNumberEncoder(tag) : (StreamingJsonEncoderKt.isUnquotedLiteral(inlineDescriptor) ? this.inlineUnquotedLiteralEncoder(tag, inlineDescriptor) : super.encodeTaggedInline(tag, inlineDescriptor)));
    }
    
    @NotNull
    @Override
    public Encoder encodeInline(@NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Encoder encoder;
        if (this.getCurrentTagOrNull() != null) {
            if (this.polymorphicDiscriminator != null) {
                this.polymorphicSerialName = descriptor.getSerialName();
            }
            encoder = super.encodeInline(descriptor);
        }
        else {
            encoder = new JsonPrimitiveEncoder(this.json, this.nodeConsumer).encodeInline(descriptor);
        }
        return encoder;
    }
    
    @SuppressAnimalSniffer
    private final AbstractJsonTreeEncoder$inlineUnsignedNumberEncoder.AbstractJsonTreeEncoder$inlineUnsignedNumberEncoder$1 inlineUnsignedNumberEncoder(final String tag) {
        return new AbstractJsonTreeEncoder$inlineUnsignedNumberEncoder.AbstractJsonTreeEncoder$inlineUnsignedNumberEncoder$1(this, tag);
    }
    
    private final AbstractJsonTreeEncoder$inlineUnquotedLiteralEncoder.AbstractJsonTreeEncoder$inlineUnquotedLiteralEncoder$1 inlineUnquotedLiteralEncoder(final String tag, final SerialDescriptor inlineDescriptor) {
        return new AbstractJsonTreeEncoder$inlineUnquotedLiteralEncoder.AbstractJsonTreeEncoder$inlineUnquotedLiteralEncoder$1(this, tag, inlineDescriptor);
    }
    
    @NotNull
    @Override
    public CompositeEncoder beginStructure(@NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        final Function1 consumer = (this.getCurrentTagOrNull() == null) ? this.nodeConsumer : AbstractJsonTreeEncoder::beginStructure$lambda$2;
        final SerialKind kind = descriptor.getKind();
        AbstractJsonTreeEncoder abstractJsonTreeEncoder;
        if (Intrinsics.areEqual(kind, StructureKind.LIST.INSTANCE) || kind instanceof PolymorphicKind) {
            abstractJsonTreeEncoder = new JsonTreeListEncoder(this.json, consumer);
        }
        else if (Intrinsics.areEqual(kind, StructureKind.MAP.INSTANCE)) {
            final Json $this$selectMapMode$iv = this.json;
            final int $i$f$selectMapMode = 0;
            final SerialDescriptor keyDescriptor$iv = WriteModeKt.carrierDescriptor(descriptor.getElementDescriptor(0), $this$selectMapMode$iv.getSerializersModule());
            final SerialKind keyKind$iv = keyDescriptor$iv.getKind();
            AbstractJsonTreeEncoder abstractJsonTreeEncoder2;
            if (keyKind$iv instanceof PrimitiveKind || Intrinsics.areEqual(keyKind$iv, SerialKind.ENUM.INSTANCE)) {
                final int n = 0;
                abstractJsonTreeEncoder2 = new JsonTreeMapEncoder(this.json, consumer);
            }
            else {
                if (!$this$selectMapMode$iv.getConfiguration().getAllowStructuredMapKeys()) {
                    throw JsonExceptionsKt.InvalidKeyKindException(keyDescriptor$iv);
                }
                final int n2 = 0;
                abstractJsonTreeEncoder2 = new JsonTreeListEncoder(this.json, consumer);
            }
            abstractJsonTreeEncoder = abstractJsonTreeEncoder2;
        }
        else {
            abstractJsonTreeEncoder = new JsonTreeEncoder(this.json, consumer);
        }
        final AbstractJsonTreeEncoder encoder = abstractJsonTreeEncoder;
        final String discriminator = this.polymorphicDiscriminator;
        if (discriminator != null) {
            if (encoder instanceof JsonTreeMapEncoder) {
                ((JsonTreeMapEncoder)encoder).putElement("key", JsonElementKt.JsonPrimitive(discriminator));
                final JsonTreeMapEncoder jsonTreeMapEncoder = (JsonTreeMapEncoder)encoder;
                final String key = "value";
                String value;
                if ((value = this.polymorphicSerialName) == null) {
                    value = descriptor.getSerialName();
                }
                jsonTreeMapEncoder.putElement(key, JsonElementKt.JsonPrimitive(value));
            }
            else {
                final AbstractJsonTreeEncoder abstractJsonTreeEncoder3 = encoder;
                final String s = discriminator;
                String value2;
                if ((value2 = this.polymorphicSerialName) == null) {
                    value2 = descriptor.getSerialName();
                }
                abstractJsonTreeEncoder3.putElement(s, JsonElementKt.JsonPrimitive(value2));
            }
            this.polymorphicDiscriminator = null;
            this.polymorphicSerialName = null;
        }
        return encoder;
    }
    
    @Override
    protected void endEncode(@NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.nodeConsumer.invoke(this.getCurrent());
    }
    
    private static final Unit beginStructure$lambda$2(final AbstractJsonTreeEncoder this$0, final JsonElement node) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(node, "node");
        this$0.putElement(this$0.getCurrentTag(), node);
        return Unit.INSTANCE;
    }
}
