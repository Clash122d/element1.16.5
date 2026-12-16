// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.platform;

import kotlin.jvm.internal.CollectionToArray;
import java.util.function.Predicate;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.util.Set;
import kotlin.jvm.internal.markers.KMappedMarker;
import java.util.Collection;

public class TargetPlatform implements Collection<SimplePlatform>, KMappedMarker
{
    @NotNull
    private final Set<SimplePlatform> componentPlatforms;
    
    @NotNull
    public final Set<SimplePlatform> getComponentPlatforms() {
        return this.componentPlatforms;
    }
    
    @NotNull
    @Override
    public String toString() {
        return PlatformUtilKt.getPresentableDescription(this);
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof TargetPlatform && Intrinsics.areEqual(this.componentPlatforms, ((TargetPlatform)other).componentPlatforms));
    }
    
    @Override
    public int hashCode() {
        return this.componentPlatforms.hashCode();
    }
    
    @Override
    public boolean isEmpty() {
        return this.componentPlatforms.isEmpty();
    }
    
    public boolean contains(@NotNull final SimplePlatform element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return this.componentPlatforms.contains(element);
    }
    
    @NotNull
    @Override
    public Iterator<SimplePlatform> iterator() {
        return this.componentPlatforms.iterator();
    }
    
    @Override
    public boolean containsAll(@NotNull final Collection<?> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.componentPlatforms.containsAll(elements);
    }
    
    public int getSize() {
        return this.componentPlatforms.size();
    }
    
    @Override
    public boolean remove(final Object element) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public boolean addAll(final Collection<? extends SimplePlatform> elements) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public boolean removeAll(final Collection<?> elements) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public boolean retainAll(final Collection<?> elements) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public boolean removeIf(final Predicate<? super SimplePlatform> p0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
    
    @Override
    public final /* bridge */ boolean contains(final Object element) {
        return element instanceof SimplePlatform && this.contains((SimplePlatform)element);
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
}
