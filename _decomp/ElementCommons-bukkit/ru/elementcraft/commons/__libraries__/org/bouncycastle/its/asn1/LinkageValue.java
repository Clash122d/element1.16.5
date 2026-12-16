// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.its.asn1;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DEROctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class LinkageValue extends ASN1Object
{
    private final byte[] value;
    
    private LinkageValue(final ASN1OctetString asn1OctetString) {
        this.value = Arrays.clone(Utils.octetStringFixed(asn1OctetString.getOctets(), 9));
    }
    
    public static LinkageValue getInstance(final Object o) {
        if (o instanceof LinkageValue) {
            return (LinkageValue)o;
        }
        if (o != null) {
            return new LinkageValue(ASN1OctetString.getInstance(o));
        }
        return null;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        return new DEROctetString(Arrays.clone(this.value));
    }
}
