// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.ocsp.jcajce;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.ocsp.OCSPException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.DigestCalculator;
import java.security.PublicKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.ocsp.RespID;
import javax.security.auth.x500.X500Principal;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.ocsp.BasicOCSPRespBuilder;

public class JcaBasicOCSPRespBuilder extends BasicOCSPRespBuilder
{
    public JcaBasicOCSPRespBuilder(final X500Principal x500Principal) {
        super(new JcaRespID(x500Principal));
    }
    
    public JcaBasicOCSPRespBuilder(final PublicKey publicKey, final DigestCalculator digestCalculator) throws OCSPException {
        super(SubjectPublicKeyInfo.getInstance(publicKey.getEncoded()), digestCalculator);
    }
}
