// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlinx.serialization.SerializationStrategy;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.PolymorphicSerializerKt;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.KClass;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.KSerializer;

@InternalSerializationApi
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\t\b\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0002\u0010\u0013J\u0015\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0016H\u0002¢\u0006\u0002\u0010\u0017J\"\u0010\u0018\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00192\u0006\u0010\u0011\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0017J%\u0010\u0018\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001c2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u0000H\u0017¢\u0006\u0002\u0010\u001dR\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u001e" }, d2 = { "Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;", "T", "", "Lkotlinx/serialization/KSerializer;", "<init>", "()V", "baseClass", "Lkotlin/reflect/KClass;", "getBaseClass", "()Lkotlin/reflect/KClass;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;", "decodeSequentially", "compositeDecoder", "Lkotlinx/serialization/encoding/CompositeDecoder;", "(Lkotlinx/serialization/encoding/CompositeDecoder;)Ljava/lang/Object;", "findPolymorphicSerializerOrNull", "Lkotlinx/serialization/DeserializationStrategy;", "klassName", "", "Lkotlinx/serialization/SerializationStrategy;", "(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)Lkotlinx/serialization/SerializationStrategy;", "kotlinx-serialization-core" })
@SourceDebugExtension({ "SMAP\nAbstractPolymorphicSerializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractPolymorphicSerializer.kt\nkotlinx/serialization/internal/AbstractPolymorphicSerializer\n+ 2 Encoding.kt\nkotlinx/serialization/encoding/EncodingKt\n+ 3 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n+ 4 Decoding.kt\nkotlinx/serialization/encoding/DecodingKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n475#2,2:116\n477#2,2:119\n82#3:118\n570#4,2:121\n572#4,2:124\n1#5:123\n*S KotlinDebug\n*F\n+ 1 AbstractPolymorphicSerializer.kt\nkotlinx/serialization/internal/AbstractPolymorphicSerializer\n*L\n33#1:116,2\n33#1:119,2\n35#1:118\n39#1:121,2\n39#1:124,2\n*E\n" })
public abstract class AbstractPolymorphicSerializer<T> implements KSerializer<T>
{
    @NotNull
    public abstract KClass<T> getBaseClass();
    
    @Override
    public final void serialize(@NotNull final Encoder encoder, @NotNull final T value) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "encoder"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* value */
        //     7: ldc             "value"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: aload_1         /* encoder */
        //    14: aload_2         /* value */
        //    15: invokestatic    kotlinx/serialization/PolymorphicSerializerKt.findPolymorphicSerializer:(Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)Lkotlinx/serialization/SerializationStrategy;
        //    18: astore_3        /* actualSerializer */
        //    19: aload_1         /* encoder */
        //    20: astore          4
        //    22: aload_0         /* this */
        //    23: invokevirtual   kotlinx/serialization/internal/AbstractPolymorphicSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //    26: astore          descriptor$iv
        //    28: iconst_0       
        //    29: istore          $i$f$encodeStructure
        //    31: aload           $this$encodeStructure$iv
        //    33: aload           descriptor$iv
        //    35: invokeinterface kotlinx/serialization/encoding/Encoder.beginStructure:(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeEncoder;
        //    40: astore          composite$iv
        //    42: aload           composite$iv
        //    44: astore          $this$serialize_u24lambda_u240
        //    46: iconst_0       
        //    47: istore          $i$a$-encodeStructure-AbstractPolymorphicSerializer$serialize$1
        //    49: aload           $this$serialize_u24lambda_u240
        //    51: aload_0         /* this */
        //    52: invokevirtual   kotlinx/serialization/internal/AbstractPolymorphicSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //    55: iconst_0       
        //    56: aload_3         /* actualSerializer */
        //    57: invokeinterface kotlinx/serialization/SerializationStrategy.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //    62: invokeinterface kotlinx/serialization/descriptors/SerialDescriptor.getSerialName:()Ljava/lang/String;
        //    67: invokeinterface kotlinx/serialization/encoding/CompositeEncoder.encodeStringElement:(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V
        //    72: aload           $this$serialize_u24lambda_u240
        //    74: aload_0         /* this */
        //    75: invokevirtual   kotlinx/serialization/internal/AbstractPolymorphicSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //    78: iconst_1       
        //    79: aload_3         /* actualSerializer */
        //    80: astore          $this$cast$iv
        //    82: iconst_0       
        //    83: istore          $i$f$cast
        //    85: aload           $this$cast$iv
        //    87: ldc             "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.internal.Platform_commonKt.cast>"
        //    89: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    92: aload           $this$cast$iv
        //    94: aload_2         /* value */
        //    95: invokeinterface kotlinx/serialization/encoding/CompositeEncoder.encodeSerializableElement:(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)V
        //   100: nop            
        //   101: nop            
        //   102: aload           composite$iv
        //   104: aload           descriptor$iv
        //   106: invokeinterface kotlinx/serialization/encoding/CompositeEncoder.endStructure:(Lkotlinx/serialization/descriptors/SerialDescriptor;)V
        //   111: nop            
        //   112: return         
        //    Signature:
        //  (Lkotlinx/serialization/encoding/Encoder;TT;)V
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public final T deserialize(@NotNull final Decoder decoder) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "decoder"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* decoder */
        //     7: astore_2       
        //     8: aload_0         /* this */
        //     9: invokevirtual   kotlinx/serialization/internal/AbstractPolymorphicSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //    12: astore_3        /* descriptor$iv */
        //    13: iconst_0       
        //    14: istore          $i$f$decodeStructure
        //    16: aload_2         /* $this$decodeStructure$iv */
        //    17: aload_3         /* descriptor$iv */
        //    18: invokeinterface kotlinx/serialization/encoding/Decoder.beginStructure:(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeDecoder;
        //    23: astore          composite$iv
        //    25: aload           composite$iv
        //    27: astore          $this$deserialize_u24lambda_u243
        //    29: iconst_0       
        //    30: istore          $i$a$-decodeStructure-AbstractPolymorphicSerializer$deserialize$1
        //    32: new             Lkotlin/jvm/internal/Ref$ObjectRef;
        //    35: dup            
        //    36: invokespecial   kotlin/jvm/internal/Ref$ObjectRef.<init>:()V
        //    39: astore          klassName
        //    41: aconst_null    
        //    42: astore          value
        //    44: aload           $this$deserialize_u24lambda_u243
        //    46: invokeinterface kotlinx/serialization/encoding/CompositeDecoder.decodeSequentially:()Z
        //    51: ifeq            63
        //    54: aload_0         /* this */
        //    55: aload           $this$deserialize_u24lambda_u243
        //    57: invokestatic    kotlinx/serialization/internal/AbstractPolymorphicSerializer.access$decodeSequentially:(Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;Lkotlinx/serialization/encoding/CompositeDecoder;)Ljava/lang/Object;
        //    60: goto            314
        //    63: nop            
        //    64: aload           $this$deserialize_u24lambda_u243
        //    66: aload_0         /* this */
        //    67: invokevirtual   kotlinx/serialization/internal/AbstractPolymorphicSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //    70: invokeinterface kotlinx/serialization/encoding/CompositeDecoder.decodeElementIndex:(Lkotlinx/serialization/descriptors/SerialDescriptor;)I
        //    75: istore          index
        //    77: iload           index
        //    79: tableswitch {
        //               -2: 104
        //               -1: 107
        //                0: 128
        //          default: 206
        //        }
        //   104: goto            257
        //   107: aload           klassName
        //   109: aload           $this$deserialize_u24lambda_u243
        //   111: aload_0         /* this */
        //   112: invokevirtual   kotlinx/serialization/internal/AbstractPolymorphicSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   115: iload           index
        //   117: invokeinterface kotlinx/serialization/encoding/CompositeDecoder.decodeStringElement:(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/String;
        //   122: putfield        kotlin/jvm/internal/Ref$ObjectRef.element:Ljava/lang/Object;
        //   125: goto            63
        //   128: aload           klassName
        //   130: aload           klassName
        //   132: getfield        kotlin/jvm/internal/Ref$ObjectRef.element:Ljava/lang/Object;
        //   135: dup            
        //   136: ifnonnull       165
        //   139: pop            
        //   140: astore          11
        //   142: iconst_0       
        //   143: istore          $i$a$-requireNotNull-AbstractPolymorphicSerializer$deserialize$1$1
        //   145: ldc             "Cannot read polymorphic value before its type token"
        //   147: aload           11
        //   149: swap           
        //   150: astore          12
        //   152: new             Ljava/lang/IllegalArgumentException;
        //   155: dup            
        //   156: aload           12
        //   158: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   161: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   164: athrow         
        //   165: putfield        kotlin/jvm/internal/Ref$ObjectRef.element:Ljava/lang/Object;
        //   168: aload_0         /* this */
        //   169: aload           $this$deserialize_u24lambda_u243
        //   171: aload           klassName
        //   173: getfield        kotlin/jvm/internal/Ref$ObjectRef.element:Ljava/lang/Object;
        //   176: checkcast       Ljava/lang/String;
        //   179: invokestatic    kotlinx/serialization/PolymorphicSerializerKt.findPolymorphicSerializer:(Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;Lkotlinx/serialization/encoding/CompositeDecoder;Ljava/lang/String;)Lkotlinx/serialization/DeserializationStrategy;
        //   182: astore          serializer
        //   184: aload           $this$deserialize_u24lambda_u243
        //   186: aload_0         /* this */
        //   187: invokevirtual   kotlinx/serialization/internal/AbstractPolymorphicSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   190: iload           index
        //   192: aload           serializer
        //   194: aconst_null    
        //   195: bipush          8
        //   197: aconst_null    
        //   198: invokestatic    kotlinx/serialization/encoding/CompositeDecoder$DefaultImpls.decodeSerializableElement$default:(Lkotlinx/serialization/encoding/CompositeDecoder;Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/DeserializationStrategy;Ljava/lang/Object;ILjava/lang/Object;)Ljava/lang/Object;
        //   201: astore          value
        //   203: goto            63
        //   206: new             Lkotlinx/serialization/SerializationException;
        //   209: dup            
        //   210: new             Ljava/lang/StringBuilder;
        //   213: dup            
        //   214: invokespecial   java/lang/StringBuilder.<init>:()V
        //   217: ldc             "Invalid index in polymorphic deserialization of "
        //   219: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   222: aload           klassName
        //   224: getfield        kotlin/jvm/internal/Ref$ObjectRef.element:Ljava/lang/Object;
        //   227: checkcast       Ljava/lang/String;
        //   230: dup            
        //   231: ifnonnull       237
        //   234: pop            
        //   235: ldc             "unknown class"
        //   237: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   240: ldc             "\n Expected 0, 1 or DECODE_DONE(-1), but found "
        //   242: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   245: iload           index
        //   247: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   250: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   253: invokespecial   kotlinx/serialization/SerializationException.<init>:(Ljava/lang/String;)V
        //   256: athrow         
        //   257: aload           value
        //   259: dup            
        //   260: ifnonnull       308
        //   263: pop            
        //   264: iconst_0       
        //   265: istore          $i$a$-requireNotNull-AbstractPolymorphicSerializer$deserialize$1$2
        //   267: new             Ljava/lang/StringBuilder;
        //   270: dup            
        //   271: invokespecial   java/lang/StringBuilder.<init>:()V
        //   274: ldc             "Polymorphic value has not been read for class "
        //   276: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   279: aload           klassName
        //   281: getfield        kotlin/jvm/internal/Ref$ObjectRef.element:Ljava/lang/Object;
        //   284: checkcast       Ljava/lang/String;
        //   287: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   290: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   293: astore          null
        //   295: new             Ljava/lang/IllegalArgumentException;
        //   298: dup            
        //   299: aload           13
        //   301: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   304: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   307: athrow         
        //   308: dup            
        //   309: ldc             "null cannot be cast to non-null type T of kotlinx.serialization.internal.AbstractPolymorphicSerializer.deserialize$lambda$3"
        //   311: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   314: astore          result$iv
        //   316: aload           composite$iv
        //   318: aload_3         /* descriptor$iv */
        //   319: invokeinterface kotlinx/serialization/encoding/CompositeDecoder.endStructure:(Lkotlinx/serialization/descriptors/SerialDescriptor;)V
        //   324: aload           result$iv
        //   326: areturn        
        //    Signature:
        //  (Lkotlinx/serialization/encoding/Decoder;)TT;
        //    StackMapTable: 00 0A FF 00 3F 00 0A 07 00 02 07 00 88 07 00 88 07 00 60 01 07 00 3C 07 00 3C 01 07 00 35 07 00 05 00 00 FC 00 28 01 02 14 FF 00 24 00 0B 07 00 02 07 00 88 07 00 88 07 00 60 01 07 00 3C 07 00 3C 01 07 00 35 07 00 05 01 00 02 07 00 35 07 00 05 28 FF 00 1E 00 0B 07 00 02 07 00 88 07 00 88 07 00 60 01 07 00 3C 07 00 3C 01 07 00 35 07 00 05 01 00 04 08 00 CE 08 00 CE 07 00 B5 07 00 AA 13 72 07 00 05 FF 00 05 00 0A 07 00 02 07 00 88 07 00 88 07 00 60 01 07 00 3C 07 00 3C 01 07 00 35 07 00 05 00 01 07 00 05
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final T decodeSequentially(final CompositeDecoder compositeDecoder) {
        final String klassName = compositeDecoder.decodeStringElement(this.getDescriptor(), 0);
        final DeserializationStrategy serializer = PolymorphicSerializerKt.findPolymorphicSerializer((AbstractPolymorphicSerializer<Object>)this, compositeDecoder, klassName);
        return (T)CompositeDecoder.DefaultImpls.decodeSerializableElement$default(compositeDecoder, this.getDescriptor(), 1, serializer, null, 8, null);
    }
    
    @InternalSerializationApi
    @Nullable
    public DeserializationStrategy<T> findPolymorphicSerializerOrNull(@NotNull final CompositeDecoder decoder, @Nullable final String klassName) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return decoder.getSerializersModule().getPolymorphic(this.getBaseClass(), klassName);
    }
    
    @InternalSerializationApi
    @Nullable
    public SerializationStrategy<T> findPolymorphicSerializerOrNull(@NotNull final Encoder encoder, @NotNull final T value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        return encoder.getSerializersModule().getPolymorphic(this.getBaseClass(), value);
    }
}
