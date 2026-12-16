// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.dvcs;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.GeneralName;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.ServiceType;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.DVCSObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.ContentInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.SignedData;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSSignedData;

public class DVCSRequest extends DVCSMessage
{
    private ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.DVCSRequest asn1;
    private DVCSRequestInfo reqInfo;
    private DVCSRequestData data;
    
    public DVCSRequest(final CMSSignedData cmsSignedData) throws DVCSConstructionException {
        this(SignedData.getInstance(cmsSignedData.toASN1Structure().getContent()).getEncapContentInfo());
    }
    
    public DVCSRequest(final ContentInfo contentInfo) throws DVCSConstructionException {
        super(contentInfo);
        if (!DVCSObjectIdentifiers.id_ct_DVCSRequestData.equals(contentInfo.getContentType())) {
            throw new DVCSConstructionException("ContentInfo not a DVCS Request");
        }
        try {
            if (contentInfo.getContent().toASN1Primitive() instanceof ASN1Sequence) {
                this.asn1 = ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.DVCSRequest.getInstance(contentInfo.getContent());
            }
            else {
                this.asn1 = ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.DVCSRequest.getInstance(ASN1OctetString.getInstance(contentInfo.getContent()).getOctets());
            }
        }
        catch (final Exception ex) {
            throw new DVCSConstructionException("Unable to parse content: " + ex.getMessage(), ex);
        }
        this.reqInfo = new DVCSRequestInfo(this.asn1.getRequestInformation());
        final int serviceType = this.reqInfo.getServiceType();
        if (serviceType == ServiceType.CPD.getValue().intValue()) {
            this.data = new CPDRequestData(this.asn1.getData());
        }
        else if (serviceType == ServiceType.VSD.getValue().intValue()) {
            this.data = new VSDRequestData(this.asn1.getData());
        }
        else if (serviceType == ServiceType.VPKC.getValue().intValue()) {
            this.data = new VPKCRequestData(this.asn1.getData());
        }
        else {
            if (serviceType != ServiceType.CCPD.getValue().intValue()) {
                throw new DVCSConstructionException("Unknown service type: " + serviceType);
            }
            this.data = new CCPDRequestData(this.asn1.getData());
        }
    }
    
    @Override
    public ASN1Encodable getContent() {
        return this.asn1;
    }
    
    public DVCSRequestInfo getRequestInfo() {
        return this.reqInfo;
    }
    
    public DVCSRequestData getData() {
        return this.data;
    }
    
    public GeneralName getTransactionIdentifier() {
        return this.asn1.getTransactionIdentifier();
    }
}
