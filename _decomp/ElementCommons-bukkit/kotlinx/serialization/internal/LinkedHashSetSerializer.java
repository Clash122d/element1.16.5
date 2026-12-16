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
import java.util.LinkedHashSet;
import java.util.Set;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012*\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u0002H\u00010\u0005j\b\u0012\u0004\u0012\u0002H\u0001`\u00040\u0002B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0004H\u0014¢\u0006\u0002\u0010\u000fJ!\u0010\u0010\u001a\u00020\u0011*\u0012\u0012\u0004\u0012\u00028\u00000\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0004H\u0014¢\u0006\u0002\u0010\u0012J'\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003*\u0012\u0012\u0004\u0012\u00028\u00000\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0004H\u0014¢\u0006\u0002\u0010\u0014J'\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0004*\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0014¢\u0006\u0002\u0010\u0016J)\u0010\u0017\u001a\u00020\u0018*\u0012\u0012\u0004\u0012\u00028\u00000\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u00042\u0006\u0010\u0019\u001a\u00020\u0011H\u0014¢\u0006\u0002\u0010\u001aJ1\u0010\u001b\u001a\u00020\u0018*\u0012\u0012\u0004\u0012\u00028\u00000\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u00042\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u001eR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001f" }, d2 = { "Lkotlinx/serialization/internal/LinkedHashSetSerializer;", "E", "Lkotlinx/serialization/internal/CollectionSerializer;", "", "Lkotlin/collections/LinkedHashSet;", "Ljava/util/LinkedHashSet;", "eSerializer", "Lkotlinx/serialization/KSerializer;", "<init>", "(Lkotlinx/serialization/KSerializer;)V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "builder", "()Ljava/util/LinkedHashSet;", "builderSize", "", "(Ljava/util/LinkedHashSet;)I", "toResult", "(Ljava/util/LinkedHashSet;)Ljava/util/Set;", "toBuilder", "(Ljava/util/Set;)Ljava/util/LinkedHashSet;", "checkCapacity", "", "size", "(Ljava/util/LinkedHashSet;I)V", "insert", "index", "element", "(Ljava/util/LinkedHashSet;ILjava/lang/Object;)V", "kotlinx-serialization-core" })
@PublishedApi
public final class LinkedHashSetSerializer<E> extends CollectionSerializer<E, Set<? extends E>, LinkedHashSet<E>>
{
    @NotNull
    private final SerialDescriptor descriptor;
    
    public LinkedHashSetSerializer(@NotNull final KSerializer<E> eSerializer) {
        Intrinsics.checkNotNullParameter(eSerializer, "eSerializer");
        super(eSerializer);
        this.descriptor = new LinkedHashSetClassDesc(eSerializer.getDescriptor());
    }
    
    @NotNull
    @Override
    public SerialDescriptor getDescriptor() {
        return this.descriptor;
    }
    
    @NotNull
    @Override
    protected LinkedHashSet<E> builder() {
        return new LinkedHashSet<E>();
    }
    
    @Override
    protected int builderSize(@NotNull final LinkedHashSet<E> $this$builderSize) {
        Intrinsics.checkNotNullParameter($this$builderSize, "<this>");
        return $this$builderSize.size();
    }
    
    @NotNull
    @Override
    protected Set<E> toResult(@NotNull final LinkedHashSet<E> $this$toResult) {
        Intrinsics.checkNotNullParameter($this$toResult, "<this>");
        return $this$toResult;
    }
    
    @NotNull
    @Override
    protected LinkedHashSet<E> toBuilder(@NotNull final Set<? extends E> $this$toBuilder) {
        Intrinsics.checkNotNullParameter($this$toBuilder, "<this>");
        LinkedHashSet set = ($this$toBuilder instanceof LinkedHashSet) ? ((LinkedHashSet)$this$toBuilder) : null;
        if (set == null) {
            set = new LinkedHashSet((Collection<? extends E>)$this$toBuilder);
        }
        return set;
    }
    
    @Override
    protected void checkCapacity(@NotNull final LinkedHashSet<E> $this$checkCapacity, final int size) {
        Intrinsics.checkNotNullParameter($this$checkCapacity, "<this>");
    }
    
    @Override
    protected void insert(@NotNull final LinkedHashSet<E> $this$insert, final int index, final E element) {
        Intrinsics.checkNotNullParameter($this$insert, "<this>");
        $this$insert.add(element);
    }
}
