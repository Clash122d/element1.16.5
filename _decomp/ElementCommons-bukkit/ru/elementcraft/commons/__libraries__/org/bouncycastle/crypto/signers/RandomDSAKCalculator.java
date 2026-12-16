// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.signers;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.BigIntegers;
import java.security.SecureRandom;
import java.math.BigInteger;

public class RandomDSAKCalculator implements DSAKCalculator
{
    private static final BigInteger ZERO;
    private BigInteger q;
    private SecureRandom random;
    
    public boolean isDeterministic() {
        return false;
    }
    
    public void init(final BigInteger q, final SecureRandom random) {
        this.q = q;
        this.random = random;
    }
    
    public void init(final BigInteger bigInteger, final BigInteger bigInteger2, final byte[] array) {
        throw new IllegalStateException("Operation not supported");
    }
    
    public BigInteger nextK() {
        final int bitLength = this.q.bitLength();
        BigInteger randomBigInteger;
        do {
            randomBigInteger = BigIntegers.createRandomBigInteger(bitLength, this.random);
        } while (randomBigInteger.equals(RandomDSAKCalculator.ZERO) || randomBigInteger.compareTo(this.q) >= 0);
        return randomBigInteger;
    }
    
    static {
        ZERO = BigInteger.valueOf(0L);
    }
}
