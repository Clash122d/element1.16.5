// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes;

import java.util.Iterator;
import java.util.Spliterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.BigListIterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.BigArrays;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.BigList;

public interface ByteBigList extends BigList<Byte>, ByteCollection, Comparable<BigList<? extends Byte>>
{
    ByteBigListIterator iterator();
    
    ByteBigListIterator listIterator();
    
    ByteBigListIterator listIterator(final long p0);
    
    default ByteSpliterator spliterator() {
        return ByteSpliterators.asSpliterator(this.iterator(), this.size64(), 16720);
    }
    
    ByteBigList subList(final long p0, final long p1);
    
    void getElements(final long p0, final byte[][] p1, final long p2, final long p3);
    
    default void getElements(final long from, final byte[] a, final int offset, final int length) {
        this.getElements(from, new byte[][] { a }, offset, length);
    }
    
    void removeElements(final long p0, final long p1);
    
    void addElements(final long p0, final byte[][] p1);
    
    void addElements(final long p0, final byte[][] p1, final long p2, final long p3);
    
    default void setElements(final byte[][] a) {
        this.setElements(0L, a);
    }
    
    default void setElements(final long index, final byte[][] a) {
        this.setElements(index, a, 0L, BigArrays.length(a));
    }
    
    default void setElements(final long index, final byte[][] a, final long offset, final long length) {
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
        final ByteBigListIterator iter = this.listIterator(index);
        long i = 0L;
        while (i < length) {
            iter.nextByte();
            iter.set(BigArrays.get(a, offset + i++));
        }
    }
    
    void add(final long p0, final byte p1);
    
    boolean addAll(final long p0, final ByteCollection p1);
    
    byte getByte(final long p0);
    
    byte removeByte(final long p0);
    
    byte set(final long p0, final byte p1);
    
    long indexOf(final byte p0);
    
    long lastIndexOf(final byte p0);
    
    @Deprecated
    void add(final long p0, final Byte p1);
    
    @Deprecated
    Byte get(final long p0);
    
    @Deprecated
    long indexOf(final Object p0);
    
    @Deprecated
    long lastIndexOf(final Object p0);
    
    @Deprecated
    Byte remove(final long p0);
    
    @Deprecated
    Byte set(final long p0, final Byte p1);
    
    default boolean addAll(final long index, final ByteBigList l) {
        return this.addAll(index, (ByteCollection)l);
    }
    
    default boolean addAll(final ByteBigList l) {
        return this.addAll(this.size64(), l);
    }
    
    default boolean addAll(final long index, final ByteList l) {
        return this.addAll(index, (ByteCollection)l);
    }
    
    default boolean addAll(final ByteList l) {
        return this.addAll(this.size64(), l);
    }
}
