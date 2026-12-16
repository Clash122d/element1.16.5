// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.mceliece;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.InvalidCipherTextException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.math.linearalgebra.GF2Vector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.math.linearalgebra.ByteUtils;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.prng.DigestRandomGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA1Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.math.linearalgebra.IntegerFunctions;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CryptoServicesRegistrar;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ParametersWithRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.MessageEncryptor;

public class McElieceKobaraImaiCipher implements MessageEncryptor
{
    public static final String OID = "1.3.6.1.4.1.8301.3.1.3.4.2.3";
    private static final String DEFAULT_PRNG_NAME = "SHA1PRNG";
    public static final byte[] PUBLIC_CONSTANT;
    private Digest messDigest;
    private SecureRandom sr;
    McElieceCCA2KeyParameters key;
    private int n;
    private int k;
    private int t;
    private boolean forEncryption;
    
    public void init(final boolean forEncryption, final CipherParameters cipherParameters) {
        this.forEncryption = forEncryption;
        if (forEncryption) {
            if (cipherParameters instanceof ParametersWithRandom) {
                final ParametersWithRandom parametersWithRandom = (ParametersWithRandom)cipherParameters;
                this.sr = parametersWithRandom.getRandom();
                this.key = (McElieceCCA2PublicKeyParameters)parametersWithRandom.getParameters();
                this.initCipherEncrypt((McElieceCCA2PublicKeyParameters)this.key);
            }
            else {
                this.sr = CryptoServicesRegistrar.getSecureRandom();
                this.key = (McElieceCCA2PublicKeyParameters)cipherParameters;
                this.initCipherEncrypt((McElieceCCA2PublicKeyParameters)this.key);
            }
        }
        else {
            this.key = (McElieceCCA2PrivateKeyParameters)cipherParameters;
            this.initCipherDecrypt((McElieceCCA2PrivateKeyParameters)this.key);
        }
    }
    
    public int getKeySize(final McElieceCCA2KeyParameters mcElieceCCA2KeyParameters) {
        if (mcElieceCCA2KeyParameters instanceof McElieceCCA2PublicKeyParameters) {
            return ((McElieceCCA2PublicKeyParameters)mcElieceCCA2KeyParameters).getN();
        }
        if (mcElieceCCA2KeyParameters instanceof McElieceCCA2PrivateKeyParameters) {
            return ((McElieceCCA2PrivateKeyParameters)mcElieceCCA2KeyParameters).getN();
        }
        throw new IllegalArgumentException("unsupported type");
    }
    
    private void initCipherEncrypt(final McElieceCCA2PublicKeyParameters mcElieceCCA2PublicKeyParameters) {
        this.messDigest = Utils.getDigest(mcElieceCCA2PublicKeyParameters.getDigest());
        this.n = mcElieceCCA2PublicKeyParameters.getN();
        this.k = mcElieceCCA2PublicKeyParameters.getK();
        this.t = mcElieceCCA2PublicKeyParameters.getT();
    }
    
    private void initCipherDecrypt(final McElieceCCA2PrivateKeyParameters mcElieceCCA2PrivateKeyParameters) {
        this.messDigest = Utils.getDigest(mcElieceCCA2PrivateKeyParameters.getDigest());
        this.n = mcElieceCCA2PrivateKeyParameters.getN();
        this.k = mcElieceCCA2PrivateKeyParameters.getK();
        this.t = mcElieceCCA2PrivateKeyParameters.getT();
    }
    
    public byte[] messageEncrypt(final byte[] array) {
        if (!this.forEncryption) {
            throw new IllegalStateException("cipher initialised for decryption");
        }
        final int digestSize = this.messDigest.getDigestSize();
        final int n = this.k >> 3;
        final int n2 = IntegerFunctions.binomial(this.n, this.t).bitLength() - 1 >> 3;
        int length = n + n2 - digestSize - McElieceKobaraImaiCipher.PUBLIC_CONSTANT.length;
        if (array.length > length) {
            length = array.length;
        }
        final int n3 = length + McElieceKobaraImaiCipher.PUBLIC_CONSTANT.length;
        final int n4 = n3 + digestSize - n - n2;
        final byte[] array2 = new byte[n3];
        System.arraycopy(array, 0, array2, 0, array.length);
        System.arraycopy(McElieceKobaraImaiCipher.PUBLIC_CONSTANT, 0, array2, length, McElieceKobaraImaiCipher.PUBLIC_CONSTANT.length);
        final byte[] bytes = new byte[digestSize];
        this.sr.nextBytes(bytes);
        final DigestRandomGenerator digestRandomGenerator = new DigestRandomGenerator(new SHA1Digest());
        digestRandomGenerator.addSeedMaterial(bytes);
        final byte[] array3 = new byte[n3];
        digestRandomGenerator.nextBytes(array3);
        for (int i = n3 - 1; i >= 0; --i) {
            final byte[] array4 = array3;
            final int n5 = i;
            array4[n5] ^= array2[i];
        }
        final byte[] array5 = new byte[this.messDigest.getDigestSize()];
        this.messDigest.update(array3, 0, array3.length);
        this.messDigest.doFinal(array5, 0);
        for (int j = digestSize - 1; j >= 0; --j) {
            final byte[] array6 = array5;
            final int n6 = j;
            array6[n6] ^= bytes[j];
        }
        final byte[] concatenate = ByteUtils.concatenate(array5, array3);
        byte[] array7 = new byte[0];
        if (n4 > 0) {
            array7 = new byte[n4];
            System.arraycopy(concatenate, 0, array7, 0, n4);
        }
        final byte[] array8 = new byte[n2];
        System.arraycopy(concatenate, n4, array8, 0, n2);
        final byte[] array9 = new byte[n];
        System.arraycopy(concatenate, n4 + n2, array9, 0, n);
        final byte[] encoded = McElieceCCA2Primitives.encryptionPrimitive((McElieceCCA2PublicKeyParameters)this.key, GF2Vector.OS2VP(this.k, array9), Conversions.encode(this.n, this.t, array8)).getEncoded();
        if (n4 > 0) {
            return ByteUtils.concatenate(array7, encoded);
        }
        return encoded;
    }
    
    public byte[] messageDecrypt(final byte[] array) throws InvalidCipherTextException {
        if (this.forEncryption) {
            throw new IllegalStateException("cipher initialised for decryption");
        }
        final int n = this.n >> 3;
        if (array.length < n) {
            throw new InvalidCipherTextException("Bad Padding: Ciphertext too short.");
        }
        final int digestSize = this.messDigest.getDigestSize();
        final int n2 = this.k >> 3;
        final int n3 = array.length - n;
        byte[] array2;
        byte[] array3;
        if (n3 > 0) {
            final byte[][] split = ByteUtils.split(array, n3);
            array2 = split[0];
            array3 = split[1];
        }
        else {
            array2 = new byte[0];
            array3 = array;
        }
        final GF2Vector[] decryptionPrimitive = McElieceCCA2Primitives.decryptionPrimitive((McElieceCCA2PrivateKeyParameters)this.key, GF2Vector.OS2VP(this.n, array3));
        byte[] array4 = decryptionPrimitive[0].getEncoded();
        final GF2Vector gf2Vector = decryptionPrimitive[1];
        if (array4.length > n2) {
            array4 = ByteUtils.subArray(array4, 0, n2);
        }
        final byte[] concatenate = ByteUtils.concatenate(ByteUtils.concatenate(array2, Conversions.decode(this.n, this.t, gf2Vector)), array4);
        final int n4 = concatenate.length - digestSize;
        final byte[][] split2 = ByteUtils.split(concatenate, digestSize);
        final byte[] array5 = split2[0];
        final byte[] array6 = split2[1];
        final byte[] array7 = new byte[this.messDigest.getDigestSize()];
        this.messDigest.update(array6, 0, array6.length);
        this.messDigest.doFinal(array7, 0);
        for (int i = digestSize - 1; i >= 0; --i) {
            final byte[] array8 = array7;
            final int n5 = i;
            array8[n5] ^= array5[i];
        }
        final DigestRandomGenerator digestRandomGenerator = new DigestRandomGenerator(new SHA1Digest());
        digestRandomGenerator.addSeedMaterial(array7);
        final byte[] array9 = new byte[n4];
        digestRandomGenerator.nextBytes(array9);
        for (int j = n4 - 1; j >= 0; --j) {
            final byte[] array10 = array9;
            final int n6 = j;
            array10[n6] ^= array6[j];
        }
        if (array9.length < n4) {
            throw new InvalidCipherTextException("Bad Padding: invalid ciphertext");
        }
        final byte[][] split3 = ByteUtils.split(array9, n4 - McElieceKobaraImaiCipher.PUBLIC_CONSTANT.length);
        final byte[] array11 = split3[0];
        if (!ByteUtils.equals(split3[1], McElieceKobaraImaiCipher.PUBLIC_CONSTANT)) {
            throw new InvalidCipherTextException("Bad Padding: invalid ciphertext");
        }
        return array11;
    }
    
    static {
        PUBLIC_CONSTANT = "a predetermined public constant".getBytes();
    }
}
