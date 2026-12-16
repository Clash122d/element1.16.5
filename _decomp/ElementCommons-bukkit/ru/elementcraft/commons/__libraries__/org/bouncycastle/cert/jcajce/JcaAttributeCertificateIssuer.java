// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.jcajce;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x500.X500Name;
import javax.security.auth.x500.X500Principal;
import java.security.cert.X509Certificate;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.AttributeCertificateIssuer;

public class JcaAttributeCertificateIssuer extends AttributeCertificateIssuer
{
    public JcaAttributeCertificateIssuer(final X509Certificate x509Certificate) {
        this(x509Certificate.getIssuerX500Principal());
    }
    
    public JcaAttributeCertificateIssuer(final X500Principal x500Principal) {
        super(X500Name.getInstance(x500Principal.getEncoded()));
    }
}
