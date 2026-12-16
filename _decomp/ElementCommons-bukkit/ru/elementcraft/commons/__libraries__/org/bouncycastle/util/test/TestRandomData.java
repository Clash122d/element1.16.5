// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.util.test;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.encoders.Hex;

public class TestRandomData extends FixedSecureRandom
{
    public TestRandomData(final String s) {
        super(new Source[] { new Data(Hex.decode(s)) });
    }
    
    public TestRandomData(final byte[] array) {
        super(new Source[] { new Data(array) });
    }
}
