// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ua;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DEROctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECPoint;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class DSTU4145PublicKey extends ASN1Object
{
    private ASN1OctetString pubKey;
    
    public DSTU4145PublicKey(final ECPoint ecPoint) {
        this.pubKey = new DEROctetString(DSTU4145PointEncoder.encodePoint(ecPoint));
    }
    
    private DSTU4145PublicKey(final ASN1OctetString pubKey) {
        this.pubKey = pubKey;
    }
    
    public static DSTU4145PublicKey getInstance(final Object o) {
        if (o instanceof DSTU4145PublicKey) {
            return (DSTU4145PublicKey)o;
        }
        if (o != null) {
            return new DSTU4145PublicKey(ASN1OctetString.getInstance(o));
        }
        return null;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        return this.pubKey;
    }
}
