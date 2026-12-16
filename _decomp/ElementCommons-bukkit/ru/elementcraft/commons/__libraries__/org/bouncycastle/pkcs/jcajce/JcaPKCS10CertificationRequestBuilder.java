// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pkcs.jcajce;

import javax.security.auth.x500.X500Principal;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import java.security.PublicKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x500.X500Name;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pkcs.PKCS10CertificationRequestBuilder;

public class JcaPKCS10CertificationRequestBuilder extends PKCS10CertificationRequestBuilder
{
    public JcaPKCS10CertificationRequestBuilder(final X500Name x500Name, final PublicKey publicKey) {
        super(x500Name, SubjectPublicKeyInfo.getInstance(publicKey.getEncoded()));
    }
    
    public JcaPKCS10CertificationRequestBuilder(final X500Principal x500Principal, final PublicKey publicKey) {
        super(X500Name.getInstance(x500Principal.getEncoded()), SubjectPublicKeyInfo.getInstance(publicKey.getEncoded()));
    }
}
