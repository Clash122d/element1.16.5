// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.GOST3410Parameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.GOST3410PrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.GOST3410PublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.WNafUtil;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.BigIntegers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.KeyGenerationParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.GOST3410KeyGenerationParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator;

public class GOST3410KeyPairGenerator implements AsymmetricCipherKeyPairGenerator
{
    private GOST3410KeyGenerationParameters param;
    
    public void init(final KeyGenerationParameters keyGenerationParameters) {
        this.param = (GOST3410KeyGenerationParameters)keyGenerationParameters;
    }
    
    public AsymmetricCipherKeyPair generateKeyPair() {
        final GOST3410Parameters parameters = this.param.getParameters();
        final SecureRandom random = this.param.getRandom();
        final BigInteger q = parameters.getQ();
        final BigInteger p = parameters.getP();
        final BigInteger a = parameters.getA();
        final int n = 64;
        BigInteger randomBigInteger;
        while (true) {
            randomBigInteger = BigIntegers.createRandomBigInteger(256, random);
            if (randomBigInteger.signum() >= 1) {
                if (randomBigInteger.compareTo(q) >= 0) {
                    continue;
                }
                if (WNafUtil.getNafWeight(randomBigInteger) < n) {
                    continue;
                }
                break;
            }
        }
        return new AsymmetricCipherKeyPair(new GOST3410PublicKeyParameters(a.modPow(randomBigInteger, p), parameters), new GOST3410PrivateKeyParameters(randomBigInteger, parameters));
    }
}
