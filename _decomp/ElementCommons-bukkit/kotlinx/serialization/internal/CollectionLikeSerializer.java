// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlinx.serialization.DeserializationStrategy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.KSerializer;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.PublishedApi;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000P\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0004B\u0017\b\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\t\u001a\u00020\n*\u00028\u00022\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u0000H$¢\u0006\u0002\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0017J-\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00028\u00022\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\fH\u0004¢\u0006\u0002\u0010\u001eJ-\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00028\u00022\u0006\u0010 \u001a\u00020!H\u0014¢\u0006\u0002\u0010\"R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\u0082\u0001\u0003#$%¨\u0006&" }, d2 = { "Lkotlinx/serialization/internal/CollectionLikeSerializer;", "Element", "Collection", "Builder", "Lkotlinx/serialization/internal/AbstractCollectionSerializer;", "elementSerializer", "Lkotlinx/serialization/KSerializer;", "<init>", "(Lkotlinx/serialization/KSerializer;)V", "insert", "", "index", "", "element", "(Ljava/lang/Object;ILjava/lang/Object;)V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialize", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V", "readAll", "decoder", "Lkotlinx/serialization/encoding/CompositeDecoder;", "builder", "startIndex", "size", "(Lkotlinx/serialization/encoding/CompositeDecoder;Ljava/lang/Object;II)V", "readElement", "checkIndex", "", "(Lkotlinx/serialization/encoding/CompositeDecoder;ILjava/lang/Object;Z)V", "Lkotlinx/serialization/internal/CollectionSerializer;", "Lkotlinx/serialization/internal/PrimitiveArraySerializer;", "Lkotlinx/serialization/internal/ReferenceArraySerializer;", "kotlinx-serialization-core" })
@PublishedApi
@SourceDebugExtension({ "SMAP\nCollectionSerializers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionSerializers.kt\nkotlinx/serialization/internal/CollectionLikeSerializer\n+ 2 Encoding.kt\nkotlinx/serialization/encoding/EncodingKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,283:1\n488#2,4:284\n1#3:288\n*S KotlinDebug\n*F\n+ 1 CollectionSerializers.kt\nkotlinx/serialization/internal/CollectionLikeSerializer\n*L\n66#1:284,4\n*E\n" })
public abstract class CollectionLikeSerializer<Element, Collection, Builder> extends AbstractCollectionSerializer<Element, Collection, Builder>
{
    @NotNull
    private final KSerializer<Element> elementSerializer;
    
    private CollectionLikeSerializer(final KSerializer<Element> elementSerializer) {
        super(null);
        this.elementSerializer = elementSerializer;
    }
    
    protected abstract void insert(final Builder p0, final int p1, final Element p2);
    
    @NotNull
    @Override
    public abstract SerialDescriptor getDescriptor();
    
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
        //     8: invokevirtual   kotlinx/serialization/internal/CollectionLikeSerializer.collectionSize:(Ljava/lang/Object;)I
        //    11: istore_3        /* size */
        //    12: aload_1         /* encoder */
        //    13: astore          4
        //    15: aload_0         /* this */
        //    16: invokevirtual   kotlinx/serialization/internal/CollectionLikeSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //    19: astore          descriptor$iv
        //    21: iconst_0       
        //    22: istore          $i$f$encodeCollection
        //    24: aload           $this$encodeCollection$iv
        //    26: aload           descriptor$iv
        //    28: iload_3         /* size */
        //    29: invokeinterface kotlinx/serialization/encoding/Encoder.beginCollection:(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Lkotlinx/serialization/encoding/CompositeEncoder;
        //    34: astore          composite$iv
        //    36: aload           composite$iv
        //    38: astore          $this$serialize_u24lambda_u240
        //    40: iconst_0       
        //    41: istore          $i$a$-encodeCollection-CollectionLikeSerializer$serialize$1
        //    43: aload_0         /* this */
        //    44: aload_2         /* value */
        //    45: invokevirtual   kotlinx/serialization/internal/CollectionLikeSerializer.collectionIterator:(Ljava/lang/Object;)Ljava/util/Iterator;
        //    48: astore          iterator
        //    50: iconst_0       
        //    51: istore          index
        //    53: iload           index
        //    55: iload_3         /* size */
        //    56: if_icmpge       92
        //    59: aload           $this$serialize_u24lambda_u240
        //    61: aload_0         /* this */
        //    62: invokevirtual   kotlinx/serialization/internal/CollectionLikeSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //    65: iload           index
        //    67: aload_0         /* this */
        //    68: invokestatic    kotlinx/serialization/internal/CollectionLikeSerializer.access$getElementSerializer$p:(Lkotlinx/serialization/internal/CollectionLikeSerializer;)Lkotlinx/serialization/KSerializer;
        //    71: checkcast       Lkotlinx/serialization/SerializationStrategy;
        //    74: aload           iterator
        //    76: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    81: invokeinterface kotlinx/serialization/encoding/CompositeEncoder.encodeSerializableElement:(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)V
        //    86: iinc            index, 1
        //    89: goto            53
        //    92: nop            
        //    93: nop            
        //    94: aload           composite$iv
        //    96: aload           descriptor$iv
        //    98: invokeinterface kotlinx/serialization/encoding/CompositeEncoder.endStructure:(Lkotlinx/serialization/descriptors/SerialDescriptor;)V
        //   103: nop            
        //   104: return         
        //    Signature:
        //  (Lkotlinx/serialization/encoding/Encoder;TCollection;)V
        //    StackMapTable: 00 02 FF 00 35 00 0C 07 00 02 07 00 58 07 00 62 01 07 00 58 07 00 64 01 07 00 66 07 00 66 01 07 00 68 01 00 00 26
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    protected final void readAll(@NotNull final CompositeDecoder decoder, final Builder builder, final int startIndex, final int size) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        if (size < 0) {
            final int n = 0;
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL".toString());
        }
        for (int index = 0; index < size; ++index) {
            this.readElement(decoder, startIndex + index, builder, false);
        }
    }
    
    @Override
    protected void readElement(@NotNull final CompositeDecoder decoder, final int index, final Builder builder, final boolean checkIndex) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        this.insert(builder, index, CompositeDecoder.DefaultImpls.decodeSerializableElement$default(decoder, this.getDescriptor(), index, this.elementSerializer, null, 8, null));
    }
}
