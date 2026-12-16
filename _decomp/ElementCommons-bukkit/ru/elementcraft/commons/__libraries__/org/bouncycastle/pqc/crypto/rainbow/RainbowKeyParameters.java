// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.rainbow;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;

public class RainbowKeyParameters extends AsymmetricKeyParameter
{
    private int docLength;
    
    public RainbowKeyParameters(final boolean b, final int docLength) {
        super(b);
        this.docLength = docLength;
    }
    
    public int getDocLength() {
        return this.docLength;
    }
}
