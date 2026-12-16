// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.newhope;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;

public class NHPrivateKeyParameters extends AsymmetricKeyParameter
{
    final short[] secData;
    
    public NHPrivateKeyParameters(final short[] array) {
        super(true);
        this.secData = Arrays.clone(array);
    }
    
    public short[] getSecData() {
        return Arrays.clone(this.secData);
    }
}
