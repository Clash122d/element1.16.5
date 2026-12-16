// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.agreement.kdf;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.DerivationParameters;

public class GSKKDFParameters implements DerivationParameters
{
    private final byte[] z;
    private final int startCounter;
    private final byte[] nonce;
    
    public GSKKDFParameters(final byte[] array, final int n) {
        this(array, n, null);
    }
    
    public GSKKDFParameters(final byte[] z, final int startCounter, final byte[] nonce) {
        this.z = z;
        this.startCounter = startCounter;
        this.nonce = nonce;
    }
    
    public byte[] getZ() {
        return this.z;
    }
    
    public int getStartCounter() {
        return this.startCounter;
    }
    
    public byte[] getNonce() {
        return this.nonce;
    }
}
