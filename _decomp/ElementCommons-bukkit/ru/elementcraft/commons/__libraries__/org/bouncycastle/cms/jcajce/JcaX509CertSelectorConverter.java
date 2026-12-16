// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.jcajce;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.SignerId;
import java.security.cert.X509CertSelector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.KeyTransRecipientId;

public class JcaX509CertSelectorConverter extends ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.selector.jcajce.JcaX509CertSelectorConverter
{
    public X509CertSelector getCertSelector(final KeyTransRecipientId keyTransRecipientId) {
        return this.doConversion(keyTransRecipientId.getIssuer(), keyTransRecipientId.getSerialNumber(), keyTransRecipientId.getSubjectKeyIdentifier());
    }
    
    public X509CertSelector getCertSelector(final SignerId signerId) {
        return this.doConversion(signerId.getIssuer(), signerId.getSerialNumber(), signerId.getSubjectKeyIdentifier());
    }
}
