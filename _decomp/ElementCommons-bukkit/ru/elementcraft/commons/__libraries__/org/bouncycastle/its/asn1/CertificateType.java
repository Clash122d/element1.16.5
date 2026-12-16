// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.its.asn1;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Enumerated;

public class CertificateType
{
    public static final CertificateType Explicit;
    public static final CertificateType Implicit;
    private final ASN1Enumerated enumerated;
    
    protected CertificateType(final int n) {
        this.enumerated = new ASN1Enumerated(n);
    }
    
    private CertificateType(final ASN1Enumerated enumerated) {
        this.enumerated = enumerated;
    }
    
    public CertificateType getInstance(final Object o) {
        if (o == null) {
            return null;
        }
        if (o instanceof CertificateType) {
            return (CertificateType)o;
        }
        return new CertificateType(ASN1Enumerated.getInstance(o));
    }
    
    public ASN1Primitive toASN1Primitive() {
        return this.enumerated;
    }
    
    static {
        Explicit = new CertificateType(0);
        Implicit = new CertificateType(1);
    }
}
