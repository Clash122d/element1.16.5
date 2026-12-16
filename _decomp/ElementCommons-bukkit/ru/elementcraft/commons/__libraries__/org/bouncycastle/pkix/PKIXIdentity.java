// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pkix;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.SubjectKeyIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.KeyTransRecipientId;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.RecipientId;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.X509CertificateHolder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PrivateKeyInfo;

public class PKIXIdentity
{
    private final PrivateKeyInfo privateKeyInfo;
    private final X509CertificateHolder[] certificateHolders;
    
    public PKIXIdentity(final PrivateKeyInfo privateKeyInfo, final X509CertificateHolder[] array) {
        this.privateKeyInfo = privateKeyInfo;
        System.arraycopy(array, 0, this.certificateHolders = new X509CertificateHolder[array.length], 0, array.length);
    }
    
    public PKIXIdentity(final PrivateKeyInfo privateKeyInfo, final X509CertificateHolder x509CertificateHolder) {
        this(privateKeyInfo, new X509CertificateHolder[] { x509CertificateHolder });
    }
    
    public PrivateKeyInfo getPrivateKeyInfo() {
        return this.privateKeyInfo;
    }
    
    public X509CertificateHolder getCertificate() {
        return this.certificateHolders[0];
    }
    
    public X509CertificateHolder[] getCertificateChain() {
        final X509CertificateHolder[] array = new X509CertificateHolder[this.certificateHolders.length];
        System.arraycopy(this.certificateHolders, 0, array, 0, array.length);
        return array;
    }
    
    public RecipientId getRecipientId() {
        return new KeyTransRecipientId(this.certificateHolders[0].getIssuer(), this.certificateHolders[0].getSerialNumber(), this.getSubjectKeyIdentifier());
    }
    
    private byte[] getSubjectKeyIdentifier() {
        final SubjectKeyIdentifier fromExtensions = SubjectKeyIdentifier.fromExtensions(this.certificateHolders[0].getExtensions());
        if (fromExtensions == null) {
            return null;
        }
        return fromExtensions.getKeyIdentifier();
    }
}
