// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.cmp;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cmp.CertStatus;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.DefaultDigestAlgorithmIdentifierFinder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cmp.CertConfirmContent;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.DigestAlgorithmIdentifierFinder;

public class CertificateConfirmationContent
{
    private DigestAlgorithmIdentifierFinder digestAlgFinder;
    private CertConfirmContent content;
    
    public CertificateConfirmationContent(final CertConfirmContent certConfirmContent) {
        this(certConfirmContent, new DefaultDigestAlgorithmIdentifierFinder());
    }
    
    public CertificateConfirmationContent(final CertConfirmContent content, final DigestAlgorithmIdentifierFinder digestAlgFinder) {
        this.digestAlgFinder = digestAlgFinder;
        this.content = content;
    }
    
    public CertConfirmContent toASN1Structure() {
        return this.content;
    }
    
    public CertificateStatus[] getStatusMessages() {
        final CertStatus[] certStatusArray = this.content.toCertStatusArray();
        final CertificateStatus[] array = new CertificateStatus[certStatusArray.length];
        for (int i = 0; i != array.length; ++i) {
            array[i] = new CertificateStatus(this.digestAlgFinder, certStatusArray[i]);
        }
        return array;
    }
}
