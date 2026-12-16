// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

import java.util.Iterator;
import java.util.Spliterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.BigListIterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.BigArrays;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.BigList;

public interface LongBigList extends BigList<Long>, LongCollection, Comparable<BigList<? extends Long>>
{
    LongBigListIterator iterator();
    
    LongBigListIterator listIterator();
    
    LongBigListIterator listIterator(final long p0);
    
    default LongSpliterator spliterator() {
        return LongSpliterators.asSpliterator(this.iterator(), this.size64(), 16720);
    }
    
    LongBigList subList(final long p0, final long p1);
    
    void getElements(final long p0, final long[][] p1, final long p2, final long p3);
    
    default void getElements(final long from, final long[] a, final int offset, final int length) {
        this.getElements(from, new long[][] { a }, offset, length);
    }
    
    void removeElements(final long p0, final long p1);
    
    void addElements(final long p0, final long[][] p1);
    
    void addElements(final long p0, final long[][] p1, final long p2, final long p3);
    
    default void setElements(final long[][] a) {
        this.setElements(0L, a);
    }
    
    default void setElements(final long index, final long[][] a) {
        this.setElements(index, a, 0L, BigArrays.length(a));
    }
    
    default void setElements(final long index, final long[][] a, final long offset, final long length) {
        if (index < 0L) {
            throw new IndexOutOfBoundsException("Index (" + index + ") is negative");
        }
        if (index > this.size64()) {
            throw new IndexOutOfBoundsException("Index (" + index + ") is greater than list size (" + this.size64() + ")");
        }
        BigArrays.ensureOffsetLength(a, offset, length);
        if (index + length > this.size64()) {
            throw new IndexOutOfBoundsException("End index (" + (index + length) + ") is greater than list size (" + this.size64() + ")");
        }
        final LongBigListIterator iter = this.listIterator(index);
        long i = 0L;
        while (i < length) {
            iter.nextLong();
            iter.set(BigArrays.get(a, offset + i++));
        }
    }
    
    void add(final long p0, final long p1);
    
    boolean addAll(final long p0, final LongCollection p1);
    
    long getLong(final long p0);
    
    long removeLong(final long p0);
    
    long set(final long p0, final long p1);
    
    long indexOf(final long p0);
    
    long lastIndexOf(final long p0);
    
    @Deprecated
    void add(final long p0, final Long p1);
    
    @Deprecated
    Long get(final long p0);
    
    @Deprecated
    long indexOf(final Object p0);
    
    @Deprecated
    long lastIndexOf(final Object p0);
    
    @Deprecated
    Long remove(final long p0);
    
    @Deprecated
    Long set(final long p0, final Long p1);
    
    default boolean addAll(final long index, final LongBigList l) {
        return this.addAll(index, (LongCollection)l);
    }
    
    default boolean addAll(final LongBigList l) {
        return this.addAll(this.size64(), l);
    }
    
    default boolean addAll(final long index, final LongList l) {
        return this.addAll(index, (LongCollection)l);
    }
    
    default boolean addAll(final LongList l) {
        return this.addAll(this.size64(), l);
    }
}
