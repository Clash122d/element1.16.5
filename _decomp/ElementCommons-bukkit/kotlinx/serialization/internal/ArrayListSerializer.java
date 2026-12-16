// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlin.PublishedApi;
import kotlin.Metadata;
import kotlinx.serialization.InternalSerializationApi;
import java.util.ArrayList;
import java.util.List;

@InternalSerializationApi
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012*\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u0002H\u00010\u0005j\b\u0012\u0004\u0012\u0002H\u0001`\u00040\u0002B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0004H\u0014¢\u0006\u0002\u0010\u000fJ!\u0010\u0010\u001a\u00020\u0011*\u0012\u0012\u0004\u0012\u00028\u00000\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0004H\u0014¢\u0006\u0002\u0010\u0012J'\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003*\u0012\u0012\u0004\u0012\u00028\u00000\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0004H\u0014¢\u0006\u0002\u0010\u0014J'\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0004*\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0014¢\u0006\u0002\u0010\u0016J)\u0010\u0017\u001a\u00020\u0018*\u0012\u0012\u0004\u0012\u00028\u00000\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u00042\u0006\u0010\u0019\u001a\u00020\u0011H\u0014¢\u0006\u0002\u0010\u001aJ1\u0010\u001b\u001a\u00020\u0018*\u0012\u0012\u0004\u0012\u00028\u00000\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u00042\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u001dR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001e" }, d2 = { "Lkotlinx/serialization/internal/ArrayListSerializer;", "E", "Lkotlinx/serialization/internal/CollectionSerializer;", "", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "element", "Lkotlinx/serialization/KSerializer;", "<init>", "(Lkotlinx/serialization/KSerializer;)V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "builder", "()Ljava/util/ArrayList;", "builderSize", "", "(Ljava/util/ArrayList;)I", "toResult", "(Ljava/util/ArrayList;)Ljava/util/List;", "toBuilder", "(Ljava/util/List;)Ljava/util/ArrayList;", "checkCapacity", "", "size", "(Ljava/util/ArrayList;I)V", "insert", "index", "(Ljava/util/ArrayList;ILjava/lang/Object;)V", "kotlinx-serialization-core" })
@PublishedApi
public final class ArrayListSerializer<E> extends CollectionSerializer<E, List<? extends E>, ArrayList<E>>
{
    @NotNull
    private final SerialDescriptor descriptor;
    
    public ArrayListSerializer(@NotNull final KSerializer<E> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        super(element);
        this.descriptor = new ArrayListClassDesc(element.getDescriptor());
    }
    
    @NotNull
    @Override
    public SerialDescriptor getDescriptor() {
        return this.descriptor;
    }
    
    @NotNull
    @Override
    protected ArrayList<E> builder() {
        return new ArrayList<E>();
    }
    
    @Override
    protected int builderSize(@NotNull final ArrayList<E> $this$builderSize) {
        Intrinsics.checkNotNullParameter($this$builderSize, "<this>");
        return $this$builderSize.size();
    }
    
    @NotNull
    @Override
    protected List<E> toResult(@NotNull final ArrayList<E> $this$toResult) {
        Intrinsics.checkNotNullParameter($this$toResult, "<this>");
        return $this$toResult;
    }
    
    @NotNull
    @Override
    protected ArrayList<E> toBuilder(@NotNull final List<? extends E> $this$toBuilder) {
        Intrinsics.checkNotNullParameter($this$toBuilder, "<this>");
        ArrayList list = ($this$toBuilder instanceof ArrayList) ? ((ArrayList)$this$toBuilder) : null;
        if (list == null) {
            list = new ArrayList((Collection<? extends E>)$this$toBuilder);
        }
        return list;
    }
    
    @Override
    protected void checkCapacity(@NotNull final ArrayList<E> $this$checkCapacity, final int size) {
        Intrinsics.checkNotNullParameter($this$checkCapacity, "<this>");
        $this$checkCapacity.ensureCapacity(size);
    }
    
    @Override
    protected void insert(@NotNull final ArrayList<E> $this$insert, final int index, final E element) {
        Intrinsics.checkNotNullParameter($this$insert, "<this>");
        $this$insert.add(index, element);
    }
}
