// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3;

import java.util.Objects;
import java.util.Random;

final class CachedRandomBits
{
    private final Random random;
    private final byte[] cache;
    private int bitIndex;
    
    CachedRandomBits(final int cacheSize, final Random random) {
        if (cacheSize <= 0) {
            throw new IllegalArgumentException("cacheSize must be positive");
        }
        this.cache = new byte[cacheSize];
        (this.random = Objects.requireNonNull(random, "random")).nextBytes(this.cache);
        this.bitIndex = 0;
    }
    
    public int nextBits(final int bits) {
        if (bits > 32 || bits <= 0) {
            throw new IllegalArgumentException("number of bits must be between 1 and 32");
        }
        int result = 0;
        int generatedBitsInIteration;
        for (int generatedBits = 0; generatedBits < bits; generatedBits += generatedBitsInIteration, this.bitIndex += generatedBitsInIteration) {
            if (this.bitIndex >> 3 >= this.cache.length) {
                assert this.bitIndex == this.cache.length * 8;
                this.random.nextBytes(this.cache);
                this.bitIndex = 0;
            }
            generatedBitsInIteration = Math.min(8 - (this.bitIndex & 0x7), bits - generatedBits);
            result <<= generatedBitsInIteration;
            result |= (this.cache[this.bitIndex >> 3] >> (this.bitIndex & 0x7) & (1 << generatedBitsInIteration) - 1);
        }
        return result;
    }
}
