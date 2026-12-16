// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.lms;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.MessageSigner;

public class LMSSigner implements MessageSigner
{
    private LMSPrivateKeyParameters privKey;
    private LMSPublicKeyParameters pubKey;
    
    public void init(final boolean b, final CipherParameters cipherParameters) {
        if (b) {
            this.privKey = (LMSPrivateKeyParameters)cipherParameters;
        }
        else {
            this.pubKey = (LMSPublicKeyParameters)cipherParameters;
        }
    }
    
    public byte[] generateSignature(final byte[] array) {
        try {
            return LMS.generateSign(this.privKey, array).getEncoded();
        }
        catch (final IOException ex) {
            throw new IllegalStateException("unable to encode signature: " + ex.getMessage());
        }
    }
    
    public boolean verifySignature(final byte[] array, final byte[] array2) {
        try {
            return LMS.verifySignature(this.pubKey, LMSSignature.getInstance(array2), array);
        }
        catch (final IOException ex) {
            throw new IllegalStateException("unable to decode signature: " + ex.getMessage());
        }
    }
}
