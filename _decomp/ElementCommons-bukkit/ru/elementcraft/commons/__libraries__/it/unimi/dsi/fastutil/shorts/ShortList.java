// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts;

import java.util.Iterator;
import java.util.ListIterator;
import java.util.Spliterator;
import java.util.Comparator;
import java.util.Objects;
import java.util.function.UnaryOperator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.SafeMath;
import java.util.function.IntUnaryOperator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Size64;
import java.util.RandomAccess;
import java.util.List;

public interface ShortList extends List<Short>, Comparable<List<? extends Short>>, ShortCollection
{
    ShortListIterator iterator();
    
    default ShortSpliterator spliterator() {
        if (this instanceof RandomAccess) {
            return new AbstractShortList.IndexBasedSpliterator(this, 0);
        }
        return ShortSpliterators.asSpliterator(this.iterator(), Size64.sizeOf(this), 16720);
    }
    
    ShortListIterator listIterator();
    
    ShortListIterator listIterator(final int p0);
    
    ShortList subList(final int p0, final int p1);
    
    void size(final int p0);
    
    void getElements(final int p0, final short[] p1, final int p2, final int p3);
    
    void removeElements(final int p0, final int p1);
    
    void addElements(final int p0, final short[] p1);
    
    void addElements(final int p0, final short[] p1, final int p2, final int p3);
    
    default void setElements(final short[] a) {
        this.setElements(0, a);
    }
    
    default void setElements(final int index, final short[] a) {
        this.setElements(index, a, 0, a.length);
    }
    
    default void setElements(final int index, final short[] a, final int offset, final int length) {
        if (index < 0) {
            throw new IndexOutOfBoundsException("Index (" + index + ") is negative");
        }
        if (index > this.size()) {
            throw new IndexOutOfBoundsException("Index (" + index + ") is greater than list size (" + this.size() + ")");
        }
        ShortArrays.ensureOffsetLength(a, offset, length);
        if (index + length > this.size()) {
            throw new IndexOutOfBoundsException("End index (" + (index + length) + ") is greater than list size (" + this.size() + ")");
        }
        final ShortListIterator iter = this.listIterator(index);
        int i = 0;
        while (i < length) {
            iter.nextShort();
            iter.set(a[offset + i++]);
        }
    }
    
    boolean add(final short p0);
    
    void add(final int p0, final short p1);
    
    @Deprecated
    default void add(final int index, final Short key) {
        this.add(index, (short)key);
    }
    
    boolean addAll(final int p0, final ShortCollection p1);
    
    short set(final int p0, final short p1);
    
    default void replaceAll(final ShortUnaryOperator operator) {
        final ShortListIterator iter = this.listIterator();
        while (iter.hasNext()) {
            iter.set(operator.apply(iter.nextShort()));
        }
    }
    
    default void replaceAll(final IntUnaryOperator operator) {
        this.replaceAll((operator instanceof ShortUnaryOperator) ? ((ShortUnaryOperator)operator) : (x -> SafeMath.safeIntToShort(operator.applyAsInt(x))));
    }
    
    @Deprecated
    default void replaceAll(final UnaryOperator<Short> operator) {
        Objects.requireNonNull(operator);
        ShortUnaryOperator operator2;
        if (operator instanceof ShortUnaryOperator) {
            operator2 = (ShortUnaryOperator)operator;
        }
        else {
            Objects.requireNonNull(operator);
            operator2 = operator::apply;
        }
        this.replaceAll(operator2);
    }
    
    short getShort(final int p0);
    
    int indexOf(final short p0);
    
    int lastIndexOf(final short p0);
    
    @Deprecated
    default boolean contains(final Object key) {
        return super.contains(key);
    }
    
    @Deprecated
    default Short get(final int index) {
        return this.getShort(index);
    }
    
    @Deprecated
    default int indexOf(final Object o) {
        return this.indexOf((short)o);
    }
    
    @Deprecated
    default int lastIndexOf(final Object o) {
        return this.lastIndexOf((short)o);
    }
    
    @Deprecated
    default boolean add(final Short k) {
        return this.add((short)k);
    }
    
    short removeShort(final int p0);
    
    @Deprecated
    default boolean remove(final Object key) {
        return super.remove(key);
    }
    
    @Deprecated
    default Short remove(final int index) {
        return this.removeShort(index);
    }
    
    @Deprecated
    default Short set(final int index, final Short k) {
        return this.set(index, (short)k);
    }
    
    default boolean addAll(final int index, final ShortList l) {
        return this.addAll(index, (ShortCollection)l);
    }
    
    default boolean addAll(final ShortList l) {
        return this.addAll(this.size(), l);
    }
    
    default ShortList of() {
        return ShortImmutableList.of();
    }
    
    default ShortList of(final short e) {
        return ShortLists.singleton(e);
    }
    
    default ShortList of(final short e0, final short e1) {
        return ShortImmutableList.of(new short[] { e0, e1 });
    }
    
    default ShortList of(final short e0, final short e1, final short e2) {
        return ShortImmutableList.of(new short[] { e0, e1, e2 });
    }
    
    default ShortList of(final short... a) {
        switch (a.length) {
            case 0: {
                return of();
            }
            case 1: {
                return of(a[0]);
            }
            default: {
                return ShortImmutableList.of(a);
            }
        }
    }
    
    @Deprecated
    default void sort(final Comparator<? super Short> comparator) {
        this.sort(ShortComparators.asShortComparator(comparator));
    }
    
    default void sort(final ShortComparator comparator) {
        if (comparator == null) {
            this.unstableSort(comparator);
        }
        else {
            final short[] elements = this.toShortArray();
            ShortArrays.stableSort(elements, comparator);
            this.setElements(elements);
        }
    }
    
    @Deprecated
    default void unstableSort(final Comparator<? super Short> comparator) {
        this.unstableSort(ShortComparators.asShortComparator(comparator));
    }
    
    default void unstableSort(final ShortComparator comparator) {
        final short[] elements = this.toShortArray();
        if (comparator == null) {
            ShortArrays.unstableSort(elements);
        }
        else {
            ShortArrays.unstableSort(elements, comparator);
        }
        this.setElements(elements);
    }
}
