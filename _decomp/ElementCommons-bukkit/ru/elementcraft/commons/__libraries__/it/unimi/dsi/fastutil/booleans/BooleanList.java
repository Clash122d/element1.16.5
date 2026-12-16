// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans;

import java.util.Iterator;
import java.util.ListIterator;
import java.util.Spliterator;
import java.util.Comparator;
import java.util.Objects;
import java.util.function.UnaryOperator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Size64;
import java.util.RandomAccess;
import java.util.List;

public interface BooleanList extends List<Boolean>, Comparable<List<? extends Boolean>>, BooleanCollection
{
    BooleanListIterator iterator();
    
    default BooleanSpliterator spliterator() {
        if (this instanceof RandomAccess) {
            return new AbstractBooleanList.IndexBasedSpliterator(this, 0);
        }
        return BooleanSpliterators.asSpliterator(this.iterator(), Size64.sizeOf(this), 16720);
    }
    
    BooleanListIterator listIterator();
    
    BooleanListIterator listIterator(final int p0);
    
    BooleanList subList(final int p0, final int p1);
    
    void size(final int p0);
    
    void getElements(final int p0, final boolean[] p1, final int p2, final int p3);
    
    void removeElements(final int p0, final int p1);
    
    void addElements(final int p0, final boolean[] p1);
    
    void addElements(final int p0, final boolean[] p1, final int p2, final int p3);
    
    default void setElements(final boolean[] a) {
        this.setElements(0, a);
    }
    
    default void setElements(final int index, final boolean[] a) {
        this.setElements(index, a, 0, a.length);
    }
    
    default void setElements(final int index, final boolean[] a, final int offset, final int length) {
        if (index < 0) {
            throw new IndexOutOfBoundsException("Index (" + index + ") is negative");
        }
        if (index > this.size()) {
            throw new IndexOutOfBoundsException("Index (" + index + ") is greater than list size (" + this.size() + ")");
        }
        BooleanArrays.ensureOffsetLength(a, offset, length);
        if (index + length > this.size()) {
            throw new IndexOutOfBoundsException("End index (" + (index + length) + ") is greater than list size (" + this.size() + ")");
        }
        final BooleanListIterator iter = this.listIterator(index);
        int i = 0;
        while (i < length) {
            iter.nextBoolean();
            iter.set(a[offset + i++]);
        }
    }
    
    boolean add(final boolean p0);
    
    void add(final int p0, final boolean p1);
    
    @Deprecated
    default void add(final int index, final Boolean key) {
        this.add(index, (boolean)key);
    }
    
    boolean addAll(final int p0, final BooleanCollection p1);
    
    boolean set(final int p0, final boolean p1);
    
    default void replaceAll(final BooleanUnaryOperator operator) {
        final BooleanListIterator iter = this.listIterator();
        while (iter.hasNext()) {
            iter.set(operator.apply(iter.nextBoolean()));
        }
    }
    
    @Deprecated
    default void replaceAll(final UnaryOperator<Boolean> operator) {
        Objects.requireNonNull(operator);
        BooleanUnaryOperator operator2;
        if (operator instanceof BooleanUnaryOperator) {
            operator2 = (BooleanUnaryOperator)operator;
        }
        else {
            Objects.requireNonNull(operator);
            operator2 = operator::apply;
        }
        this.replaceAll(operator2);
    }
    
    boolean getBoolean(final int p0);
    
    int indexOf(final boolean p0);
    
    int lastIndexOf(final boolean p0);
    
    @Deprecated
    default boolean contains(final Object key) {
        return super.contains(key);
    }
    
    @Deprecated
    default Boolean get(final int index) {
        return this.getBoolean(index);
    }
    
    @Deprecated
    default int indexOf(final Object o) {
        return this.indexOf((boolean)o);
    }
    
    @Deprecated
    default int lastIndexOf(final Object o) {
        return this.lastIndexOf((boolean)o);
    }
    
    @Deprecated
    default boolean add(final Boolean k) {
        return this.add((boolean)k);
    }
    
    boolean removeBoolean(final int p0);
    
    @Deprecated
    default boolean remove(final Object key) {
        return super.remove(key);
    }
    
    @Deprecated
    default Boolean remove(final int index) {
        return this.removeBoolean(index);
    }
    
    @Deprecated
    default Boolean set(final int index, final Boolean k) {
        return this.set(index, (boolean)k);
    }
    
    default boolean addAll(final int index, final BooleanList l) {
        return this.addAll(index, (BooleanCollection)l);
    }
    
    default boolean addAll(final BooleanList l) {
        return this.addAll(this.size(), l);
    }
    
    default BooleanList of() {
        return BooleanImmutableList.of();
    }
    
    default BooleanList of(final boolean e) {
        return BooleanLists.singleton(e);
    }
    
    default BooleanList of(final boolean e0, final boolean e1) {
        return BooleanImmutableList.of(new boolean[] { e0, e1 });
    }
    
    default BooleanList of(final boolean e0, final boolean e1, final boolean e2) {
        return BooleanImmutableList.of(new boolean[] { e0, e1, e2 });
    }
    
    default BooleanList of(final boolean... a) {
        switch (a.length) {
            case 0: {
                return of();
            }
            case 1: {
                return of(a[0]);
            }
            default: {
                return BooleanImmutableList.of(a);
            }
        }
    }
    
    @Deprecated
    default void sort(final Comparator<? super Boolean> comparator) {
        this.sort(BooleanComparators.asBooleanComparator(comparator));
    }
    
    default void sort(final BooleanComparator comparator) {
        if (comparator == null) {
            this.unstableSort(comparator);
        }
        else {
            final boolean[] elements = this.toBooleanArray();
            BooleanArrays.stableSort(elements, comparator);
            this.setElements(elements);
        }
    }
    
    @Deprecated
    default void unstableSort(final Comparator<? super Boolean> comparator) {
        this.unstableSort(BooleanComparators.asBooleanComparator(comparator));
    }
    
    default void unstableSort(final BooleanComparator comparator) {
        final boolean[] elements = this.toBooleanArray();
        if (comparator == null) {
            BooleanArrays.unstableSort(elements);
        }
        else {
            BooleanArrays.unstableSort(elements, comparator);
        }
        this.setElements(elements);
    }
}
