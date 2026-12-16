// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import java.util.Iterator;
import java.util.Spliterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.BigListIterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.BigArrays;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.BigList;

public interface CharBigList extends BigList<Character>, CharCollection, Comparable<BigList<? extends Character>>
{
    CharBigListIterator iterator();
    
    CharBigListIterator listIterator();
    
    CharBigListIterator listIterator(final long p0);
    
    default CharSpliterator spliterator() {
        return CharSpliterators.asSpliterator(this.iterator(), this.size64(), 16720);
    }
    
    CharBigList subList(final long p0, final long p1);
    
    void getElements(final long p0, final char[][] p1, final long p2, final long p3);
    
    default void getElements(final long from, final char[] a, final int offset, final int length) {
        this.getElements(from, new char[][] { a }, offset, length);
    }
    
    void removeElements(final long p0, final long p1);
    
    void addElements(final long p0, final char[][] p1);
    
    void addElements(final long p0, final char[][] p1, final long p2, final long p3);
    
    default void setElements(final char[][] a) {
        this.setElements(0L, a);
    }
    
    default void setElements(final long index, final char[][] a) {
        this.setElements(index, a, 0L, BigArrays.length(a));
    }
    
    default void setElements(final long index, final char[][] a, final long offset, final long length) {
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
        final CharBigListIterator iter = this.listIterator(index);
        long i = 0L;
        while (i < length) {
            iter.nextChar();
            iter.set(BigArrays.get(a, offset + i++));
        }
    }
    
    void add(final long p0, final char p1);
    
    boolean addAll(final long p0, final CharCollection p1);
    
    char getChar(final long p0);
    
    char removeChar(final long p0);
    
    char set(final long p0, final char p1);
    
    long indexOf(final char p0);
    
    long lastIndexOf(final char p0);
    
    @Deprecated
    void add(final long p0, final Character p1);
    
    @Deprecated
    Character get(final long p0);
    
    @Deprecated
    long indexOf(final Object p0);
    
    @Deprecated
    long lastIndexOf(final Object p0);
    
    @Deprecated
    Character remove(final long p0);
    
    @Deprecated
    Character set(final long p0, final Character p1);
    
    default boolean addAll(final long index, final CharBigList l) {
        return this.addAll(index, (CharCollection)l);
    }
    
    default boolean addAll(final CharBigList l) {
        return this.addAll(this.size64(), l);
    }
    
    default boolean addAll(final long index, final CharList l) {
        return this.addAll(index, (CharCollection)l);
    }
    
    default boolean addAll(final CharList l) {
        return this.addAll(this.size64(), l);
    }
}
