// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.agreement;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.X25519PublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.X25519PrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.RawAgreement;

public final class X25519Agreement implements RawAgreement
{
    private X25519PrivateKeyParameters privateKey;
    
    public void init(final CipherParameters cipherParameters) {
        this.privateKey = (X25519PrivateKeyParameters)cipherParameters;
    }
    
    public int getAgreementSize() {
        return 32;
    }
    
    public void calculateAgreement(final CipherParameters cipherParameters, final byte[] array, final int n) {
        this.privateKey.generateSecret((X25519PublicKeyParameters)cipherParameters, array, n);
    }
}
