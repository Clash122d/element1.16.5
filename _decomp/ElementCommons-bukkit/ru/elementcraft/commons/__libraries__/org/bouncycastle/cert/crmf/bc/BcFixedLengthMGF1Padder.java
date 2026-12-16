// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.crmf.bc;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.DerivationParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.MGFParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.generators.MGF1BytesGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA1Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Digest;
import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.crmf.EncryptedValuePadder;

public class BcFixedLengthMGF1Padder implements EncryptedValuePadder
{
    private int length;
    private SecureRandom random;
    private Digest dig;
    
    public BcFixedLengthMGF1Padder(final int n) {
        this(n, null);
    }
    
    public BcFixedLengthMGF1Padder(final int length, final SecureRandom random) {
        this.dig = new SHA1Digest();
        this.length = length;
        this.random = random;
    }
    
    public byte[] getPaddedData(final byte[] array) {
        final byte[] array2 = new byte[this.length];
        final byte[] bytes = new byte[this.dig.getDigestSize()];
        final byte[] array3 = new byte[this.length - this.dig.getDigestSize()];
        if (this.random == null) {
            this.random = new SecureRandom();
        }
        this.random.nextBytes(bytes);
        final MGF1BytesGenerator mgf1BytesGenerator = new MGF1BytesGenerator(this.dig);
        mgf1BytesGenerator.init(new MGFParameters(bytes));
        mgf1BytesGenerator.generateBytes(array3, 0, array3.length);
        System.arraycopy(bytes, 0, array2, 0, bytes.length);
        System.arraycopy(array, 0, array2, bytes.length, array.length);
        for (int i = bytes.length + array.length + 1; i != array2.length; ++i) {
            array2[i] = (byte)(1 + this.random.nextInt(255));
        }
        for (int j = 0; j != array3.length; ++j) {
            final byte[] array4 = array2;
            final int n = j + bytes.length;
            array4[n] ^= array3[j];
        }
        return array2;
    }
    
    public byte[] getUnpaddedData(final byte[] array) {
        final byte[] array2 = new byte[this.dig.getDigestSize()];
        final byte[] array3 = new byte[this.length - this.dig.getDigestSize()];
        System.arraycopy(array, 0, array2, 0, array2.length);
        final MGF1BytesGenerator mgf1BytesGenerator = new MGF1BytesGenerator(this.dig);
        mgf1BytesGenerator.init(new MGFParameters(array2));
        mgf1BytesGenerator.generateBytes(array3, 0, array3.length);
        for (int i = 0; i != array3.length; ++i) {
            final int n = i + array2.length;
            array[n] ^= array3[i];
        }
        int n2 = 0;
        for (int j = array.length - 1; j != array2.length; --j) {
            if (array[j] == 0) {
                n2 = j;
                break;
            }
        }
        if (n2 == 0) {
            throw new IllegalStateException("bad padding in encoding");
        }
        final byte[] array4 = new byte[n2 - array2.length];
        System.arraycopy(array, array2.length, array4, 0, array4.length);
        return array4;
    }
}
