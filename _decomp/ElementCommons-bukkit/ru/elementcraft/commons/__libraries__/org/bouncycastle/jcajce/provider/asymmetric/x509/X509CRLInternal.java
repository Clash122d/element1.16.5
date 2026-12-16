// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.security.cert.CRLException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.CertificateList;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.JcaJceHelper;

class X509CRLInternal extends X509CRLImpl
{
    private final byte[] encoding;
    
    X509CRLInternal(final JcaJceHelper jcaJceHelper, final CertificateList list, final String s, final byte[] array, final boolean b, final byte[] encoding) {
        super(jcaJceHelper, list, s, array, b);
        this.encoding = encoding;
    }
    
    @Override
    public byte[] getEncoded() throws CRLException {
        if (null == this.encoding) {
            throw new CRLException();
        }
        return this.encoding;
    }
}
