// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Digest;

public class DigestingStateAwareMessageSigner extends DigestingMessageSigner
{
    private final StateAwareMessageSigner signer;
    
    public DigestingStateAwareMessageSigner(final StateAwareMessageSigner signer, final Digest digest) {
        super(signer, digest);
        this.signer = signer;
    }
    
    public AsymmetricKeyParameter getUpdatedPrivateKey() {
        return this.signer.getUpdatedPrivateKey();
    }
}
