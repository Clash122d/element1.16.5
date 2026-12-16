// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.its.asn1;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DEROctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class GroupLinkageValue extends ASN1Object
{
    private byte[] jValue;
    private byte[] value;
    
    private GroupLinkageValue(final ASN1Sequence asn1Sequence) {
        if (asn1Sequence.size() != 2) {
            throw new IllegalArgumentException("sequence not length 2");
        }
        this.jValue = Utils.octetStringFixed(ASN1OctetString.getInstance(asn1Sequence.getObjectAt(0)).getOctets(), 4);
        this.value = Utils.octetStringFixed(ASN1OctetString.getInstance(asn1Sequence.getObjectAt(1)).getOctets(), 9);
    }
    
    public static GroupLinkageValue getInstance(final Object o) {
        if (o instanceof GroupLinkageValue) {
            return (GroupLinkageValue)o;
        }
        if (o != null) {
            return new GroupLinkageValue(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    public byte[] getJValue() {
        return this.jValue;
    }
    
    public byte[] getValue() {
        return this.value;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector();
        asn1EncodableVector.add(new DEROctetString(this.jValue));
        asn1EncodableVector.add(new DEROctetString(this.value));
        return new DERSequence(asn1EncodableVector);
    }
}
