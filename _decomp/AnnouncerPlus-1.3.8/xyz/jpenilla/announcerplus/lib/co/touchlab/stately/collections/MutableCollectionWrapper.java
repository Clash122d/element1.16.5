// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.co.touchlab.stately.collections;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.CollectionToArray;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.markers.KMutableCollection;
import java.util.Collection;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00004
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u001f
                                                   \u0002\b\b
                                                   \u0002\u0010\b
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0004
                                                   \u0002\u0010\u001e
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0010)
                                                   \u0002\b\u0004\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0015\u0012\u000e\u0010\u0003\u001a
                                                   \u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002¢\u0006\u0002\u0010\u0004J\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0016\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0018\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016J\b\u0010\u0019\u001a\u00020\u000fH\u0016J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0096\u0002J\u0015\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0011J\u0016\u0010\u001d\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016J\u0016\u0010\u001e\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016R"\u0010\u0003\u001a
                                                   \u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002X\u0080\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0005\u0010\u0006"\u0004\b\u0007\u0010\u0004R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b	\u0010\u0006R\u0014\u0010
                                                   \u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010¨\u0006\u001f""" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/MutableCollectionWrapper;", "E", "", "_coll", "(Ljava/util/Collection;)V", "get_coll$stately_concurrent_collections", "()Ljava/util/Collection;", "set_coll$stately_concurrent_collections", "coll", "getColl", "size", "", "getSize", "()I", "add", "", "element", "(Ljava/lang/Object;)Z", "addAll", "elements", "", "clear", "", "contains", "containsAll", "isEmpty", "iterator", "", "remove", "removeAll", "retainAll", "stately-concurrent-collections" })
public class MutableCollectionWrapper<E> implements Collection<E>, KMutableCollection
{
    @Nullable
    private Collection<E> _coll;
    
    public MutableCollectionWrapper(@Nullable final Collection<E> _coll) {
        this._coll = _coll;
    }
    
    @Nullable
    public final Collection<E> get_coll$stately_concurrent_collections() {
        return this._coll;
    }
    
    public final void set_coll$stately_concurrent_collections(@Nullable final Collection<E> <set-?>) {
        this._coll = <set-?>;
    }
    
    private final Collection<E> getColl() {
        final Collection<E> coll = this._coll;
        Intrinsics.checkNotNull(coll);
        return coll;
    }
    
    @Override
    public boolean add(final E element) {
        return this.getColl().add(element);
    }
    
    @Override
    public boolean addAll(@NotNull final Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.getColl().addAll(elements);
    }
    
    @Override
    public void clear() {
        this.getColl().clear();
    }
    
    @NotNull
    @Override
    public Iterator<E> iterator() {
        return this.getColl().iterator();
    }
    
    @Override
    public boolean remove(final Object element) {
        return this.getColl().remove(element);
    }
    
    @Override
    public boolean removeAll(@NotNull final Collection<?> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.getColl().removeAll(elements);
    }
    
    @Override
    public boolean retainAll(@NotNull final Collection<?> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.getColl().retainAll(elements);
    }
    
    public int getSize() {
        return this.getColl().size();
    }
    
    @Override
    public boolean contains(final Object element) {
        return this.getColl().contains(element);
    }
    
    @Override
    public boolean containsAll(@NotNull final Collection<?> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.getColl().containsAll(elements);
    }
    
    @Override
    public boolean isEmpty() {
        return this.getColl().isEmpty();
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
