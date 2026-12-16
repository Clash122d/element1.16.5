// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.co.touchlab.stately.collections;

import java.util.ListIterator;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.markers.KMutableList;
import java.util.List;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00006
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010!
                                                   \u0002\b\u0006
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0010\u001e
                                                   \u0002\b\u0006
                                                   \u0002\u0010+
                                                   \u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0002\u0010\u0005J\u001d\u0010	\u001a\u00020
                                                   2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000eJ\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016J\u0016\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0096\u0002¢\u0006\u0002\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00192\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0015\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016¢\u0006\u0002\u0010\u0014J\u001e\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u001cJ\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\fH\u0016R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003X\u0080\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0006\u0010\u0007"\u0004\b\b\u0010\u0005¨\u0006 """ }, d2 = { "Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/MutableListWrapper;", "E", "Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/MutableCollectionWrapper;", "", "list", "(Ljava/util/List;)V", "getList$stately_concurrent_collections", "()Ljava/util/List;", "setList$stately_concurrent_collections", "add", "", "index", "", "element", "(ILjava/lang/Object;)V", "addAll", "", "elements", "", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "listIterator", "", "removeAt", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "subList", "fromIndex", "toIndex", "stately-concurrent-collections" })
public final class MutableListWrapper<E> extends MutableCollectionWrapper<E> implements List<E>, KMutableList
{
    @NotNull
    private List<E> list;
    
    public MutableListWrapper(@NotNull final List<E> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        super(list);
        this.list = list;
    }
    
    @NotNull
    public final List<E> getList$stately_concurrent_collections() {
        return this.list;
    }
    
    public final void setList$stately_concurrent_collections(@NotNull final List<E> <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.list = <set-?>;
    }
    
    @Override
    public E get(final int index) {
        return this.list.get(index);
    }
    
    @Override
    public int indexOf(final Object element) {
        return this.list.indexOf(element);
    }
    
    @Override
    public int lastIndexOf(final Object element) {
        return this.list.lastIndexOf(element);
    }
    
    @Override
    public void add(final int index, final E element) {
        this.list.add(index, element);
    }
    
    @Override
    public boolean addAll(final int index, @NotNull final Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.list.addAll(index, elements);
    }
    
    @NotNull
    @Override
    public ListIterator<E> listIterator() {
        return this.list.listIterator();
    }
    
    @NotNull
    @Override
    public ListIterator<E> listIterator(final int index) {
        return this.list.listIterator(index);
    }
    
    public E removeAt(final int index) {
        return this.list.remove(index);
    }
    
    @Override
    public E set(final int index, final E element) {
        return this.list.set(index, element);
    }
    
    @NotNull
    @Override
    public List<E> subList(final int fromIndex, final int toIndex) {
        return this.list.subList(fromIndex, toIndex);
    }
    
    @Override
    public final /* bridge */ E remove(final int index) {
        return this.removeAt(index);
    }
}
