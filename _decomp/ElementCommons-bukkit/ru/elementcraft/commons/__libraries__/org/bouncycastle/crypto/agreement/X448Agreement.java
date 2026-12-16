// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.agreement;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.X448PublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.X448PrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.RawAgreement;

public final class X448Agreement implements RawAgreement
{
    private X448PrivateKeyParameters privateKey;
    
    public void init(final CipherParameters cipherParameters) {
        this.privateKey = (X448PrivateKeyParameters)cipherParameters;
    }
    
    public int getAgreementSize() {
        return 56;
    }
    
    public void calculateAgreement(final CipherParameters cipherParameters, final byte[] array, final int n) {
        this.privateKey.generateSecret((X448PublicKeyParameters)cipherParameters, array, n);
    }
}
