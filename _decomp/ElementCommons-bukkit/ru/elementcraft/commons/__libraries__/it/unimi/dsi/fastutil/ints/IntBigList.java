// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints;

import java.util.Iterator;
import java.util.Spliterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.BigListIterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.BigArrays;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.BigList;

public interface IntBigList extends BigList<Integer>, IntCollection, Comparable<BigList<? extends Integer>>
{
    IntBigListIterator iterator();
    
    IntBigListIterator listIterator();
    
    IntBigListIterator listIterator(final long p0);
    
    default IntSpliterator spliterator() {
        return IntSpliterators.asSpliterator(this.iterator(), this.size64(), 16720);
    }
    
    IntBigList subList(final long p0, final long p1);
    
    void getElements(final long p0, final int[][] p1, final long p2, final long p3);
    
    default void getElements(final long from, final int[] a, final int offset, final int length) {
        this.getElements(from, new int[][] { a }, offset, length);
    }
    
    void removeElements(final long p0, final long p1);
    
    void addElements(final long p0, final int[][] p1);
    
    void addElements(final long p0, final int[][] p1, final long p2, final long p3);
    
    default void setElements(final int[][] a) {
        this.setElements(0L, a);
    }
    
    default void setElements(final long index, final int[][] a) {
        this.setElements(index, a, 0L, BigArrays.length(a));
    }
    
    default void setElements(final long index, final int[][] a, final long offset, final long length) {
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
        final IntBigListIterator iter = this.listIterator(index);
        long i = 0L;
        while (i < length) {
            iter.nextInt();
            iter.set(BigArrays.get(a, offset + i++));
        }
    }
    
    void add(final long p0, final int p1);
    
    boolean addAll(final long p0, final IntCollection p1);
    
    int getInt(final long p0);
    
    int removeInt(final long p0);
    
    int set(final long p0, final int p1);
    
    long indexOf(final int p0);
    
    long lastIndexOf(final int p0);
    
    @Deprecated
    void add(final long p0, final Integer p1);
    
    @Deprecated
    Integer get(final long p0);
    
    @Deprecated
    long indexOf(final Object p0);
    
    @Deprecated
    long lastIndexOf(final Object p0);
    
    @Deprecated
    Integer remove(final long p0);
    
    @Deprecated
    Integer set(final long p0, final Integer p1);
    
    default boolean addAll(final long index, final IntBigList l) {
        return this.addAll(index, (IntCollection)l);
    }
    
    default boolean addAll(final IntBigList l) {
        return this.addAll(this.size64(), l);
    }
    
    default boolean addAll(final long index, final IntList l) {
        return this.addAll(index, (IntCollection)l);
    }
    
    default boolean addAll(final IntList l) {
        return this.addAll(this.size64(), l);
    }
}
