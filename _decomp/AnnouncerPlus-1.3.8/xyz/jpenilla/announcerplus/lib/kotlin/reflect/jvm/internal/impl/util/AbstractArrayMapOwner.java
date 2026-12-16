// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util;

import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.markers.KMappedMarker;

public abstract class AbstractArrayMapOwner<K, V> implements Iterable<V>, KMappedMarker
{
    @NotNull
    protected abstract ArrayMap<V> getArrayMap();
    
    @NotNull
    protected abstract TypeRegistry<K, V> getTypeRegistry();
    
    protected abstract void registerComponent(@NotNull final String p0, @NotNull final V p1);
    
    protected final void registerComponent(@NotNull final KClass<? extends K> tClass, @NotNull final V value) {
        Intrinsics.checkNotNullParameter(tClass, "tClass");
        Intrinsics.checkNotNullParameter(value, "value");
        final String qualifiedName = tClass.getQualifiedName();
        Intrinsics.checkNotNull(qualifiedName);
        this.registerComponent(qualifiedName, value);
    }
    
    @NotNull
    @Override
    public final Iterator<V> iterator() {
        return this.getArrayMap().iterator();
    }
    
    public final boolean isEmpty() {
        return this.getArrayMap().getSize() == 0;
    }
    
    public abstract static class AbstractArrayMapAccessor<K, V, T extends V>
    {
        private final int id;
        
        public AbstractArrayMapAccessor(final int id) {
            this.id = id;
        }
        
        @Nullable
        protected final T extractValue(@NotNull final AbstractArrayMapOwner<K, V> thisRef) {
            Intrinsics.checkNotNullParameter(thisRef, "thisRef");
            return thisRef.getArrayMap().get(this.id);
        }
    }
}
