// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.SerializationStrategy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.PublishedApi;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u0002H\u00030\u0004B%\b\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u0011\u001a\u00028\u00022\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0001H$¢\u0006\u0002\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00028\u0002H\u0016¢\u0006\u0002\u0010\u0017J\u0015\u0010\u0018\u001a\u00028\u00022\u0006\u0010\u0019\u001a\u00020\u001aH\u0016¢\u0006\u0002\u0010\u001bR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\f\u001a\u00028\u0000*\u00028\u0002X¤\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u000f\u001a\u00028\u0001*\u00028\u0002X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000e\u0082\u0001\u0002\u001c\u001d¨\u0006\u001e" }, d2 = { "Lkotlinx/serialization/internal/KeyValueSerializer;", "K", "V", "R", "Lkotlinx/serialization/KSerializer;", "keySerializer", "valueSerializer", "<init>", "(Lkotlinx/serialization/KSerializer;Lkotlinx/serialization/KSerializer;)V", "getKeySerializer", "()Lkotlinx/serialization/KSerializer;", "getValueSerializer", "key", "getKey", "(Ljava/lang/Object;)Ljava/lang/Object;", "value", "getValue", "toResult", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;", "Lkotlinx/serialization/internal/MapEntrySerializer;", "Lkotlinx/serialization/internal/PairSerializer;", "kotlinx-serialization-core" })
@PublishedApi
@SourceDebugExtension({ "SMAP\nTuples.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tuples.kt\nkotlinx/serialization/internal/KeyValueSerializer\n+ 2 Decoding.kt\nkotlinx/serialization/encoding/DecodingKt\n*L\n1#1,168:1\n570#2,4:169\n*S KotlinDebug\n*F\n+ 1 Tuples.kt\nkotlinx/serialization/internal/KeyValueSerializer\n*L\n35#1:169,4\n*E\n" })
public abstract class KeyValueSerializer<K, V, R> implements KSerializer<R>
{
    @NotNull
    private final KSerializer<K> keySerializer;
    @NotNull
    private final KSerializer<V> valueSerializer;
    
    private KeyValueSerializer(final KSerializer<K> keySerializer, final KSerializer<V> valueSerializer) {
        this.keySerializer = keySerializer;
        this.valueSerializer = valueSerializer;
    }
    
    @NotNull
    protected final KSerializer<K> getKeySerializer() {
        return this.keySerializer;
    }
    
    @NotNull
    protected final KSerializer<V> getValueSerializer() {
        return this.valueSerializer;
    }
    
    protected abstract K getKey(final R p0);
    
    protected abstract V getValue(final R p0);
    
    protected abstract R toResult(final K p0, final V p1);
    
    @Override
    public void serialize(@NotNull final Encoder encoder, final R value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        final CompositeEncoder structuredEncoder = encoder.beginStructure(this.getDescriptor());
        structuredEncoder.encodeSerializableElement(this.getDescriptor(), 0, (SerializationStrategy<? super Object>)this.keySerializer, this.getKey(value));
        structuredEncoder.encodeSerializableElement(this.getDescriptor(), 1, (SerializationStrategy<? super Object>)this.valueSerializer, this.getValue(value));
        structuredEncoder.endStructure(this.getDescriptor());
    }
    
    @Override
    public R deserialize(@NotNull final Decoder decoder) {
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
        //     9: invokevirtual   kotlinx/serialization/internal/KeyValueSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //    12: astore_3        /* descriptor$iv */
        //    13: iconst_0       
        //    14: istore          $i$f$decodeStructure
        //    16: aload_2         /* $this$decodeStructure$iv */
        //    17: aload_3         /* descriptor$iv */
        //    18: invokeinterface kotlinx/serialization/encoding/Decoder.beginStructure:(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeDecoder;
        //    23: astore          composite$iv
        //    25: aload           composite$iv
        //    27: astore          $this$deserialize_u24lambda_u240
        //    29: iconst_0       
        //    30: istore          $i$a$-decodeStructure-KeyValueSerializer$deserialize$1
        //    32: aload           $this$deserialize_u24lambda_u240
        //    34: invokeinterface kotlinx/serialization/encoding/CompositeDecoder.decodeSequentially:()Z
        //    39: ifeq            99
        //    42: aload           $this$deserialize_u24lambda_u240
        //    44: aload_0         /* this */
        //    45: invokevirtual   kotlinx/serialization/internal/KeyValueSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //    48: iconst_0       
        //    49: aload_0         /* this */
        //    50: invokevirtual   kotlinx/serialization/internal/KeyValueSerializer.getKeySerializer:()Lkotlinx/serialization/KSerializer;
        //    53: checkcast       Lkotlinx/serialization/DeserializationStrategy;
        //    56: aconst_null    
        //    57: bipush          8
        //    59: aconst_null    
        //    60: invokestatic    kotlinx/serialization/encoding/CompositeDecoder$DefaultImpls.decodeSerializableElement$default:(Lkotlinx/serialization/encoding/CompositeDecoder;Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/DeserializationStrategy;Ljava/lang/Object;ILjava/lang/Object;)Ljava/lang/Object;
        //    63: astore          key
        //    65: aload           $this$deserialize_u24lambda_u240
        //    67: aload_0         /* this */
        //    68: invokevirtual   kotlinx/serialization/internal/KeyValueSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //    71: iconst_1       
        //    72: aload_0         /* this */
        //    73: invokevirtual   kotlinx/serialization/internal/KeyValueSerializer.getValueSerializer:()Lkotlinx/serialization/KSerializer;
        //    76: checkcast       Lkotlinx/serialization/DeserializationStrategy;
        //    79: aconst_null    
        //    80: bipush          8
        //    82: aconst_null    
        //    83: invokestatic    kotlinx/serialization/encoding/CompositeDecoder$DefaultImpls.decodeSerializableElement$default:(Lkotlinx/serialization/encoding/CompositeDecoder;Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/DeserializationStrategy;Ljava/lang/Object;ILjava/lang/Object;)Ljava/lang/Object;
        //    86: astore          value
        //    88: aload_0         /* this */
        //    89: aload           key
        //    91: aload           value
        //    93: invokevirtual   kotlinx/serialization/internal/KeyValueSerializer.toResult:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //    96: goto            279
        //    99: invokestatic    kotlinx/serialization/internal/TuplesKt.access$getNULL$p:()Ljava/lang/Object;
        //   102: astore          key
        //   104: invokestatic    kotlinx/serialization/internal/TuplesKt.access$getNULL$p:()Ljava/lang/Object;
        //   107: astore          value
        //   109: nop            
        //   110: aload           $this$deserialize_u24lambda_u240
        //   112: aload_0         /* this */
        //   113: invokevirtual   kotlinx/serialization/internal/KeyValueSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   116: invokeinterface kotlinx/serialization/encoding/CompositeDecoder.decodeElementIndex:(Lkotlinx/serialization/descriptors/SerialDescriptor;)I
        //   121: istore          idx
        //   123: iload           idx
        //   125: tableswitch {
        //               -2: 152
        //               -1: 155
        //                0: 181
        //          default: 207
        //        }
        //   152: goto            235
        //   155: aload           $this$deserialize_u24lambda_u240
        //   157: aload_0         /* this */
        //   158: invokevirtual   kotlinx/serialization/internal/KeyValueSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   161: iconst_0       
        //   162: aload_0         /* this */
        //   163: invokevirtual   kotlinx/serialization/internal/KeyValueSerializer.getKeySerializer:()Lkotlinx/serialization/KSerializer;
        //   166: checkcast       Lkotlinx/serialization/DeserializationStrategy;
        //   169: aconst_null    
        //   170: bipush          8
        //   172: aconst_null    
        //   173: invokestatic    kotlinx/serialization/encoding/CompositeDecoder$DefaultImpls.decodeSerializableElement$default:(Lkotlinx/serialization/encoding/CompositeDecoder;Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/DeserializationStrategy;Ljava/lang/Object;ILjava/lang/Object;)Ljava/lang/Object;
        //   176: astore          key
        //   178: goto            109
        //   181: aload           $this$deserialize_u24lambda_u240
        //   183: aload_0         /* this */
        //   184: invokevirtual   kotlinx/serialization/internal/KeyValueSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   187: iconst_1       
        //   188: aload_0         /* this */
        //   189: invokevirtual   kotlinx/serialization/internal/KeyValueSerializer.getValueSerializer:()Lkotlinx/serialization/KSerializer;
        //   192: checkcast       Lkotlinx/serialization/DeserializationStrategy;
        //   195: aconst_null    
        //   196: bipush          8
        //   198: aconst_null    
        //   199: invokestatic    kotlinx/serialization/encoding/CompositeDecoder$DefaultImpls.decodeSerializableElement$default:(Lkotlinx/serialization/encoding/CompositeDecoder;Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/DeserializationStrategy;Ljava/lang/Object;ILjava/lang/Object;)Ljava/lang/Object;
        //   202: astore          value
        //   204: goto            109
        //   207: new             Lkotlinx/serialization/SerializationException;
        //   210: dup            
        //   211: new             Ljava/lang/StringBuilder;
        //   214: dup            
        //   215: invokespecial   java/lang/StringBuilder.<init>:()V
        //   218: ldc             "Invalid index: "
        //   220: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   223: iload           idx
        //   225: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   228: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   231: invokespecial   kotlinx/serialization/SerializationException.<init>:(Ljava/lang/String;)V
        //   234: athrow         
        //   235: aload           key
        //   237: invokestatic    kotlinx/serialization/internal/TuplesKt.access$getNULL$p:()Ljava/lang/Object;
        //   240: if_acmpne       253
        //   243: new             Lkotlinx/serialization/SerializationException;
        //   246: dup            
        //   247: ldc             "Element 'key' is missing"
        //   249: invokespecial   kotlinx/serialization/SerializationException.<init>:(Ljava/lang/String;)V
        //   252: athrow         
        //   253: aload           value
        //   255: invokestatic    kotlinx/serialization/internal/TuplesKt.access$getNULL$p:()Ljava/lang/Object;
        //   258: if_acmpne       271
        //   261: new             Lkotlinx/serialization/SerializationException;
        //   264: dup            
        //   265: ldc             "Element 'value' is missing"
        //   267: invokespecial   kotlinx/serialization/SerializationException.<init>:(Ljava/lang/String;)V
        //   270: athrow         
        //   271: aload_0         /* this */
        //   272: aload           key
        //   274: aload           value
        //   276: invokevirtual   kotlinx/serialization/internal/KeyValueSerializer.toResult:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   279: astore          result$iv
        //   281: aload           composite$iv
        //   283: aload_3         /* descriptor$iv */
        //   284: invokeinterface kotlinx/serialization/encoding/CompositeDecoder.endStructure:(Lkotlinx/serialization/descriptors/SerialDescriptor;)V
        //   289: aload           result$iv
        //   291: areturn        
        //    Signature:
        //  (Lkotlinx/serialization/encoding/Decoder;)TR;
        //    StackMapTable: 00 0A FF 00 63 00 08 07 00 02 07 00 74 07 00 74 07 00 89 01 07 00 39 07 00 39 01 00 00 FD 00 09 07 00 05 07 00 05 FC 00 2A 01 02 19 19 1B 11 11 FF 00 07 00 0A 07 00 02 07 00 74 07 00 74 07 00 89 01 07 00 39 07 00 39 01 07 00 05 07 00 05 00 01 07 00 05
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
