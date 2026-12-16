// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.mceliece;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;

public class McElieceKeyParameters extends AsymmetricKeyParameter
{
    private McElieceParameters params;
    
    public McElieceKeyParameters(final boolean b, final McElieceParameters params) {
        super(b);
        this.params = params;
    }
    
    public McElieceParameters getParameters() {
        return this.params;
    }
}
