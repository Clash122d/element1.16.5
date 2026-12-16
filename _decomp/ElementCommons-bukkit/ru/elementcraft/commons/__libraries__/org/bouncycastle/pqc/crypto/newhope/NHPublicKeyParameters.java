// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.newhope;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;

public class NHPublicKeyParameters extends AsymmetricKeyParameter
{
    final byte[] pubData;
    
    public NHPublicKeyParameters(final byte[] array) {
        super(false);
        this.pubData = Arrays.clone(array);
    }
    
    public byte[] getPubData() {
        return Arrays.clone(this.pubData);
    }
}
