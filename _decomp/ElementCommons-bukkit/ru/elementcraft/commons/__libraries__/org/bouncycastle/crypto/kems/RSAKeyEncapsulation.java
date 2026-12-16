// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.kems;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.DerivationParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.KDFParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.KeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.BigIntegers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.RSAKeyParameters;
import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.DerivationFunction;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.KeyEncapsulation;

public class RSAKeyEncapsulation implements KeyEncapsulation
{
    private static final BigInteger ZERO;
    private static final BigInteger ONE;
    private DerivationFunction kdf;
    private SecureRandom rnd;
    private RSAKeyParameters key;
    
    public RSAKeyEncapsulation(final DerivationFunction kdf, final SecureRandom rnd) {
        this.kdf = kdf;
        this.rnd = rnd;
    }
    
    public void init(final CipherParameters cipherParameters) throws IllegalArgumentException {
        if (!(cipherParameters instanceof RSAKeyParameters)) {
            throw new IllegalArgumentException("RSA key required");
        }
        this.key = (RSAKeyParameters)cipherParameters;
    }
    
    public CipherParameters encrypt(final byte[] array, final int n, final int n2) throws IllegalArgumentException {
        if (this.key.isPrivate()) {
            throw new IllegalArgumentException("Public key required for encryption");
        }
        final BigInteger modulus = this.key.getModulus();
        final BigInteger exponent = this.key.getExponent();
        final BigInteger randomInRange = BigIntegers.createRandomInRange(RSAKeyEncapsulation.ZERO, modulus.subtract(RSAKeyEncapsulation.ONE), this.rnd);
        final byte[] unsignedByteArray = BigIntegers.asUnsignedByteArray((modulus.bitLength() + 7) / 8, randomInRange.modPow(exponent, modulus));
        System.arraycopy(unsignedByteArray, 0, array, n, unsignedByteArray.length);
        return this.generateKey(modulus, randomInRange, n2);
    }
    
    public CipherParameters encrypt(final byte[] array, final int n) {
        return this.encrypt(array, 0, n);
    }
    
    public CipherParameters decrypt(final byte[] array, final int n, final int n2, final int n3) throws IllegalArgumentException {
        if (!this.key.isPrivate()) {
            throw new IllegalArgumentException("Private key required for decryption");
        }
        final BigInteger modulus = this.key.getModulus();
        final BigInteger exponent = this.key.getExponent();
        final byte[] magnitude = new byte[n2];
        System.arraycopy(array, n, magnitude, 0, magnitude.length);
        return this.generateKey(modulus, new BigInteger(1, magnitude).modPow(exponent, modulus), n3);
    }
    
    public CipherParameters decrypt(final byte[] array, final int n) {
        return this.decrypt(array, 0, array.length, n);
    }
    
    protected KeyParameter generateKey(final BigInteger bigInteger, final BigInteger bigInteger2, final int n) {
        this.kdf.init(new KDFParameters(BigIntegers.asUnsignedByteArray((bigInteger.bitLength() + 7) / 8, bigInteger2), null));
        final byte[] array = new byte[n];
        this.kdf.generateBytes(array, 0, array.length);
        return new KeyParameter(array);
    }
    
    static {
        ZERO = BigInteger.valueOf(0L);
        ONE = BigInteger.valueOf(1L);
    }
}
