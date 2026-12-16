// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.platform;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.CollectionToArray;
import java.util.function.Predicate;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.markers.KMappedMarker;
import java.util.Collection;

public class TargetPlatform implements Collection<SimplePlatform>, KMappedMarker
{
    @NotNull
    private final Set<SimplePlatform> componentPlatforms;
    
    @NotNull
    public final Set<SimplePlatform> getComponentPlatforms() {
        return this.componentPlatforms;
    }
    
    public boolean contains(@NotNull final SimplePlatform element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return this.componentPlatforms.contains(element);
    }
    
    @Override
    public boolean containsAll(@NotNull final Collection<?> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.componentPlatforms.containsAll(elements);
    }
    
    @Override
    public boolean isEmpty() {
        return this.componentPlatforms.isEmpty();
    }
    
    @NotNull
    @Override
    public Iterator<SimplePlatform> iterator() {
        return this.componentPlatforms.iterator();
    }
    
    public int getSize() {
        return this.componentPlatforms.size();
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
    public boolean addAll(final Collection<? extends SimplePlatform> elements) {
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
    public boolean retainAll(final Collection<?> elements) {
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
