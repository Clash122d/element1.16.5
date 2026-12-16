// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.gmss.util;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Digest;

public class WinternitzOTSVerify
{
    private Digest messDigestOTS;
    private int mdsize;
    private int w;
    
    public WinternitzOTSVerify(final Digest messDigestOTS, final int w) {
        this.w = w;
        this.messDigestOTS = messDigestOTS;
        this.mdsize = this.messDigestOTS.getDigestSize();
    }
    
    public int getSignatureLength() {
        final int digestSize = this.messDigestOTS.getDigestSize();
        final int n = ((digestSize << 3) + (this.w - 1)) / this.w;
        return digestSize * (n + (this.getLog((n << this.w) + 1) + this.w - 1) / this.w);
    }
    
    public byte[] Verify(final byte[] array, final byte[] array2) {
        final byte[] array3 = new byte[this.mdsize];
        this.messDigestOTS.update(array, 0, array.length);
        this.messDigestOTS.doFinal(array3, 0);
        final int n = ((this.mdsize << 3) + (this.w - 1)) / this.w;
        final int log = this.getLog((n << this.w) + 1);
        final int n2 = this.mdsize * (n + (log + this.w - 1) / this.w);
        if (n2 != array2.length) {
            return null;
        }
        final byte[] array4 = new byte[n2];
        int n3 = 0;
        int n4 = 0;
        if (8 % this.w == 0) {
            final int n5 = 8 / this.w;
            final int n6 = (1 << this.w) - 1;
            for (int i = 0; i < array3.length; ++i) {
                for (int j = 0; j < n5; ++j) {
                    final int n7 = array3[i] & n6;
                    n3 += n7;
                    this.hashSignatureBlock(array2, n4 * this.mdsize, n6 - n7, array4, n4 * this.mdsize);
                    array3[i] >>>= (byte)this.w;
                    ++n4;
                }
            }
            int n8 = (n << this.w) - n3;
            for (int k = 0; k < log; k += this.w) {
                this.hashSignatureBlock(array2, n4 * this.mdsize, n6 - (n8 & n6), array4, n4 * this.mdsize);
                n8 >>>= this.w;
                ++n4;
            }
        }
        else if (this.w < 8) {
            final int n9 = this.mdsize / this.w;
            final int n10 = (1 << this.w) - 1;
            int n11 = 0;
            for (int l = 0; l < n9; ++l) {
                long n12 = 0L;
                for (int n13 = 0; n13 < this.w; ++n13) {
                    n12 ^= (array3[n11] & 0xFF) << (n13 << 3);
                    ++n11;
                }
                for (int n14 = 0; n14 < 8; ++n14) {
                    final int n15 = (int)(n12 & (long)n10);
                    n3 += n15;
                    this.hashSignatureBlock(array2, n4 * this.mdsize, n10 - n15, array4, n4 * this.mdsize);
                    n12 >>>= this.w;
                    ++n4;
                }
            }
            final int n16 = this.mdsize % this.w;
            long n17 = 0L;
            for (int n18 = 0; n18 < n16; ++n18) {
                n17 ^= (array3[n11] & 0xFF) << (n18 << 3);
                ++n11;
            }
            for (int n19 = n16 << 3, n20 = 0; n20 < n19; n20 += this.w) {
                final int n21 = (int)(n17 & (long)n10);
                n3 += n21;
                this.hashSignatureBlock(array2, n4 * this.mdsize, n10 - n21, array4, n4 * this.mdsize);
                n17 >>>= this.w;
                ++n4;
            }
            int n22 = (n << this.w) - n3;
            for (int n23 = 0; n23 < log; n23 += this.w) {
                this.hashSignatureBlock(array2, n4 * this.mdsize, n10 - (n22 & n10), array4, n4 * this.mdsize);
                n22 >>>= this.w;
                ++n4;
            }
        }
        else if (this.w < 57) {
            final int n24 = (this.mdsize << 3) - this.w;
            final int n25 = (1 << this.w) - 1;
            final byte[] array5 = new byte[this.mdsize];
            int n26 = 0;
            while (n26 <= n24) {
                final int n27 = n26 >>> 3;
                final int n28 = n26 % 8;
                n26 += this.w;
                final int n29 = n26 + 7 >>> 3;
                long n30 = 0L;
                int n31 = 0;
                for (int n32 = n27; n32 < n29; ++n32) {
                    n30 ^= (array3[n32] & 0xFF) << (n31 << 3);
                    ++n31;
                }
                long n33 = n30 >>> n28 & (long)n25;
                n3 += (int)n33;
                System.arraycopy(array2, n4 * this.mdsize, array5, 0, this.mdsize);
                while (n33 < n25) {
                    this.messDigestOTS.update(array5, 0, array5.length);
                    this.messDigestOTS.doFinal(array5, 0);
                    ++n33;
                }
                System.arraycopy(array5, 0, array4, n4 * this.mdsize, this.mdsize);
                ++n4;
            }
            final int n34 = n26 >>> 3;
            if (n34 < this.mdsize) {
                final int n35 = n26 % 8;
                long n36 = 0L;
                int n37 = 0;
                for (int n38 = n34; n38 < this.mdsize; ++n38) {
                    n36 ^= (array3[n38] & 0xFF) << (n37 << 3);
                    ++n37;
                }
                long n39 = n36 >>> n35 & (long)n25;
                n3 += (int)n39;
                System.arraycopy(array2, n4 * this.mdsize, array5, 0, this.mdsize);
                while (n39 < n25) {
                    this.messDigestOTS.update(array5, 0, array5.length);
                    this.messDigestOTS.doFinal(array5, 0);
                    ++n39;
                }
                System.arraycopy(array5, 0, array4, n4 * this.mdsize, this.mdsize);
                ++n4;
            }
            int n40 = (n << this.w) - n3;
            for (int n41 = 0; n41 < log; n41 += this.w) {
                long n42 = n40 & n25;
                System.arraycopy(array2, n4 * this.mdsize, array5, 0, this.mdsize);
                while (n42 < n25) {
                    this.messDigestOTS.update(array5, 0, array5.length);
                    this.messDigestOTS.doFinal(array5, 0);
                    ++n42;
                }
                System.arraycopy(array5, 0, array4, n4 * this.mdsize, this.mdsize);
                n40 >>>= this.w;
                ++n4;
            }
        }
        this.messDigestOTS.update(array4, 0, array4.length);
        final byte[] array6 = new byte[this.mdsize];
        this.messDigestOTS.doFinal(array6, 0);
        return array6;
    }
    
    public int getLog(final int n) {
        int n2 = 1;
        for (int i = 2; i < n; i <<= 1, ++n2) {}
        return n2;
    }
    
    private void hashSignatureBlock(final byte[] array, final int n, int n2, final byte[] array2, final int n3) {
        if (n2 < 1) {
            System.arraycopy(array, n, array2, n3, this.mdsize);
        }
        else {
            this.messDigestOTS.update(array, n, this.mdsize);
            this.messDigestOTS.doFinal(array2, n3);
            while (--n2 > 0) {
                this.messDigestOTS.update(array2, n3, this.mdsize);
                this.messDigestOTS.doFinal(array2, n3);
            }
        }
    }
}
