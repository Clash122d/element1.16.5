// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.dvcs;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.DVCSObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.ContentInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.SignedData;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSSignedData;

public class DVCSResponse extends DVCSMessage
{
    private ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.DVCSResponse asn1;
    
    public DVCSResponse(final CMSSignedData cmsSignedData) throws DVCSConstructionException {
        this(SignedData.getInstance(cmsSignedData.toASN1Structure().getContent()).getEncapContentInfo());
    }
    
    public DVCSResponse(final ContentInfo contentInfo) throws DVCSConstructionException {
        super(contentInfo);
        if (!DVCSObjectIdentifiers.id_ct_DVCSResponseData.equals(contentInfo.getContentType())) {
            throw new DVCSConstructionException("ContentInfo not a DVCS Response");
        }
        try {
            if (contentInfo.getContent().toASN1Primitive() instanceof ASN1Sequence) {
                this.asn1 = ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.DVCSResponse.getInstance(contentInfo.getContent());
            }
            else {
                this.asn1 = ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.DVCSResponse.getInstance(ASN1OctetString.getInstance(contentInfo.getContent()).getOctets());
            }
        }
        catch (final Exception ex) {
            throw new DVCSConstructionException("Unable to parse content: " + ex.getMessage(), ex);
        }
    }
    
    @Override
    public ASN1Encodable getContent() {
        return this.asn1;
    }
}
