// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.DerivationParameters;

public class ISO18033KDFParameters implements DerivationParameters
{
    byte[] seed;
    
    public ISO18033KDFParameters(final byte[] seed) {
        this.seed = seed;
    }
    
    public byte[] getSeed() {
        return this.seed;
    }
}
