// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pkcs.bc;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.pkcs.PKCSException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.util.PublicKeyFactory;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.CertificationRequest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pkcs.PKCS10CertificationRequest;

public class BcPKCS10CertificationRequest extends PKCS10CertificationRequest
{
    public BcPKCS10CertificationRequest(final CertificationRequest certificationRequest) {
        super(certificationRequest);
    }
    
    public BcPKCS10CertificationRequest(final byte[] array) throws IOException {
        super(array);
    }
    
    public BcPKCS10CertificationRequest(final PKCS10CertificationRequest pkcs10CertificationRequest) {
        super(pkcs10CertificationRequest.toASN1Structure());
    }
    
    public AsymmetricKeyParameter getPublicKey() throws PKCSException {
        try {
            return PublicKeyFactory.createKey(this.getSubjectPublicKeyInfo());
        }
        catch (final IOException ex) {
            throw new PKCSException("error extracting key encoding: " + ex.getMessage(), ex);
        }
    }
}
