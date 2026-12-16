// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.util;

import java.util.stream.IntStream;
import java.util.Objects;
import java.util.BitSet;
import java.io.Serializable;

public final class FluentBitSet implements Cloneable, Serializable
{
    private static final long serialVersionUID = 1L;
    private final BitSet bitSet;
    
    public FluentBitSet() {
        this(new BitSet());
    }
    
    public FluentBitSet(final BitSet set) {
        this.bitSet = Objects.requireNonNull(set, "set");
    }
    
    public FluentBitSet(final int nbits) {
        this(new BitSet(nbits));
    }
    
    public FluentBitSet and(final BitSet set) {
        this.bitSet.and(set);
        return this;
    }
    
    public FluentBitSet and(final FluentBitSet set) {
        this.bitSet.and(set.bitSet);
        return this;
    }
    
    public FluentBitSet andNot(final BitSet set) {
        this.bitSet.andNot(set);
        return this;
    }
    
    public FluentBitSet andNot(final FluentBitSet set) {
        this.bitSet.andNot(set.bitSet);
        return this;
    }
    
    public BitSet bitSet() {
        return this.bitSet;
    }
    
    public int cardinality() {
        return this.bitSet.cardinality();
    }
    
    public FluentBitSet clear() {
        this.bitSet.clear();
        return this;
    }
    
    public FluentBitSet clear(final int... bitIndexArray) {
        for (final int e : bitIndexArray) {
            this.bitSet.clear(e);
        }
        return this;
    }
    
    public FluentBitSet clear(final int bitIndex) {
        this.bitSet.clear(bitIndex);
        return this;
    }
    
    public FluentBitSet clear(final int fromIndex, final int toIndex) {
        this.bitSet.clear(fromIndex, toIndex);
        return this;
    }
    
    public Object clone() {
        return new FluentBitSet((BitSet)this.bitSet.clone());
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FluentBitSet)) {
            return false;
        }
        final FluentBitSet other = (FluentBitSet)obj;
        return Objects.equals(this.bitSet, other.bitSet);
    }
    
    public FluentBitSet flip(final int bitIndex) {
        this.bitSet.flip(bitIndex);
        return this;
    }
    
    public FluentBitSet flip(final int fromIndex, final int toIndex) {
        this.bitSet.flip(fromIndex, toIndex);
        return this;
    }
    
    public boolean get(final int bitIndex) {
        return this.bitSet.get(bitIndex);
    }
    
    public FluentBitSet get(final int fromIndex, final int toIndex) {
        return new FluentBitSet(this.bitSet.get(fromIndex, toIndex));
    }
    
    @Override
    public int hashCode() {
        return this.bitSet.hashCode();
    }
    
    public boolean intersects(final BitSet set) {
        return this.bitSet.intersects(set);
    }
    
    public boolean intersects(final FluentBitSet set) {
        return this.bitSet.intersects(set.bitSet);
    }
    
    public boolean isEmpty() {
        return this.bitSet.isEmpty();
    }
    
    public int length() {
        return this.bitSet.length();
    }
    
    public int nextClearBit(final int fromIndex) {
        return this.bitSet.nextClearBit(fromIndex);
    }
    
    public int nextSetBit(final int fromIndex) {
        return this.bitSet.nextSetBit(fromIndex);
    }
    
    public FluentBitSet or(final BitSet set) {
        this.bitSet.or(set);
        return this;
    }
    
    public FluentBitSet or(final FluentBitSet... set) {
        for (final FluentBitSet e : set) {
            this.bitSet.or(e.bitSet);
        }
        return this;
    }
    
    public FluentBitSet or(final FluentBitSet set) {
        this.bitSet.or(set.bitSet);
        return this;
    }
    
    public int previousClearBit(final int fromIndex) {
        return this.bitSet.previousClearBit(fromIndex);
    }
    
    public int previousSetBit(final int fromIndex) {
        return this.bitSet.previousSetBit(fromIndex);
    }
    
    public FluentBitSet set(final int... bitIndexArray) {
        for (final int e : bitIndexArray) {
            this.bitSet.set(e);
        }
        return this;
    }
    
    public FluentBitSet set(final int bitIndex) {
        this.bitSet.set(bitIndex);
        return this;
    }
    
    public FluentBitSet set(final int bitIndex, final boolean value) {
        this.bitSet.set(bitIndex, value);
        return this;
    }
    
    public FluentBitSet set(final int fromIndex, final int toIndex) {
        this.bitSet.set(fromIndex, toIndex);
        return this;
    }
    
    public FluentBitSet set(final int fromIndex, final int toIndex, final boolean value) {
        this.bitSet.set(fromIndex, toIndex, value);
        return this;
    }
    
    public FluentBitSet setInclusive(final int fromIndex, final int toIndex) {
        this.bitSet.set(fromIndex, toIndex + 1);
        return this;
    }
    
    public int size() {
        return this.bitSet.size();
    }
    
    public IntStream stream() {
        return this.bitSet.stream();
    }
    
    public byte[] toByteArray() {
        return this.bitSet.toByteArray();
    }
    
    public long[] toLongArray() {
        return this.bitSet.toLongArray();
    }
    
    @Override
    public String toString() {
        return this.bitSet.toString();
    }
    
    public FluentBitSet xor(final BitSet set) {
        this.bitSet.xor(set);
        return this;
    }
    
    public FluentBitSet xor(final FluentBitSet set) {
        this.bitSet.xor(set.bitSet);
        return this;
    }
}
