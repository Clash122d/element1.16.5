// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.gmss.util;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Digest;

public class WinternitzOTSignature
{
    private Digest messDigestOTS;
    private int mdsize;
    private int keysize;
    private byte[][] privateKeyOTS;
    private int w;
    private GMSSRandom gmssRandom;
    private int messagesize;
    private int checksumsize;
    
    public WinternitzOTSignature(final byte[] array, final Digest messDigestOTS, final int w) {
        this.w = w;
        this.messDigestOTS = messDigestOTS;
        this.gmssRandom = new GMSSRandom(this.messDigestOTS);
        this.mdsize = this.messDigestOTS.getDigestSize();
        this.messagesize = ((this.mdsize << 3) + w - 1) / w;
        this.checksumsize = this.getLog((this.messagesize << w) + 1);
        this.keysize = this.messagesize + (this.checksumsize + w - 1) / w;
        this.privateKeyOTS = new byte[this.keysize][];
        final byte[] array2 = new byte[this.mdsize];
        System.arraycopy(array, 0, array2, 0, array2.length);
        for (int i = 0; i < this.keysize; ++i) {
            this.privateKeyOTS[i] = this.gmssRandom.nextSeed(array2);
        }
    }
    
    public byte[][] getPrivateKey() {
        return this.privateKeyOTS;
    }
    
    public byte[] getPublicKey() {
        final byte[] array = new byte[this.keysize * this.mdsize];
        int n = 0;
        final int n2 = (1 << this.w) - 1;
        for (int i = 0; i < this.keysize; ++i) {
            this.hashPrivateKeyBlock(i, n2, array, n);
            n += this.mdsize;
        }
        this.messDigestOTS.update(array, 0, array.length);
        final byte[] array2 = new byte[this.mdsize];
        this.messDigestOTS.doFinal(array2, 0);
        return array2;
    }
    
    public byte[] getSignature(final byte[] array) {
        final byte[] array2 = new byte[this.keysize * this.mdsize];
        final byte[] array3 = new byte[this.mdsize];
        int n = 0;
        int n2 = 0;
        this.messDigestOTS.update(array, 0, array.length);
        this.messDigestOTS.doFinal(array3, 0);
        if (8 % this.w == 0) {
            final int n3 = 8 / this.w;
            final int n4 = (1 << this.w) - 1;
            for (int i = 0; i < array3.length; ++i) {
                for (int j = 0; j < n3; ++j) {
                    final int n5 = array3[i] & n4;
                    n2 += n5;
                    this.hashPrivateKeyBlock(n, n5, array2, n * this.mdsize);
                    array3[i] >>>= (byte)this.w;
                    ++n;
                }
            }
            int n6 = (this.messagesize << this.w) - n2;
            for (int k = 0; k < this.checksumsize; k += this.w) {
                this.hashPrivateKeyBlock(n, n6 & n4, array2, n * this.mdsize);
                n6 >>>= this.w;
                ++n;
            }
        }
        else if (this.w < 8) {
            final int n7 = this.mdsize / this.w;
            final int n8 = (1 << this.w) - 1;
            int n9 = 0;
            for (int l = 0; l < n7; ++l) {
                long n10 = 0L;
                for (int n11 = 0; n11 < this.w; ++n11) {
                    n10 ^= (array3[n9] & 0xFF) << (n11 << 3);
                    ++n9;
                }
                for (int n12 = 0; n12 < 8; ++n12) {
                    final int n13 = (int)n10 & n8;
                    n2 += n13;
                    this.hashPrivateKeyBlock(n, n13, array2, n * this.mdsize);
                    n10 >>>= this.w;
                    ++n;
                }
            }
            final int n14 = this.mdsize % this.w;
            long n15 = 0L;
            for (int n16 = 0; n16 < n14; ++n16) {
                n15 ^= (array3[n9] & 0xFF) << (n16 << 3);
                ++n9;
            }
            for (int n17 = n14 << 3, n18 = 0; n18 < n17; n18 += this.w) {
                final int n19 = (int)n15 & n8;
                n2 += n19;
                this.hashPrivateKeyBlock(n, n19, array2, n * this.mdsize);
                n15 >>>= this.w;
                ++n;
            }
            int n20 = (this.messagesize << this.w) - n2;
            for (int n21 = 0; n21 < this.checksumsize; n21 += this.w) {
                this.hashPrivateKeyBlock(n, n20 & n8, array2, n * this.mdsize);
                n20 >>>= this.w;
                ++n;
            }
        }
        else if (this.w < 57) {
            final int n22 = (this.mdsize << 3) - this.w;
            final int n23 = (1 << this.w) - 1;
            final byte[] array4 = new byte[this.mdsize];
            int n24 = 0;
            while (n24 <= n22) {
                final int n25 = n24 >>> 3;
                final int n26 = n24 % 8;
                n24 += this.w;
                final int n27 = n24 + 7 >>> 3;
                long n28 = 0L;
                int n29 = 0;
                for (int n30 = n25; n30 < n27; ++n30) {
                    n28 ^= (array3[n30] & 0xFF) << (n29 << 3);
                    ++n29;
                }
                long n31 = n28 >>> n26 & (long)n23;
                n2 += (int)n31;
                System.arraycopy(this.privateKeyOTS[n], 0, array4, 0, this.mdsize);
                while (n31 > 0L) {
                    this.messDigestOTS.update(array4, 0, array4.length);
                    this.messDigestOTS.doFinal(array4, 0);
                    --n31;
                }
                System.arraycopy(array4, 0, array2, n * this.mdsize, this.mdsize);
                ++n;
            }
            final int n32 = n24 >>> 3;
            if (n32 < this.mdsize) {
                final int n33 = n24 % 8;
                long n34 = 0L;
                int n35 = 0;
                for (int n36 = n32; n36 < this.mdsize; ++n36) {
                    n34 ^= (array3[n36] & 0xFF) << (n35 << 3);
                    ++n35;
                }
                long n37 = n34 >>> n33 & (long)n23;
                n2 += (int)n37;
                System.arraycopy(this.privateKeyOTS[n], 0, array4, 0, this.mdsize);
                while (n37 > 0L) {
                    this.messDigestOTS.update(array4, 0, array4.length);
                    this.messDigestOTS.doFinal(array4, 0);
                    --n37;
                }
                System.arraycopy(array4, 0, array2, n * this.mdsize, this.mdsize);
                ++n;
            }
            int n38 = (this.messagesize << this.w) - n2;
            for (int n39 = 0; n39 < this.checksumsize; n39 += this.w) {
                long n40 = n38 & n23;
                System.arraycopy(this.privateKeyOTS[n], 0, array4, 0, this.mdsize);
                while (n40 > 0L) {
                    this.messDigestOTS.update(array4, 0, array4.length);
                    this.messDigestOTS.doFinal(array4, 0);
                    --n40;
                }
                System.arraycopy(array4, 0, array2, n * this.mdsize, this.mdsize);
                n38 >>>= this.w;
                ++n;
            }
        }
        return array2;
    }
    
    public int getLog(final int n) {
        int n2 = 1;
        for (int i = 2; i < n; i <<= 1, ++n2) {}
        return n2;
    }
    
    private void hashPrivateKeyBlock(final int n, int n2, final byte[] array, final int n3) {
        if (n2 < 1) {
            System.arraycopy(this.privateKeyOTS[n], 0, array, n3, this.mdsize);
        }
        else {
            this.messDigestOTS.update(this.privateKeyOTS[n], 0, this.mdsize);
            this.messDigestOTS.doFinal(array, n3);
            while (--n2 > 0) {
                this.messDigestOTS.update(array, n3, this.mdsize);
                this.messDigestOTS.doFinal(array, n3);
            }
        }
    }
}
