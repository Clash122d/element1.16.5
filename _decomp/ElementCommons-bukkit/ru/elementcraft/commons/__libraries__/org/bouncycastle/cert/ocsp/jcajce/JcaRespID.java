// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.ocsp.jcajce;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.ocsp.OCSPException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.DigestCalculator;
import java.security.PublicKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x500.X500Name;
import javax.security.auth.x500.X500Principal;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.ocsp.RespID;

public class JcaRespID extends RespID
{
    public JcaRespID(final X500Principal x500Principal) {
        super(X500Name.getInstance(x500Principal.getEncoded()));
    }
    
    public JcaRespID(final PublicKey publicKey, final DigestCalculator digestCalculator) throws OCSPException {
        super(SubjectPublicKeyInfo.getInstance(publicKey.getEncoded()), digestCalculator);
    }
}
