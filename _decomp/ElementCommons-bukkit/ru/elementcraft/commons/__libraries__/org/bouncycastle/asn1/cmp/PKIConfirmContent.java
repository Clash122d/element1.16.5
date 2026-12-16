// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cmp;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERNull;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Null;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class PKIConfirmContent extends ASN1Object
{
    private ASN1Null val;
    
    private PKIConfirmContent(final ASN1Null val) {
        this.val = val;
    }
    
    public static PKIConfirmContent getInstance(final Object o) {
        if (o == null || o instanceof PKIConfirmContent) {
            return (PKIConfirmContent)o;
        }
        if (o instanceof ASN1Null) {
            return new PKIConfirmContent((ASN1Null)o);
        }
        throw new IllegalArgumentException("Invalid object: " + o.getClass().getName());
    }
    
    public PKIConfirmContent() {
        this.val = DERNull.INSTANCE;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        return this.val;
    }
}
