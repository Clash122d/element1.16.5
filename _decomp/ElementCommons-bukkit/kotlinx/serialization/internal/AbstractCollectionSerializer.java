// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;
import java.util.Iterator;
import kotlin.Metadata;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.KSerializer;

@InternalSerializationApi
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000R\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u0002H\u00020\u0004B\t\b\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\u0007\u001a\u00020\b*\u00028\u0001H$¢\u0006\u0002\u0010\tJ\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b*\u00028\u0001H$¢\u0006\u0002\u0010\fJ\r\u0010\r\u001a\u00028\u0002H$¢\u0006\u0002\u0010\u000eJ\u0011\u0010\u000f\u001a\u00020\b*\u00028\u0002H$¢\u0006\u0002\u0010\tJ\u0011\u0010\u0010\u001a\u00028\u0001*\u00028\u0002H$¢\u0006\u0002\u0010\u0011J\u0011\u0010\u0012\u001a\u00028\u0002*\u00028\u0001H$¢\u0006\u0002\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u0014*\u00028\u00022\u0006\u0010\u0015\u001a\u00020\bH$¢\u0006\u0002\u0010\u0016J\u001d\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00028\u0001H&¢\u0006\u0002\u0010\u001bJ\u001f\u0010\u001c\u001a\u00028\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00018\u0001H\u0007¢\u0006\u0002\u0010 J\u0015\u0010!\u001a\u00028\u00012\u0006\u0010\u001d\u001a\u00020\u001eH\u0016¢\u0006\u0002\u0010\"J\u001d\u0010#\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020$2\u0006\u0010\r\u001a\u00028\u0002H\u0002¢\u0006\u0002\u0010%J/\u0010&\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020$2\u0006\u0010'\u001a\u00020\b2\u0006\u0010\r\u001a\u00028\u00022\b\b\u0002\u0010(\u001a\u00020)H$¢\u0006\u0002\u0010*J-\u0010+\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020$2\u0006\u0010\r\u001a\u00028\u00022\u0006\u0010,\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bH$¢\u0006\u0002\u0010-\u0082\u0001\u0002./¨\u00060" }, d2 = { "Lkotlinx/serialization/internal/AbstractCollectionSerializer;", "Element", "Collection", "Builder", "Lkotlinx/serialization/KSerializer;", "<init>", "()V", "collectionSize", "", "(Ljava/lang/Object;)I", "collectionIterator", "", "(Ljava/lang/Object;)Ljava/util/Iterator;", "builder", "()Ljava/lang/Object;", "builderSize", "toResult", "(Ljava/lang/Object;)Ljava/lang/Object;", "toBuilder", "checkCapacity", "", "size", "(Ljava/lang/Object;I)V", "serialize", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V", "merge", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "previous", "(Lkotlinx/serialization/encoding/Decoder;Ljava/lang/Object;)Ljava/lang/Object;", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;", "readSize", "Lkotlinx/serialization/encoding/CompositeDecoder;", "(Lkotlinx/serialization/encoding/CompositeDecoder;Ljava/lang/Object;)I", "readElement", "index", "checkIndex", "", "(Lkotlinx/serialization/encoding/CompositeDecoder;ILjava/lang/Object;Z)V", "readAll", "startIndex", "(Lkotlinx/serialization/encoding/CompositeDecoder;Ljava/lang/Object;II)V", "Lkotlinx/serialization/internal/CollectionLikeSerializer;", "Lkotlinx/serialization/internal/MapLikeSerializer;", "kotlinx-serialization-core" })
public abstract class AbstractCollectionSerializer<Element, Collection, Builder> implements KSerializer<Collection>
{
    private AbstractCollectionSerializer() {
    }
    
    protected abstract int collectionSize(final Collection p0);
    
    @NotNull
    protected abstract Iterator<Element> collectionIterator(final Collection p0);
    
    protected abstract Builder builder();
    
    protected abstract int builderSize(final Builder p0);
    
    protected abstract Collection toResult(final Builder p0);
    
    protected abstract Builder toBuilder(final Collection p0);
    
    protected abstract void checkCapacity(final Builder p0, final int p1);
    
    @Override
    public abstract void serialize(@NotNull final Encoder p0, final Collection p1);
    
    @InternalSerializationApi
    public final Collection merge(@NotNull final Decoder decoder, @Nullable final Collection previous) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Builder builder2;
        if (previous == null || (builder2 = this.toBuilder(previous)) == null) {
            builder2 = this.builder();
        }
        final Object builder = builder2;
        final int startIndex = this.builderSize(builder);
        final CompositeDecoder compositeDecoder = decoder.beginStructure(this.getDescriptor());
        if (compositeDecoder.decodeSequentially()) {
            this.readAll(compositeDecoder, builder, startIndex, this.readSize(compositeDecoder, builder));
        }
        else {
            while (true) {
                final int index = compositeDecoder.decodeElementIndex(this.getDescriptor());
                if (index == -1) {
                    break;
                }
                readElement$default(this, compositeDecoder, startIndex + index, builder, false, 8, null);
            }
        }
        compositeDecoder.endStructure(this.getDescriptor());
        return this.toResult(builder);
    }
    
    @Override
    public Collection deserialize(@NotNull final Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return this.merge(decoder, null);
    }
    
    private final int readSize(final CompositeDecoder decoder, final Builder builder) {
        final int size = decoder.decodeCollectionSize(this.getDescriptor());
        this.checkCapacity(builder, size);
        return size;
    }
    
    protected abstract void readElement(@NotNull final CompositeDecoder p0, final int p1, final Builder p2, final boolean p3);
    
    public static /* synthetic */ void readElement$default(final AbstractCollectionSerializer abstractCollectionSerializer, final CompositeDecoder compositeDecoder, final int n, final Object o, boolean b, final int n2, final Object o2) {
        if (o2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readElement");
        }
        if ((n2 & 0x8) != 0x0) {
            b = true;
        }
        abstractCollectionSerializer.readElement(compositeDecoder, n, o, b);
    }
    
    protected abstract void readAll(@NotNull final CompositeDecoder p0, final Builder p1, final int p2, final int p3);
}
