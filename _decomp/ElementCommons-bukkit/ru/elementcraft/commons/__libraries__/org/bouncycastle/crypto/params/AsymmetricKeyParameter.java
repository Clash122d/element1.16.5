// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;

public class AsymmetricKeyParameter implements CipherParameters
{
    boolean privateKey;
    
    public AsymmetricKeyParameter(final boolean privateKey) {
        this.privateKey = privateKey;
    }
    
    public boolean isPrivate() {
        return this.privateKey;
    }
}
