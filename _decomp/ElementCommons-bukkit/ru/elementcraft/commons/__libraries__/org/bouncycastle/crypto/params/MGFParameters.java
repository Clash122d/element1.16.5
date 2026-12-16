// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.DerivationParameters;

public class MGFParameters implements DerivationParameters
{
    byte[] seed;
    
    public MGFParameters(final byte[] array) {
        this(array, 0, array.length);
    }
    
    public MGFParameters(final byte[] array, final int n, final int n2) {
        System.arraycopy(array, n, this.seed = new byte[n2], 0, n2);
    }
    
    public byte[] getSeed() {
        return this.seed;
    }
}
