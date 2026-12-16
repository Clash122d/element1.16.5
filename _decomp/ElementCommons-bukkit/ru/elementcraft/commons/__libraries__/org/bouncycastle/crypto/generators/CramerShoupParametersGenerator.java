// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.generators;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.BigIntegers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DHParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA256Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.CramerShoupParameters;
import java.security.SecureRandom;
import java.math.BigInteger;

public class CramerShoupParametersGenerator
{
    private static final BigInteger ONE;
    private int size;
    private int certainty;
    private SecureRandom random;
    
    public void init(final int size, final int certainty, final SecureRandom random) {
        this.size = size;
        this.certainty = certainty;
        this.random = random;
    }
    
    public CramerShoupParameters generateParameters() {
        BigInteger bigInteger;
        BigInteger selectGenerator;
        BigInteger x;
        for (bigInteger = ParametersHelper.generateSafePrimes(this.size, this.certainty, this.random)[1], selectGenerator = ParametersHelper.selectGenerator(bigInteger, this.random), x = ParametersHelper.selectGenerator(bigInteger, this.random); selectGenerator.equals(x); x = ParametersHelper.selectGenerator(bigInteger, this.random)) {}
        return new CramerShoupParameters(bigInteger, selectGenerator, x, new SHA256Digest());
    }
    
    public CramerShoupParameters generateParameters(final DHParameters dhParameters) {
        BigInteger p;
        BigInteger g;
        BigInteger x;
        for (p = dhParameters.getP(), g = dhParameters.getG(), x = ParametersHelper.selectGenerator(p, this.random); g.equals(x); x = ParametersHelper.selectGenerator(p, this.random)) {}
        return new CramerShoupParameters(p, g, x, new SHA256Digest());
    }
    
    static {
        ONE = BigInteger.valueOf(1L);
    }
    
    private static class ParametersHelper
    {
        private static final BigInteger TWO;
        
        static BigInteger[] generateSafePrimes(final int n, final int n2, final SecureRandom secureRandom) {
            final int n3 = n - 1;
            BigInteger add;
            BigInteger randomPrime;
            do {
                randomPrime = BigIntegers.createRandomPrime(n3, 2, secureRandom);
                add = randomPrime.shiftLeft(1).add(CramerShoupParametersGenerator.ONE);
            } while (!add.isProbablePrime(n2) || (n2 > 2 && !randomPrime.isProbablePrime(n2)));
            return new BigInteger[] { add, randomPrime };
        }
        
        static BigInteger selectGenerator(final BigInteger m, final SecureRandom secureRandom) {
            final BigInteger subtract = m.subtract(ParametersHelper.TWO);
            BigInteger modPow;
            do {
                modPow = BigIntegers.createRandomInRange(ParametersHelper.TWO, subtract, secureRandom).modPow(ParametersHelper.TWO, m);
            } while (modPow.equals(CramerShoupParametersGenerator.ONE));
            return modPow;
        }
        
        static {
            TWO = BigInteger.valueOf(2L);
        }
    }
}
