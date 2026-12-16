// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import kotlinx.serialization.encoding.Decoder;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.DeserializationStrategy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.modules.SerializersModule;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.JvmField;
import kotlinx.serialization.json.JsonConfiguration;
import org.jetbrains.annotations.Nullable;
import kotlinx.serialization.json.JsonElement;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.json.Json;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.internal.NamedValueDecoder;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0017\u001a\u00020\u0006H\u0004J\u000e\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\bJ\b\u0010\u001a\u001a\u00020\u0006H\u0016J!\u0010\u001b\u001a\u0002H\u001c\"\u0004\b\u0000\u0010\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u001c0\u001eH\u0016¢\u0006\u0002\u0010\u001fJ\u0018\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\bH\u0014J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0016J*\u0010'\u001a\u0002H\u001c\"\n\b\u0000\u0010\u001c\u0018\u0001*\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010%\u001a\u00020&H\u0086\b¢\u0006\u0002\u0010(J2\u0010'\u001a\u0002H\u001c\"\n\b\u0000\u0010\u001c\u0018\u0001*\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\bH\u0086\b¢\u0006\u0002\u0010+J\u0010\u0010,\u001a\u00020-2\u0006\u0010%\u001a\u00020&H\u0016J\b\u0010.\u001a\u00020/H\u0016J\u0019\u00100\u001a\u0002012\u0006\u0010*\u001a\u00020\b2\u0006\u0010%\u001a\u00020&H\u0084\bJC\u00100\u001a\u0002H\u001c\"\b\b\u0000\u0010\u001c*\u0002022\u0006\u0010*\u001a\u00020\b2\u0006\u00103\u001a\u00020\b2\u0019\u00104\u001a\u0015\u0012\u0004\u0012\u000201\u0012\u0006\u0012\u0004\u0018\u0001H\u001c05¢\u0006\u0002\b6H\u0082\b¢\u0006\u0002\u00107J \u00108\u001a\u0002092\u0006\u0010:\u001a\u0002012\u0006\u0010;\u001a\u00020\b2\u0006\u0010*\u001a\u00020\bH\u0002J\u0010\u0010<\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\bH$J\u0018\u0010=\u001a\u00020>2\u0006\u0010*\u001a\u00020\b2\u0006\u0010?\u001a\u00020&H\u0014J\u0012\u0010@\u001a\u0004\u0018\u0001092\u0006\u0010*\u001a\u00020\bH\u0014J\u0010\u0010A\u001a\u00020/2\u0006\u0010*\u001a\u00020\bH\u0014J\u0010\u0010B\u001a\u00020/2\u0006\u0010*\u001a\u00020\bH\u0014J\u0010\u0010C\u001a\u00020D2\u0006\u0010*\u001a\u00020\bH\u0014J\u0010\u0010E\u001a\u00020F2\u0006\u0010*\u001a\u00020\bH\u0014J\u0010\u0010G\u001a\u00020>2\u0006\u0010*\u001a\u00020\bH\u0014J\u0010\u0010H\u001a\u00020I2\u0006\u0010*\u001a\u00020\bH\u0014J\u0010\u0010J\u001a\u00020K2\u0006\u0010*\u001a\u00020\bH\u0014J\u0010\u0010L\u001a\u00020M2\u0006\u0010*\u001a\u00020\bH\u0014J\u0010\u0010N\u001a\u00020O2\u0006\u0010*\u001a\u00020\bH\u0014J\u0010\u0010P\u001a\u00020\b2\u0006\u0010*\u001a\u00020\bH\u0014J\u0018\u0010Q\u001a\u00020R2\u0006\u0010*\u001a\u00020\b2\u0006\u0010S\u001a\u00020&H\u0014J\u0010\u0010T\u001a\u00020R2\u0006\u0010%\u001a\u00020&H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u00020\u00168\u0004X\u0085\u0004¢\u0006\u0002\n\u0000\u0082\u0001\u0003UVW¨\u0006X" }, d2 = { "Lkotlinx/serialization/json/internal/AbstractJsonTreeDecoder;", "Lkotlinx/serialization/internal/NamedValueDecoder;", "Lkotlinx/serialization/json/JsonDecoder;", "json", "Lkotlinx/serialization/json/Json;", "value", "Lkotlinx/serialization/json/JsonElement;", "polymorphicDiscriminator", "", "<init>", "(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;)V", "getJson", "()Lkotlinx/serialization/json/Json;", "getValue", "()Lkotlinx/serialization/json/JsonElement;", "getPolymorphicDiscriminator", "()Ljava/lang/String;", "serializersModule", "Lkotlinx/serialization/modules/SerializersModule;", "getSerializersModule", "()Lkotlinx/serialization/modules/SerializersModule;", "configuration", "Lkotlinx/serialization/json/JsonConfiguration;", "currentObject", "renderTagStack", "currentTag", "decodeJsonElement", "decodeSerializableValue", "T", "deserializer", "Lkotlinx/serialization/DeserializationStrategy;", "(Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "composeName", "parentName", "childName", "beginStructure", "Lkotlinx/serialization/encoding/CompositeDecoder;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "cast", "(Lkotlinx/serialization/json/JsonElement;Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/json/JsonElement;", "serialName", "tag", "(Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;", "endStructure", "", "decodeNotNullMark", "", "getPrimitiveValue", "Lkotlinx/serialization/json/JsonPrimitive;", "", "primitiveName", "convert", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "unparsedPrimitive", "", "literal", "primitive", "currentElement", "decodeTaggedEnum", "", "enumDescriptor", "decodeTaggedNull", "decodeTaggedNotNullMark", "decodeTaggedBoolean", "decodeTaggedByte", "", "decodeTaggedShort", "", "decodeTaggedInt", "decodeTaggedLong", "", "decodeTaggedFloat", "", "decodeTaggedDouble", "", "decodeTaggedChar", "", "decodeTaggedString", "decodeTaggedInline", "Lkotlinx/serialization/encoding/Decoder;", "inlineDescriptor", "decodeInline", "Lkotlinx/serialization/json/internal/JsonPrimitiveDecoder;", "Lkotlinx/serialization/json/internal/JsonTreeDecoder;", "Lkotlinx/serialization/json/internal/JsonTreeListDecoder;", "kotlinx-serialization-json" })
@SourceDebugExtension({ "SMAP\nTreeJsonDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TreeJsonDecoder.kt\nkotlinx/serialization/json/internal/AbstractJsonTreeDecoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Polymorphic.kt\nkotlinx/serialization/json/internal/PolymorphicKt\n+ 4 TreeJsonEncoder.kt\nkotlinx/serialization/json/internal/TreeJsonEncoderKt\n+ 5 WriteMode.kt\nkotlinx/serialization/json/internal/WriteModeKt\n*L\n1#1,334:1\n74#1:359\n74#1:373\n74#1:384\n74#1:394\n75#1:419\n75#1:428\n85#1:437\n75#1:438\n88#1:447\n75#1:448\n89#1,5:457\n88#1:462\n75#1:463\n89#1,5:472\n88#1:477\n75#1:478\n89#1,5:487\n88#1:492\n75#1:493\n89#1,5:502\n88#1:507\n75#1:508\n89#1,5:517\n88#1:522\n75#1:523\n89#1,5:532\n88#1:537\n75#1:538\n89#1,5:547\n88#1:552\n75#1:553\n89#1,5:562\n75#1:567\n85#1:576\n75#1:577\n1#2:335\n76#3,6:336\n82#3,9:350\n271#4,8:342\n271#4,8:360\n271#4,8:374\n271#4,8:385\n271#4,8:395\n271#4,8:403\n271#4,8:411\n271#4,8:420\n271#4,8:429\n271#4,8:439\n271#4,8:449\n271#4,8:464\n271#4,8:479\n271#4,8:494\n271#4,8:509\n271#4,8:524\n271#4,8:539\n271#4,8:554\n271#4,8:568\n271#4,8:578\n36#5,5:368\n41#5,2:382\n44#5:393\n*S KotlinDebug\n*F\n+ 1 TreeJsonDecoder.kt\nkotlinx/serialization/json/internal/AbstractJsonTreeDecoder\n*L\n64#1:359\n67#1:373\n68#1:384\n70#1:394\n85#1:419\n88#1:428\n105#1:437\n105#1:438\n112#1:447\n112#1:448\n112#1:457,5\n114#1:462\n114#1:463\n114#1:472,5\n120#1:477\n120#1:478\n120#1:487,5\n126#1:492\n126#1:493\n126#1:502,5\n127#1:507\n127#1:508\n127#1:517,5\n130#1:522\n130#1:523\n130#1:532,5\n137#1:537\n137#1:538\n137#1:547,5\n143#1:552\n143#1:553\n143#1:562,5\n146#1:567\n159#1:576\n159#1:577\n56#1:336,6\n56#1:350,9\n56#1:342,8\n64#1:360,8\n67#1:374,8\n68#1:385,8\n70#1:395,8\n74#1:403,8\n75#1:411,8\n85#1:420,8\n88#1:429,8\n105#1:439,8\n112#1:449,8\n114#1:464,8\n120#1:479,8\n126#1:494,8\n127#1:509,8\n130#1:524,8\n137#1:539,8\n143#1:554,8\n146#1:568,8\n159#1:578,8\n65#1:368,5\n65#1:382,2\n65#1:393\n*E\n" })
abstract class AbstractJsonTreeDecoder extends NamedValueDecoder implements JsonDecoder
{
    @NotNull
    private final Json json;
    @NotNull
    private final JsonElement value;
    @Nullable
    private final String polymorphicDiscriminator;
    @JvmField
    @NotNull
    protected final JsonConfiguration configuration;
    
    private AbstractJsonTreeDecoder(final Json json, final JsonElement value, final String polymorphicDiscriminator) {
        this.json = json;
        this.value = value;
        this.polymorphicDiscriminator = polymorphicDiscriminator;
        this.configuration = this.getJson().getConfiguration();
    }
    
    @NotNull
    @Override
    public Json getJson() {
        return this.json;
    }
    
    @NotNull
    public JsonElement getValue() {
        return this.value;
    }
    
    @Nullable
    protected final String getPolymorphicDiscriminator() {
        return this.polymorphicDiscriminator;
    }
    
    @NotNull
    @Override
    public SerializersModule getSerializersModule() {
        return this.getJson().getSerializersModule();
    }
    
    @NotNull
    protected final JsonElement currentObject() {
        final String s = this.getCurrentTagOrNull();
        if (s != null) {
            final String it = s;
            final int n = 0;
            final JsonElement jsonElement;
            if ((jsonElement = this.currentElement(it)) != null) {
                return jsonElement;
            }
        }
        return this.getValue();
    }
    
    @NotNull
    public final String renderTagStack(@NotNull final String currentTag) {
        Intrinsics.checkNotNullParameter(currentTag, "currentTag");
        return this.renderTagStack() + '.' + currentTag;
    }
    
    @NotNull
    @Override
    public JsonElement decodeJsonElement() {
        return this.currentObject();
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
        //     6: aload_0         /* this */
        //     7: checkcast       Lkotlinx/serialization/json/JsonDecoder;
        //    10: astore_2        /* $this$decodeSerializableValuePolymorphic$iv */
        //    11: iconst_0       
        //    12: istore_3        /* $i$f$decodeSerializableValuePolymorphic */
        //    13: aload_1         /* deserializer */
        //    14: instanceof      Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;
        //    17: ifeq            35
        //    20: aload_2         /* $this$decodeSerializableValuePolymorphic$iv */
        //    21: invokeinterface kotlinx/serialization/json/JsonDecoder.getJson:()Lkotlinx/serialization/json/Json;
        //    26: invokevirtual   kotlinx/serialization/json/Json.getConfiguration:()Lkotlinx/serialization/json/JsonConfiguration;
        //    29: invokevirtual   kotlinx/serialization/json/JsonConfiguration.getUseArrayPolymorphism:()Z
        //    32: ifeq            48
        //    35: aload_1         /* deserializer */
        //    36: aload_2         /* $this$decodeSerializableValuePolymorphic$iv */
        //    37: checkcast       Lkotlinx/serialization/encoding/Decoder;
        //    40: invokeinterface kotlinx/serialization/DeserializationStrategy.deserialize:(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;
        //    45: goto            310
        //    48: aload_1         /* deserializer */
        //    49: checkcast       Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;
        //    52: invokevirtual   kotlinx/serialization/internal/AbstractPolymorphicSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //    55: aload_2         /* $this$decodeSerializableValuePolymorphic$iv */
        //    56: invokeinterface kotlinx/serialization/json/JsonDecoder.getJson:()Lkotlinx/serialization/json/Json;
        //    61: invokestatic    kotlinx/serialization/json/internal/PolymorphicKt.classDiscriminator:(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/json/Json;)Ljava/lang/String;
        //    64: astore          discriminator$iv
        //    66: aload_2         /* $this$decodeSerializableValuePolymorphic$iv */
        //    67: invokeinterface kotlinx/serialization/json/JsonDecoder.decodeJsonElement:()Lkotlinx/serialization/json/JsonElement;
        //    72: astore          5
        //    74: aload_1         /* deserializer */
        //    75: checkcast       Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;
        //    78: invokevirtual   kotlinx/serialization/internal/AbstractPolymorphicSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //    81: invokeinterface kotlinx/serialization/descriptors/SerialDescriptor.getSerialName:()Ljava/lang/String;
        //    86: astore          serialName$iv$iv
        //    88: iconst_0       
        //    89: istore          $i$f$cast
        //    91: aload           value$iv$iv
        //    93: instanceof      Lkotlinx/serialization/json/JsonObject;
        //    96: ifne            198
        //    99: iconst_m1      
        //   100: new             Ljava/lang/StringBuilder;
        //   103: dup            
        //   104: invokespecial   java/lang/StringBuilder.<init>:()V
        //   107: ldc             "Expected "
        //   109: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   112: ldc             Lkotlinx/serialization/json/JsonObject;.class
        //   114: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //   117: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //   122: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   125: ldc             ", but had "
        //   127: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   130: aload           value$iv$iv
        //   132: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   135: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //   138: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //   143: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   146: ldc             " as the serialized body of "
        //   148: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   151: aload           serialName$iv$iv
        //   153: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   156: ldc             " at element: "
        //   158: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   161: astore          12
        //   163: istore          11
        //   165: iconst_0       
        //   166: istore          $i$a$-decodeSerializableValuePolymorphic-AbstractJsonTreeDecoder$decodeSerializableValue$1
        //   168: aload_0         /* this */
        //   169: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.renderTagStack:()Ljava/lang/String;
        //   172: astore          13
        //   174: iload           11
        //   176: aload           12
        //   178: aload           13
        //   180: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   183: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   186: aload           value$iv$iv
        //   188: invokevirtual   kotlinx/serialization/json/JsonElement.toString:()Ljava/lang/String;
        //   191: checkcast       Ljava/lang/CharSequence;
        //   194: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.JsonDecodingException:(ILjava/lang/String;Ljava/lang/CharSequence;)Lkotlinx/serialization/json/internal/JsonDecodingException;
        //   197: athrow         
        //   198: aload           value$iv$iv
        //   200: checkcast       Lkotlinx/serialization/json/JsonObject;
        //   203: astore          jsonTree$iv
        //   205: aload           jsonTree$iv
        //   207: aload           discriminator$iv
        //   209: invokevirtual   kotlinx/serialization/json/JsonObject.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   212: checkcast       Lkotlinx/serialization/json/JsonElement;
        //   215: dup            
        //   216: ifnull          232
        //   219: invokestatic    kotlinx/serialization/json/JsonElementKt.getJsonPrimitive:(Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;
        //   222: dup            
        //   223: ifnull          232
        //   226: invokestatic    kotlinx/serialization/json/JsonElementKt.getContentOrNull:(Lkotlinx/serialization/json/JsonPrimitive;)Ljava/lang/String;
        //   229: goto            234
        //   232: pop            
        //   233: aconst_null    
        //   234: astore          type$iv
        //   236: nop            
        //   237: aload_1         /* deserializer */
        //   238: checkcast       Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;
        //   241: aload_2         /* $this$decodeSerializableValuePolymorphic$iv */
        //   242: checkcast       Lkotlinx/serialization/encoding/CompositeDecoder;
        //   245: aload           type$iv
        //   247: invokestatic    kotlinx/serialization/PolymorphicSerializerKt.findPolymorphicSerializer:(Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;Lkotlinx/serialization/encoding/CompositeDecoder;Ljava/lang/String;)Lkotlinx/serialization/DeserializationStrategy;
        //   250: astore          10
        //   252: goto            279
        //   255: astore          it$iv
        //   257: iconst_m1      
        //   258: aload           it$iv
        //   260: invokevirtual   kotlinx/serialization/SerializationException.getMessage:()Ljava/lang/String;
        //   263: dup            
        //   264: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   267: aload           jsonTree$iv
        //   269: invokevirtual   kotlinx/serialization/json/JsonObject.toString:()Ljava/lang/String;
        //   272: checkcast       Ljava/lang/CharSequence;
        //   275: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.JsonDecodingException:(ILjava/lang/String;Ljava/lang/CharSequence;)Lkotlinx/serialization/json/internal/JsonDecodingException;
        //   278: athrow         
        //   279: aload           10
        //   281: astore          7
        //   283: aload           7
        //   285: ldc_w           "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.decodeSerializableValuePolymorphic>"
        //   288: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   291: aload           7
        //   293: astore          actualSerializer$iv
        //   295: aload_2         /* $this$decodeSerializableValuePolymorphic$iv */
        //   296: invokeinterface kotlinx/serialization/json/JsonDecoder.getJson:()Lkotlinx/serialization/json/Json;
        //   301: aload           discriminator$iv
        //   303: aload           jsonTree$iv
        //   305: aload           actualSerializer$iv
        //   307: invokestatic    kotlinx/serialization/json/internal/TreeJsonDecoderKt.readPolymorphicJson:(Lkotlinx/serialization/json/Json;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;
        //   310: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lkotlinx/serialization/DeserializationStrategy<+TT;>;)TT;
        //    StackMapTable: 00 08 FD 00 23 07 00 06 01 0C FF 00 95 00 08 07 00 02 07 00 C4 07 00 06 01 07 00 8E 07 00 97 07 00 8E 01 00 00 FF 00 21 00 0A 07 00 02 07 00 C4 07 00 06 01 07 00 8E 07 00 97 07 00 8E 01 00 07 00 DB 00 01 07 00 93 41 07 00 8E FF 00 14 00 0A 07 00 02 07 00 C4 07 00 06 01 07 00 8E 07 00 8E 07 00 8E 01 00 07 00 DB 00 01 07 00 B6 FC 00 17 07 00 C4 FF 00 1E 00 04 07 00 02 07 00 C4 07 00 06 01 00 01 07 00 93
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                          
        //  -----  -----  -----  -----  ----------------------------------------------
        //  236    252    255    279    Lkotlinx/serialization/SerializationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    protected String composeName(@NotNull final String parentName, @NotNull final String childName) {
        Intrinsics.checkNotNullParameter(parentName, "parentName");
        Intrinsics.checkNotNullParameter(childName, "childName");
        return childName;
    }
    
    @NotNull
    @Override
    public CompositeDecoder beginStructure(@NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        final JsonElement currentObject = this.currentObject();
        final SerialKind kind = descriptor.getKind();
        CompositeDecoder compositeDecoder;
        if (Intrinsics.areEqual(kind, StructureKind.LIST.INSTANCE) || kind instanceof PolymorphicKind) {
            final Json json = this.getJson();
            final AbstractJsonTreeDecoder this_$iv = this;
            final int $i$f$cast = 0;
            final String serialName$iv$iv = descriptor.getSerialName();
            final int $i$f$cast2 = 0;
            if (!(currentObject instanceof JsonArray)) {
                final int n = -1;
                final StringBuilder append = new StringBuilder().append("Expected ").append(Reflection.getOrCreateKotlinClass(JsonArray.class).getSimpleName()).append(", but had ").append(Reflection.getOrCreateKotlinClass(currentObject.getClass()).getSimpleName()).append(" as the serialized body of ").append(serialName$iv$iv).append(" at element: ");
                final int offset = n;
                final int n2 = 0;
                throw JsonExceptionsKt.JsonDecodingException(offset, append.append(this_$iv.renderTagStack()).toString(), currentObject.toString());
            }
            compositeDecoder = new JsonTreeListDecoder(json, (JsonArray)currentObject);
        }
        else if (Intrinsics.areEqual(kind, StructureKind.MAP.INSTANCE)) {
            final Json $this$selectMapMode$iv = this.getJson();
            final int $i$f$selectMapMode = 0;
            final SerialDescriptor keyDescriptor$iv = WriteModeKt.carrierDescriptor(descriptor.getElementDescriptor(0), $this$selectMapMode$iv.getSerializersModule());
            final SerialKind keyKind$iv = keyDescriptor$iv.getKind();
            AbstractJsonTreeDecoder abstractJsonTreeDecoder;
            if (keyKind$iv instanceof PrimitiveKind || Intrinsics.areEqual(keyKind$iv, SerialKind.ENUM.INSTANCE)) {
                final int n3 = 0;
                final JsonTreeMapDecoder jsonTreeMapDecoder;
                abstractJsonTreeDecoder = jsonTreeMapDecoder;
                final Json json2 = this.getJson();
                final AbstractJsonTreeDecoder this_$iv2 = this;
                final int $i$f$cast3 = 0;
                final String serialName$iv$iv2 = descriptor.getSerialName();
                final int $i$f$cast4 = 0;
                if (!(currentObject instanceof JsonObject)) {
                    final int n4 = -1;
                    final StringBuilder append2 = new StringBuilder().append("Expected ").append(Reflection.getOrCreateKotlinClass(JsonObject.class).getSimpleName()).append(", but had ").append(Reflection.getOrCreateKotlinClass(currentObject.getClass()).getSimpleName()).append(" as the serialized body of ").append(serialName$iv$iv2).append(" at element: ");
                    final int offset2 = n4;
                    final int n5 = 0;
                    throw JsonExceptionsKt.JsonDecodingException(offset2, append2.append(this_$iv2.renderTagStack()).toString(), currentObject.toString());
                }
                jsonTreeMapDecoder = new JsonTreeMapDecoder(json2, (JsonObject)currentObject);
            }
            else {
                if (!$this$selectMapMode$iv.getConfiguration().getAllowStructuredMapKeys()) {
                    throw JsonExceptionsKt.InvalidKeyKindException(keyDescriptor$iv);
                }
                final int n6 = 0;
                final JsonTreeListDecoder jsonTreeListDecoder;
                abstractJsonTreeDecoder = jsonTreeListDecoder;
                final Json json3 = this.getJson();
                final AbstractJsonTreeDecoder this_$iv2 = this;
                final int $i$f$cast3 = 0;
                final String serialName$iv$iv2 = descriptor.getSerialName();
                final int $i$f$cast4 = 0;
                if (!(currentObject instanceof JsonArray)) {
                    final int n7 = -1;
                    final StringBuilder append3 = new StringBuilder().append("Expected ").append(Reflection.getOrCreateKotlinClass(JsonArray.class).getSimpleName()).append(", but had ").append(Reflection.getOrCreateKotlinClass(currentObject.getClass()).getSimpleName()).append(" as the serialized body of ").append(serialName$iv$iv2).append(" at element: ");
                    final int offset3 = n7;
                    final int n5 = 0;
                    throw JsonExceptionsKt.JsonDecodingException(offset3, append3.append(this_$iv2.renderTagStack()).toString(), currentObject.toString());
                }
                jsonTreeListDecoder = new JsonTreeListDecoder(json3, (JsonArray)currentObject);
            }
            compositeDecoder = abstractJsonTreeDecoder;
        }
        else {
            final Json json4 = this.getJson();
            final AbstractJsonTreeDecoder this_$iv = this;
            final int $i$f$cast = 0;
            final String serialName$iv$iv = descriptor.getSerialName();
            final int $i$f$cast2 = 0;
            if (!(currentObject instanceof JsonObject)) {
                final int n8 = -1;
                final StringBuilder append4 = new StringBuilder().append("Expected ").append(Reflection.getOrCreateKotlinClass(JsonObject.class).getSimpleName()).append(", but had ").append(Reflection.getOrCreateKotlinClass(currentObject.getClass()).getSimpleName()).append(" as the serialized body of ").append(serialName$iv$iv).append(" at element: ");
                final int offset4 = n8;
                final int n2 = 0;
                throw JsonExceptionsKt.JsonDecodingException(offset4, append4.append(this_$iv.renderTagStack()).toString(), currentObject.toString());
            }
            compositeDecoder = new JsonTreeDecoder(json4, (JsonObject)currentObject, this.polymorphicDiscriminator, null, 8, null);
        }
        return compositeDecoder;
    }
    
    @Override
    public void endStructure(@NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }
    
    @Override
    public boolean decodeNotNullMark() {
        return !(this.currentObject() instanceof JsonNull);
    }
    
    @NotNull
    protected final JsonPrimitive getPrimitiveValue(@NotNull final String tag, @NotNull final SerialDescriptor descriptor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "tag"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* descriptor */
        //     8: ldc_w           "descriptor"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: iconst_0       
        //    15: istore_3        /* $i$f$getPrimitiveValue */
        //    16: aload_0         /* this */
        //    17: astore          4
        //    19: aload_0         /* this */
        //    20: aload_1         /* tag */
        //    21: invokestatic    kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.access$currentElement:(Lkotlinx/serialization/json/internal/AbstractJsonTreeDecoder;Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;
        //    24: astore          5
        //    26: aload_2         /* descriptor */
        //    27: invokeinterface kotlinx/serialization/descriptors/SerialDescriptor.getSerialName:()Ljava/lang/String;
        //    32: astore          serialName$iv
        //    34: iconst_0       
        //    35: istore          $i$f$cast
        //    37: iconst_0       
        //    38: istore          $i$f$cast
        //    40: aload           value$iv
        //    42: instanceof      Lkotlinx/serialization/json/JsonPrimitive;
        //    45: ifne            150
        //    48: iconst_m1      
        //    49: new             Ljava/lang/StringBuilder;
        //    52: dup            
        //    53: invokespecial   java/lang/StringBuilder.<init>:()V
        //    56: ldc             "Expected "
        //    58: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    61: ldc_w           Lkotlinx/serialization/json/JsonPrimitive;.class
        //    64: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    67: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //    72: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    75: ldc             ", but had "
        //    77: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    80: aload           value$iv
        //    82: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    85: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    88: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //    93: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    96: ldc             " as the serialized body of "
        //    98: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   101: aload           serialName$iv
        //   103: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   106: ldc             " at element: "
        //   108: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   111: astore          9
        //   113: istore          10
        //   115: iconst_0       
        //   116: istore          $i$a$-cast-AbstractJsonTreeDecoder$cast$2$iv
        //   118: aload           this_$iv
        //   120: aload_1         /* tag */
        //   121: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.renderTagStack:(Ljava/lang/String;)Ljava/lang/String;
        //   124: astore          12
        //   126: iload           10
        //   128: aload           9
        //   130: aload           12
        //   132: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   135: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   138: aload           value$iv
        //   140: invokevirtual   kotlinx/serialization/json/JsonElement.toString:()Ljava/lang/String;
        //   143: checkcast       Ljava/lang/CharSequence;
        //   146: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.JsonDecodingException:(ILjava/lang/String;Ljava/lang/CharSequence;)Lkotlinx/serialization/json/internal/JsonDecodingException;
        //   149: athrow         
        //   150: aload           value$iv
        //   152: nop            
        //   153: checkcast       Lkotlinx/serialization/json/JsonPrimitive;
        //   156: areturn        
        //    StackMapTable: 00 01 FF 00 96 00 09 07 00 02 07 00 8E 07 00 D6 01 07 00 02 07 00 97 07 00 8E 01 01 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final <T> T getPrimitiveValue(final String tag, final String primitiveName, final Function1<? super JsonPrimitive, ? extends T> convert) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore          $i$f$getPrimitiveValue
        //     3: aload_0         /* this */
        //     4: astore          6
        //     6: aload_0         /* this */
        //     7: aload_1         /* tag */
        //     8: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.currentElement:(Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;
        //    11: astore          value$iv
        //    13: iconst_0       
        //    14: istore          $i$f$cast
        //    16: iconst_0       
        //    17: istore          $i$f$cast
        //    19: aload           value$iv
        //    21: instanceof      Lkotlinx/serialization/json/JsonPrimitive;
        //    24: ifne            128
        //    27: iconst_m1      
        //    28: new             Ljava/lang/StringBuilder;
        //    31: dup            
        //    32: invokespecial   java/lang/StringBuilder.<init>:()V
        //    35: ldc             "Expected "
        //    37: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    40: ldc_w           Lkotlinx/serialization/json/JsonPrimitive;.class
        //    43: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    46: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //    51: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    54: ldc             ", but had "
        //    56: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    59: aload           value$iv
        //    61: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    64: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    67: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //    72: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    75: ldc             " as the serialized body of "
        //    77: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    80: aload_2         /* primitiveName */
        //    81: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    84: ldc             " at element: "
        //    86: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    89: astore          10
        //    91: istore          11
        //    93: iconst_0       
        //    94: istore          $i$a$-cast-AbstractJsonTreeDecoder$cast$2$iv
        //    96: aload           this_$iv
        //    98: aload_1         /* tag */
        //    99: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.renderTagStack:(Ljava/lang/String;)Ljava/lang/String;
        //   102: astore          13
        //   104: iload           11
        //   106: aload           10
        //   108: aload           13
        //   110: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   113: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   116: aload           value$iv
        //   118: invokevirtual   kotlinx/serialization/json/JsonElement.toString:()Ljava/lang/String;
        //   121: checkcast       Ljava/lang/CharSequence;
        //   124: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.JsonDecodingException:(ILjava/lang/String;Ljava/lang/CharSequence;)Lkotlinx/serialization/json/internal/JsonDecodingException;
        //   127: athrow         
        //   128: aload           value$iv
        //   130: nop            
        //   131: checkcast       Lkotlinx/serialization/json/JsonPrimitive;
        //   134: astore          literal
        //   136: nop            
        //   137: aload_3         /* convert */
        //   138: aload           literal
        //   140: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   145: dup            
        //   146: ifnonnull       167
        //   149: pop            
        //   150: aload_0         /* this */
        //   151: aload           literal
        //   153: aload_2         /* primitiveName */
        //   154: aload_1         /* tag */
        //   155: invokespecial   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.unparsedPrimitive:(Lkotlinx/serialization/json/JsonPrimitive;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void;
        //   158: pop            
        //   159: new             Lkotlin/KotlinNothingValueException;
        //   162: dup            
        //   163: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //   166: athrow         
        //   167: areturn        
        //   168: astore          e
        //   170: aload_0         /* this */
        //   171: aload           literal
        //   173: aload_2         /* primitiveName */
        //   174: aload_1         /* tag */
        //   175: invokespecial   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.unparsedPrimitive:(Lkotlinx/serialization/json/JsonPrimitive;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void;
        //   178: pop            
        //   179: new             Lkotlin/KotlinNothingValueException;
        //   182: dup            
        //   183: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //   186: athrow         
        //    Signature:
        //  <T:Ljava/lang/Object;>(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1<-Lkotlinx/serialization/json/JsonPrimitive;+TT;>;)TT;
        //    StackMapTable: 00 03 FF 00 80 00 0A 07 00 02 07 00 8E 07 00 8E 07 01 9F 01 00 07 00 02 07 00 97 01 01 00 00 FF 00 26 00 0A 07 00 02 07 00 8E 07 00 8E 07 01 9F 01 07 01 97 07 00 02 07 00 97 01 01 00 01 07 00 93 40 07 01 9D
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  136    168    168    187    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final Void unparsedPrimitive(final JsonPrimitive literal, final String primitive, final String tag) {
        final String type = StringsKt__StringsJVMKt.startsWith$default(primitive, "i", false, 2, null) ? ("an " + primitive) : ("a " + primitive);
        throw JsonExceptionsKt.JsonDecodingException(-1, "Failed to parse literal '" + literal + "' as " + type + " value at element: " + this.renderTagStack(tag), this.currentObject().toString());
    }
    
    @NotNull
    protected abstract JsonElement currentElement(@NotNull final String p0);
    
    @Override
    protected int decodeTaggedEnum(@NotNull final String tag, @NotNull final SerialDescriptor enumDescriptor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "tag"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* enumDescriptor */
        //     8: ldc_w           "enumDescriptor"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_2         /* enumDescriptor */
        //    15: aload_0         /* this */
        //    16: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.getJson:()Lkotlinx/serialization/json/Json;
        //    19: aload_0         /* this */
        //    20: astore_3        /* this_$iv */
        //    21: iconst_0       
        //    22: istore          $i$f$getPrimitiveValue
        //    24: aload_3         /* this_$iv */
        //    25: astore          5
        //    27: aload_3         /* this_$iv */
        //    28: aload_1         /* tag */
        //    29: invokestatic    kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.access$currentElement:(Lkotlinx/serialization/json/internal/AbstractJsonTreeDecoder;Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;
        //    32: astore          6
        //    34: aload_2         /* enumDescriptor */
        //    35: invokeinterface kotlinx/serialization/descriptors/SerialDescriptor.getSerialName:()Ljava/lang/String;
        //    40: astore          serialName$iv$iv
        //    42: iconst_0       
        //    43: istore          $i$f$cast
        //    45: iconst_0       
        //    46: istore          $i$f$cast
        //    48: aload           value$iv$iv
        //    50: instanceof      Lkotlinx/serialization/json/JsonPrimitive;
        //    53: ifne            158
        //    56: iconst_m1      
        //    57: new             Ljava/lang/StringBuilder;
        //    60: dup            
        //    61: invokespecial   java/lang/StringBuilder.<init>:()V
        //    64: ldc             "Expected "
        //    66: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    69: ldc_w           Lkotlinx/serialization/json/JsonPrimitive;.class
        //    72: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    75: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //    80: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    83: ldc             ", but had "
        //    85: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    88: aload           value$iv$iv
        //    90: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    93: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    96: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //   101: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   104: ldc             " as the serialized body of "
        //   106: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   109: aload           serialName$iv$iv
        //   111: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   114: ldc             " at element: "
        //   116: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   119: astore          10
        //   121: istore          11
        //   123: iconst_0       
        //   124: istore          $i$a$-cast-AbstractJsonTreeDecoder$cast$2$iv$iv
        //   126: aload           this_$iv$iv
        //   128: aload_1         /* tag */
        //   129: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.renderTagStack:(Ljava/lang/String;)Ljava/lang/String;
        //   132: astore          13
        //   134: iload           11
        //   136: aload           10
        //   138: aload           13
        //   140: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   143: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   146: aload           value$iv$iv
        //   148: invokevirtual   kotlinx/serialization/json/JsonElement.toString:()Ljava/lang/String;
        //   151: checkcast       Ljava/lang/CharSequence;
        //   154: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.JsonDecodingException:(ILjava/lang/String;Ljava/lang/CharSequence;)Lkotlinx/serialization/json/internal/JsonDecodingException;
        //   157: athrow         
        //   158: aload           value$iv$iv
        //   160: nop            
        //   161: checkcast       Lkotlinx/serialization/json/JsonPrimitive;
        //   164: nop            
        //   165: invokevirtual   kotlinx/serialization/json/JsonPrimitive.getContent:()Ljava/lang/String;
        //   168: aconst_null    
        //   169: iconst_4       
        //   170: aconst_null    
        //   171: invokestatic    kotlinx/serialization/json/internal/JsonNamesMapKt.getJsonNameIndexOrThrow$default:(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/json/Json;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)I
        //   174: ireturn        
        //    StackMapTable: 00 01 FF 00 9E 00 0A 07 00 02 07 00 8E 07 00 D6 07 00 02 01 07 00 02 07 00 97 07 00 8E 01 01 00 02 07 00 D6 07 00 7B
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    @Override
    protected Void decodeTaggedNull(@NotNull final String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return null;
    }
    
    @Override
    protected boolean decodeTaggedNotNullMark(@NotNull final String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return this.currentElement(tag) != JsonNull.INSTANCE;
    }
    
    @Override
    protected boolean decodeTaggedBoolean(@NotNull final String tag) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "tag"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: astore_2       
        //     9: ldc_w           "boolean"
        //    12: astore_3        /* primitiveName$iv */
        //    13: iconst_0       
        //    14: istore          $i$f$getPrimitiveValue
        //    16: aload_2         /* this_$iv */
        //    17: astore          5
        //    19: aload_2         /* this_$iv */
        //    20: aload_1         /* tag */
        //    21: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.currentElement:(Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;
        //    24: astore          value$iv$iv
        //    26: iconst_0       
        //    27: istore          $i$f$cast
        //    29: iconst_0       
        //    30: istore          $i$f$cast
        //    32: aload           value$iv$iv
        //    34: instanceof      Lkotlinx/serialization/json/JsonPrimitive;
        //    37: ifne            141
        //    40: iconst_m1      
        //    41: new             Ljava/lang/StringBuilder;
        //    44: dup            
        //    45: invokespecial   java/lang/StringBuilder.<init>:()V
        //    48: ldc             "Expected "
        //    50: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    53: ldc_w           Lkotlinx/serialization/json/JsonPrimitive;.class
        //    56: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    59: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //    64: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    67: ldc             ", but had "
        //    69: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    72: aload           value$iv$iv
        //    74: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    77: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    80: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //    85: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    88: ldc             " as the serialized body of "
        //    90: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    93: aload_3         /* primitiveName$iv */
        //    94: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    97: ldc             " at element: "
        //    99: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   102: astore          9
        //   104: istore          10
        //   106: iconst_0       
        //   107: istore          $i$a$-cast-AbstractJsonTreeDecoder$cast$2$iv$iv
        //   109: aload           this_$iv$iv
        //   111: aload_1         /* tag */
        //   112: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.renderTagStack:(Ljava/lang/String;)Ljava/lang/String;
        //   115: astore          12
        //   117: iload           10
        //   119: aload           9
        //   121: aload           12
        //   123: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   126: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   129: aload           value$iv$iv
        //   131: invokevirtual   kotlinx/serialization/json/JsonElement.toString:()Ljava/lang/String;
        //   134: checkcast       Ljava/lang/CharSequence;
        //   137: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.JsonDecodingException:(ILjava/lang/String;Ljava/lang/CharSequence;)Lkotlinx/serialization/json/internal/JsonDecodingException;
        //   140: athrow         
        //   141: aload           value$iv$iv
        //   143: nop            
        //   144: checkcast       Lkotlinx/serialization/json/JsonPrimitive;
        //   147: astore          literal$iv
        //   149: nop            
        //   150: aload           literal$iv
        //   152: astore          p0
        //   154: iconst_0       
        //   155: istore          $i$a$-getPrimitiveValue-AbstractJsonTreeDecoder$decodeTaggedBoolean$1
        //   157: aload           p0
        //   159: invokestatic    kotlinx/serialization/json/JsonElementKt.getBooleanOrNull:(Lkotlinx/serialization/json/JsonPrimitive;)Ljava/lang/Boolean;
        //   162: dup            
        //   163: ifnonnull       203
        //   166: pop            
        //   167: aload_2         /* this_$iv */
        //   168: aload           literal$iv
        //   170: aload_3         /* primitiveName$iv */
        //   171: aload_1         /* tag */
        //   172: invokespecial   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.unparsedPrimitive:(Lkotlinx/serialization/json/JsonPrimitive;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void;
        //   175: pop            
        //   176: new             Lkotlin/KotlinNothingValueException;
        //   179: dup            
        //   180: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //   183: athrow         
        //   184: astore          e$iv
        //   186: aload_2         /* this_$iv */
        //   187: aload           literal$iv
        //   189: aload_3         /* primitiveName$iv */
        //   190: aload_1         /* tag */
        //   191: invokespecial   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.unparsedPrimitive:(Lkotlinx/serialization/json/JsonPrimitive;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void;
        //   194: pop            
        //   195: new             Lkotlin/KotlinNothingValueException;
        //   198: dup            
        //   199: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //   202: athrow         
        //   203: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   206: ireturn        
        //    StackMapTable: 00 03 FF 00 8D 00 09 07 00 02 07 00 8E 07 00 02 07 00 8E 01 07 00 02 07 00 97 01 01 00 00 FF 00 2A 00 0E 07 00 02 07 00 8E 07 00 02 07 00 8E 01 07 00 02 07 00 97 01 01 00 00 00 00 07 01 97 00 01 07 01 9D FF 00 12 00 10 07 00 02 07 00 8E 07 00 02 07 00 8E 01 07 00 02 07 00 97 01 01 00 00 00 00 07 01 97 07 01 97 01 00 01 07 01 DB
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  149    184    184    203    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    protected byte decodeTaggedByte(@NotNull final String tag) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "tag"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: astore_2       
        //     9: ldc_w           "byte"
        //    12: astore_3        /* primitiveName$iv */
        //    13: iconst_0       
        //    14: istore          $i$f$getPrimitiveValue
        //    16: aload_2         /* this_$iv */
        //    17: astore          5
        //    19: aload_2         /* this_$iv */
        //    20: aload_1         /* tag */
        //    21: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.currentElement:(Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;
        //    24: astore          value$iv$iv
        //    26: iconst_0       
        //    27: istore          $i$f$cast
        //    29: iconst_0       
        //    30: istore          $i$f$cast
        //    32: aload           value$iv$iv
        //    34: instanceof      Lkotlinx/serialization/json/JsonPrimitive;
        //    37: ifne            141
        //    40: iconst_m1      
        //    41: new             Ljava/lang/StringBuilder;
        //    44: dup            
        //    45: invokespecial   java/lang/StringBuilder.<init>:()V
        //    48: ldc             "Expected "
        //    50: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    53: ldc_w           Lkotlinx/serialization/json/JsonPrimitive;.class
        //    56: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    59: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //    64: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    67: ldc             ", but had "
        //    69: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    72: aload           value$iv$iv
        //    74: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    77: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    80: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //    85: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    88: ldc             " as the serialized body of "
        //    90: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    93: aload_3         /* primitiveName$iv */
        //    94: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    97: ldc             " at element: "
        //    99: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   102: astore          9
        //   104: istore          10
        //   106: iconst_0       
        //   107: istore          $i$a$-cast-AbstractJsonTreeDecoder$cast$2$iv$iv
        //   109: aload           this_$iv$iv
        //   111: aload_1         /* tag */
        //   112: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.renderTagStack:(Ljava/lang/String;)Ljava/lang/String;
        //   115: astore          12
        //   117: iload           10
        //   119: aload           9
        //   121: aload           12
        //   123: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   126: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   129: aload           value$iv$iv
        //   131: invokevirtual   kotlinx/serialization/json/JsonElement.toString:()Ljava/lang/String;
        //   134: checkcast       Ljava/lang/CharSequence;
        //   137: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.JsonDecodingException:(ILjava/lang/String;Ljava/lang/CharSequence;)Lkotlinx/serialization/json/internal/JsonDecodingException;
        //   140: athrow         
        //   141: aload           value$iv$iv
        //   143: nop            
        //   144: checkcast       Lkotlinx/serialization/json/JsonPrimitive;
        //   147: astore          literal$iv
        //   149: nop            
        //   150: aload           literal$iv
        //   152: astore          $this$decodeTaggedByte_u24lambda_u246
        //   154: iconst_0       
        //   155: istore          $i$a$-getPrimitiveValue-AbstractJsonTreeDecoder$decodeTaggedByte$1
        //   157: aload           $this$decodeTaggedByte_u24lambda_u246
        //   159: invokestatic    kotlinx/serialization/json/JsonElementKt.getInt:(Lkotlinx/serialization/json/JsonPrimitive;)I
        //   162: istore          result
        //   164: bipush          -128
        //   166: iload           result
        //   168: if_icmpgt       186
        //   171: iload           result
        //   173: bipush          127
        //   175: if_icmpgt       182
        //   178: iconst_1       
        //   179: goto            187
        //   182: iconst_0       
        //   183: goto            187
        //   186: iconst_0       
        //   187: ifeq            199
        //   190: iload           result
        //   192: i2b            
        //   193: invokestatic    java/lang/Byte.valueOf:(B)Ljava/lang/Byte;
        //   196: goto            200
        //   199: aconst_null    
        //   200: dup            
        //   201: ifnonnull       241
        //   204: pop            
        //   205: aload_2         /* this_$iv */
        //   206: aload           literal$iv
        //   208: aload_3         /* primitiveName$iv */
        //   209: aload_1         /* tag */
        //   210: invokespecial   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.unparsedPrimitive:(Lkotlinx/serialization/json/JsonPrimitive;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void;
        //   213: pop            
        //   214: new             Lkotlin/KotlinNothingValueException;
        //   217: dup            
        //   218: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //   221: athrow         
        //   222: astore          e$iv
        //   224: aload_2         /* this_$iv */
        //   225: aload           literal$iv
        //   227: aload_3         /* primitiveName$iv */
        //   228: aload_1         /* tag */
        //   229: invokespecial   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.unparsedPrimitive:(Lkotlinx/serialization/json/JsonPrimitive;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void;
        //   232: pop            
        //   233: new             Lkotlin/KotlinNothingValueException;
        //   236: dup            
        //   237: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //   240: athrow         
        //   241: checkcast       Ljava/lang/Number;
        //   244: invokevirtual   java/lang/Number.byteValue:()B
        //   247: ireturn        
        //    StackMapTable: 00 08 FF 00 8D 00 09 07 00 02 07 00 8E 07 00 02 07 00 8E 01 07 00 02 07 00 97 01 01 00 00 FF 00 28 00 11 07 00 02 07 00 8E 07 00 02 07 00 8E 01 07 00 02 07 00 97 01 01 00 00 00 00 07 01 97 07 01 97 01 01 00 00 03 40 01 0B 40 07 01 EC FF 00 15 00 0E 07 00 02 07 00 8E 07 00 02 07 00 8E 01 07 00 02 07 00 97 01 01 00 00 00 00 07 01 97 00 01 07 01 9D FF 00 12 00 11 07 00 02 07 00 8E 07 00 02 07 00 8E 01 07 00 02 07 00 97 01 01 00 00 00 00 07 01 97 07 01 97 01 01 00 01 07 01 EC
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  149    222    222    241    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    protected short decodeTaggedShort(@NotNull final String tag) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "tag"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: astore_2       
        //     9: ldc_w           "short"
        //    12: astore_3        /* primitiveName$iv */
        //    13: iconst_0       
        //    14: istore          $i$f$getPrimitiveValue
        //    16: aload_2         /* this_$iv */
        //    17: astore          5
        //    19: aload_2         /* this_$iv */
        //    20: aload_1         /* tag */
        //    21: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.currentElement:(Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;
        //    24: astore          value$iv$iv
        //    26: iconst_0       
        //    27: istore          $i$f$cast
        //    29: iconst_0       
        //    30: istore          $i$f$cast
        //    32: aload           value$iv$iv
        //    34: instanceof      Lkotlinx/serialization/json/JsonPrimitive;
        //    37: ifne            141
        //    40: iconst_m1      
        //    41: new             Ljava/lang/StringBuilder;
        //    44: dup            
        //    45: invokespecial   java/lang/StringBuilder.<init>:()V
        //    48: ldc             "Expected "
        //    50: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    53: ldc_w           Lkotlinx/serialization/json/JsonPrimitive;.class
        //    56: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    59: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //    64: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    67: ldc             ", but had "
        //    69: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    72: aload           value$iv$iv
        //    74: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    77: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    80: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //    85: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    88: ldc             " as the serialized body of "
        //    90: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    93: aload_3         /* primitiveName$iv */
        //    94: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    97: ldc             " at element: "
        //    99: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   102: astore          9
        //   104: istore          10
        //   106: iconst_0       
        //   107: istore          $i$a$-cast-AbstractJsonTreeDecoder$cast$2$iv$iv
        //   109: aload           this_$iv$iv
        //   111: aload_1         /* tag */
        //   112: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.renderTagStack:(Ljava/lang/String;)Ljava/lang/String;
        //   115: astore          12
        //   117: iload           10
        //   119: aload           9
        //   121: aload           12
        //   123: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   126: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   129: aload           value$iv$iv
        //   131: invokevirtual   kotlinx/serialization/json/JsonElement.toString:()Ljava/lang/String;
        //   134: checkcast       Ljava/lang/CharSequence;
        //   137: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.JsonDecodingException:(ILjava/lang/String;Ljava/lang/CharSequence;)Lkotlinx/serialization/json/internal/JsonDecodingException;
        //   140: athrow         
        //   141: aload           value$iv$iv
        //   143: nop            
        //   144: checkcast       Lkotlinx/serialization/json/JsonPrimitive;
        //   147: astore          literal$iv
        //   149: nop            
        //   150: aload           literal$iv
        //   152: astore          $this$decodeTaggedShort_u24lambda_u247
        //   154: iconst_0       
        //   155: istore          $i$a$-getPrimitiveValue-AbstractJsonTreeDecoder$decodeTaggedShort$1
        //   157: aload           $this$decodeTaggedShort_u24lambda_u247
        //   159: invokestatic    kotlinx/serialization/json/JsonElementKt.getInt:(Lkotlinx/serialization/json/JsonPrimitive;)I
        //   162: istore          result
        //   164: sipush          -32768
        //   167: iload           result
        //   169: if_icmpgt       188
        //   172: iload           result
        //   174: sipush          32767
        //   177: if_icmpgt       184
        //   180: iconst_1       
        //   181: goto            189
        //   184: iconst_0       
        //   185: goto            189
        //   188: iconst_0       
        //   189: ifeq            201
        //   192: iload           result
        //   194: i2s            
        //   195: invokestatic    java/lang/Short.valueOf:(S)Ljava/lang/Short;
        //   198: goto            202
        //   201: aconst_null    
        //   202: dup            
        //   203: ifnonnull       243
        //   206: pop            
        //   207: aload_2         /* this_$iv */
        //   208: aload           literal$iv
        //   210: aload_3         /* primitiveName$iv */
        //   211: aload_1         /* tag */
        //   212: invokespecial   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.unparsedPrimitive:(Lkotlinx/serialization/json/JsonPrimitive;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void;
        //   215: pop            
        //   216: new             Lkotlin/KotlinNothingValueException;
        //   219: dup            
        //   220: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //   223: athrow         
        //   224: astore          e$iv
        //   226: aload_2         /* this_$iv */
        //   227: aload           literal$iv
        //   229: aload_3         /* primitiveName$iv */
        //   230: aload_1         /* tag */
        //   231: invokespecial   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.unparsedPrimitive:(Lkotlinx/serialization/json/JsonPrimitive;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void;
        //   234: pop            
        //   235: new             Lkotlin/KotlinNothingValueException;
        //   238: dup            
        //   239: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //   242: athrow         
        //   243: checkcast       Ljava/lang/Number;
        //   246: invokevirtual   java/lang/Number.shortValue:()S
        //   249: ireturn        
        //    StackMapTable: 00 08 FF 00 8D 00 09 07 00 02 07 00 8E 07 00 02 07 00 8E 01 07 00 02 07 00 97 01 01 00 00 FF 00 2A 00 11 07 00 02 07 00 8E 07 00 02 07 00 8E 01 07 00 02 07 00 97 01 01 00 00 00 00 07 01 97 07 01 97 01 01 00 00 03 40 01 0B 40 07 01 FE FF 00 15 00 0E 07 00 02 07 00 8E 07 00 02 07 00 8E 01 07 00 02 07 00 97 01 01 00 00 00 00 07 01 97 00 01 07 01 9D FF 00 12 00 11 07 00 02 07 00 8E 07 00 02 07 00 8E 01 07 00 02 07 00 97 01 01 00 00 00 00 07 01 97 07 01 97 01 01 00 01 07 01 FE
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  149    224    224    243    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    protected int decodeTaggedInt(@NotNull final String tag) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "tag"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: astore_2       
        //     9: ldc_w           "int"
        //    12: astore_3        /* primitiveName$iv */
        //    13: iconst_0       
        //    14: istore          $i$f$getPrimitiveValue
        //    16: aload_2         /* this_$iv */
        //    17: astore          5
        //    19: aload_2         /* this_$iv */
        //    20: aload_1         /* tag */
        //    21: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.currentElement:(Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;
        //    24: astore          value$iv$iv
        //    26: iconst_0       
        //    27: istore          $i$f$cast
        //    29: iconst_0       
        //    30: istore          $i$f$cast
        //    32: aload           value$iv$iv
        //    34: instanceof      Lkotlinx/serialization/json/JsonPrimitive;
        //    37: ifne            141
        //    40: iconst_m1      
        //    41: new             Ljava/lang/StringBuilder;
        //    44: dup            
        //    45: invokespecial   java/lang/StringBuilder.<init>:()V
        //    48: ldc             "Expected "
        //    50: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    53: ldc_w           Lkotlinx/serialization/json/JsonPrimitive;.class
        //    56: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    59: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //    64: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    67: ldc             ", but had "
        //    69: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    72: aload           value$iv$iv
        //    74: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    77: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    80: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //    85: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    88: ldc             " as the serialized body of "
        //    90: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    93: aload_3         /* primitiveName$iv */
        //    94: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    97: ldc             " at element: "
        //    99: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   102: astore          9
        //   104: istore          10
        //   106: iconst_0       
        //   107: istore          $i$a$-cast-AbstractJsonTreeDecoder$cast$2$iv$iv
        //   109: aload           this_$iv$iv
        //   111: aload_1         /* tag */
        //   112: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.renderTagStack:(Ljava/lang/String;)Ljava/lang/String;
        //   115: astore          12
        //   117: iload           10
        //   119: aload           9
        //   121: aload           12
        //   123: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   126: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   129: aload           value$iv$iv
        //   131: invokevirtual   kotlinx/serialization/json/JsonElement.toString:()Ljava/lang/String;
        //   134: checkcast       Ljava/lang/CharSequence;
        //   137: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.JsonDecodingException:(ILjava/lang/String;Ljava/lang/CharSequence;)Lkotlinx/serialization/json/internal/JsonDecodingException;
        //   140: athrow         
        //   141: aload           value$iv$iv
        //   143: nop            
        //   144: checkcast       Lkotlinx/serialization/json/JsonPrimitive;
        //   147: astore          literal$iv
        //   149: nop            
        //   150: aload           literal$iv
        //   152: astore          $this$decodeTaggedInt_u24lambda_u248
        //   154: iconst_0       
        //   155: istore          $i$a$-getPrimitiveValue-AbstractJsonTreeDecoder$decodeTaggedInt$1
        //   157: aload           $this$decodeTaggedInt_u24lambda_u248
        //   159: invokestatic    kotlinx/serialization/json/JsonElementKt.getInt:(Lkotlinx/serialization/json/JsonPrimitive;)I
        //   162: goto            184
        //   165: astore          e$iv
        //   167: aload_2         /* this_$iv */
        //   168: aload           literal$iv
        //   170: aload_3         /* primitiveName$iv */
        //   171: aload_1         /* tag */
        //   172: invokespecial   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.unparsedPrimitive:(Lkotlinx/serialization/json/JsonPrimitive;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void;
        //   175: pop            
        //   176: new             Lkotlin/KotlinNothingValueException;
        //   179: dup            
        //   180: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //   183: athrow         
        //   184: ireturn        
        //    StackMapTable: 00 03 FF 00 8D 00 09 07 00 02 07 00 8E 07 00 02 07 00 8E 01 07 00 02 07 00 97 01 01 00 00 FF 00 17 00 0E 07 00 02 07 00 8E 07 00 02 07 00 8E 01 07 00 02 07 00 97 01 01 00 00 00 00 07 01 97 00 01 07 01 9D FF 00 12 00 10 07 00 02 07 00 8E 07 00 02 07 00 8E 01 07 00 02 07 00 97 01 01 00 00 00 00 07 01 97 07 01 97 01 00 01 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  149    165    165    184    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    protected long decodeTaggedLong(@NotNull final String tag) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "tag"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: astore_2       
        //     9: ldc_w           "long"
        //    12: astore_3        /* primitiveName$iv */
        //    13: iconst_0       
        //    14: istore          $i$f$getPrimitiveValue
        //    16: aload_2         /* this_$iv */
        //    17: astore          5
        //    19: aload_2         /* this_$iv */
        //    20: aload_1         /* tag */
        //    21: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.currentElement:(Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;
        //    24: astore          value$iv$iv
        //    26: iconst_0       
        //    27: istore          $i$f$cast
        //    29: iconst_0       
        //    30: istore          $i$f$cast
        //    32: aload           value$iv$iv
        //    34: instanceof      Lkotlinx/serialization/json/JsonPrimitive;
        //    37: ifne            141
        //    40: iconst_m1      
        //    41: new             Ljava/lang/StringBuilder;
        //    44: dup            
        //    45: invokespecial   java/lang/StringBuilder.<init>:()V
        //    48: ldc             "Expected "
        //    50: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    53: ldc_w           Lkotlinx/serialization/json/JsonPrimitive;.class
        //    56: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    59: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //    64: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    67: ldc             ", but had "
        //    69: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    72: aload           value$iv$iv
        //    74: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    77: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    80: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //    85: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    88: ldc             " as the serialized body of "
        //    90: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    93: aload_3         /* primitiveName$iv */
        //    94: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    97: ldc             " at element: "
        //    99: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   102: astore          9
        //   104: istore          10
        //   106: iconst_0       
        //   107: istore          $i$a$-cast-AbstractJsonTreeDecoder$cast$2$iv$iv
        //   109: aload           this_$iv$iv
        //   111: aload_1         /* tag */
        //   112: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.renderTagStack:(Ljava/lang/String;)Ljava/lang/String;
        //   115: astore          12
        //   117: iload           10
        //   119: aload           9
        //   121: aload           12
        //   123: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   126: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   129: aload           value$iv$iv
        //   131: invokevirtual   kotlinx/serialization/json/JsonElement.toString:()Ljava/lang/String;
        //   134: checkcast       Ljava/lang/CharSequence;
        //   137: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.JsonDecodingException:(ILjava/lang/String;Ljava/lang/CharSequence;)Lkotlinx/serialization/json/internal/JsonDecodingException;
        //   140: athrow         
        //   141: aload           value$iv$iv
        //   143: nop            
        //   144: checkcast       Lkotlinx/serialization/json/JsonPrimitive;
        //   147: astore          literal$iv
        //   149: nop            
        //   150: aload           literal$iv
        //   152: astore          $this$decodeTaggedLong_u24lambda_u249
        //   154: iconst_0       
        //   155: istore          $i$a$-getPrimitiveValue-AbstractJsonTreeDecoder$decodeTaggedLong$1
        //   157: aload           $this$decodeTaggedLong_u24lambda_u249
        //   159: invokestatic    kotlinx/serialization/json/JsonElementKt.getLong:(Lkotlinx/serialization/json/JsonPrimitive;)J
        //   162: goto            184
        //   165: astore          e$iv
        //   167: aload_2         /* this_$iv */
        //   168: aload           literal$iv
        //   170: aload_3         /* primitiveName$iv */
        //   171: aload_1         /* tag */
        //   172: invokespecial   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.unparsedPrimitive:(Lkotlinx/serialization/json/JsonPrimitive;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void;
        //   175: pop            
        //   176: new             Lkotlin/KotlinNothingValueException;
        //   179: dup            
        //   180: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //   183: athrow         
        //   184: lreturn        
        //    StackMapTable: 00 03 FF 00 8D 00 09 07 00 02 07 00 8E 07 00 02 07 00 8E 01 07 00 02 07 00 97 01 01 00 00 FF 00 17 00 0E 07 00 02 07 00 8E 07 00 02 07 00 8E 01 07 00 02 07 00 97 01 01 00 00 00 00 07 01 97 00 01 07 01 9D FF 00 12 00 10 07 00 02 07 00 8E 07 00 02 07 00 8E 01 07 00 02 07 00 97 01 01 00 00 00 00 07 01 97 07 01 97 01 00 01 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  149    165    165    184    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    protected float decodeTaggedFloat(@NotNull final String tag) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "tag"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: astore_3       
        //     9: ldc_w           "float"
        //    12: astore          primitiveName$iv
        //    14: iconst_0       
        //    15: istore          $i$f$getPrimitiveValue
        //    17: aload_3         /* this_$iv */
        //    18: astore          6
        //    20: aload_3         /* this_$iv */
        //    21: aload_1         /* tag */
        //    22: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.currentElement:(Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;
        //    25: astore          value$iv$iv
        //    27: iconst_0       
        //    28: istore          $i$f$cast
        //    30: iconst_0       
        //    31: istore          $i$f$cast
        //    33: aload           value$iv$iv
        //    35: instanceof      Lkotlinx/serialization/json/JsonPrimitive;
        //    38: ifne            143
        //    41: iconst_m1      
        //    42: new             Ljava/lang/StringBuilder;
        //    45: dup            
        //    46: invokespecial   java/lang/StringBuilder.<init>:()V
        //    49: ldc             "Expected "
        //    51: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    54: ldc_w           Lkotlinx/serialization/json/JsonPrimitive;.class
        //    57: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    60: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //    65: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    68: ldc             ", but had "
        //    70: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    73: aload           value$iv$iv
        //    75: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    78: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    81: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //    86: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    89: ldc             " as the serialized body of "
        //    91: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    94: aload           primitiveName$iv
        //    96: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    99: ldc             " at element: "
        //   101: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   104: astore          10
        //   106: istore          11
        //   108: iconst_0       
        //   109: istore          $i$a$-cast-AbstractJsonTreeDecoder$cast$2$iv$iv
        //   111: aload           this_$iv$iv
        //   113: aload_1         /* tag */
        //   114: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.renderTagStack:(Ljava/lang/String;)Ljava/lang/String;
        //   117: astore          13
        //   119: iload           11
        //   121: aload           10
        //   123: aload           13
        //   125: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   128: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   131: aload           value$iv$iv
        //   133: invokevirtual   kotlinx/serialization/json/JsonElement.toString:()Ljava/lang/String;
        //   136: checkcast       Ljava/lang/CharSequence;
        //   139: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.JsonDecodingException:(ILjava/lang/String;Ljava/lang/CharSequence;)Lkotlinx/serialization/json/internal/JsonDecodingException;
        //   142: athrow         
        //   143: aload           value$iv$iv
        //   145: nop            
        //   146: checkcast       Lkotlinx/serialization/json/JsonPrimitive;
        //   149: astore          literal$iv
        //   151: nop            
        //   152: aload           literal$iv
        //   154: astore          $this$decodeTaggedFloat_u24lambda_u2410
        //   156: iconst_0       
        //   157: istore          $i$a$-getPrimitiveValue-AbstractJsonTreeDecoder$decodeTaggedFloat$result$1
        //   159: aload           $this$decodeTaggedFloat_u24lambda_u2410
        //   161: invokestatic    kotlinx/serialization/json/JsonElementKt.getFloat:(Lkotlinx/serialization/json/JsonPrimitive;)F
        //   164: goto            187
        //   167: astore          e$iv
        //   169: aload_3         /* this_$iv */
        //   170: aload           literal$iv
        //   172: aload           primitiveName$iv
        //   174: aload_1         /* tag */
        //   175: invokespecial   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.unparsedPrimitive:(Lkotlinx/serialization/json/JsonPrimitive;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void;
        //   178: pop            
        //   179: new             Lkotlin/KotlinNothingValueException;
        //   182: dup            
        //   183: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //   186: athrow         
        //   187: fstore_2        /* result */
        //   188: aload_0         /* this */
        //   189: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.getJson:()Lkotlinx/serialization/json/Json;
        //   192: invokevirtual   kotlinx/serialization/json/Json.getConfiguration:()Lkotlinx/serialization/json/JsonConfiguration;
        //   195: invokevirtual   kotlinx/serialization/json/JsonConfiguration.getAllowSpecialFloatingPointValues:()Z
        //   198: istore_3        /* specialFp */
        //   199: iload_3         /* specialFp */
        //   200: ifne            230
        //   203: fload_2         /* result */
        //   204: fstore          4
        //   206: fload           4
        //   208: invokestatic    java/lang/Float.isInfinite:(F)Z
        //   211: ifne            226
        //   214: fload           4
        //   216: invokestatic    java/lang/Float.isNaN:(F)Z
        //   219: ifne            226
        //   222: iconst_1       
        //   223: goto            227
        //   226: iconst_0       
        //   227: ifeq            232
        //   230: fload_2         /* result */
        //   231: freturn        
        //   232: fload_2         /* result */
        //   233: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   236: checkcast       Ljava/lang/Number;
        //   239: aload_1         /* tag */
        //   240: aload_0         /* this */
        //   241: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.currentObject:()Lkotlinx/serialization/json/JsonElement;
        //   244: invokevirtual   kotlinx/serialization/json/JsonElement.toString:()Ljava/lang/String;
        //   247: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.InvalidFloatingPointDecoded:(Ljava/lang/Number;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/serialization/json/internal/JsonDecodingException;
        //   250: athrow         
        //    StackMapTable: 00 07 FF 00 8F 00 0A 07 00 02 07 00 8E 00 07 00 02 07 00 8E 01 07 00 02 07 00 97 01 01 00 00 FF 00 17 00 0F 07 00 02 07 00 8E 00 07 00 02 07 00 8E 01 07 00 02 07 00 97 01 01 00 00 00 00 07 01 97 00 01 07 01 9D FF 00 13 00 11 07 00 02 07 00 8E 00 07 00 02 07 00 8E 01 07 00 02 07 00 97 01 01 00 00 00 00 07 01 97 07 01 97 01 00 01 02 FF 00 26 00 11 07 00 02 07 00 8E 02 01 02 01 07 00 02 07 00 97 01 01 00 00 00 00 07 01 97 07 01 97 01 00 00 40 01 FF 00 02 00 11 07 00 02 07 00 8E 02 01 00 01 07 00 02 07 00 97 01 01 00 00 00 00 07 01 97 07 01 97 01 00 00 FF 00 01 00 11 07 00 02 07 00 8E 02 01 02 01 07 00 02 07 00 97 01 01 00 00 00 00 07 01 97 07 01 97 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  151    167    167    187    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    protected double decodeTaggedDouble(@NotNull final String tag) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "tag"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: astore          4
        //    10: ldc_w           "double"
        //    13: astore          primitiveName$iv
        //    15: iconst_0       
        //    16: istore          $i$f$getPrimitiveValue
        //    18: aload           this_$iv
        //    20: astore          7
        //    22: aload           this_$iv
        //    24: aload_1         /* tag */
        //    25: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.currentElement:(Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;
        //    28: astore          value$iv$iv
        //    30: iconst_0       
        //    31: istore          $i$f$cast
        //    33: iconst_0       
        //    34: istore          $i$f$cast
        //    36: aload           value$iv$iv
        //    38: instanceof      Lkotlinx/serialization/json/JsonPrimitive;
        //    41: ifne            146
        //    44: iconst_m1      
        //    45: new             Ljava/lang/StringBuilder;
        //    48: dup            
        //    49: invokespecial   java/lang/StringBuilder.<init>:()V
        //    52: ldc             "Expected "
        //    54: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    57: ldc_w           Lkotlinx/serialization/json/JsonPrimitive;.class
        //    60: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    63: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //    68: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    71: ldc             ", but had "
        //    73: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    76: aload           value$iv$iv
        //    78: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    81: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    84: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //    89: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    92: ldc             " as the serialized body of "
        //    94: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    97: aload           primitiveName$iv
        //    99: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   102: ldc             " at element: "
        //   104: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   107: astore          11
        //   109: istore          12
        //   111: iconst_0       
        //   112: istore          $i$a$-cast-AbstractJsonTreeDecoder$cast$2$iv$iv
        //   114: aload           this_$iv$iv
        //   116: aload_1         /* tag */
        //   117: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.renderTagStack:(Ljava/lang/String;)Ljava/lang/String;
        //   120: astore          14
        //   122: iload           12
        //   124: aload           11
        //   126: aload           14
        //   128: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   131: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   134: aload           value$iv$iv
        //   136: invokevirtual   kotlinx/serialization/json/JsonElement.toString:()Ljava/lang/String;
        //   139: checkcast       Ljava/lang/CharSequence;
        //   142: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.JsonDecodingException:(ILjava/lang/String;Ljava/lang/CharSequence;)Lkotlinx/serialization/json/internal/JsonDecodingException;
        //   145: athrow         
        //   146: aload           value$iv$iv
        //   148: nop            
        //   149: checkcast       Lkotlinx/serialization/json/JsonPrimitive;
        //   152: astore          literal$iv
        //   154: nop            
        //   155: aload           literal$iv
        //   157: astore          $this$decodeTaggedDouble_u24lambda_u2411
        //   159: iconst_0       
        //   160: istore          $i$a$-getPrimitiveValue-AbstractJsonTreeDecoder$decodeTaggedDouble$result$1
        //   162: aload           $this$decodeTaggedDouble_u24lambda_u2411
        //   164: invokestatic    kotlinx/serialization/json/JsonElementKt.getDouble:(Lkotlinx/serialization/json/JsonPrimitive;)D
        //   167: goto            191
        //   170: astore          e$iv
        //   172: aload           this_$iv
        //   174: aload           literal$iv
        //   176: aload           primitiveName$iv
        //   178: aload_1         /* tag */
        //   179: invokespecial   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.unparsedPrimitive:(Lkotlinx/serialization/json/JsonPrimitive;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void;
        //   182: pop            
        //   183: new             Lkotlin/KotlinNothingValueException;
        //   186: dup            
        //   187: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //   190: athrow         
        //   191: dstore_2        /* result */
        //   192: aload_0         /* this */
        //   193: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.getJson:()Lkotlinx/serialization/json/Json;
        //   196: invokevirtual   kotlinx/serialization/json/Json.getConfiguration:()Lkotlinx/serialization/json/JsonConfiguration;
        //   199: invokevirtual   kotlinx/serialization/json/JsonConfiguration.getAllowSpecialFloatingPointValues:()Z
        //   202: istore          specialFp
        //   204: iload           specialFp
        //   206: ifne            236
        //   209: dload_2         /* result */
        //   210: dstore          5
        //   212: dload           5
        //   214: invokestatic    java/lang/Double.isInfinite:(D)Z
        //   217: ifne            232
        //   220: dload           5
        //   222: invokestatic    java/lang/Double.isNaN:(D)Z
        //   225: ifne            232
        //   228: iconst_1       
        //   229: goto            233
        //   232: iconst_0       
        //   233: ifeq            238
        //   236: dload_2         /* result */
        //   237: dreturn        
        //   238: dload_2         /* result */
        //   239: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   242: checkcast       Ljava/lang/Number;
        //   245: aload_1         /* tag */
        //   246: aload_0         /* this */
        //   247: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.currentObject:()Lkotlinx/serialization/json/JsonElement;
        //   250: invokevirtual   kotlinx/serialization/json/JsonElement.toString:()Ljava/lang/String;
        //   253: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.InvalidFloatingPointDecoded:(Ljava/lang/Number;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/serialization/json/internal/JsonDecodingException;
        //   256: athrow         
        //    StackMapTable: 00 07 FF 00 92 00 0B 07 00 02 07 00 8E 00 00 07 00 02 07 00 8E 01 07 00 02 07 00 97 01 01 00 00 FF 00 17 00 10 07 00 02 07 00 8E 00 00 07 00 02 07 00 8E 01 07 00 02 07 00 97 01 01 00 00 00 00 07 01 97 00 01 07 01 9D FF 00 14 00 12 07 00 02 07 00 8E 00 00 07 00 02 07 00 8E 01 07 00 02 07 00 97 01 01 00 00 00 00 07 01 97 07 01 97 01 00 01 03 FF 00 28 00 10 07 00 02 07 00 8E 03 01 03 07 00 02 07 00 97 01 01 00 00 00 00 07 01 97 07 01 97 01 00 00 40 01 FF 00 02 00 11 07 00 02 07 00 8E 03 01 00 00 07 00 02 07 00 97 01 01 00 00 00 00 07 01 97 07 01 97 01 00 00 FF 00 01 00 10 07 00 02 07 00 8E 03 01 03 07 00 02 07 00 97 01 01 00 00 00 00 07 01 97 07 01 97 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  154    170    170    191    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    protected char decodeTaggedChar(@NotNull final String tag) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "tag"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: astore_2       
        //     9: ldc_w           "char"
        //    12: astore_3        /* primitiveName$iv */
        //    13: iconst_0       
        //    14: istore          $i$f$getPrimitiveValue
        //    16: aload_2         /* this_$iv */
        //    17: astore          5
        //    19: aload_2         /* this_$iv */
        //    20: aload_1         /* tag */
        //    21: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.currentElement:(Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;
        //    24: astore          value$iv$iv
        //    26: iconst_0       
        //    27: istore          $i$f$cast
        //    29: iconst_0       
        //    30: istore          $i$f$cast
        //    32: aload           value$iv$iv
        //    34: instanceof      Lkotlinx/serialization/json/JsonPrimitive;
        //    37: ifne            141
        //    40: iconst_m1      
        //    41: new             Ljava/lang/StringBuilder;
        //    44: dup            
        //    45: invokespecial   java/lang/StringBuilder.<init>:()V
        //    48: ldc             "Expected "
        //    50: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    53: ldc_w           Lkotlinx/serialization/json/JsonPrimitive;.class
        //    56: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    59: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //    64: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    67: ldc             ", but had "
        //    69: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    72: aload           value$iv$iv
        //    74: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    77: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    80: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //    85: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    88: ldc             " as the serialized body of "
        //    90: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    93: aload_3         /* primitiveName$iv */
        //    94: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    97: ldc             " at element: "
        //    99: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   102: astore          9
        //   104: istore          10
        //   106: iconst_0       
        //   107: istore          $i$a$-cast-AbstractJsonTreeDecoder$cast$2$iv$iv
        //   109: aload           this_$iv$iv
        //   111: aload_1         /* tag */
        //   112: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.renderTagStack:(Ljava/lang/String;)Ljava/lang/String;
        //   115: astore          12
        //   117: iload           10
        //   119: aload           9
        //   121: aload           12
        //   123: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   126: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   129: aload           value$iv$iv
        //   131: invokevirtual   kotlinx/serialization/json/JsonElement.toString:()Ljava/lang/String;
        //   134: checkcast       Ljava/lang/CharSequence;
        //   137: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.JsonDecodingException:(ILjava/lang/String;Ljava/lang/CharSequence;)Lkotlinx/serialization/json/internal/JsonDecodingException;
        //   140: athrow         
        //   141: aload           value$iv$iv
        //   143: nop            
        //   144: checkcast       Lkotlinx/serialization/json/JsonPrimitive;
        //   147: astore          literal$iv
        //   149: nop            
        //   150: aload           literal$iv
        //   152: astore          $this$decodeTaggedChar_u24lambda_u2412
        //   154: iconst_0       
        //   155: istore          $i$a$-getPrimitiveValue-AbstractJsonTreeDecoder$decodeTaggedChar$1
        //   157: aload           $this$decodeTaggedChar_u24lambda_u2412
        //   159: invokevirtual   kotlinx/serialization/json/JsonPrimitive.getContent:()Ljava/lang/String;
        //   162: checkcast       Ljava/lang/CharSequence;
        //   165: invokestatic    kotlin/text/StringsKt.single:(Ljava/lang/CharSequence;)C
        //   168: goto            190
        //   171: astore          e$iv
        //   173: aload_2         /* this_$iv */
        //   174: aload           literal$iv
        //   176: aload_3         /* primitiveName$iv */
        //   177: aload_1         /* tag */
        //   178: invokespecial   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.unparsedPrimitive:(Lkotlinx/serialization/json/JsonPrimitive;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void;
        //   181: pop            
        //   182: new             Lkotlin/KotlinNothingValueException;
        //   185: dup            
        //   186: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //   189: athrow         
        //   190: ireturn        
        //    StackMapTable: 00 03 FF 00 8D 00 09 07 00 02 07 00 8E 07 00 02 07 00 8E 01 07 00 02 07 00 97 01 01 00 00 FF 00 1D 00 0E 07 00 02 07 00 8E 07 00 02 07 00 8E 01 07 00 02 07 00 97 01 01 00 00 00 00 07 01 97 00 01 07 01 9D FF 00 12 00 10 07 00 02 07 00 8E 07 00 02 07 00 8E 01 07 00 02 07 00 97 01 01 00 00 00 00 07 01 97 07 01 97 01 00 01 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  149    171    171    190    Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    protected String decodeTaggedString(@NotNull final String tag) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "tag"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: astore_3       
        //     9: aload_0         /* this */
        //    10: aload_1         /* tag */
        //    11: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.currentElement:(Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;
        //    14: astore          4
        //    16: ldc_w           "string"
        //    19: astore          serialName$iv
        //    21: iconst_0       
        //    22: istore          $i$f$cast
        //    24: iconst_0       
        //    25: istore          $i$f$cast
        //    27: aload           value$iv
        //    29: instanceof      Lkotlinx/serialization/json/JsonPrimitive;
        //    32: ifne            136
        //    35: iconst_m1      
        //    36: new             Ljava/lang/StringBuilder;
        //    39: dup            
        //    40: invokespecial   java/lang/StringBuilder.<init>:()V
        //    43: ldc             "Expected "
        //    45: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    48: ldc_w           Lkotlinx/serialization/json/JsonPrimitive;.class
        //    51: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    54: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //    59: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    62: ldc             ", but had "
        //    64: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    67: aload           value$iv
        //    69: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    72: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    75: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //    80: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    83: ldc             " as the serialized body of "
        //    85: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    88: aload           serialName$iv
        //    90: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    93: ldc             " at element: "
        //    95: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    98: astore          8
        //   100: istore          9
        //   102: iconst_0       
        //   103: istore          $i$a$-cast-AbstractJsonTreeDecoder$cast$2$iv
        //   105: aload_3         /* this_$iv */
        //   106: aload_1         /* tag */
        //   107: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.renderTagStack:(Ljava/lang/String;)Ljava/lang/String;
        //   110: astore          11
        //   112: iload           9
        //   114: aload           8
        //   116: aload           11
        //   118: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   121: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   124: aload           value$iv
        //   126: invokevirtual   kotlinx/serialization/json/JsonElement.toString:()Ljava/lang/String;
        //   129: checkcast       Ljava/lang/CharSequence;
        //   132: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.JsonDecodingException:(ILjava/lang/String;Ljava/lang/CharSequence;)Lkotlinx/serialization/json/internal/JsonDecodingException;
        //   135: athrow         
        //   136: aload           value$iv
        //   138: nop            
        //   139: checkcast       Lkotlinx/serialization/json/JsonPrimitive;
        //   142: astore_2        /* value */
        //   143: aload_2         /* value */
        //   144: instanceof      Lkotlinx/serialization/json/JsonLiteral;
        //   147: ifne            199
        //   150: iconst_m1      
        //   151: new             Ljava/lang/StringBuilder;
        //   154: dup            
        //   155: invokespecial   java/lang/StringBuilder.<init>:()V
        //   158: ldc_w           "Expected string value for a non-null key '"
        //   161: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   164: aload_1         /* tag */
        //   165: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   168: ldc_w           "', got null literal instead at element: "
        //   171: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   174: aload_0         /* this */
        //   175: aload_1         /* tag */
        //   176: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.renderTagStack:(Ljava/lang/String;)Ljava/lang/String;
        //   179: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   182: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   185: aload_0         /* this */
        //   186: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.currentObject:()Lkotlinx/serialization/json/JsonElement;
        //   189: invokevirtual   kotlinx/serialization/json/JsonElement.toString:()Ljava/lang/String;
        //   192: checkcast       Ljava/lang/CharSequence;
        //   195: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.JsonDecodingException:(ILjava/lang/String;Ljava/lang/CharSequence;)Lkotlinx/serialization/json/internal/JsonDecodingException;
        //   198: athrow         
        //   199: aload_2         /* value */
        //   200: checkcast       Lkotlinx/serialization/json/JsonLiteral;
        //   203: invokevirtual   kotlinx/serialization/json/JsonLiteral.isString:()Z
        //   206: ifne            277
        //   209: aload_0         /* this */
        //   210: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.getJson:()Lkotlinx/serialization/json/Json;
        //   213: invokevirtual   kotlinx/serialization/json/Json.getConfiguration:()Lkotlinx/serialization/json/JsonConfiguration;
        //   216: invokevirtual   kotlinx/serialization/json/JsonConfiguration.isLenient:()Z
        //   219: ifne            277
        //   222: iconst_m1      
        //   223: new             Ljava/lang/StringBuilder;
        //   226: dup            
        //   227: invokespecial   java/lang/StringBuilder.<init>:()V
        //   230: ldc_w           "String literal for key '"
        //   233: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   236: aload_1         /* tag */
        //   237: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   240: ldc_w           "' should be quoted at element: "
        //   243: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   246: aload_0         /* this */
        //   247: aload_1         /* tag */
        //   248: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.renderTagStack:(Ljava/lang/String;)Ljava/lang/String;
        //   251: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   254: ldc_w           ".\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON."
        //   257: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   260: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   263: aload_0         /* this */
        //   264: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.currentObject:()Lkotlinx/serialization/json/JsonElement;
        //   267: invokevirtual   kotlinx/serialization/json/JsonElement.toString:()Ljava/lang/String;
        //   270: checkcast       Ljava/lang/CharSequence;
        //   273: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.JsonDecodingException:(ILjava/lang/String;Ljava/lang/CharSequence;)Lkotlinx/serialization/json/internal/JsonDecodingException;
        //   276: athrow         
        //   277: aload_2         /* value */
        //   278: checkcast       Lkotlinx/serialization/json/JsonLiteral;
        //   281: invokevirtual   kotlinx/serialization/json/JsonLiteral.getContent:()Ljava/lang/String;
        //   284: areturn        
        //    StackMapTable: 00 03 FF 00 88 00 08 07 00 02 07 00 8E 00 07 00 02 07 00 97 07 00 8E 01 01 00 00 FF 00 3E 00 08 07 00 02 07 00 8E 07 01 97 07 00 02 07 00 97 07 00 8E 01 01 00 00 FB 00 4D
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    protected Decoder decodeTaggedInline(@NotNull final String tag, @NotNull final SerialDescriptor inlineDescriptor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "tag"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* inlineDescriptor */
        //     8: ldc_w           "inlineDescriptor"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_2         /* inlineDescriptor */
        //    15: invokestatic    kotlinx/serialization/json/internal/StreamingJsonEncoderKt.isUnsignedNumber:(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z
        //    18: ifeq            202
        //    21: aload_0         /* this */
        //    22: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.getJson:()Lkotlinx/serialization/json/Json;
        //    25: aload_0         /* this */
        //    26: astore          this_$iv
        //    28: iconst_0       
        //    29: istore          $i$f$getPrimitiveValue
        //    31: aload           this_$iv
        //    33: astore          6
        //    35: aload           this_$iv
        //    37: aload_1         /* tag */
        //    38: invokestatic    kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.access$currentElement:(Lkotlinx/serialization/json/internal/AbstractJsonTreeDecoder;Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;
        //    41: astore          7
        //    43: aload_2         /* inlineDescriptor */
        //    44: invokeinterface kotlinx/serialization/descriptors/SerialDescriptor.getSerialName:()Ljava/lang/String;
        //    49: astore          serialName$iv$iv
        //    51: iconst_0       
        //    52: istore          $i$f$cast
        //    54: iconst_0       
        //    55: istore          $i$f$cast
        //    57: aload           value$iv$iv
        //    59: instanceof      Lkotlinx/serialization/json/JsonPrimitive;
        //    62: ifne            167
        //    65: iconst_m1      
        //    66: new             Ljava/lang/StringBuilder;
        //    69: dup            
        //    70: invokespecial   java/lang/StringBuilder.<init>:()V
        //    73: ldc             "Expected "
        //    75: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    78: ldc_w           Lkotlinx/serialization/json/JsonPrimitive;.class
        //    81: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    84: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //    89: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    92: ldc             ", but had "
        //    94: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    97: aload           value$iv$iv
        //    99: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   102: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //   105: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //   110: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   113: ldc             " as the serialized body of "
        //   115: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   118: aload           serialName$iv$iv
        //   120: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   123: ldc             " at element: "
        //   125: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   128: astore          11
        //   130: istore          12
        //   132: iconst_0       
        //   133: istore          $i$a$-cast-AbstractJsonTreeDecoder$cast$2$iv$iv
        //   135: aload           this_$iv$iv
        //   137: aload_1         /* tag */
        //   138: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.renderTagStack:(Ljava/lang/String;)Ljava/lang/String;
        //   141: astore          14
        //   143: iload           12
        //   145: aload           11
        //   147: aload           14
        //   149: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   152: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   155: aload           value$iv$iv
        //   157: invokevirtual   kotlinx/serialization/json/JsonElement.toString:()Ljava/lang/String;
        //   160: checkcast       Ljava/lang/CharSequence;
        //   163: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.JsonDecodingException:(ILjava/lang/String;Ljava/lang/CharSequence;)Lkotlinx/serialization/json/internal/JsonDecodingException;
        //   166: athrow         
        //   167: aload           value$iv$iv
        //   169: nop            
        //   170: checkcast       Lkotlinx/serialization/json/JsonPrimitive;
        //   173: nop            
        //   174: invokevirtual   kotlinx/serialization/json/JsonPrimitive.getContent:()Ljava/lang/String;
        //   177: invokestatic    kotlinx/serialization/json/internal/StringJsonLexerKt.StringJsonLexer:(Lkotlinx/serialization/json/Json;Ljava/lang/String;)Lkotlinx/serialization/json/internal/StringJsonLexer;
        //   180: astore_3        /* lexer */
        //   181: new             Lkotlinx/serialization/json/internal/JsonDecoderForUnsignedTypes;
        //   184: dup            
        //   185: aload_3         /* lexer */
        //   186: checkcast       Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //   189: aload_0         /* this */
        //   190: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonTreeDecoder.getJson:()Lkotlinx/serialization/json/Json;
        //   193: invokespecial   kotlinx/serialization/json/internal/JsonDecoderForUnsignedTypes.<init>:(Lkotlinx/serialization/json/internal/AbstractJsonLexer;Lkotlinx/serialization/json/Json;)V
        //   196: checkcast       Lkotlinx/serialization/encoding/Decoder;
        //   199: goto            208
        //   202: aload_0         /* this */
        //   203: aload_1         /* tag */
        //   204: aload_2         /* inlineDescriptor */
        //   205: invokespecial   kotlinx/serialization/internal/NamedValueDecoder.decodeTaggedInline:(Ljava/lang/Object;Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Decoder;
        //   208: areturn        
        //    StackMapTable: 00 03 FF 00 A7 00 0B 07 00 02 07 00 8E 07 00 D6 00 07 00 02 01 07 00 02 07 00 97 07 00 8E 01 01 00 01 07 00 7B FF 00 22 00 03 07 00 02 07 00 8E 07 00 D6 00 00 45 07 00 C2
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public Decoder decodeInline(@NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return (this.getCurrentTagOrNull() != null) ? super.decodeInline(descriptor) : new JsonPrimitiveDecoder(this.getJson(), this.getValue(), this.polymorphicDiscriminator).decodeInline(descriptor);
    }
}
