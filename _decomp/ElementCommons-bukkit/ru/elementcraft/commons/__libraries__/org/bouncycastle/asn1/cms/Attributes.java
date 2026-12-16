// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1TaggedObject;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DLSet;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Set;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class Attributes extends ASN1Object
{
    private ASN1Set attributes;
    
    private Attributes(final ASN1Set attributes) {
        this.attributes = attributes;
    }
    
    public Attributes(final ASN1EncodableVector asn1EncodableVector) {
        this.attributes = new DLSet(asn1EncodableVector);
    }
    
    public static Attributes getInstance(final Object o) {
        if (o instanceof Attributes) {
            return (Attributes)o;
        }
        if (o != null) {
            return new Attributes(ASN1Set.getInstance(o));
        }
        return null;
    }
    
    public static Attributes getInstance(final ASN1TaggedObject asn1TaggedObject, final boolean b) {
        return getInstance(ASN1Set.getInstance(asn1TaggedObject, b));
    }
    
    public Attribute[] getAttributes() {
        final Attribute[] array = new Attribute[this.attributes.size()];
        for (int i = 0; i != array.length; ++i) {
            array[i] = Attribute.getInstance(this.attributes.getObjectAt(i));
        }
        return array;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        return this.attributes;
    }
}
