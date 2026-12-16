// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.generators;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.WNafUtil;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.BigIntegers;
import java.security.SecureRandom;
import java.math.BigInteger;

class DHParametersHelper
{
    private static final BigInteger ONE;
    private static final BigInteger TWO;
    
    static BigInteger[] generateSafePrimes(final int n, final int certainty, final SecureRandom secureRandom) {
        final int n2 = n - 1;
        final int n3 = n >>> 2;
        BigInteger randomPrime;
        BigInteger add;
        while (true) {
            randomPrime = BigIntegers.createRandomPrime(n2, 2, secureRandom);
            add = randomPrime.shiftLeft(1).add(DHParametersHelper.ONE);
            if (!add.isProbablePrime(certainty)) {
                continue;
            }
            if (certainty > 2 && !randomPrime.isProbablePrime(certainty - 2)) {
                continue;
            }
            if (WNafUtil.getNafWeight(add) < n3) {
                continue;
            }
            break;
        }
        return new BigInteger[] { add, randomPrime };
    }
    
    static BigInteger selectGenerator(final BigInteger m, final BigInteger bigInteger, final SecureRandom secureRandom) {
        final BigInteger subtract = m.subtract(DHParametersHelper.TWO);
        BigInteger modPow;
        do {
            modPow = BigIntegers.createRandomInRange(DHParametersHelper.TWO, subtract, secureRandom).modPow(DHParametersHelper.TWO, m);
        } while (modPow.equals(DHParametersHelper.ONE));
        return modPow;
    }
    
    static {
        ONE = BigInteger.valueOf(1L);
        TWO = BigInteger.valueOf(2L);
    }
}
