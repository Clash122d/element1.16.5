// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.util.test;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.BigIntegers;
import java.math.BigInteger;

public class TestRandomBigInteger extends FixedSecureRandom
{
    public TestRandomBigInteger(final String s) {
        this(s, 10);
    }
    
    public TestRandomBigInteger(final String val, final int radix) {
        super(new Source[] { new BigInteger(BigIntegers.asUnsignedByteArray(new java.math.BigInteger(val, radix))) });
    }
    
    public TestRandomBigInteger(final byte[] array) {
        super(new Source[] { new BigInteger(array) });
    }
    
    public TestRandomBigInteger(final int n, final byte[] array) {
        super(new Source[] { new BigInteger(n, array) });
    }
}
