// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class OtherKeyAttribute extends ASN1Object
{
    private ASN1ObjectIdentifier keyAttrId;
    private ASN1Encodable keyAttr;
    
    public static OtherKeyAttribute getInstance(final Object o) {
        if (o instanceof OtherKeyAttribute) {
            return (OtherKeyAttribute)o;
        }
        if (o != null) {
            return new OtherKeyAttribute(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    private OtherKeyAttribute(final ASN1Sequence asn1Sequence) {
        this.keyAttrId = (ASN1ObjectIdentifier)asn1Sequence.getObjectAt(0);
        this.keyAttr = asn1Sequence.getObjectAt(1);
    }
    
    public OtherKeyAttribute(final ASN1ObjectIdentifier keyAttrId, final ASN1Encodable keyAttr) {
        this.keyAttrId = keyAttrId;
        this.keyAttr = keyAttr;
    }
    
    public ASN1ObjectIdentifier getKeyAttrId() {
        return this.keyAttrId;
    }
    
    public ASN1Encodable getKeyAttr() {
        return this.keyAttr;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector(2);
        asn1EncodableVector.add(this.keyAttrId);
        asn1EncodableVector.add(this.keyAttr);
        return new DERSequence(asn1EncodableVector);
    }
}
