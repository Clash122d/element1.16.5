// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.its.asn1;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class CircularRegion extends ASN1Object
{
    private CircularRegion(final ASN1Sequence asn1Sequence) {
    }
    
    public static CircularRegion getInstance(final Object o) {
        if (o instanceof CircularRegion) {
            return (CircularRegion)o;
        }
        if (o != null) {
            return new CircularRegion(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        return null;
    }
}
