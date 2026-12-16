// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json;

import kotlinx.serialization.KSerializer;
import kotlin.jvm.internal.CollectionToArray;
import java.util.Comparator;
import java.util.function.UnaryOperator;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;
import java.util.ListIterator;
import java.util.Iterator;
import java.util.Collection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import kotlinx.serialization.Serializable;
import kotlin.jvm.internal.markers.KMappedMarker;
import java.util.List;

@Serializable(with = JsonArraySerializer.class)
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010*\n\u0002\b\u0006\b\u0007\u0018\u0000  2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002:\u0001 B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0096\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\u0011\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0001H\u0096\u0003J\u0017\u0010\u0010\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012H\u0096\u0001J\u0011\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u000bH\u0096\u0003J\u0011\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0001H\u0096\u0001J\t\u0010\u0016\u001a\u00020\u0007H\u0096\u0001J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u0018H\u0096\u0003J\u0011\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0001H\u0096\u0001J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u001bH\u0096\u0001J\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u001b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0096\u0001J\u001f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u00022\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000bH\u0096\u0001R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\t\u0010\u001f\u001a\u00020\u000bX\u0096\u0005¨\u0006!" }, d2 = { "Lkotlinx/serialization/json/JsonArray;", "Lkotlinx/serialization/json/JsonElement;", "", "content", "<init>", "(Ljava/util/List;)V", "equals", "", "other", "", "hashCode", "", "toString", "", "contains", "element", "containsAll", "elements", "", "get", "index", "indexOf", "isEmpty", "iterator", "", "lastIndexOf", "listIterator", "", "subList", "fromIndex", "toIndex", "size", "Companion", "kotlinx-serialization-json" })
public final class JsonArray extends JsonElement implements List<JsonElement>, KMappedMarker
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final List<JsonElement> content;
    
    public JsonArray(@NotNull final List<? extends JsonElement> content) {
        Intrinsics.checkNotNullParameter(content, "content");
        super(null);
        this.content = (List<JsonElement>)content;
    }
    
    public boolean contains(@NotNull final JsonElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return this.content.contains(element);
    }
    
    @Override
    public boolean containsAll(@NotNull final Collection<?> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.content.containsAll(elements);
    }
    
    @NotNull
    @Override
    public JsonElement get(final int index) {
        return this.content.get(index);
    }
    
    public int indexOf(@NotNull final JsonElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return this.content.indexOf(element);
    }
    
    @Override
    public boolean isEmpty() {
        return this.content.isEmpty();
    }
    
    @NotNull
    @Override
    public Iterator<JsonElement> iterator() {
        return this.content.iterator();
    }
    
    public int lastIndexOf(@NotNull final JsonElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return this.content.lastIndexOf(element);
    }
    
    @NotNull
    @Override
    public ListIterator<JsonElement> listIterator() {
        return this.content.listIterator();
    }
    
    @NotNull
    @Override
    public ListIterator<JsonElement> listIterator(final int index) {
        return this.content.listIterator(index);
    }
    
    @NotNull
    @Override
    public List<JsonElement> subList(final int fromIndex, final int toIndex) {
        return this.content.subList(fromIndex, toIndex);
    }
    
    public int getSize() {
        return this.content.size();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return Intrinsics.areEqual(this.content, other);
    }
    
    @Override
    public int hashCode() {
        return this.content.hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return CollectionsKt___CollectionsKt.joinToString$default(this.content, ",", "[", "]", 0, null, null, 56, null);
    }
    
    @Override
    public boolean add(final JsonElement element) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public void add(final int index, final JsonElement element) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public boolean addAll(final int index, final Collection<? extends JsonElement> elements) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public boolean addAll(final Collection<? extends JsonElement> elements) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public boolean remove(final Object element) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public boolean removeAll(final Collection<?> elements) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public JsonElement remove(final int index) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public boolean retainAll(final Collection<?> elements) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public JsonElement set(final int index, final JsonElement element) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public void replaceAll(final UnaryOperator<JsonElement> p0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public void sort(final Comparator<? super JsonElement> p0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public final /* bridge */ boolean contains(final Object element) {
        return element instanceof JsonElement && this.contains((JsonElement)element);
    }
    
    @Override
    public final /* bridge */ int indexOf(final Object element) {
        if (!(element instanceof JsonElement)) {
            return -1;
        }
        return this.indexOf((JsonElement)element);
    }
    
    @Override
    public final /* bridge */ int lastIndexOf(final Object element) {
        if (!(element instanceof JsonElement)) {
            return -1;
        }
        return this.lastIndexOf((JsonElement)element);
    }
    
    @Override
    public final /* bridge */ int size() {
        return this.getSize();
    }
    
    @Override
    public <T> T[] toArray(final T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return (T[])CollectionToArray.toArray(this, array);
    }
    
    @Override
    public Object[] toArray() {
        return CollectionToArray.toArray(this);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007" }, d2 = { "Lkotlinx/serialization/json/JsonArray$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/json/JsonArray;", "kotlinx-serialization-json" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final KSerializer<JsonArray> serializer() {
            return JsonArraySerializer.INSTANCE;
        }
    }
}
