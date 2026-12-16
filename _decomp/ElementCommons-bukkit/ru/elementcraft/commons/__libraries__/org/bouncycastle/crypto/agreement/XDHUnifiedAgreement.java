// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.agreement;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.XDHUPublicParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.XDHUPrivateParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.RawAgreement;

public class XDHUnifiedAgreement implements RawAgreement
{
    private final RawAgreement xAgreement;
    private XDHUPrivateParameters privParams;
    
    public XDHUnifiedAgreement(final RawAgreement xAgreement) {
        this.xAgreement = xAgreement;
    }
    
    public void init(final CipherParameters cipherParameters) {
        this.privParams = (XDHUPrivateParameters)cipherParameters;
    }
    
    public int getAgreementSize() {
        return this.xAgreement.getAgreementSize() * 2;
    }
    
    public void calculateAgreement(final CipherParameters cipherParameters, final byte[] array, final int n) {
        final XDHUPublicParameters xdhuPublicParameters = (XDHUPublicParameters)cipherParameters;
        this.xAgreement.init(this.privParams.getEphemeralPrivateKey());
        this.xAgreement.calculateAgreement(xdhuPublicParameters.getEphemeralPublicKey(), array, n);
        this.xAgreement.init(this.privParams.getStaticPrivateKey());
        this.xAgreement.calculateAgreement(xdhuPublicParameters.getStaticPublicKey(), array, n + this.xAgreement.getAgreementSize());
    }
}
