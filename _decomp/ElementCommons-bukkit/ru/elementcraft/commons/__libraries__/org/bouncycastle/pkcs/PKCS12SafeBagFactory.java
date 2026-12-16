// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pkcs;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.SafeBag;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSEncryptedData;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.InputDecryptorProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.ContentInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;

public class PKCS12SafeBagFactory
{
    private ASN1Sequence safeBagSeq;
    
    public PKCS12SafeBagFactory(final ContentInfo contentInfo) {
        if (contentInfo.getContentType().equals(PKCSObjectIdentifiers.encryptedData)) {
            throw new IllegalArgumentException("encryptedData requires constructor with decryptor.");
        }
        this.safeBagSeq = ASN1Sequence.getInstance(ASN1OctetString.getInstance(contentInfo.getContent()).getOctets());
    }
    
    public PKCS12SafeBagFactory(final ContentInfo contentInfo, final InputDecryptorProvider inputDecryptorProvider) throws PKCSException {
        if (contentInfo.getContentType().equals(PKCSObjectIdentifiers.encryptedData)) {
            final CMSEncryptedData cmsEncryptedData = new CMSEncryptedData(ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.ContentInfo.getInstance(contentInfo));
            try {
                this.safeBagSeq = ASN1Sequence.getInstance(cmsEncryptedData.getContent(inputDecryptorProvider));
            }
            catch (final CMSException ex) {
                throw new PKCSException("unable to extract data: " + ex.getMessage(), ex);
            }
            return;
        }
        throw new IllegalArgumentException("encryptedData requires constructor with decryptor.");
    }
    
    public PKCS12SafeBag[] getSafeBags() {
        final PKCS12SafeBag[] array = new PKCS12SafeBag[this.safeBagSeq.size()];
        for (int i = 0; i != this.safeBagSeq.size(); ++i) {
            array[i] = new PKCS12SafeBag(SafeBag.getInstance(this.safeBagSeq.getObjectAt(i)));
        }
        return array;
    }
}
