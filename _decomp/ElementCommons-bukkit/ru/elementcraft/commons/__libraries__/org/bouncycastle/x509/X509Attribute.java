// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.x509;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Set;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSet;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.Attribute;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class X509Attribute extends ASN1Object
{
    Attribute attr;
    
    X509Attribute(final ASN1Encodable asn1Encodable) {
        this.attr = Attribute.getInstance(asn1Encodable);
    }
    
    public X509Attribute(final String s, final ASN1Encodable asn1Encodable) {
        this.attr = new Attribute(new ASN1ObjectIdentifier(s), new DERSet(asn1Encodable));
    }
    
    public X509Attribute(final String s, final ASN1EncodableVector asn1EncodableVector) {
        this.attr = new Attribute(new ASN1ObjectIdentifier(s), new DERSet(asn1EncodableVector));
    }
    
    public String getOID() {
        return this.attr.getAttrType().getId();
    }
    
    public ASN1Encodable[] getValues() {
        final ASN1Set attrValues = this.attr.getAttrValues();
        final ASN1Encodable[] array = new ASN1Encodable[attrValues.size()];
        for (int i = 0; i != attrValues.size(); ++i) {
            array[i] = attrValues.getObjectAt(i);
        }
        return array;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        return this.attr.toASN1Primitive();
    }
}
