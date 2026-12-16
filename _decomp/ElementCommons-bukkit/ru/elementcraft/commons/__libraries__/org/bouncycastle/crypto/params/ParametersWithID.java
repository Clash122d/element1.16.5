// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;

public class ParametersWithID implements CipherParameters
{
    private CipherParameters parameters;
    private byte[] id;
    
    public ParametersWithID(final CipherParameters parameters, final byte[] id) {
        this.parameters = parameters;
        this.id = id;
    }
    
    public byte[] getID() {
        return this.id;
    }
    
    public CipherParameters getParameters() {
        return this.parameters;
    }
}
