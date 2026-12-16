// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.crmf;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Integer;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class CertRequest extends ASN1Object
{
    private ASN1Integer certReqId;
    private CertTemplate certTemplate;
    private Controls controls;
    
    private CertRequest(final ASN1Sequence asn1Sequence) {
        this.certReqId = new ASN1Integer(ASN1Integer.getInstance(asn1Sequence.getObjectAt(0)).getValue());
        this.certTemplate = CertTemplate.getInstance(asn1Sequence.getObjectAt(1));
        if (asn1Sequence.size() > 2) {
            this.controls = Controls.getInstance(asn1Sequence.getObjectAt(2));
        }
    }
    
    public static CertRequest getInstance(final Object o) {
        if (o instanceof CertRequest) {
            return (CertRequest)o;
        }
        if (o != null) {
            return new CertRequest(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    public CertRequest(final int n, final CertTemplate certTemplate, final Controls controls) {
        this(new ASN1Integer(n), certTemplate, controls);
    }
    
    public CertRequest(final ASN1Integer certReqId, final CertTemplate certTemplate, final Controls controls) {
        this.certReqId = certReqId;
        this.certTemplate = certTemplate;
        this.controls = controls;
    }
    
    public ASN1Integer getCertReqId() {
        return this.certReqId;
    }
    
    public CertTemplate getCertTemplate() {
        return this.certTemplate;
    }
    
    public Controls getControls() {
        return this.controls;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector(3);
        asn1EncodableVector.add(this.certReqId);
        asn1EncodableVector.add(this.certTemplate);
        if (this.controls != null) {
            asn1EncodableVector.add(this.controls);
        }
        return new DERSequence(asn1EncodableVector);
    }
}
