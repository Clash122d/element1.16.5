// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.signers;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.KeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.BigIntegers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.macs.HMac;
import java.math.BigInteger;

public class HMacDSAKCalculator implements DSAKCalculator
{
    private static final BigInteger ZERO;
    private final HMac hMac;
    private final byte[] K;
    private final byte[] V;
    private BigInteger n;
    
    public HMacDSAKCalculator(final Digest digest) {
        this.hMac = new HMac(digest);
        this.V = new byte[this.hMac.getMacSize()];
        this.K = new byte[this.hMac.getMacSize()];
    }
    
    public boolean isDeterministic() {
        return true;
    }
    
    public void init(final BigInteger bigInteger, final SecureRandom secureRandom) {
        throw new IllegalStateException("Operation not supported");
    }
    
    public void init(final BigInteger val, final BigInteger bigInteger, final byte[] array) {
        this.n = val;
        Arrays.fill(this.V, (byte)1);
        Arrays.fill(this.K, (byte)0);
        final int unsignedByteLength = BigIntegers.getUnsignedByteLength(val);
        final byte[] array2 = new byte[unsignedByteLength];
        final byte[] unsignedByteArray = BigIntegers.asUnsignedByteArray(bigInteger);
        System.arraycopy(unsignedByteArray, 0, array2, array2.length - unsignedByteArray.length, unsignedByteArray.length);
        final byte[] array3 = new byte[unsignedByteLength];
        BigInteger bigInteger2 = this.bitsToInt(array);
        if (bigInteger2.compareTo(val) >= 0) {
            bigInteger2 = bigInteger2.subtract(val);
        }
        final byte[] unsignedByteArray2 = BigIntegers.asUnsignedByteArray(bigInteger2);
        System.arraycopy(unsignedByteArray2, 0, array3, array3.length - unsignedByteArray2.length, unsignedByteArray2.length);
        this.hMac.init(new KeyParameter(this.K));
        this.hMac.update(this.V, 0, this.V.length);
        this.hMac.update((byte)0);
        this.hMac.update(array2, 0, array2.length);
        this.hMac.update(array3, 0, array3.length);
        this.hMac.doFinal(this.K, 0);
        this.hMac.init(new KeyParameter(this.K));
        this.hMac.update(this.V, 0, this.V.length);
        this.hMac.doFinal(this.V, 0);
        this.hMac.update(this.V, 0, this.V.length);
        this.hMac.update((byte)1);
        this.hMac.update(array2, 0, array2.length);
        this.hMac.update(array3, 0, array3.length);
        this.hMac.doFinal(this.K, 0);
        this.hMac.init(new KeyParameter(this.K));
        this.hMac.update(this.V, 0, this.V.length);
        this.hMac.doFinal(this.V, 0);
    }
    
    public BigInteger nextK() {
        final byte[] array = new byte[BigIntegers.getUnsignedByteLength(this.n)];
        BigInteger bitsToInt;
        while (true) {
            int min;
            for (int i = 0; i < array.length; i += min) {
                this.hMac.update(this.V, 0, this.V.length);
                this.hMac.doFinal(this.V, 0);
                min = Math.min(array.length - i, this.V.length);
                System.arraycopy(this.V, 0, array, i, min);
            }
            bitsToInt = this.bitsToInt(array);
            if (bitsToInt.compareTo(HMacDSAKCalculator.ZERO) > 0 && bitsToInt.compareTo(this.n) < 0) {
                break;
            }
            this.hMac.update(this.V, 0, this.V.length);
            this.hMac.update((byte)0);
            this.hMac.doFinal(this.K, 0);
            this.hMac.init(new KeyParameter(this.K));
            this.hMac.update(this.V, 0, this.V.length);
            this.hMac.doFinal(this.V, 0);
        }
        return bitsToInt;
    }
    
    private BigInteger bitsToInt(final byte[] magnitude) {
        BigInteger shiftRight = new BigInteger(1, magnitude);
        if (magnitude.length * 8 > this.n.bitLength()) {
            shiftRight = shiftRight.shiftRight(magnitude.length * 8 - this.n.bitLength());
        }
        return shiftRight;
    }
    
    static {
        ZERO = BigInteger.valueOf(0L);
    }
}
