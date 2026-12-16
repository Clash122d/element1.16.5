// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.list;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.Iterator;
import java.util.ListIterator;
import ac.vulcan.anticheat.Vulcan_sl;
import java.util.List;
import java.lang.reflect.Field;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.Arrays;
import java.util.Collection;
import java.util.ArrayList;

public class ConcurrentList extends ArrayList
{
    private final Object lock;
    private static final long a;
    
    public ConcurrentList() {
        this.lock = new Object();
    }
    
    @Override
    public boolean add(final Object e) {
        synchronized (this.lock) {
            return super.add(e);
        }
    }
    
    @Override
    public void add(final int index, final Object element) {
        synchronized (this.lock) {
            super.add(index, element);
        }
    }
    
    @Override
    public boolean addAll(final Collection c) {
        synchronized (this.lock) {
            return super.addAll(c);
        }
    }
    
    @Override
    public boolean addAll(final int index, final Collection c) {
        synchronized (this.lock) {
            return super.addAll(index, c);
        }
    }
    
    @Override
    public void clear() {
        synchronized (this.lock) {
            super.clear();
        }
    }
    
    @Override
    public Object clone() {
        final long n = ConcurrentList.a ^ 0x11425E93E15AL;
        final String[] vulcan_j = ListWrapper.Vulcan_j();
        final Object lock;
        monitorenter(lock = this.lock);
        final String[] array = vulcan_j;
        try {
            final ConcurrentList obj = (ConcurrentList)super.clone();
            obj.modCount = 0;
            final Field declaredField = ArrayList.class.getDeclaredField("elementData");
            declaredField.setAccessible(true);
            declaredField.set(obj, Arrays.copyOf((Object[])declaredField.get(this), this.size()));
            final ConcurrentList list = obj;
            monitorexit(lock);
            if (array != null) {
                int vulcan_U = AbstractCheck.Vulcan_U();
                AbstractCheck.Vulcan_y(++vulcan_U);
            }
            return list;
        }
        catch (final ReflectiveOperationException cause) {
            throw new RuntimeException(cause);
        }
        finally {
            monitorexit(lock);
        }
    }
    
    @Override
    public boolean contains(final Object o) {
        synchronized (this.lock) {
            return super.contains(o);
        }
    }
    
    @Override
    public void ensureCapacity(final int minCapacity) {
        synchronized (this.lock) {
            super.ensureCapacity(minCapacity);
        }
    }
    
    @Override
    public Object get(final int index) {
        synchronized (this.lock) {
            return super.get(index);
        }
    }
    
    @Override
    public int indexOf(final Object o) {
        synchronized (this.lock) {
            return super.indexOf(o);
        }
    }
    
    @Override
    public int lastIndexOf(final Object o) {
        synchronized (this.lock) {
            return super.lastIndexOf(o);
        }
    }
    
    @Override
    public Object remove(final int index) {
        synchronized (this.lock) {
            return super.remove(index);
        }
    }
    
    @Override
    public boolean remove(final Object o) {
        synchronized (this.lock) {
            return super.remove(o);
        }
    }
    
    @Override
    public boolean removeAll(final Collection c) {
        synchronized (this.lock) {
            return super.removeAll(c);
        }
    }
    
    @Override
    public boolean retainAll(final Collection c) {
        synchronized (this.lock) {
            return super.retainAll(c);
        }
    }
    
    @Override
    public Object set(final int index, final Object element) {
        synchronized (this.lock) {
            return super.set(index, element);
        }
    }
    
    @Vulcan_sl
    @Override
    public List subList(final int fromIndex, final int toIndex) {
        synchronized (this.lock) {
            return super.subList(fromIndex, toIndex);
        }
    }
    
    @Override
    public Object[] toArray() {
        synchronized (this.lock) {
            return super.toArray();
        }
    }
    
    @Override
    public Object[] toArray(final Object[] a) {
        synchronized (this.lock) {
            return super.toArray(a);
        }
    }
    
    @Override
    public void trimToSize() {
        synchronized (this.lock) {
            super.trimToSize();
        }
    }
    
    @Vulcan_sl
    @Override
    public ListIterator listIterator() {
        return new ConcurrentList$ListItr(this, 0);
    }
    
    @Vulcan_sl
    @Override
    public Iterator iterator() {
        return new ConcurrentList$Itr(this);
    }
    
    static {
        a = Vulcan_a.a(2626507547263186365L, 3390134796893822058L, MethodHandles.lookup().lookupClass()).a(275168500240854L);
    }
}
