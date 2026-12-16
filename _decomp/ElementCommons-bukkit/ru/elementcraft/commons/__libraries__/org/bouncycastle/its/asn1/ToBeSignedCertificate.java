// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.its.asn1;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class ToBeSignedCertificate extends ASN1Object
{
    private ToBeSignedCertificate(final ASN1Sequence asn1Sequence) {
    }
    
    public static ToBeSignedCertificate getInstance(final Object o) {
        if (o instanceof ToBeSignedCertificate) {
            return (ToBeSignedCertificate)o;
        }
        if (o != null) {
            return new ToBeSignedCertificate(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        return null;
    }
}
