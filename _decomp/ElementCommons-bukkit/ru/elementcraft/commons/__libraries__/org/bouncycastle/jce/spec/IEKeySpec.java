// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.spec;

import java.security.PrivateKey;
import java.security.PublicKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.interfaces.IESKey;
import java.security.spec.KeySpec;

public class IEKeySpec implements KeySpec, IESKey
{
    private PublicKey pubKey;
    private PrivateKey privKey;
    
    public IEKeySpec(final PrivateKey privKey, final PublicKey pubKey) {
        this.privKey = privKey;
        this.pubKey = pubKey;
    }
    
    public PublicKey getPublic() {
        return this.pubKey;
    }
    
    public PrivateKey getPrivate() {
        return this.privKey;
    }
    
    public String getAlgorithm() {
        return "IES";
    }
    
    public String getFormat() {
        return null;
    }
    
    public byte[] getEncoded() {
        return null;
    }
}
