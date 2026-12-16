// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.its.asn1;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class CertificateBase extends ASN1Object
{
    private CertificateType type;
    private byte[] version;
    
    protected CertificateBase(final ASN1Sequence asn1Sequence) {
    }
    
    public static CertificateBase getInstance(final Object o) {
        if (o instanceof ImplicitCertificate) {
            return (ImplicitCertificate)o;
        }
        if (o instanceof ExplicitCertificate) {
            return (ExplicitCertificate)o;
        }
        if (o == null) {
            return null;
        }
        final ASN1Sequence instance = ASN1Sequence.getInstance(o);
        if (instance.getObjectAt(1).equals(CertificateType.Implicit)) {
            return getInstance(instance);
        }
        if (instance.getObjectAt(1).equals(CertificateType.Explicit)) {
            return getInstance(instance);
        }
        throw new IllegalArgumentException("unknown certificate type");
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        return new DERSequence(new ASN1EncodableVector());
    }
}
