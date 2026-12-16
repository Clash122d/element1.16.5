// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.its.asn1;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Enumerated;

public class HashAlgorithm
{
    public static final HashAlgorithm sha256;
    public static final HashAlgorithm sha384;
    private final ASN1Enumerated enumerated;
    
    protected HashAlgorithm(final int n) {
        this.enumerated = new ASN1Enumerated(n);
    }
    
    private HashAlgorithm(final ASN1Enumerated enumerated) {
        this.enumerated = enumerated;
    }
    
    public HashAlgorithm getInstance(final Object o) {
        if (o == null) {
            return null;
        }
        if (o instanceof HashAlgorithm) {
            return (HashAlgorithm)o;
        }
        return new HashAlgorithm(ASN1Enumerated.getInstance(o));
    }
    
    public ASN1Primitive toASN1Primitive() {
        return this.enumerated;
    }
    
    static {
        sha256 = new HashAlgorithm(0);
        sha384 = new HashAlgorithm(1);
    }
}
