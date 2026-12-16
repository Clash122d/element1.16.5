// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;

public class IESParameters implements CipherParameters
{
    private byte[] derivation;
    private byte[] encoding;
    private int macKeySize;
    
    public IESParameters(final byte[] array, final byte[] array2, final int macKeySize) {
        this.derivation = Arrays.clone(array);
        this.encoding = Arrays.clone(array2);
        this.macKeySize = macKeySize;
    }
    
    public byte[] getDerivationV() {
        return Arrays.clone(this.derivation);
    }
    
    public byte[] getEncodingV() {
        return Arrays.clone(this.encoding);
    }
    
    public int getMacKeySize() {
        return this.macKeySize;
    }
}
