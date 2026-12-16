// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.generators;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.BigIntegers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.RSAPrivateCrtKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CryptoServicesRegistrar;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ParametersWithRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.RSAKeyParameters;
import java.math.BigInteger;

public class RSABlindingFactorGenerator
{
    private static BigInteger ZERO;
    private static BigInteger ONE;
    private RSAKeyParameters key;
    private SecureRandom random;
    
    public void init(final CipherParameters cipherParameters) {
        if (cipherParameters instanceof ParametersWithRandom) {
            final ParametersWithRandom parametersWithRandom = (ParametersWithRandom)cipherParameters;
            this.key = (RSAKeyParameters)parametersWithRandom.getParameters();
            this.random = parametersWithRandom.getRandom();
        }
        else {
            this.key = (RSAKeyParameters)cipherParameters;
            this.random = CryptoServicesRegistrar.getSecureRandom();
        }
        if (this.key instanceof RSAPrivateCrtKeyParameters) {
            throw new IllegalArgumentException("generator requires RSA public key");
        }
    }
    
    public BigInteger generateBlindingFactor() {
        if (this.key == null) {
            throw new IllegalStateException("generator not initialised");
        }
        final BigInteger modulus = this.key.getModulus();
        final int n = modulus.bitLength() - 1;
        BigInteger randomBigInteger;
        BigInteger gcd;
        do {
            randomBigInteger = BigIntegers.createRandomBigInteger(n, this.random);
            gcd = randomBigInteger.gcd(modulus);
        } while (randomBigInteger.equals(RSABlindingFactorGenerator.ZERO) || randomBigInteger.equals(RSABlindingFactorGenerator.ONE) || !gcd.equals(RSABlindingFactorGenerator.ONE));
        return randomBigInteger;
    }
    
    static {
        RSABlindingFactorGenerator.ZERO = BigInteger.valueOf(0L);
        RSABlindingFactorGenerator.ONE = BigInteger.valueOf(1L);
    }
}
