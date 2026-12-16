// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.esf;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class SigPolicyQualifiers extends ASN1Object
{
    ASN1Sequence qualifiers;
    
    public static SigPolicyQualifiers getInstance(final Object o) {
        if (o instanceof SigPolicyQualifiers) {
            return (SigPolicyQualifiers)o;
        }
        if (o instanceof ASN1Sequence) {
            return new SigPolicyQualifiers(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    private SigPolicyQualifiers(final ASN1Sequence qualifiers) {
        this.qualifiers = qualifiers;
    }
    
    public SigPolicyQualifiers(final SigPolicyQualifierInfo[] array) {
        this.qualifiers = new DERSequence(array);
    }
    
    public int size() {
        return this.qualifiers.size();
    }
    
    public SigPolicyQualifierInfo getInfoAt(final int n) {
        return SigPolicyQualifierInfo.getInstance(this.qualifiers.getObjectAt(n));
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        return this.qualifiers;
    }
}
