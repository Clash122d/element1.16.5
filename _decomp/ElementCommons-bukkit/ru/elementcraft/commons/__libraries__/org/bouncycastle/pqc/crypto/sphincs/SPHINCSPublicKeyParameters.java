// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.sphincs;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;

public class SPHINCSPublicKeyParameters extends SPHINCSKeyParameters
{
    private final byte[] keyData;
    
    public SPHINCSPublicKeyParameters(final byte[] array) {
        super(false, null);
        this.keyData = Arrays.clone(array);
    }
    
    public SPHINCSPublicKeyParameters(final byte[] array, final String s) {
        super(false, s);
        this.keyData = Arrays.clone(array);
    }
    
    public byte[] getKeyData() {
        return Arrays.clone(this.keyData);
    }
}
