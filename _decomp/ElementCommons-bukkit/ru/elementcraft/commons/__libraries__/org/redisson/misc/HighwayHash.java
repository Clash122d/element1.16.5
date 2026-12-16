// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.misc;

public final class HighwayHash
{
    private final long[] v0;
    private final long[] v1;
    private final long[] mul0;
    private final long[] mul1;
    private boolean done;
    
    public HighwayHash(final long key0, final long key1, final long key2, final long key3) {
        this.v0 = new long[4];
        this.v1 = new long[4];
        this.mul0 = new long[4];
        this.mul1 = new long[4];
        this.done = false;
        this.reset(key0, key1, key2, key3);
    }
    
    public HighwayHash(final long[] key) {
        this.v0 = new long[4];
        this.v1 = new long[4];
        this.mul0 = new long[4];
        this.mul1 = new long[4];
        this.done = false;
        if (key.length != 4) {
            throw new IllegalArgumentException(String.format("Key length (%s) must be 4", key.length));
        }
        this.reset(key[0], key[1], key[2], key[3]);
    }
    
    public void updatePacket(final byte[] packet, final int pos) {
        if (pos < 0) {
            throw new IllegalArgumentException(String.format("Pos (%s) must be positive", pos));
        }
        if (pos + 32 > packet.length) {
            throw new IllegalArgumentException("packet must have at least 32 bytes after pos");
        }
        final long a0 = this.read64(packet, pos + 0);
        final long a2 = this.read64(packet, pos + 8);
        final long a3 = this.read64(packet, pos + 16);
        final long a4 = this.read64(packet, pos + 24);
        this.update(a0, a2, a3, a4);
    }
    
    public void update(final long a0, final long a1, final long a2, final long a3) {
        if (this.done) {
            throw new IllegalStateException("Can compute a hash only once per instance");
        }
        final long[] v1 = this.v1;
        final int n = 0;
        v1[n] += this.mul0[0] + a0;
        final long[] v2 = this.v1;
        final int n2 = 1;
        v2[n2] += this.mul0[1] + a1;
        final long[] v3 = this.v1;
        final int n3 = 2;
        v3[n3] += this.mul0[2] + a2;
        final long[] v4 = this.v1;
        final int n4 = 3;
        v4[n4] += this.mul0[3] + a3;
        for (int i = 0; i < 4; ++i) {
            final long[] mul0 = this.mul0;
            final int n5 = i;
            mul0[n5] ^= (this.v1[i] & 0xFFFFFFFFL) * (this.v0[i] >>> 32);
            final long[] v5 = this.v0;
            final int n6 = i;
            v5[n6] += this.mul1[i];
            final long[] mul2 = this.mul1;
            final int n7 = i;
            mul2[n7] ^= (this.v0[i] & 0xFFFFFFFFL) * (this.v1[i] >>> 32);
        }
        final long[] v6 = this.v0;
        final int n8 = 0;
        v6[n8] += this.zipperMerge0(this.v1[1], this.v1[0]);
        final long[] v7 = this.v0;
        final int n9 = 1;
        v7[n9] += this.zipperMerge1(this.v1[1], this.v1[0]);
        final long[] v8 = this.v0;
        final int n10 = 2;
        v8[n10] += this.zipperMerge0(this.v1[3], this.v1[2]);
        final long[] v9 = this.v0;
        final int n11 = 3;
        v9[n11] += this.zipperMerge1(this.v1[3], this.v1[2]);
        final long[] v10 = this.v1;
        final int n12 = 0;
        v10[n12] += this.zipperMerge0(this.v0[1], this.v0[0]);
        final long[] v11 = this.v1;
        final int n13 = 1;
        v11[n13] += this.zipperMerge1(this.v0[1], this.v0[0]);
        final long[] v12 = this.v1;
        final int n14 = 2;
        v12[n14] += this.zipperMerge0(this.v0[3], this.v0[2]);
        final long[] v13 = this.v1;
        final int n15 = 3;
        v13[n15] += this.zipperMerge1(this.v0[3], this.v0[2]);
    }
    
    public void updateRemainder(final byte[] bytes, final int pos, final int size_mod32) {
        if (pos < 0) {
            throw new IllegalArgumentException(String.format("Pos (%s) must be positive", pos));
        }
        if (size_mod32 < 0 || size_mod32 >= 32) {
            throw new IllegalArgumentException(String.format("size_mod32 (%s) must be between 0 and 31", size_mod32));
        }
        if (pos + size_mod32 > bytes.length) {
            throw new IllegalArgumentException("bytes must have at least size_mod32 bytes after pos");
        }
        final int size_mod33 = size_mod32 & 0x3;
        final int remainder = size_mod32 & 0xFFFFFFFC;
        final byte[] packet = new byte[32];
        for (int i = 0; i < 4; ++i) {
            final long[] v0 = this.v0;
            final int n = i;
            v0[n] += ((long)size_mod32 << 32) + size_mod32;
        }
        this.rotate32By(size_mod32, this.v1);
        for (int i = 0; i < remainder; ++i) {
            packet[i] = bytes[pos + i];
        }
        if ((size_mod32 & 0x10) != 0x0) {
            for (int i = 0; i < 4; ++i) {
                packet[28 + i] = bytes[pos + remainder + i + size_mod33 - 4];
            }
        }
        else if (size_mod33 != 0) {
            packet[16] = bytes[pos + remainder + 0];
            packet[17] = bytes[pos + remainder + (size_mod33 >>> 1)];
            packet[18] = bytes[pos + remainder + (size_mod33 - 1)];
        }
        this.updatePacket(packet, 0);
    }
    
    public long finalize64() {
        this.permuteAndUpdate();
        this.permuteAndUpdate();
        this.permuteAndUpdate();
        this.permuteAndUpdate();
        this.done = true;
        return this.v0[0] + this.v1[0] + this.mul0[0] + this.mul1[0];
    }
    
    public long[] finalize128() {
        this.permuteAndUpdate();
        this.permuteAndUpdate();
        this.permuteAndUpdate();
        this.permuteAndUpdate();
        this.permuteAndUpdate();
        this.permuteAndUpdate();
        this.done = true;
        final long[] hash = { this.v0[0] + this.mul0[0] + this.v1[2] + this.mul1[2], this.v0[1] + this.mul0[1] + this.v1[3] + this.mul1[3] };
        return hash;
    }
    
    public long[] finalize256() {
        this.permuteAndUpdate();
        this.permuteAndUpdate();
        this.permuteAndUpdate();
        this.permuteAndUpdate();
        this.permuteAndUpdate();
        this.permuteAndUpdate();
        this.permuteAndUpdate();
        this.permuteAndUpdate();
        this.permuteAndUpdate();
        this.permuteAndUpdate();
        this.done = true;
        final long[] hash = new long[4];
        this.modularReduction(this.v1[1] + this.mul1[1], this.v1[0] + this.mul1[0], this.v0[1] + this.mul0[1], this.v0[0] + this.mul0[0], hash, 0);
        this.modularReduction(this.v1[3] + this.mul1[3], this.v1[2] + this.mul1[2], this.v0[3] + this.mul0[3], this.v0[2] + this.mul0[2], hash, 2);
        return hash;
    }
    
    private void reset(final long key0, final long key1, final long key2, final long key3) {
        this.mul0[0] = -2601156619688686033L;
        this.mul0[1] = -6626703657320631856L;
        this.mul0[2] = 1376283091369227076L;
        this.mul0[3] = 2611923443488327891L;
        this.mul1[0] = 4310963063287117203L;
        this.mul1[1] = -4563006886106789236L;
        this.mul1[2] = -4732044268327596948L;
        this.mul1[3] = 4983270260364809079L;
        this.v0[0] = (this.mul0[0] ^ key0);
        this.v0[1] = (this.mul0[1] ^ key1);
        this.v0[2] = (this.mul0[2] ^ key2);
        this.v0[3] = (this.mul0[3] ^ key3);
        this.v1[0] = (this.mul1[0] ^ (key0 >>> 32 | key0 << 32));
        this.v1[1] = (this.mul1[1] ^ (key1 >>> 32 | key1 << 32));
        this.v1[2] = (this.mul1[2] ^ (key2 >>> 32 | key2 << 32));
        this.v1[3] = (this.mul1[3] ^ (key3 >>> 32 | key3 << 32));
    }
    
    private long zipperMerge0(final long v1, final long v0) {
        return ((v0 & 0xFF000000L) | (v1 & 0xFF00000000L)) >>> 24 | ((v0 & 0xFF0000000000L) | (v1 & 0xFF000000000000L)) >>> 16 | (v0 & 0xFF0000L) | (v0 & 0xFF00L) << 32 | (v1 & 0xFF00000000000000L) >>> 8 | v0 << 56;
    }
    
    private long zipperMerge1(final long v1, final long v0) {
        return ((v1 & 0xFF000000L) | (v0 & 0xFF00000000L)) >>> 24 | (v1 & 0xFF0000L) | (v1 & 0xFF0000000000L) >>> 16 | (v1 & 0xFF00L) << 24 | (v0 & 0xFF000000000000L) >>> 8 | (v1 & 0xFFL) << 48 | (v0 & 0xFF00000000000000L);
    }
    
    private long read64(final byte[] src, final int pos) {
        return ((long)src[pos + 0] & 0xFFL) | ((long)src[pos + 1] & 0xFFL) << 8 | ((long)src[pos + 2] & 0xFFL) << 16 | ((long)src[pos + 3] & 0xFFL) << 24 | ((long)src[pos + 4] & 0xFFL) << 32 | ((long)src[pos + 5] & 0xFFL) << 40 | ((long)src[pos + 6] & 0xFFL) << 48 | ((long)src[pos + 7] & 0xFFL) << 56;
    }
    
    private void rotate32By(final long count, final long[] lanes) {
        for (int i = 0; i < 4; ++i) {
            final long half0 = lanes[i] & 0xFFFFFFFFL;
            final long half2 = lanes[i] >>> 32 & 0xFFFFFFFFL;
            lanes[i] = ((half0 << (int)count & 0xFFFFFFFFL) | half0 >>> (int)(32L - count));
            final int n = i;
            lanes[n] |= ((half2 << (int)count & 0xFFFFFFFFL) | half2 >>> (int)(32L - count)) << 32;
        }
    }
    
    private void permuteAndUpdate() {
        this.update(this.v0[2] >>> 32 | this.v0[2] << 32, this.v0[3] >>> 32 | this.v0[3] << 32, this.v0[0] >>> 32 | this.v0[0] << 32, this.v0[1] >>> 32 | this.v0[1] << 32);
    }
    
    private void modularReduction(final long a3_unmasked, final long a2, final long a1, final long a0, final long[] hash, final int pos) {
        final long a3 = a3_unmasked & 0x3FFFFFFFFFFFFFFFL;
        hash[pos + 1] = (a1 ^ (a3 << 1 | a2 >>> 63) ^ (a3 << 2 | a2 >>> 62));
        hash[pos + 0] = (a0 ^ a2 << 1 ^ a2 << 2);
    }
    
    public static long hash64(final byte[] data, final int offset, final int length, final long[] key) {
        final HighwayHash h = new HighwayHash(key);
        h.processAll(data, offset, length);
        return h.finalize64();
    }
    
    public static long[] hash128(final byte[] data, final int offset, final int length, final long[] key) {
        final HighwayHash h = new HighwayHash(key);
        h.processAll(data, offset, length);
        return h.finalize128();
    }
    
    public static long[] hash256(final byte[] data, final int offset, final int length, final long[] key) {
        final HighwayHash h = new HighwayHash(key);
        h.processAll(data, offset, length);
        return h.finalize256();
    }
    
    private void processAll(final byte[] data, final int offset, final int length) {
        int i;
        for (i = 0; i + 32 <= length; i += 32) {
            this.updatePacket(data, offset + i);
        }
        if ((length & 0x1F) != 0x0) {
            this.updateRemainder(data, offset + i, length & 0x1F);
        }
    }
}
