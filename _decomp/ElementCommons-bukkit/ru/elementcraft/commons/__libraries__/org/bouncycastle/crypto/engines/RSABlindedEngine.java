// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.BigIntegers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CryptoServicesRegistrar;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.RSAPrivateCrtKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ParametersWithRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.RSAKeyParameters;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.AsymmetricBlockCipher;

public class RSABlindedEngine implements AsymmetricBlockCipher
{
    private static final BigInteger ONE;
    private RSACoreEngine core;
    private RSAKeyParameters key;
    private SecureRandom random;
    
    public RSABlindedEngine() {
        this.core = new RSACoreEngine();
    }
    
    public void init(final boolean b, final CipherParameters cipherParameters) {
        this.core.init(b, cipherParameters);
        if (cipherParameters instanceof ParametersWithRandom) {
            final ParametersWithRandom parametersWithRandom = (ParametersWithRandom)cipherParameters;
            this.key = (RSAKeyParameters)parametersWithRandom.getParameters();
            if (this.key instanceof RSAPrivateCrtKeyParameters) {
                this.random = parametersWithRandom.getRandom();
            }
            else {
                this.random = null;
            }
        }
        else {
            this.key = (RSAKeyParameters)cipherParameters;
            if (this.key instanceof RSAPrivateCrtKeyParameters) {
                this.random = CryptoServicesRegistrar.getSecureRandom();
            }
            else {
                this.random = null;
            }
        }
    }
    
    public int getInputBlockSize() {
        return this.core.getInputBlockSize();
    }
    
    public int getOutputBlockSize() {
        return this.core.getOutputBlockSize();
    }
    
    public byte[] processBlock(final byte[] array, final int n, final int n2) {
        if (this.key == null) {
            throw new IllegalStateException("RSA engine not initialised");
        }
        final BigInteger convertInput = this.core.convertInput(array, n, n2);
        BigInteger bigInteger;
        if (this.key instanceof RSAPrivateCrtKeyParameters) {
            final RSAPrivateCrtKeyParameters rsaPrivateCrtKeyParameters = (RSAPrivateCrtKeyParameters)this.key;
            final BigInteger publicExponent = rsaPrivateCrtKeyParameters.getPublicExponent();
            if (publicExponent != null) {
                final BigInteger modulus = rsaPrivateCrtKeyParameters.getModulus();
                final BigInteger randomInRange = BigIntegers.createRandomInRange(RSABlindedEngine.ONE, modulus.subtract(RSABlindedEngine.ONE), this.random);
                bigInteger = this.core.processBlock(randomInRange.modPow(publicExponent, modulus).multiply(convertInput).mod(modulus)).multiply(BigIntegers.modOddInverse(modulus, randomInRange)).mod(modulus);
                if (!convertInput.equals(bigInteger.modPow(publicExponent, modulus))) {
                    throw new IllegalStateException("RSA engine faulty decryption/signing detected");
                }
            }
            else {
                bigInteger = this.core.processBlock(convertInput);
            }
        }
        else {
            bigInteger = this.core.processBlock(convertInput);
        }
        return this.core.convertOutput(bigInteger);
    }
    
    static {
        ONE = BigInteger.valueOf(1L);
    }
}
