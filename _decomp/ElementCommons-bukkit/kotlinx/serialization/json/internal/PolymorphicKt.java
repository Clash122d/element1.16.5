// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.json.JsonElement;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import kotlinx.serialization.json.JsonClassDiscriminator;
import java.lang.annotation.Annotation;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.internal.JsonInternalDependenciesKt;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.PolymorphicSerializerKt;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.json.ClassDiscriminatorMode;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;
import kotlinx.serialization.encoding.Encoder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.serialization.SerializationStrategy;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.json.JsonEncoder;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000V\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\u001ai\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00052\u0006\u0010\u0006\u001a\u0002H\u000226\u0010\u0007\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00010\bH\u0080\b\u00f8\u0001\u0000¢\u0006\u0002\u0010\u000e\u001a(\u0010\u000f\u001a\u00020\u00012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00052\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u0011\u001a\u00020\tH\u0002\u001a\u0010\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0014H\u0000\u001a7\u0010\u0015\u001a\u0002H\u0002\"\u0004\b\u0000\u0010\u0002*\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u001aH\u0080\b\u00f8\u0001\u0000¢\u0006\u0002\u0010\u001b\u001a\u0014\u0010\u0011\u001a\u00020\t*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0000\u001a\u001a\u0010\u001f\u001a\u00020 2\b\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010!\u001a\u00020\"H\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006#" }, d2 = { "encodePolymorphically", "", "T", "Lkotlinx/serialization/json/JsonEncoder;", "serializer", "Lkotlinx/serialization/SerializationStrategy;", "value", "ifPolymorphic", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "discriminatorName", "serialName", "(Lkotlinx/serialization/json/JsonEncoder;Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "validateIfSealed", "actualSerializer", "classDiscriminator", "checkKind", "kind", "Lkotlinx/serialization/descriptors/SerialKind;", "decodeSerializableValuePolymorphic", "Lkotlinx/serialization/json/JsonDecoder;", "deserializer", "Lkotlinx/serialization/DeserializationStrategy;", "path", "Lkotlin/Function0;", "(Lkotlinx/serialization/json/JsonDecoder;Lkotlinx/serialization/DeserializationStrategy;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "json", "Lkotlinx/serialization/json/Json;", "throwJsonElementPolymorphicException", "", "element", "Lkotlinx/serialization/json/JsonElement;", "kotlinx-serialization-json" })
@SourceDebugExtension({ "SMAP\nPolymorphic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Polymorphic.kt\nkotlinx/serialization/json/internal/PolymorphicKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 TreeJsonEncoder.kt\nkotlinx/serialization/json/internal/TreeJsonEncoderKt\n*L\n1#1,107:1\n1#2:108\n271#3,8:109\n*S KotlinDebug\n*F\n+ 1 Polymorphic.kt\nkotlinx/serialization/json/internal/PolymorphicKt\n*L\n81#1:109,8\n*E\n" })
public final class PolymorphicKt
{
    public static final <T> void encodePolymorphically(@NotNull final JsonEncoder $this$encodePolymorphically, @NotNull final SerializationStrategy<? super T> serializer, final T value, @NotNull final Function2<? super String, ? super String, Unit> ifPolymorphic) {
        Intrinsics.checkNotNullParameter($this$encodePolymorphically, "<this>");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(ifPolymorphic, "ifPolymorphic");
        final int $i$f$encodePolymorphically = 0;
        if ($this$encodePolymorphically.getJson().getConfiguration().getUseArrayPolymorphism()) {
            serializer.serialize((Encoder)$this$encodePolymorphically, (Object)value);
            return;
        }
        final boolean isPolymorphicSerializer = serializer instanceof AbstractPolymorphicSerializer;
        boolean b = false;
        if (isPolymorphicSerializer) {
            b = ($this$encodePolymorphically.getJson().getConfiguration().getClassDiscriminatorMode() != ClassDiscriminatorMode.NONE);
        }
        else {
            b = switch (WhenMappings.$EnumSwitchMapping$0[$this$encodePolymorphically.getJson().getConfiguration().getClassDiscriminatorMode().ordinal()]) {
                case 1,  2 -> false;
                case 3 -> {
                    final SerialKind it = serializer.getDescriptor().getKind();
                    final int n = 0;
                    yield Intrinsics.areEqual(it, StructureKind.CLASS.INSTANCE) || Intrinsics.areEqual(it, StructureKind.OBJECT.INSTANCE);
                }
                default -> throw new NoWhenBranchMatchedException();
            };
        }
        final boolean needDiscriminator = b;
        final String baseClassDiscriminator = needDiscriminator ? classDiscriminator(serializer.getDescriptor(), $this$encodePolymorphically.getJson()) : null;
        SerializationStrategy serializationStrategy;
        if (isPolymorphicSerializer) {
            final AbstractPolymorphicSerializer casted = (AbstractPolymorphicSerializer)serializer;
            if (value == null) {
                final int n2 = 0;
                throw new IllegalArgumentException(("Value for serializer " + ((AbstractPolymorphicSerializer)serializer).getDescriptor() + " should always be non-null. Please report issue to the kotlinx.serialization tracker.").toString());
            }
            final SerializationStrategy actual = PolymorphicSerializerKt.findPolymorphicSerializer(casted, $this$encodePolymorphically, value);
            if (baseClassDiscriminator != null) {
                validateIfSealed(serializer, actual, baseClassDiscriminator);
            }
            checkKind(actual.getDescriptor().getKind());
            Intrinsics.checkNotNull(actual, "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.encodePolymorphically>");
            serializationStrategy = actual;
        }
        else {
            serializationStrategy = serializer;
        }
        final SerializationStrategy actualSerializer = serializationStrategy;
        if (baseClassDiscriminator != null) {
            ifPolymorphic.invoke(baseClassDiscriminator, actualSerializer.getDescriptor().getSerialName());
        }
        actualSerializer.serialize($this$encodePolymorphically, value);
    }
    
    private static final void validateIfSealed(final SerializationStrategy<?> serializer, final SerializationStrategy<?> actualSerializer, final String classDiscriminator) {
        if (!(serializer instanceof SealedClassSerializer)) {
            return;
        }
        if (JsonInternalDependenciesKt.jsonCachedSerialNames(actualSerializer.getDescriptor()).contains(classDiscriminator)) {
            final String baseName = ((SealedClassSerializer)serializer).getDescriptor().getSerialName();
            final String actualName = actualSerializer.getDescriptor().getSerialName();
            throw new IllegalStateException(("Sealed class '" + actualName + "' cannot be serialized as base class '" + baseName + "' because it has property name that conflicts with JSON class discriminator '" + classDiscriminator + "'. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism").toString());
        }
    }
    
    public static final void checkKind(@NotNull final SerialKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (kind instanceof SerialKind.ENUM) {
            throw new IllegalStateException("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead".toString());
        }
        if (kind instanceof PrimitiveKind) {
            throw new IllegalStateException("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead".toString());
        }
        if (kind instanceof PolymorphicKind) {
            throw new IllegalStateException("Actual serializer for polymorphic cannot be polymorphic itself".toString());
        }
    }
    
    public static final <T> T decodeSerializableValuePolymorphic(@NotNull final JsonDecoder $this$decodeSerializableValuePolymorphic, @NotNull final DeserializationStrategy<? extends T> deserializer, @NotNull final Function0<String> path) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* deserializer */
        //     7: ldc_w           "deserializer"
        //    10: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: aload_2         /* path */
        //    14: ldc_w           "path"
        //    17: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    20: iconst_0       
        //    21: istore_3        /* $i$f$decodeSerializableValuePolymorphic */
        //    22: aload_1         /* deserializer */
        //    23: instanceof      Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;
        //    26: ifeq            44
        //    29: aload_0         /* $this$decodeSerializableValuePolymorphic */
        //    30: invokeinterface kotlinx/serialization/json/JsonDecoder.getJson:()Lkotlinx/serialization/json/Json;
        //    35: invokevirtual   kotlinx/serialization/json/Json.getConfiguration:()Lkotlinx/serialization/json/JsonConfiguration;
        //    38: invokevirtual   kotlinx/serialization/json/JsonConfiguration.getUseArrayPolymorphism:()Z
        //    41: ifeq            55
        //    44: aload_1         /* deserializer */
        //    45: aload_0         /* $this$decodeSerializableValuePolymorphic */
        //    46: checkcast       Lkotlinx/serialization/encoding/Decoder;
        //    49: invokeinterface kotlinx/serialization/DeserializationStrategy.deserialize:(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;
        //    54: areturn        
        //    55: aload_1         /* deserializer */
        //    56: checkcast       Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;
        //    59: invokevirtual   kotlinx/serialization/internal/AbstractPolymorphicSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //    62: aload_0         /* $this$decodeSerializableValuePolymorphic */
        //    63: invokeinterface kotlinx/serialization/json/JsonDecoder.getJson:()Lkotlinx/serialization/json/Json;
        //    68: invokestatic    kotlinx/serialization/json/internal/PolymorphicKt.classDiscriminator:(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/json/Json;)Ljava/lang/String;
        //    71: astore          discriminator
        //    73: aload_0         /* $this$decodeSerializableValuePolymorphic */
        //    74: invokeinterface kotlinx/serialization/json/JsonDecoder.decodeJsonElement:()Lkotlinx/serialization/json/JsonElement;
        //    79: astore          6
        //    81: aload_1         /* deserializer */
        //    82: checkcast       Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;
        //    85: invokevirtual   kotlinx/serialization/internal/AbstractPolymorphicSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //    88: invokeinterface kotlinx/serialization/descriptors/SerialDescriptor.getSerialName:()Ljava/lang/String;
        //    93: astore          serialName$iv
        //    95: iconst_0       
        //    96: istore          $i$f$cast
        //    98: aload           value$iv
        //   100: instanceof      Lkotlinx/serialization/json/JsonObject;
        //   103: ifne            200
        //   106: iconst_m1      
        //   107: new             Ljava/lang/StringBuilder;
        //   110: dup            
        //   111: invokespecial   java/lang/StringBuilder.<init>:()V
        //   114: ldc_w           "Expected "
        //   117: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   120: ldc_w           Lkotlinx/serialization/json/JsonObject;.class
        //   123: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //   126: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //   131: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   134: ldc_w           ", but had "
        //   137: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   140: aload           value$iv
        //   142: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   145: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //   148: invokeinterface kotlin/reflect/KClass.getSimpleName:()Ljava/lang/String;
        //   153: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   156: ldc_w           " as the serialized body of "
        //   159: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   162: aload           serialName$iv
        //   164: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   167: ldc_w           " at element: "
        //   170: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   173: aload_2         /* path */
        //   174: invokeinterface kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //   179: checkcast       Ljava/lang/String;
        //   182: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   185: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   188: aload           value$iv
        //   190: invokevirtual   kotlinx/serialization/json/JsonElement.toString:()Ljava/lang/String;
        //   193: checkcast       Ljava/lang/CharSequence;
        //   196: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.JsonDecodingException:(ILjava/lang/String;Ljava/lang/CharSequence;)Lkotlinx/serialization/json/internal/JsonDecodingException;
        //   199: athrow         
        //   200: aload           value$iv
        //   202: checkcast       Lkotlinx/serialization/json/JsonObject;
        //   205: astore          jsonTree
        //   207: aload           jsonTree
        //   209: aload           discriminator
        //   211: invokevirtual   kotlinx/serialization/json/JsonObject.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   214: checkcast       Lkotlinx/serialization/json/JsonElement;
        //   217: dup            
        //   218: ifnull          234
        //   221: invokestatic    kotlinx/serialization/json/JsonElementKt.getJsonPrimitive:(Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;
        //   224: dup            
        //   225: ifnull          234
        //   228: invokestatic    kotlinx/serialization/json/JsonElementKt.getContentOrNull:(Lkotlinx/serialization/json/JsonPrimitive;)Ljava/lang/String;
        //   231: goto            236
        //   234: pop            
        //   235: aconst_null    
        //   236: astore          type
        //   238: nop            
        //   239: aload_1         /* deserializer */
        //   240: checkcast       Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;
        //   243: aload_0         /* $this$decodeSerializableValuePolymorphic */
        //   244: checkcast       Lkotlinx/serialization/encoding/CompositeDecoder;
        //   247: aload           type
        //   249: invokestatic    kotlinx/serialization/PolymorphicSerializerKt.findPolymorphicSerializer:(Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;Lkotlinx/serialization/encoding/CompositeDecoder;Ljava/lang/String;)Lkotlinx/serialization/DeserializationStrategy;
        //   252: astore          9
        //   254: goto            281
        //   257: astore          it
        //   259: iconst_m1      
        //   260: aload           it
        //   262: invokevirtual   kotlinx/serialization/SerializationException.getMessage:()Ljava/lang/String;
        //   265: dup            
        //   266: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   269: aload           jsonTree
        //   271: invokevirtual   kotlinx/serialization/json/JsonObject.toString:()Ljava/lang/String;
        //   274: checkcast       Ljava/lang/CharSequence;
        //   277: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.JsonDecodingException:(ILjava/lang/String;Ljava/lang/CharSequence;)Lkotlinx/serialization/json/internal/JsonDecodingException;
        //   280: athrow         
        //   281: aload           9
        //   283: astore          8
        //   285: aload           8
        //   287: ldc_w           "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.decodeSerializableValuePolymorphic>"
        //   290: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   293: aload           8
        //   295: astore          actualSerializer
        //   297: aload_0         /* $this$decodeSerializableValuePolymorphic */
        //   298: invokeinterface kotlinx/serialization/json/JsonDecoder.getJson:()Lkotlinx/serialization/json/Json;
        //   303: aload           discriminator
        //   305: aload           jsonTree
        //   307: aload           actualSerializer
        //   309: invokestatic    kotlinx/serialization/json/internal/TreeJsonDecoderKt.readPolymorphicJson:(Lkotlinx/serialization/json/Json;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;
        //   312: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lkotlinx/serialization/json/JsonDecoder;Lkotlinx/serialization/DeserializationStrategy<+TT;>;Lkotlin/jvm/functions/Function0<Ljava/lang/String;>;)TT;
        //    StackMapTable: 00 07 FC 00 2C 01 0A FF 00 90 00 09 07 01 0F 07 01 14 07 01 37 01 07 00 9C 00 07 01 3C 07 00 9C 01 00 00 FF 00 21 00 09 07 01 0F 07 01 14 07 01 37 01 07 00 9C 07 01 1E 07 01 3C 07 00 9C 01 00 01 07 00 04 41 07 00 9C FF 00 14 00 09 07 01 0F 07 01 14 07 01 37 01 07 00 9C 07 01 1E 07 00 9C 07 00 9C 01 00 01 07 01 0B FC 00 17 07 01 14
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                          
        //  -----  -----  -----  -----  ----------------------------------------------
        //  238    254    257    281    Lkotlinx/serialization/SerializationException;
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
    public static final String classDiscriminator(@NotNull final SerialDescriptor $this$classDiscriminator, @NotNull final Json json) {
        Intrinsics.checkNotNullParameter($this$classDiscriminator, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        for (final Annotation annotation : $this$classDiscriminator.getAnnotations()) {
            if (annotation instanceof JsonClassDiscriminator) {
                return ((JsonClassDiscriminator)annotation).discriminator();
            }
        }
        return json.getConfiguration().getClassDiscriminator();
    }
    
    @NotNull
    public static final Void throwJsonElementPolymorphicException(@Nullable final String serialName, @NotNull final JsonElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        throw new JsonEncodingException("Class with serial name " + serialName + " cannot be serialized polymorphically because it is represented as " + Reflection.getOrCreateKotlinClass(element.getClass()).getSimpleName() + ". Make sure that its JsonTransformingSerializer returns JsonObject, so class discriminator can be added to it.");
    }
}
