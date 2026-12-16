// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.generators;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.WNafUtil;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.BigIntegers;
import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DSAParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DSAPrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DSAPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.KeyGenerationParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DSAKeyGenerationParameters;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator;

public class DSAKeyPairGenerator implements AsymmetricCipherKeyPairGenerator
{
    private static final BigInteger ONE;
    private DSAKeyGenerationParameters param;
    
    public void init(final KeyGenerationParameters keyGenerationParameters) {
        this.param = (DSAKeyGenerationParameters)keyGenerationParameters;
    }
    
    public AsymmetricCipherKeyPair generateKeyPair() {
        final DSAParameters parameters = this.param.getParameters();
        final BigInteger generatePrivateKey = generatePrivateKey(parameters.getQ(), this.param.getRandom());
        return new AsymmetricCipherKeyPair(new DSAPublicKeyParameters(calculatePublicKey(parameters.getP(), parameters.getG(), generatePrivateKey), parameters), new DSAPrivateKeyParameters(generatePrivateKey, parameters));
    }
    
    private static BigInteger generatePrivateKey(final BigInteger bigInteger, final SecureRandom secureRandom) {
        final int n = bigInteger.bitLength() >>> 2;
        BigInteger randomInRange;
        do {
            randomInRange = BigIntegers.createRandomInRange(DSAKeyPairGenerator.ONE, bigInteger.subtract(DSAKeyPairGenerator.ONE), secureRandom);
        } while (WNafUtil.getNafWeight(randomInRange) < n);
        return randomInRange;
    }
    
    private static BigInteger calculatePublicKey(final BigInteger m, final BigInteger bigInteger, final BigInteger exponent) {
        return bigInteger.modPow(exponent, m);
    }
    
    static {
        ONE = BigInteger.valueOf(1L);
    }
}
