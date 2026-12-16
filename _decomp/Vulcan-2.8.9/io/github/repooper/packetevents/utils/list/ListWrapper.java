// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.list;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.ListIterator;
import java.util.Collection;
import ac.vulcan.anticheat.Vulcan_sl;
import java.util.Iterator;
import java.util.List;

public abstract class ListWrapper implements List
{
    private final List list;
    private static String[] Vulcan_u;
    private static final long a;
    
    public ListWrapper(final List list) {
        this.list = list;
    }
    
    public abstract void Vulcan_r(final Object[] p0);
    
    public List Vulcan_r(final Object[] array) {
        return this.list;
    }
    
    @Override
    public int size() {
        synchronized (this) {
            return this.list.size();
        }
    }
    
    @Override
    public boolean isEmpty() {
        synchronized (this) {
            return this.list.isEmpty();
        }
    }
    
    @Override
    public boolean contains(final Object o) {
        synchronized (this) {
            return this.list.contains(o);
        }
    }
    
    @Vulcan_sl
    @Override
    public Iterator iterator() {
        synchronized (this) {
            return this.listIterator();
        }
    }
    
    @Override
    public Object[] toArray() {
        synchronized (this) {
            return this.list.toArray();
        }
    }
    
    @Override
    public boolean add(final Object o) {
        this.Vulcan_r(new Object[] { ListWrapper.a ^ 0xC260ADC3EE2L ^ 0x6962F4396C37L, o });
        synchronized (this) {
            return this.list.add(o);
        }
    }
    
    @Override
    public boolean remove(final Object o) {
        synchronized (this) {
            return this.list.remove(o);
        }
    }
    
    @Override
    public boolean addAll(final Collection collection) {
        final long l = ListWrapper.a ^ 0x1A4B93CA842AL ^ 0x7F0F6D2FD6FFL;
        final String[] vulcan_j = Vulcan_j();
        final Iterator iterator = collection.iterator();
        final String[] array = vulcan_j;
    Label_0093:
        while (true) {
            while (iterator.hasNext()) {
                final Object next = iterator.next();
                try {
                    final ListWrapper listWrapper = this;
                    final ListWrapper listWrapper2 = this;
                    if (array != null) {
                        break Label_0093;
                    }
                    this.Vulcan_r(new Object[] { l, next });
                    if (array == null) {
                        continue;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                break;
                ListWrapper listWrapper2 = null;
                final ListWrapper listWrapper3 = listWrapper2;
                ListWrapper listWrapper = null;
                synchronized (listWrapper) {
                    return this.list.addAll(collection);
                }
            }
            final ListWrapper listWrapper = this;
            final ListWrapper listWrapper2 = this;
            continue Label_0093;
        }
    }
    
    @Override
    public boolean addAll(final int n, final Collection collection) {
        final long l = ListWrapper.a ^ 0x856B5D6A2D5L ^ 0x6D124B33F000L;
        final String[] vulcan_j = Vulcan_j();
        final Iterator iterator = collection.iterator();
        final String[] array = vulcan_j;
    Label_0093:
        while (true) {
            while (iterator.hasNext()) {
                final Object next = iterator.next();
                try {
                    final ListWrapper listWrapper = this;
                    final ListWrapper listWrapper2 = this;
                    if (array != null) {
                        break Label_0093;
                    }
                    this.Vulcan_r(new Object[] { l, next });
                    if (array == null) {
                        continue;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                break;
                ListWrapper listWrapper2 = null;
                final ListWrapper listWrapper3 = listWrapper2;
                ListWrapper listWrapper = null;
                synchronized (listWrapper) {
                    return this.list.addAll(n, collection);
                }
            }
            final ListWrapper listWrapper = this;
            final ListWrapper listWrapper2 = this;
            continue Label_0093;
        }
    }
    
    @Override
    public void clear() {
        synchronized (this) {
            this.list.clear();
        }
    }
    
    @Override
    public Object get(final int n) {
        synchronized (this) {
            return this.list.get(n);
        }
    }
    
    @Override
    public Object set(final int n, final Object o) {
        synchronized (this) {
            return this.list.set(n, o);
        }
    }
    
    @Override
    public void add(final int n, final Object o) {
        synchronized (this) {
            this.list.add(n, o);
        }
    }
    
    @Override
    public Object remove(final int n) {
        synchronized (this) {
            return this.list.remove(n);
        }
    }
    
    @Override
    public int indexOf(final Object o) {
        synchronized (this) {
            return this.list.indexOf(o);
        }
    }
    
    @Override
    public int lastIndexOf(final Object o) {
        synchronized (this) {
            return this.list.lastIndexOf(o);
        }
    }
    
    @Vulcan_sl
    @Override
    public ListIterator listIterator() {
        synchronized (this) {
            return this.list.listIterator();
        }
    }
    
    @Vulcan_sl
    @Override
    public ListIterator listIterator(final int n) {
        synchronized (this) {
            return this.list.listIterator(n);
        }
    }
    
    @Vulcan_sl
    @Override
    public List subList(final int n, final int n2) {
        synchronized (this) {
            return this.list.subList(n, n2);
        }
    }
    
    @Override
    public boolean retainAll(@Vulcan_sl final Collection collection) {
        synchronized (this) {
            return this.list.retainAll(collection);
        }
    }
    
    @Override
    public boolean removeAll(@Vulcan_sl final Collection collection) {
        synchronized (this) {
            return this.list.removeAll(collection);
        }
    }
    
    @Override
    public boolean containsAll(@Vulcan_sl final Collection collection) {
        synchronized (this) {
            return this.list.containsAll(collection);
        }
    }
    
    @Override
    public Object[] toArray(final Object[] array) {
        synchronized (this) {
            return this.list.toArray(array);
        }
    }
    
    public static void Vulcan_b(final String[] vulcan_u) {
        ListWrapper.Vulcan_u = vulcan_u;
    }
    
    public static String[] Vulcan_j() {
        return ListWrapper.Vulcan_u;
    }
    
    static {
        a = Vulcan_a.a(-8872410027769861793L, -3863811798917376960L, MethodHandles.lookup().lookupClass()).a(41179870142964L);
        if (Vulcan_j() != null) {
            Vulcan_b(new String[2]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
