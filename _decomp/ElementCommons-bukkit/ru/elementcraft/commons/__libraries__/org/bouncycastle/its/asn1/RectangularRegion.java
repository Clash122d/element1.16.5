// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.its.asn1;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class RectangularRegion extends ASN1Object
{
    private RectangularRegion(final ASN1Sequence asn1Sequence) {
    }
    
    public static RectangularRegion getInstance(final Object o) {
        if (o instanceof RectangularRegion) {
            return (RectangularRegion)o;
        }
        if (o != null) {
            return new RectangularRegion(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        return null;
    }
}
