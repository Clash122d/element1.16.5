// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;

public class CSHAKEDigest extends SHAKEDigest
{
    private static final byte[] padding;
    private final byte[] diff;
    
    public CSHAKEDigest(final int n, final byte[] array, final byte[] array2) {
        super(n);
        if ((array == null || array.length == 0) && (array2 == null || array2.length == 0)) {
            this.diff = null;
        }
        else {
            this.diff = Arrays.concatenate(XofUtils.leftEncode(this.rate / 8), this.encodeString(array), this.encodeString(array2));
            this.diffPadAndAbsorb();
        }
    }
    
    private void diffPadAndAbsorb() {
        final int n = this.rate / 8;
        this.absorb(this.diff, 0, this.diff.length);
        final int n2 = this.diff.length % n;
        if (n2 != 0) {
            int i;
            for (i = n - n2; i > CSHAKEDigest.padding.length; i -= CSHAKEDigest.padding.length) {
                this.absorb(CSHAKEDigest.padding, 0, CSHAKEDigest.padding.length);
            }
            this.absorb(CSHAKEDigest.padding, 0, i);
        }
    }
    
    private byte[] encodeString(final byte[] array) {
        if (array == null || array.length == 0) {
            return XofUtils.leftEncode(0L);
        }
        return Arrays.concatenate(XofUtils.leftEncode(array.length * 8L), array);
    }
    
    @Override
    public String getAlgorithmName() {
        return "CSHAKE" + this.fixedOutputLength;
    }
    
    @Override
    public int doOutput(final byte[] array, final int n, final int n2) {
        if (this.diff != null) {
            if (!this.squeezing) {
                this.absorbBits(0, 2);
            }
            this.squeeze(array, n, n2 * 8L);
            return n2;
        }
        return super.doOutput(array, n, n2);
    }
    
    @Override
    public void reset() {
        super.reset();
        if (this.diff != null) {
            this.diffPadAndAbsorb();
        }
    }
    
    static {
        padding = new byte[100];
    }
}
