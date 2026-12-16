// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.util.id;

import org.jetbrains.annotations.TestOnly;
import java.util.Random;
import org.by1337.bauction.api.util.UniqueName;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.Lock;

@Deprecated(forRemoval = true)
public class UniqueNameGenerator
{
    private char[] symbols;
    private long currentPosition;
    private long maxPos;
    private final Lock lock;
    private final int seed;
    
    public UniqueNameGenerator(final int seed) {
        this.currentPosition = 0L;
        this.seed = seed;
        this.lock = new ReentrantLock();
        shuffleArray(this.symbols = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890".toCharArray(), seed);
        this.maxPos = (long)Math.pow(this.symbols.length, 36.0);
    }
    
    public UniqueName getNextCombination() {
        this.lock.lock();
        try {
            if (this.currentPosition >= this.maxPos) {
                throw new IllegalStateException("all combinations are exhausted");
            }
            final StringBuilder combination = new StringBuilder();
            long position = this.currentPosition;
            for (int i = 0; i < 36; ++i) {
                final int charIndex = (int)((position + i) % this.symbols.length);
                combination.append(this.symbols[charIndex]);
                position /= this.symbols.length;
            }
            final CUniqueName un = new CUniqueName(combination.toString(), this.seed, this.currentPosition);
            ++this.currentPosition;
            return un;
        }
        finally {
            this.lock.unlock();
        }
    }
    
    public static UniqueName fromSeedAndPos(final int seed, final long pos) {
        final char[] symbols = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890".toCharArray();
        shuffleArray(symbols, seed);
        final StringBuilder combination = new StringBuilder();
        long pos2 = pos;
        for (int i = 0; i < 36; ++i) {
            final int charIndex = (int)((pos2 + i) % symbols.length);
            combination.append(symbols[charIndex]);
            pos2 /= symbols.length;
        }
        return new CUniqueName(combination.toString(), seed, pos);
    }
    
    private static void shuffleArray(final char[] array, final int seed) {
        final Random rand = new Random(seed);
        for (int i = array.length - 1; i > 0; --i) {
            final int randomIndexToSwap = rand.nextInt(i + 1);
            final char temp = array[randomIndexToSwap];
            array[randomIndexToSwap] = array[i];
            array[i] = temp;
        }
    }
    
    @TestOnly
    public long getCurrentPosition() {
        return this.currentPosition;
    }
    
    public void setCurrentPosition(final long currentPosition) {
        this.currentPosition = currentPosition;
    }
    
    public int getSeed() {
        return this.seed;
    }
}
