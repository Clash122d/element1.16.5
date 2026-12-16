// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.its.asn1;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Integer;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class PsidGroupPermissions extends ASN1Object
{
    private final SubjectPermissions subjectPermissions;
    private final BigInteger minChainLength;
    private final BigInteger chainLengthRange;
    private final Object eeType;
    
    private PsidGroupPermissions(final ASN1Sequence asn1Sequence) {
        if (asn1Sequence.size() != 2) {
            throw new IllegalArgumentException("sequence not length 2");
        }
        this.subjectPermissions = SubjectPermissions.getInstance(asn1Sequence.getObjectAt(0));
        this.minChainLength = ASN1Integer.getInstance(asn1Sequence.getObjectAt(1)).getValue();
        this.chainLengthRange = ASN1Integer.getInstance(asn1Sequence.getObjectAt(2)).getValue();
        this.eeType = EndEntityType.getInstance(asn1Sequence.getObjectAt(3));
    }
    
    public static PsidGroupPermissions getInstance(final Object o) {
        if (o instanceof PsidGroupPermissions) {
            return (PsidGroupPermissions)o;
        }
        if (o != null) {
            return new PsidGroupPermissions(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        return null;
    }
}
