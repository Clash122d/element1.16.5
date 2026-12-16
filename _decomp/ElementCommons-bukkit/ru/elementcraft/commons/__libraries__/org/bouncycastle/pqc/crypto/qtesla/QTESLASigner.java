// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.qtesla;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CryptoServicesRegistrar;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ParametersWithRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.MessageSigner;

public class QTESLASigner implements MessageSigner
{
    private QTESLAPublicKeyParameters publicKey;
    private QTESLAPrivateKeyParameters privateKey;
    private SecureRandom secureRandom;
    
    public void init(final boolean b, final CipherParameters cipherParameters) {
        if (b) {
            if (cipherParameters instanceof ParametersWithRandom) {
                this.secureRandom = ((ParametersWithRandom)cipherParameters).getRandom();
                this.privateKey = (QTESLAPrivateKeyParameters)((ParametersWithRandom)cipherParameters).getParameters();
            }
            else {
                this.secureRandom = CryptoServicesRegistrar.getSecureRandom();
                this.privateKey = (QTESLAPrivateKeyParameters)cipherParameters;
            }
            this.publicKey = null;
            QTESLASecurityCategory.validate(this.privateKey.getSecurityCategory());
        }
        else {
            this.privateKey = null;
            this.publicKey = (QTESLAPublicKeyParameters)cipherParameters;
            QTESLASecurityCategory.validate(this.publicKey.getSecurityCategory());
        }
    }
    
    public byte[] generateSignature(final byte[] array) {
        final byte[] array2 = new byte[QTESLASecurityCategory.getSignatureSize(this.privateKey.getSecurityCategory())];
        switch (this.privateKey.getSecurityCategory()) {
            case 5: {
                QTesla1p.generateSignature(array2, array, 0, array.length, this.privateKey.getSecret(), this.secureRandom);
                break;
            }
            case 6: {
                QTesla3p.generateSignature(array2, array, 0, array.length, this.privateKey.getSecret(), this.secureRandom);
                break;
            }
            default: {
                throw new IllegalArgumentException("unknown security category: " + this.privateKey.getSecurityCategory());
            }
        }
        return array2;
    }
    
    public boolean verifySignature(final byte[] array, final byte[] array2) {
        int n = 0;
        switch (this.publicKey.getSecurityCategory()) {
            case 5: {
                n = QTesla1p.verifying(array, array2, 0, array2.length, this.publicKey.getPublicData());
                break;
            }
            case 6: {
                n = QTesla3p.verifying(array, array2, 0, array2.length, this.publicKey.getPublicData());
                break;
            }
            default: {
                throw new IllegalArgumentException("unknown security category: " + this.publicKey.getSecurityCategory());
            }
        }
        return n == 0;
    }
}
