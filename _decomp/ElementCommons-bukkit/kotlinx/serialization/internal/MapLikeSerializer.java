// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.DeserializationStrategy;
import kotlin.ranges.IntProgression;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.KSerializer;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import kotlinx.serialization.InternalSerializationApi;
import java.util.Map;

@InternalSerializationApi
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000T\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u0003*\u0014\b\u0003\u0010\u0004*\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00052 \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0007\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\u00040\u0006B%\b\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0010\u001a\u00020\u0011*\u00028\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0001H$¢\u0006\u0002\u0010\u0016J-\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00028\u00032\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u0013H\u0004¢\u0006\u0002\u0010!J-\u0010\"\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00028\u00032\u0006\u0010#\u001a\u00020$H\u0004¢\u0006\u0002\u0010%J\u001d\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020(2\u0006\u0010\u0015\u001a\u00028\u0002H\u0016¢\u0006\u0002\u0010)R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0012\u0010\u0017\u001a\u00020\u0018X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\u0082\u0001\u0002*+¨\u0006," }, d2 = { "Lkotlinx/serialization/internal/MapLikeSerializer;", "Key", "Value", "Collection", "Builder", "", "Lkotlinx/serialization/internal/AbstractCollectionSerializer;", "", "keySerializer", "Lkotlinx/serialization/KSerializer;", "valueSerializer", "<init>", "(Lkotlinx/serialization/KSerializer;Lkotlinx/serialization/KSerializer;)V", "getKeySerializer", "()Lkotlinx/serialization/KSerializer;", "getValueSerializer", "insertKeyValuePair", "", "index", "", "key", "value", "(Ljava/util/Map;ILjava/lang/Object;Ljava/lang/Object;)V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "readAll", "decoder", "Lkotlinx/serialization/encoding/CompositeDecoder;", "builder", "startIndex", "size", "(Lkotlinx/serialization/encoding/CompositeDecoder;Ljava/util/Map;II)V", "readElement", "checkIndex", "", "(Lkotlinx/serialization/encoding/CompositeDecoder;ILjava/util/Map;Z)V", "serialize", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V", "Lkotlinx/serialization/internal/HashMapSerializer;", "Lkotlinx/serialization/internal/LinkedHashMapSerializer;", "kotlinx-serialization-core" })
@SourceDebugExtension({ "SMAP\nCollectionSerializers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionSerializers.kt\nkotlinx/serialization/internal/MapLikeSerializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Encoding.kt\nkotlinx/serialization/encoding/EncodingKt\n+ 4 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,283:1\n1#2:284\n488#3,2:285\n490#3,2:289\n32#4,2:287\n*S KotlinDebug\n*F\n+ 1 CollectionSerializers.kt\nkotlinx/serialization/internal/MapLikeSerializer\n*L\n118#1:285,2\n118#1:289,2\n121#1:287,2\n*E\n" })
public abstract class MapLikeSerializer<Key, Value, Collection, Builder extends Map<Key, Value>> extends AbstractCollectionSerializer<Map.Entry<? extends Key, ? extends Value>, Collection, Builder>
{
    @NotNull
    private final KSerializer<Key> keySerializer;
    @NotNull
    private final KSerializer<Value> valueSerializer;
    
    private MapLikeSerializer(final KSerializer<Key> keySerializer, final KSerializer<Value> valueSerializer) {
        super(null);
        this.keySerializer = keySerializer;
        this.valueSerializer = valueSerializer;
    }
    
    @NotNull
    public final KSerializer<Key> getKeySerializer() {
        return this.keySerializer;
    }
    
    @NotNull
    public final KSerializer<Value> getValueSerializer() {
        return this.valueSerializer;
    }
    
    protected abstract void insertKeyValuePair(@NotNull final Builder p0, final int p1, final Key p2, final Value p3);
    
    @NotNull
    @Override
    public abstract SerialDescriptor getDescriptor();
    
    @Override
    protected final void readAll(@NotNull final CompositeDecoder decoder, @NotNull final Builder builder, final int startIndex, final int size) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (size < 0) {
            final int n = 0;
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL".toString());
        }
        final IntProgression step = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, size * 2), 2);
        int index = step.getFirst();
        final int last = step.getLast();
        final int step2 = step.getStep();
        if ((step2 > 0 && index <= last) || (step2 < 0 && last <= index)) {
            while (true) {
                this.readElement(decoder, startIndex + index, builder, false);
                if (index == last) {
                    break;
                }
                index += step2;
            }
        }
    }
    
    @Override
    protected final void readElement(@NotNull final CompositeDecoder decoder, final int index, @NotNull final Builder builder, final boolean checkIndex) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        final Object key = CompositeDecoder.DefaultImpls.decodeSerializableElement$default(decoder, this.getDescriptor(), index, this.keySerializer, null, 8, null);
        int n4;
        if (checkIndex) {
            final int it;
            final int n = it = decoder.decodeElementIndex(this.getDescriptor());
            final int n2 = 0;
            if (it != index + 1) {
                final int n3 = 0;
                throw new IllegalArgumentException(("Value must follow key in a map, index for key: " + index + ", returned index for value: " + it).toString());
            }
            n4 = n;
        }
        else {
            n4 = index + 1;
        }
        final int vIndex = n4;
        final Object value = (builder.containsKey(key) && !(this.valueSerializer.getDescriptor().getKind() instanceof PrimitiveKind)) ? decoder.decodeSerializableElement(this.getDescriptor(), vIndex, this.valueSerializer, MapsKt__MapsKt.getValue((Map<Object, ?>)builder, key)) : CompositeDecoder.DefaultImpls.decodeSerializableElement$default(decoder, this.getDescriptor(), vIndex, this.valueSerializer, null, 8, null);
        builder.put((Key)key, (Value)value);
    }
    
    @Override
    public void serialize(@NotNull final Encoder encoder, final Collection value) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "encoder"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: aload_2         /* value */
        //     8: invokevirtual   kotlinx/serialization/internal/MapLikeSerializer.collectionSize:(Ljava/lang/Object;)I
        //    11: istore_3        /* size */
        //    12: aload_1         /* encoder */
        //    13: astore          4
        //    15: aload_0         /* this */
        //    16: invokevirtual   kotlinx/serialization/internal/MapLikeSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //    19: astore          descriptor$iv
        //    21: iconst_0       
        //    22: istore          $i$f$encodeCollection
        //    24: aload           $this$encodeCollection$iv
        //    26: aload           descriptor$iv
        //    28: iload_3         /* size */
        //    29: invokeinterface kotlinx/serialization/encoding/Encoder.beginCollection:(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Lkotlinx/serialization/encoding/CompositeEncoder;
        //    34: astore          composite$iv
        //    36: aload           composite$iv
        //    38: astore          $this$serialize_u24lambda_u244
        //    40: iconst_0       
        //    41: istore          $i$a$-encodeCollection-MapLikeSerializer$serialize$1
        //    43: aload_0         /* this */
        //    44: aload_2         /* value */
        //    45: invokevirtual   kotlinx/serialization/internal/MapLikeSerializer.collectionIterator:(Ljava/lang/Object;)Ljava/util/Iterator;
        //    48: astore          iterator
        //    50: iconst_0       
        //    51: istore          index
        //    53: aload           iterator
        //    55: astore          $this$forEach$iv
        //    57: iconst_0       
        //    58: istore          $i$f$forEach
        //    60: aload           $this$forEach$iv
        //    62: astore          14
        //    64: aload           14
        //    66: invokeinterface java/util/Iterator.hasNext:()Z
        //    71: ifeq            180
        //    74: aload           14
        //    76: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    81: astore          element$iv
        //    83: aload           element$iv
        //    85: checkcast       Ljava/util/Map$Entry;
        //    88: astore          16
        //    90: iconst_0       
        //    91: istore          $i$a$-forEach-MapLikeSerializer$serialize$1$1
        //    93: aload           16
        //    95: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   100: astore          k
        //   102: aload           16
        //   104: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   109: astore          v
        //   111: aload           $this$serialize_u24lambda_u244
        //   113: aload_0         /* this */
        //   114: invokevirtual   kotlinx/serialization/internal/MapLikeSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   117: iload           index
        //   119: istore          20
        //   121: iload           20
        //   123: iconst_1       
        //   124: iadd           
        //   125: istore          index
        //   127: iload           20
        //   129: aload_0         /* this */
        //   130: invokevirtual   kotlinx/serialization/internal/MapLikeSerializer.getKeySerializer:()Lkotlinx/serialization/KSerializer;
        //   133: checkcast       Lkotlinx/serialization/SerializationStrategy;
        //   136: aload           k
        //   138: invokeinterface kotlinx/serialization/encoding/CompositeEncoder.encodeSerializableElement:(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)V
        //   143: aload           $this$serialize_u24lambda_u244
        //   145: aload_0         /* this */
        //   146: invokevirtual   kotlinx/serialization/internal/MapLikeSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   149: iload           index
        //   151: istore          20
        //   153: iload           20
        //   155: iconst_1       
        //   156: iadd           
        //   157: istore          index
        //   159: iload           20
        //   161: aload_0         /* this */
        //   162: invokevirtual   kotlinx/serialization/internal/MapLikeSerializer.getValueSerializer:()Lkotlinx/serialization/KSerializer;
        //   165: checkcast       Lkotlinx/serialization/SerializationStrategy;
        //   168: aload           v
        //   170: invokeinterface kotlinx/serialization/encoding/CompositeEncoder.encodeSerializableElement:(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)V
        //   175: nop            
        //   176: nop            
        //   177: goto            64
        //   180: nop            
        //   181: nop            
        //   182: nop            
        //   183: aload           composite$iv
        //   185: aload           descriptor$iv
        //   187: invokeinterface kotlinx/serialization/encoding/CompositeEncoder.endStructure:(Lkotlinx/serialization/descriptors/SerialDescriptor;)V
        //   192: nop            
        //   193: return         
        //    Signature:
        //  (Lkotlinx/serialization/encoding/Encoder;TCollection;)V
        //    StackMapTable: 00 02 FF 00 40 00 0F 07 00 02 07 00 D5 07 00 6A 01 07 00 D5 07 00 B3 01 07 00 DF 07 00 DF 01 07 00 E1 01 07 00 E1 01 07 00 E1 00 00 FB 00 73
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
