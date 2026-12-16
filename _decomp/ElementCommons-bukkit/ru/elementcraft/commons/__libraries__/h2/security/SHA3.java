// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.security;

import ru.elementcraft.commons.__libraries__.h2.util.Bits;
import java.util.Arrays;
import java.security.MessageDigest;

public final class SHA3 extends MessageDigest
{
    private static final long[] ROUND_CONSTANTS;
    private final int digestLength;
    private final int rate;
    private long state00;
    private long state01;
    private long state02;
    private long state03;
    private long state04;
    private long state05;
    private long state06;
    private long state07;
    private long state08;
    private long state09;
    private long state10;
    private long state11;
    private long state12;
    private long state13;
    private long state14;
    private long state15;
    private long state16;
    private long state17;
    private long state18;
    private long state19;
    private long state20;
    private long state21;
    private long state22;
    private long state23;
    private long state24;
    private final byte[] buf;
    private int bufcnt;
    
    public static SHA3 getSha3_224() {
        return new SHA3("SHA3-224", 28);
    }
    
    public static SHA3 getSha3_256() {
        return new SHA3("SHA3-256", 32);
    }
    
    public static SHA3 getSha3_384() {
        return new SHA3("SHA3-384", 48);
    }
    
    public static SHA3 getSha3_512() {
        return new SHA3("SHA3-512", 64);
    }
    
    private SHA3(final String algorithm, final int digestLength) {
        super(algorithm);
        this.digestLength = digestLength;
        final int rate = 200 - digestLength * 2;
        this.rate = rate;
        this.buf = new byte[rate];
    }
    
    @Override
    protected byte[] engineDigest() {
        this.buf[this.bufcnt] = 6;
        Arrays.fill(this.buf, this.bufcnt + 1, this.rate, (byte)0);
        final byte[] buf = this.buf;
        final int n = this.rate - 1;
        buf[n] |= (byte)128;
        this.absorbQueue();
        final byte[] array = new byte[this.digestLength];
        switch (this.digestLength) {
            case 64: {
                Bits.writeLongLE(array, 56, this.state07);
                Bits.writeLongLE(array, 48, this.state06);
            }
            case 48: {
                Bits.writeLongLE(array, 40, this.state05);
                Bits.writeLongLE(array, 32, this.state04);
            }
            case 32: {
                Bits.writeLongLE(array, 24, this.state03);
                break;
            }
            case 28: {
                Bits.writeIntLE(array, 24, (int)this.state03);
                break;
            }
        }
        Bits.writeLongLE(array, 16, this.state02);
        Bits.writeLongLE(array, 8, this.state01);
        Bits.writeLongLE(array, 0, this.state00);
        this.engineReset();
        return array;
    }
    
    @Override
    protected int engineGetDigestLength() {
        return this.digestLength;
    }
    
    @Override
    protected void engineReset() {
        final long state24 = 0L;
        this.state00 = state24;
        this.state01 = state24;
        this.state02 = state24;
        this.state03 = state24;
        this.state04 = state24;
        this.state05 = state24;
        this.state06 = state24;
        this.state07 = state24;
        this.state08 = state24;
        this.state09 = state24;
        this.state10 = state24;
        this.state11 = state24;
        this.state12 = state24;
        this.state13 = state24;
        this.state14 = state24;
        this.state15 = state24;
        this.state16 = state24;
        this.state17 = state24;
        this.state18 = state24;
        this.state19 = state24;
        this.state20 = state24;
        this.state21 = state24;
        this.state22 = state24;
        this.state23 = state24;
        this.state24 = state24;
        Arrays.fill(this.buf, (byte)0);
        this.bufcnt = 0;
    }
    
    @Override
    protected void engineUpdate(final byte b) {
        this.buf[this.bufcnt++] = b;
        if (this.bufcnt == this.rate) {
            this.absorbQueue();
        }
    }
    
    @Override
    protected void engineUpdate(final byte[] array, int n, int i) {
        while (i > 0) {
            if (this.bufcnt == 0 && i >= this.rate) {
                do {
                    this.absorb(array, n);
                    n += this.rate;
                    i -= this.rate;
                } while (i >= this.rate);
            }
            else {
                final int min = Math.min(i, this.rate - this.bufcnt);
                System.arraycopy(array, n, this.buf, this.bufcnt, min);
                this.bufcnt += min;
                n += min;
                i -= min;
                if (this.bufcnt != this.rate) {
                    continue;
                }
                this.absorbQueue();
            }
        }
    }
    
    private void absorbQueue() {
        this.absorb(this.buf, 0);
        this.bufcnt = 0;
    }
    
    private void absorb(final byte[] array, final int n) {
        switch (this.digestLength) {
            case 28: {
                this.state17 ^= Bits.readLongLE(array, n + 136);
            }
            case 32: {
                this.state13 ^= Bits.readLongLE(array, n + 104);
                this.state14 ^= Bits.readLongLE(array, n + 112);
                this.state15 ^= Bits.readLongLE(array, n + 120);
                this.state16 ^= Bits.readLongLE(array, n + 128);
            }
            case 48: {
                this.state09 ^= Bits.readLongLE(array, n + 72);
                this.state10 ^= Bits.readLongLE(array, n + 80);
                this.state11 ^= Bits.readLongLE(array, n + 88);
                this.state12 ^= Bits.readLongLE(array, n + 96);
                break;
            }
        }
        this.state00 ^= Bits.readLongLE(array, n);
        this.state01 ^= Bits.readLongLE(array, n + 8);
        this.state02 ^= Bits.readLongLE(array, n + 16);
        this.state03 ^= Bits.readLongLE(array, n + 24);
        this.state04 ^= Bits.readLongLE(array, n + 32);
        this.state05 ^= Bits.readLongLE(array, n + 40);
        this.state06 ^= Bits.readLongLE(array, n + 48);
        this.state07 ^= Bits.readLongLE(array, n + 56);
        this.state08 ^= Bits.readLongLE(array, n + 64);
        for (int i = 0; i < 24; ++i) {
            final long n2 = this.state00 ^ this.state05 ^ this.state10 ^ this.state15 ^ this.state20;
            final long n3 = this.state01 ^ this.state06 ^ this.state11 ^ this.state16 ^ this.state21;
            final long n4 = this.state02 ^ this.state07 ^ this.state12 ^ this.state17 ^ this.state22;
            final long n5 = this.state03 ^ this.state08 ^ this.state13 ^ this.state18 ^ this.state23;
            final long n6 = this.state04 ^ this.state09 ^ this.state14 ^ this.state19 ^ this.state24;
            final long n7 = (n3 << 1 | n3 >>> 63) ^ n6;
            this.state00 ^= n7;
            this.state05 ^= n7;
            this.state10 ^= n7;
            this.state15 ^= n7;
            this.state20 ^= n7;
            final long n8 = (n4 << 1 | n4 >>> 63) ^ n2;
            this.state01 ^= n8;
            this.state06 ^= n8;
            this.state11 ^= n8;
            this.state16 ^= n8;
            this.state21 ^= n8;
            final long n9 = (n5 << 1 | n5 >>> 63) ^ n3;
            this.state02 ^= n9;
            this.state07 ^= n9;
            this.state12 ^= n9;
            this.state17 ^= n9;
            this.state22 ^= n9;
            final long n10 = (n6 << 1 | n6 >>> 63) ^ n4;
            this.state03 ^= n10;
            this.state08 ^= n10;
            this.state13 ^= n10;
            this.state18 ^= n10;
            this.state23 ^= n10;
            final long n11 = (n2 << 1 | n2 >>> 63) ^ n5;
            this.state04 ^= n11;
            this.state09 ^= n11;
            this.state14 ^= n11;
            this.state19 ^= n11;
            this.state24 ^= n11;
            final long state00 = this.state00;
            final long n12 = this.state06 << 44 | this.state06 >>> 20;
            final long n13 = this.state12 << 43 | this.state12 >>> 21;
            final long n14 = this.state18 << 21 | this.state18 >>> 43;
            final long n15 = this.state24 << 14 | this.state24 >>> 50;
            final long n16 = this.state03 << 28 | this.state03 >>> 36;
            final long n17 = this.state09 << 20 | this.state09 >>> 44;
            final long n18 = this.state10 << 3 | this.state10 >>> 61;
            final long n19 = this.state16 << 45 | this.state16 >>> 19;
            final long n20 = this.state22 << 61 | this.state22 >>> 3;
            final long n21 = this.state01 << 1 | this.state01 >>> 63;
            final long n22 = this.state07 << 6 | this.state07 >>> 58;
            final long n23 = this.state13 << 25 | this.state13 >>> 39;
            final long n24 = this.state19 << 8 | this.state19 >>> 56;
            final long n25 = this.state20 << 18 | this.state20 >>> 46;
            final long n26 = this.state04 << 27 | this.state04 >>> 37;
            final long n27 = this.state05 << 36 | this.state05 >>> 28;
            final long n28 = this.state11 << 10 | this.state11 >>> 54;
            final long n29 = this.state17 << 15 | this.state17 >>> 49;
            final long n30 = this.state23 << 56 | this.state23 >>> 8;
            final long n31 = this.state02 << 62 | this.state02 >>> 2;
            final long n32 = this.state08 << 55 | this.state08 >>> 9;
            final long n33 = this.state14 << 39 | this.state14 >>> 25;
            final long n34 = this.state15 << 41 | this.state15 >>> 23;
            final long n35 = this.state21 << 2 | this.state21 >>> 62;
            this.state00 = (state00 ^ (~n12 & n13) ^ SHA3.ROUND_CONSTANTS[i]);
            this.state01 = (n12 ^ (~n13 & n14));
            this.state02 = (n13 ^ (~n14 & n15));
            this.state03 = (n14 ^ (~n15 & state00));
            this.state04 = (n15 ^ (~state00 & n12));
            this.state05 = (n16 ^ (~n17 & n18));
            this.state06 = (n17 ^ (~n18 & n19));
            this.state07 = (n18 ^ (~n19 & n20));
            this.state08 = (n19 ^ (~n20 & n16));
            this.state09 = (n20 ^ (~n16 & n17));
            this.state10 = (n21 ^ (~n22 & n23));
            this.state11 = (n22 ^ (~n23 & n24));
            this.state12 = (n23 ^ (~n24 & n25));
            this.state13 = (n24 ^ (~n25 & n21));
            this.state14 = (n25 ^ (~n21 & n22));
            this.state15 = (n26 ^ (~n27 & n28));
            this.state16 = (n27 ^ (~n28 & n29));
            this.state17 = (n28 ^ (~n29 & n30));
            this.state18 = (n29 ^ (~n30 & n26));
            this.state19 = (n30 ^ (~n26 & n27));
            this.state20 = (n31 ^ (~n32 & n33));
            this.state21 = (n32 ^ (~n33 & n34));
            this.state22 = (n33 ^ (~n34 & n35));
            this.state23 = (n34 ^ (~n35 & n31));
            this.state24 = (n35 ^ (~n31 & n32));
        }
    }
    
    static {
        final long[] round_CONSTANTS = new long[24];
        int n = 1;
        for (int i = 0; i < 24; ++i) {
            round_CONSTANTS[i] = 0L;
            for (int j = 0; j < 7; ++j) {
                final int n2 = n;
                n = (byte)((n2 < 0) ? (n2 << 1 ^ 0x71) : (n2 << 1));
                if ((n2 & 0x1) != 0x0) {
                    final long[] array = round_CONSTANTS;
                    final int n3 = i;
                    array[n3] ^= 1L << (1 << j) - 1;
                }
            }
        }
        ROUND_CONSTANTS = round_CONSTANTS;
    }
}
