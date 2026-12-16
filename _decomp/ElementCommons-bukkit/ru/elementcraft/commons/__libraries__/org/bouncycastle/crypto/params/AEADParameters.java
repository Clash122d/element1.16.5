// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;

public class AEADParameters implements CipherParameters
{
    private byte[] associatedText;
    private byte[] nonce;
    private KeyParameter key;
    private int macSize;
    
    public AEADParameters(final KeyParameter keyParameter, final int n, final byte[] array) {
        this(keyParameter, n, array, null);
    }
    
    public AEADParameters(final KeyParameter key, final int macSize, final byte[] array, final byte[] array2) {
        this.key = key;
        this.nonce = Arrays.clone(array);
        this.macSize = macSize;
        this.associatedText = Arrays.clone(array2);
    }
    
    public KeyParameter getKey() {
        return this.key;
    }
    
    public int getMacSize() {
        return this.macSize;
    }
    
    public byte[] getAssociatedText() {
        return Arrays.clone(this.associatedText);
    }
    
    public byte[] getNonce() {
        return Arrays.clone(this.nonce);
    }
}
