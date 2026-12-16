// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util;

import java.util.Arrays;
import java.util.BitSet;

public class ImmutableBitSet
{
    public static final ImmutableBitSet EMPTY;
    private static final int ADDRESS_BITS_PER_WORD = 6;
    private final long[] words;
    
    private static int wordIndex(final int bitIndex) {
        return bitIndex >> 6;
    }
    
    private ImmutableBitSet(final long[] words) {
        this.words = words;
    }
    
    public static ImmutableBitSet valueOf(final BitSet bitSet) {
        final long[] words = bitSet.toLongArray();
        return (words.length == 0) ? ImmutableBitSet.EMPTY : new ImmutableBitSet(words);
    }
    
    public boolean get(final int bitIndex) {
        final int wordIndex = wordIndex(bitIndex);
        return wordIndex < this.words.length && (this.words[wordIndex] & 1L << bitIndex) != 0x0L;
    }
    
    public boolean isEmpty() {
        return this == ImmutableBitSet.EMPTY;
    }
    
    public boolean contains(final ImmutableBitSet set) {
        if (this.words.length < set.words.length) {
            return false;
        }
        for (int i = 0; i < set.words.length; ++i) {
            if (this.words[i] != (set.words[i] | this.words[i])) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int hashCode() {
        return Arrays.hashCode(this.words);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof ImmutableBitSet)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        final ImmutableBitSet set = (ImmutableBitSet)obj;
        return Arrays.equals(this.words, set.words);
    }
    
    static {
        EMPTY = new ImmutableBitSet(new long[0]);
    }
}
