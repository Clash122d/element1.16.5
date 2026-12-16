// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ocsp;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERTaggedObject;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1TaggedObject;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class OCSPResponse extends ASN1Object
{
    OCSPResponseStatus responseStatus;
    ResponseBytes responseBytes;
    
    public OCSPResponse(final OCSPResponseStatus responseStatus, final ResponseBytes responseBytes) {
        this.responseStatus = responseStatus;
        this.responseBytes = responseBytes;
    }
    
    private OCSPResponse(final ASN1Sequence asn1Sequence) {
        this.responseStatus = OCSPResponseStatus.getInstance(asn1Sequence.getObjectAt(0));
        if (asn1Sequence.size() == 2) {
            this.responseBytes = ResponseBytes.getInstance((ASN1TaggedObject)asn1Sequence.getObjectAt(1), true);
        }
    }
    
    public static OCSPResponse getInstance(final ASN1TaggedObject asn1TaggedObject, final boolean b) {
        return getInstance(ASN1Sequence.getInstance(asn1TaggedObject, b));
    }
    
    public static OCSPResponse getInstance(final Object o) {
        if (o instanceof OCSPResponse) {
            return (OCSPResponse)o;
        }
        if (o != null) {
            return new OCSPResponse(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    public OCSPResponseStatus getResponseStatus() {
        return this.responseStatus;
    }
    
    public ResponseBytes getResponseBytes() {
        return this.responseBytes;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector(2);
        asn1EncodableVector.add(this.responseStatus);
        if (this.responseBytes != null) {
            asn1EncodableVector.add(new DERTaggedObject(true, 0, this.responseBytes));
        }
        return new DERSequence(asn1EncodableVector);
    }
}
