// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import java.util.Iterator;
import java.util.Spliterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.BigListIterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.BigArrays;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.BigList;

public interface FloatBigList extends BigList<Float>, FloatCollection, Comparable<BigList<? extends Float>>
{
    FloatBigListIterator iterator();
    
    FloatBigListIterator listIterator();
    
    FloatBigListIterator listIterator(final long p0);
    
    default FloatSpliterator spliterator() {
        return FloatSpliterators.asSpliterator(this.iterator(), this.size64(), 16720);
    }
    
    FloatBigList subList(final long p0, final long p1);
    
    void getElements(final long p0, final float[][] p1, final long p2, final long p3);
    
    default void getElements(final long from, final float[] a, final int offset, final int length) {
        this.getElements(from, new float[][] { a }, offset, length);
    }
    
    void removeElements(final long p0, final long p1);
    
    void addElements(final long p0, final float[][] p1);
    
    void addElements(final long p0, final float[][] p1, final long p2, final long p3);
    
    default void setElements(final float[][] a) {
        this.setElements(0L, a);
    }
    
    default void setElements(final long index, final float[][] a) {
        this.setElements(index, a, 0L, BigArrays.length(a));
    }
    
    default void setElements(final long index, final float[][] a, final long offset, final long length) {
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
        final FloatBigListIterator iter = this.listIterator(index);
        long i = 0L;
        while (i < length) {
            iter.nextFloat();
            iter.set(BigArrays.get(a, offset + i++));
        }
    }
    
    void add(final long p0, final float p1);
    
    boolean addAll(final long p0, final FloatCollection p1);
    
    float getFloat(final long p0);
    
    float removeFloat(final long p0);
    
    float set(final long p0, final float p1);
    
    long indexOf(final float p0);
    
    long lastIndexOf(final float p0);
    
    @Deprecated
    void add(final long p0, final Float p1);
    
    @Deprecated
    Float get(final long p0);
    
    @Deprecated
    long indexOf(final Object p0);
    
    @Deprecated
    long lastIndexOf(final Object p0);
    
    @Deprecated
    Float remove(final long p0);
    
    @Deprecated
    Float set(final long p0, final Float p1);
    
    default boolean addAll(final long index, final FloatBigList l) {
        return this.addAll(index, (FloatCollection)l);
    }
    
    default boolean addAll(final FloatBigList l) {
        return this.addAll(this.size64(), l);
    }
    
    default boolean addAll(final long index, final FloatList l) {
        return this.addAll(index, (FloatCollection)l);
    }
    
    default boolean addAll(final FloatList l) {
        return this.addAll(this.size64(), l);
    }
}
