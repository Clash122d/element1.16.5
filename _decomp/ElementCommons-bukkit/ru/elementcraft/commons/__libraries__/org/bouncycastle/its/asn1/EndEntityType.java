// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.its.asn1;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERBitString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1BitString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class EndEntityType extends ASN1Object
{
    public static final int app = 128;
    public static final int enrol = 64;
    private final ASN1BitString type;
    
    public EndEntityType(final int n) {
        if (n != 128 && n != 64) {
            throw new IllegalArgumentException("value out of range");
        }
        this.type = new DERBitString(n);
    }
    
    private EndEntityType(final DERBitString type) {
        this.type = type;
    }
    
    public static EndEntityType getInstance(final Object o) {
        if (o instanceof EndEntityType) {
            return (EndEntityType)o;
        }
        if (o != null) {
            return new EndEntityType(DERBitString.getInstance(o));
        }
        return null;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        return this.type;
    }
}
