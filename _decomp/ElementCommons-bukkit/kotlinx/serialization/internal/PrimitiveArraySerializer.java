// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.CompositeDecoder;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.PublishedApi;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000`\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b!\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u000e\b\u0002\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0005B\u0017\b\u0000\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000e\u001a\u00020\u000f*\u00028\u0002H\u0004¢\u0006\u0002\u0010\u0010J\u0011\u0010\u0011\u001a\u00028\u0001*\u00028\u0002H\u0004¢\u0006\u0002\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u0014*\u00028\u00022\u0006\u0010\u0015\u001a\u00020\u000fH\u0004¢\u0006\u0002\u0010\u0016J\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018*\u00028\u0001H\u0004¢\u0006\u0002\u0010\u0019J!\u0010\u001a\u001a\u00020\u0014*\u00028\u00022\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00028\u0000H\u0004¢\u0006\u0002\u0010\u001dJ\r\u0010\u001e\u001a\u00028\u0002H\u0004¢\u0006\u0002\u0010\u001fJ\r\u0010 \u001a\u00028\u0001H$¢\u0006\u0002\u0010!J-\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020$2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00028\u00022\u0006\u0010%\u001a\u00020&H$¢\u0006\u0002\u0010'J%\u0010(\u001a\u00020\u00142\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00028\u00012\u0006\u0010\u0015\u001a\u00020\u000fH$¢\u0006\u0002\u0010,J\u001b\u0010-\u001a\u00020\u00142\u0006\u0010)\u001a\u00020.2\u0006\u0010/\u001a\u00028\u0001¢\u0006\u0002\u00100J\u0013\u00101\u001a\u00028\u00012\u0006\u0010#\u001a\u000202¢\u0006\u0002\u00103R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u00064" }, d2 = { "Lkotlinx/serialization/internal/PrimitiveArraySerializer;", "Element", "Array", "Builder", "Lkotlinx/serialization/internal/PrimitiveArrayBuilder;", "Lkotlinx/serialization/internal/CollectionLikeSerializer;", "primitiveSerializer", "Lkotlinx/serialization/KSerializer;", "<init>", "(Lkotlinx/serialization/KSerializer;)V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "builderSize", "", "(Lkotlinx/serialization/internal/PrimitiveArrayBuilder;)I", "toResult", "(Lkotlinx/serialization/internal/PrimitiveArrayBuilder;)Ljava/lang/Object;", "checkCapacity", "", "size", "(Lkotlinx/serialization/internal/PrimitiveArrayBuilder;I)V", "collectionIterator", "", "(Ljava/lang/Object;)Ljava/util/Iterator;", "insert", "index", "element", "(Lkotlinx/serialization/internal/PrimitiveArrayBuilder;ILjava/lang/Object;)V", "builder", "()Lkotlinx/serialization/internal/PrimitiveArrayBuilder;", "empty", "()Ljava/lang/Object;", "readElement", "decoder", "Lkotlinx/serialization/encoding/CompositeDecoder;", "checkIndex", "", "(Lkotlinx/serialization/encoding/CompositeDecoder;ILkotlinx/serialization/internal/PrimitiveArrayBuilder;Z)V", "writeContent", "encoder", "Lkotlinx/serialization/encoding/CompositeEncoder;", "content", "(Lkotlinx/serialization/encoding/CompositeEncoder;Ljava/lang/Object;I)V", "serialize", "Lkotlinx/serialization/encoding/Encoder;", "value", "(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V", "deserialize", "Lkotlinx/serialization/encoding/Decoder;", "(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;", "kotlinx-serialization-core" })
@PublishedApi
@SourceDebugExtension({ "SMAP\nCollectionSerializers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionSerializers.kt\nkotlinx/serialization/internal/PrimitiveArraySerializer\n+ 2 Encoding.kt\nkotlinx/serialization/encoding/EncodingKt\n*L\n1#1,283:1\n488#2,4:284\n*S KotlinDebug\n*F\n+ 1 CollectionSerializers.kt\nkotlinx/serialization/internal/PrimitiveArraySerializer\n*L\n174#1:284,4\n*E\n" })
public abstract class PrimitiveArraySerializer<Element, Array, Builder extends PrimitiveArrayBuilder<Array>> extends CollectionLikeSerializer<Element, Array, Builder>
{
    @NotNull
    private final SerialDescriptor descriptor;
    
    public PrimitiveArraySerializer(@NotNull final KSerializer<Element> primitiveSerializer) {
        Intrinsics.checkNotNullParameter(primitiveSerializer, "primitiveSerializer");
        super(primitiveSerializer, null);
        this.descriptor = new PrimitiveArrayDescriptor(primitiveSerializer.getDescriptor());
    }
    
    @NotNull
    @Override
    public final SerialDescriptor getDescriptor() {
        return this.descriptor;
    }
    
    @Override
    protected final int builderSize(@NotNull final Builder $this$builderSize) {
        Intrinsics.checkNotNullParameter($this$builderSize, "<this>");
        return $this$builderSize.getPosition$kotlinx_serialization_core();
    }
    
    @Override
    protected final Array toResult(@NotNull final Builder $this$toResult) {
        Intrinsics.checkNotNullParameter($this$toResult, "<this>");
        return $this$toResult.build$kotlinx_serialization_core();
    }
    
    @Override
    protected final void checkCapacity(@NotNull final Builder $this$checkCapacity, final int size) {
        Intrinsics.checkNotNullParameter($this$checkCapacity, "<this>");
        $this$checkCapacity.ensureCapacity$kotlinx_serialization_core(size);
    }
    
    @NotNull
    @Override
    protected final Iterator<Element> collectionIterator(final Array $this$collectionIterator) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead".toString());
    }
    
    @Override
    protected final void insert(@NotNull final Builder $this$insert, final int index, final Element element) {
        Intrinsics.checkNotNullParameter($this$insert, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead".toString());
    }
    
    @NotNull
    @Override
    protected final Builder builder() {
        return this.toBuilder(this.empty());
    }
    
    protected abstract Array empty();
    
    @Override
    protected abstract void readElement(@NotNull final CompositeDecoder p0, final int p1, @NotNull final Builder p2, final boolean p3);
    
    protected abstract void writeContent(@NotNull final CompositeEncoder p0, final Array p1, final int p2);
    
    @Override
    public final void serialize(@NotNull final Encoder encoder, final Array value) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "encoder"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: aload_2         /* value */
        //     8: invokevirtual   kotlinx/serialization/internal/PrimitiveArraySerializer.collectionSize:(Ljava/lang/Object;)I
        //    11: istore_3        /* size */
        //    12: aload_1         /* encoder */
        //    13: astore          4
        //    15: aload_0         /* this */
        //    16: getfield        kotlinx/serialization/internal/PrimitiveArraySerializer.descriptor:Lkotlinx/serialization/descriptors/SerialDescriptor;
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
        //    41: istore          $i$a$-encodeCollection-PrimitiveArraySerializer$serialize$1
        //    43: aload_0         /* this */
        //    44: aload           $this$serialize_u24lambda_u240
        //    46: aload_2         /* value */
        //    47: iload_3         /* size */
        //    48: invokevirtual   kotlinx/serialization/internal/PrimitiveArraySerializer.writeContent:(Lkotlinx/serialization/encoding/CompositeEncoder;Ljava/lang/Object;I)V
        //    51: nop            
        //    52: nop            
        //    53: aload           composite$iv
        //    55: aload           descriptor$iv
        //    57: invokeinterface kotlinx/serialization/encoding/CompositeEncoder.endStructure:(Lkotlinx/serialization/descriptors/SerialDescriptor;)V
        //    62: nop            
        //    63: return         
        //    Signature:
        //  (Lkotlinx/serialization/encoding/Encoder;TArray;)V
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public final Array deserialize(@NotNull final Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return this.merge(decoder, null);
    }
}
