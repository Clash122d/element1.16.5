// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

import java.util.Iterator;
import java.util.Spliterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.BigListIterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.BigArrays;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.BigList;

public interface DoubleBigList extends BigList<Double>, DoubleCollection, Comparable<BigList<? extends Double>>
{
    DoubleBigListIterator iterator();
    
    DoubleBigListIterator listIterator();
    
    DoubleBigListIterator listIterator(final long p0);
    
    default DoubleSpliterator spliterator() {
        return DoubleSpliterators.asSpliterator(this.iterator(), this.size64(), 16720);
    }
    
    DoubleBigList subList(final long p0, final long p1);
    
    void getElements(final long p0, final double[][] p1, final long p2, final long p3);
    
    default void getElements(final long from, final double[] a, final int offset, final int length) {
        this.getElements(from, new double[][] { a }, offset, length);
    }
    
    void removeElements(final long p0, final long p1);
    
    void addElements(final long p0, final double[][] p1);
    
    void addElements(final long p0, final double[][] p1, final long p2, final long p3);
    
    default void setElements(final double[][] a) {
        this.setElements(0L, a);
    }
    
    default void setElements(final long index, final double[][] a) {
        this.setElements(index, a, 0L, BigArrays.length(a));
    }
    
    default void setElements(final long index, final double[][] a, final long offset, final long length) {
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
        final DoubleBigListIterator iter = this.listIterator(index);
        long i = 0L;
        while (i < length) {
            iter.nextDouble();
            iter.set(BigArrays.get(a, offset + i++));
        }
    }
    
    void add(final long p0, final double p1);
    
    boolean addAll(final long p0, final DoubleCollection p1);
    
    double getDouble(final long p0);
    
    double removeDouble(final long p0);
    
    double set(final long p0, final double p1);
    
    long indexOf(final double p0);
    
    long lastIndexOf(final double p0);
    
    @Deprecated
    void add(final long p0, final Double p1);
    
    @Deprecated
    Double get(final long p0);
    
    @Deprecated
    long indexOf(final Object p0);
    
    @Deprecated
    long lastIndexOf(final Object p0);
    
    @Deprecated
    Double remove(final long p0);
    
    @Deprecated
    Double set(final long p0, final Double p1);
    
    default boolean addAll(final long index, final DoubleBigList l) {
        return this.addAll(index, (DoubleCollection)l);
    }
    
    default boolean addAll(final DoubleBigList l) {
        return this.addAll(this.size64(), l);
    }
    
    default boolean addAll(final long index, final DoubleList l) {
        return this.addAll(index, (DoubleCollection)l);
    }
    
    default boolean addAll(final DoubleList l) {
        return this.addAll(this.size64(), l);
    }
}
