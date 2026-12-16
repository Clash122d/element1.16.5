// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.security.cert.CertificateEncodingException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.BasicConstraints;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.Certificate;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.JcaJceHelper;

class X509CertificateInternal extends X509CertificateImpl
{
    private final byte[] encoding;
    
    X509CertificateInternal(final JcaJceHelper jcaJceHelper, final ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.Certificate certificate, final BasicConstraints basicConstraints, final boolean[] array, final String s, final byte[] array2, final byte[] encoding) {
        super(jcaJceHelper, certificate, basicConstraints, array, s, array2);
        this.encoding = encoding;
    }
    
    @Override
    public byte[] getEncoded() throws CertificateEncodingException {
        if (null == this.encoding) {
            throw new CertificateEncodingException();
        }
        return this.encoding;
    }
}
