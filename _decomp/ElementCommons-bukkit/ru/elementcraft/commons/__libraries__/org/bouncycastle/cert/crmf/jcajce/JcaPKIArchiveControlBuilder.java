// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.crmf.jcajce;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import javax.security.auth.x500.X500Principal;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.GeneralName;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x500.X500Name;
import java.security.PrivateKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.crmf.PKIArchiveControlBuilder;

public class JcaPKIArchiveControlBuilder extends PKIArchiveControlBuilder
{
    public JcaPKIArchiveControlBuilder(final PrivateKey privateKey, final X500Name x500Name) {
        this(privateKey, new GeneralName(x500Name));
    }
    
    public JcaPKIArchiveControlBuilder(final PrivateKey privateKey, final X500Principal x500Principal) {
        this(privateKey, X500Name.getInstance(x500Principal.getEncoded()));
    }
    
    public JcaPKIArchiveControlBuilder(final PrivateKey privateKey, final GeneralName generalName) {
        super(PrivateKeyInfo.getInstance(privateKey.getEncoded()), generalName);
    }
}
