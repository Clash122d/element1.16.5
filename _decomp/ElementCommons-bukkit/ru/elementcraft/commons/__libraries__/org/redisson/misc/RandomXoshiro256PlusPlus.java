// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.misc;

import java.util.Arrays;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.concurrent.atomic.AtomicStampedReference;
import java.util.Random;

public final class RandomXoshiro256PlusPlus extends Random
{
    private static final long serialVersionUID = -2837799889588687855L;
    private static final long SPLITMIX1_MAGIC = -7046029254386353131L;
    AtomicStampedReference<long[]> stateRef;
    
    public static Random create() {
        final SecureRandom secureRandom = new SecureRandom();
        final byte[] seed = new byte[32];
        secureRandom.nextBytes(seed);
        final ByteBuffer bbw = ByteBuffer.wrap(seed);
        return new RandomXoshiro256PlusPlus(bbw.getLong(), bbw.getLong(), bbw.getLong(), bbw.getLong());
    }
    
    RandomXoshiro256PlusPlus(final long s1, final long s2, final long s3, final long s4) {
        this.setState(s1, s2, s3, s4);
    }
    
    private static long splitmix64v1(final long x) {
        return x - 7046029254386353131L;
    }
    
    private static long splitmix64v2(long z) {
        z = (z ^ z >> 30) * -4658895280553007687L;
        z = (z ^ z >> 27) * -7723592293110705685L;
        return z ^ z >> 31;
    }
    
    @Override
    public void setSeed(final long seed) {
        super.setSeed(seed);
        final int[] stamp = { 0 };
        this.stateRef = new AtomicStampedReference<long[]>(new long[4], 0);
        final long[] oldState = this.stateRef.get(stamp);
        final long[] state = new long[4];
        long sms = splitmix64v1(seed);
        state[0] = splitmix64v2(sms);
        sms = splitmix64v1(sms);
        state[1] = splitmix64v2(sms);
        sms = splitmix64v1(sms);
        state[2] = splitmix64v2(sms);
        sms = splitmix64v1(sms);
        state[3] = splitmix64v2(sms);
        if (!this.stateRef.compareAndSet(oldState, state, stamp[0], 1)) {
            throw new IllegalStateException();
        }
    }
    
    void setState(final long s0, final long s1, final long s2, final long s4) {
        if (s0 == 0L && s1 == 0L && s2 == 0L && s4 == 0L) {
            throw new IllegalArgumentException("xoshiro256++ state cannot be all zeroes");
        }
        final int[] stamp = { 0 };
        final long[] oldState = this.stateRef.get(stamp);
        final long[] state = { s0, s1, s2, s4 };
        if (!this.stateRef.compareAndSet(oldState, state, stamp[0], 1)) {
            throw new IllegalStateException();
        }
    }
    
    @Override
    protected int next(final int bits) {
        return (int)(this.nextLong() & (1L << bits) - 1L);
    }
    
    @Override
    public int nextInt() {
        return (int)this.nextLong();
    }
    
    @Override
    public int nextInt(final int bound) {
        return (int)this.nextLong(bound);
    }
    
    @Override
    public long nextLong(final long bound) {
        if (bound <= 0L) {
            throw new IllegalArgumentException("bound must be positive");
        }
        return (this.nextLong() & Long.MAX_VALUE) % bound;
    }
    
    @Override
    public double nextDouble() {
        return (this.nextLong() >>> 11) * 1.1102230246251565E-16;
    }
    
    @Override
    public float nextFloat() {
        return (this.nextLong() >>> 40) * 5.9604645E-8f;
    }
    
    @Override
    public boolean nextBoolean() {
        return (this.nextLong() & 0x1L) != 0x0L;
    }
    
    @Override
    public void nextBytes(final byte[] buf) {
        this.nextBytes(buf, 0, buf.length);
    }
    
    public void nextBytes(final byte[] buf, final int ofs, final int len) {
        if (ofs < 0) {
            throw new ArrayIndexOutOfBoundsException("Offset " + ofs + " is negative");
        }
        if (ofs >= buf.length) {
            throw new ArrayIndexOutOfBoundsException("Offset " + ofs + " is greater than buffer length");
        }
        if (ofs + len > buf.length) {
            throw new ArrayIndexOutOfBoundsException("Length " + len + " with offset " + ofs + " is past end of buffer");
        }
        int j = 8;
        long l = 0L;
        for (int i = ofs; i < ofs + len; ++i) {
            if (j >= 8) {
                l = this.nextLong();
                j = 0;
            }
            buf[i] = (byte)(l & 0xFFL);
            l >>>= 8;
            ++j;
        }
    }
    
    @Override
    public long nextLong() {
        int[] stamp;
        long[] oldState;
        long[] state;
        long result;
        do {
            stamp = new int[] { 0 };
            oldState = this.stateRef.get(stamp);
            state = Arrays.copyOf(oldState, oldState.length);
            result = Long.rotateLeft(state[0] + state[3], 23) + state[0];
            final long t = state[1] << 17;
            final long[] array = state;
            final int n = 2;
            array[n] ^= state[0];
            final long[] array2 = state;
            final int n2 = 3;
            array2[n2] ^= state[1];
            final long[] array3 = state;
            final int n3 = 1;
            array3[n3] ^= state[2];
            final long[] array4 = state;
            final int n4 = 0;
            array4[n4] ^= state[3];
            final long[] array5 = state;
            final int n5 = 2;
            array5[n5] ^= t;
            state[3] = Long.rotateLeft(state[3], 45);
        } while (!this.stateRef.compareAndSet(oldState, state, stamp[0], stamp[0] + 1));
        return result;
    }
}
