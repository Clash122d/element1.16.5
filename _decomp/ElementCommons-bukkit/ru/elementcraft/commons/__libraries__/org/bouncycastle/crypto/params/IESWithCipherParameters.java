// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params;

public class IESWithCipherParameters extends IESParameters
{
    private int cipherKeySize;
    
    public IESWithCipherParameters(final byte[] array, final byte[] array2, final int n, final int cipherKeySize) {
        super(array, array2, n);
        this.cipherKeySize = cipherKeySize;
    }
    
    public int getCipherKeySize() {
        return this.cipherKeySize;
    }
}
