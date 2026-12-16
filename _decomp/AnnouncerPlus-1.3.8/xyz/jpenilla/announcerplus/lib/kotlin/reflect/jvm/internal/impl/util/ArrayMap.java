// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Iterator;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.markers.KMappedMarker;

public abstract class ArrayMap<T> implements Iterable<T>, KMappedMarker
{
    private ArrayMap() {
    }
    
    public abstract int getSize();
    
    public abstract void set(final int p0, @NotNull final T p1);
    
    @Nullable
    public abstract T get(final int p0);
    
    @Override
    public Iterator<T> iterator() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
