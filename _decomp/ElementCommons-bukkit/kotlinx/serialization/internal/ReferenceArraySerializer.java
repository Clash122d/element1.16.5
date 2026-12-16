// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import java.util.Collection;
import kotlin.jvm.internal.ArrayIteratorKt;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.KClass;
import kotlin.PublishedApi;
import kotlin.Metadata;
import java.util.ArrayList;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\n\b\u0001\u0010\u0003*\u0004\u0018\u0001H\u00012*\u0012\u0004\u0012\u0002H\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0005\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u0002H\u00030\u0007j\b\u0012\u0004\u0012\u0002H\u0003`\u00060\u0004B#\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0012\u001a\u00020\u0013*\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0014¢\u0006\u0002\u0010\u0014J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u0016*\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0014¢\u0006\u0002\u0010\u0017J\u001d\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00028\u00010\u0007j\b\u0012\u0004\u0012\u00028\u0001`\u0006H\u0014¢\u0006\u0002\u0010\u0019J!\u0010\u001a\u001a\u00020\u0013*\u0012\u0012\u0004\u0012\u00028\u00010\u0007j\b\u0012\u0004\u0012\u00028\u0001`\u0006H\u0014¢\u0006\u0002\u0010\u001bJ'\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005*\u0012\u0012\u0004\u0012\u00028\u00010\u0007j\b\u0012\u0004\u0012\u00028\u0001`\u0006H\u0014¢\u0006\u0002\u0010\u001dJ'\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00028\u00010\u0007j\b\u0012\u0004\u0012\u00028\u0001`\u0006*\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0014¢\u0006\u0002\u0010\u001fJ)\u0010 \u001a\u00020!*\u0012\u0012\u0004\u0012\u00028\u00010\u0007j\b\u0012\u0004\u0012\u00028\u0001`\u00062\u0006\u0010\"\u001a\u00020\u0013H\u0014¢\u0006\u0002\u0010#J1\u0010$\u001a\u00020!*\u0012\u0012\u0004\u0012\u00028\u00010\u0007j\b\u0012\u0004\u0012\u00028\u0001`\u00062\u0006\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00028\u0001H\u0014¢\u0006\u0002\u0010'R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006(" }, d2 = { "Lkotlinx/serialization/internal/ReferenceArraySerializer;", "ElementKlass", "", "Element", "Lkotlinx/serialization/internal/CollectionLikeSerializer;", "", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "kClass", "Lkotlin/reflect/KClass;", "eSerializer", "Lkotlinx/serialization/KSerializer;", "<init>", "(Lkotlin/reflect/KClass;Lkotlinx/serialization/KSerializer;)V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "collectionSize", "", "([Ljava/lang/Object;)I", "collectionIterator", "", "([Ljava/lang/Object;)Ljava/util/Iterator;", "builder", "()Ljava/util/ArrayList;", "builderSize", "(Ljava/util/ArrayList;)I", "toResult", "(Ljava/util/ArrayList;)[Ljava/lang/Object;", "toBuilder", "([Ljava/lang/Object;)Ljava/util/ArrayList;", "checkCapacity", "", "size", "(Ljava/util/ArrayList;I)V", "insert", "index", "element", "(Ljava/util/ArrayList;ILjava/lang/Object;)V", "kotlinx-serialization-core" })
@PublishedApi
public final class ReferenceArraySerializer<ElementKlass, Element extends ElementKlass> extends CollectionLikeSerializer<Element, Element[], ArrayList<Element>>
{
    @NotNull
    private final KClass<ElementKlass> kClass;
    @NotNull
    private final SerialDescriptor descriptor;
    
    public ReferenceArraySerializer(@NotNull final KClass<ElementKlass> kClass, @NotNull final KSerializer<Element> eSerializer) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(eSerializer, "eSerializer");
        super(eSerializer, null);
        this.kClass = kClass;
        this.descriptor = new ArrayClassDesc(eSerializer.getDescriptor());
    }
    
    @NotNull
    @Override
    public SerialDescriptor getDescriptor() {
        return this.descriptor;
    }
    
    @Override
    protected int collectionSize(@NotNull final Element[] $this$collectionSize) {
        Intrinsics.checkNotNullParameter($this$collectionSize, "<this>");
        return $this$collectionSize.length;
    }
    
    @NotNull
    @Override
    protected Iterator<Element> collectionIterator(@NotNull final Element[] $this$collectionIterator) {
        Intrinsics.checkNotNullParameter($this$collectionIterator, "<this>");
        return ArrayIteratorKt.iterator($this$collectionIterator);
    }
    
    @NotNull
    @Override
    protected ArrayList<Element> builder() {
        return new ArrayList<Element>();
    }
    
    @Override
    protected int builderSize(@NotNull final ArrayList<Element> $this$builderSize) {
        Intrinsics.checkNotNullParameter($this$builderSize, "<this>");
        return $this$builderSize.size();
    }
    
    @NotNull
    @Override
    protected Element[] toResult(@NotNull final ArrayList<Element> $this$toResult) {
        Intrinsics.checkNotNullParameter($this$toResult, "<this>");
        return PlatformKt.toNativeArrayImpl($this$toResult, this.kClass);
    }
    
    @NotNull
    @Override
    protected ArrayList<Element> toBuilder(@NotNull final Element[] $this$toBuilder) {
        Intrinsics.checkNotNullParameter($this$toBuilder, "<this>");
        return new ArrayList<Element>((Collection<? extends Element>)ArraysKt___ArraysJvmKt.asList($this$toBuilder));
    }
    
    @Override
    protected void checkCapacity(@NotNull final ArrayList<Element> $this$checkCapacity, final int size) {
        Intrinsics.checkNotNullParameter($this$checkCapacity, "<this>");
        $this$checkCapacity.ensureCapacity(size);
    }
    
    @Override
    protected void insert(@NotNull final ArrayList<Element> $this$insert, final int index, final Element element) {
        Intrinsics.checkNotNullParameter($this$insert, "<this>");
        $this$insert.add(index, element);
    }
}
