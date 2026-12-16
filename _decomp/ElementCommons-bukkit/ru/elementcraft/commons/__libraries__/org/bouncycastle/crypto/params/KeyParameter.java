// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;

public class KeyParameter implements CipherParameters
{
    private byte[] key;
    
    public KeyParameter(final byte[] array) {
        this(array, 0, array.length);
    }
    
    public KeyParameter(final byte[] array, final int n, final int n2) {
        System.arraycopy(array, n, this.key = new byte[n2], 0, n2);
    }
    
    public byte[] getKey() {
        return this.key;
    }
}
