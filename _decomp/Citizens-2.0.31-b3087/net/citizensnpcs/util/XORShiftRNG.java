// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.util;

import java.util.concurrent.locks.ReentrantLock;
import java.util.Random;

public class XORShiftRNG extends Random
{
    private final ReentrantLock lock;
    private final byte[] seed;
    private int state1;
    private int state2;
    private int state3;
    private int state4;
    private int state5;
    private static final int BITWISE_BYTE_TO_INT = 255;
    private static Random SEED_GENERATOR;
    private static final int SEED_SIZE_BYTES = 20;
    private static final long serialVersionUID = -1843001897066722618L;
    
    public XORShiftRNG() {
        this.lock = new ReentrantLock();
        this.seed = new byte[20];
        XORShiftRNG.SEED_GENERATOR.nextBytes(this.seed);
        final int[] state = convertBytesToInts(this.seed);
        this.state1 = state[0];
        this.state2 = state[1];
        this.state3 = state[2];
        this.state4 = state[3];
        this.state5 = state[4];
    }
    
    public byte[] getSeed() {
        return this.seed.clone();
    }
    
    @Override
    protected int next(final int bits) {
        try {
            this.lock.lock();
            final int t = this.state1 ^ this.state1 >> 7;
            this.state1 = this.state2;
            this.state2 = this.state3;
            this.state3 = this.state4;
            this.state4 = this.state5;
            this.state5 = (this.state5 ^ this.state5 << 6 ^ (t ^ t << 13));
            final int value = (this.state2 + this.state2 + 1) * this.state5;
            return value >>> 32 - bits;
        }
        finally {
            this.lock.unlock();
        }
    }
    
    public static int convertBytesToInt(final byte[] bytes, final int offset) {
        return (0xFF & bytes[offset + 3]) | (0xFF & bytes[offset + 2]) << 8 | (0xFF & bytes[offset + 1]) << 16 | (0xFF & bytes[offset]) << 24;
    }
    
    public static int[] convertBytesToInts(final byte[] bytes) {
        if (bytes.length % 4 != 0) {
            throw new IllegalArgumentException("Number of input bytes must be a multiple of 4.");
        }
        final int[] ints = new int[bytes.length / 4];
        for (int i = 0; i < ints.length; ++i) {
            ints[i] = convertBytesToInt(bytes, i * 4);
        }
        return ints;
    }
    
    static {
        XORShiftRNG.SEED_GENERATOR = new Random();
    }
}
