// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params;

public class ECKeyParameters extends AsymmetricKeyParameter
{
    private final ECDomainParameters parameters;
    
    protected ECKeyParameters(final boolean b, final ECDomainParameters parameters) {
        super(b);
        if (null == parameters) {
            throw new NullPointerException("'parameters' cannot be null");
        }
        this.parameters = parameters;
    }
    
    public ECDomainParameters getParameters() {
        return this.parameters;
    }
}
