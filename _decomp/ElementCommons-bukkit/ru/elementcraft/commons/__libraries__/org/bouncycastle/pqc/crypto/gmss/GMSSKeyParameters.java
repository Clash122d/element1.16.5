// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.gmss;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;

public class GMSSKeyParameters extends AsymmetricKeyParameter
{
    private GMSSParameters params;
    
    public GMSSKeyParameters(final boolean b, final GMSSParameters params) {
        super(b);
        this.params = params;
    }
    
    public GMSSParameters getParameters() {
        return this.params;
    }
}
