// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.its.asn1;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Integer;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class Ieee1609Dot2Data extends ASN1Object
{
    private final BigInteger protcolVersion;
    private final Ieee1609Dot2Content content;
    
    private Ieee1609Dot2Data(final ASN1Sequence asn1Sequence) {
        if (asn1Sequence.size() != 2) {
            throw new IllegalArgumentException("sequence not length 2");
        }
        this.protcolVersion = ASN1Integer.getInstance(asn1Sequence.getObjectAt(0)).getValue();
        this.content = Ieee1609Dot2Content.getInstance(asn1Sequence.getObjectAt(1));
    }
    
    public static Ieee1609Dot2Data getInstance(final Object o) {
        if (o instanceof Ieee1609Dot2Data) {
            return (Ieee1609Dot2Data)o;
        }
        if (o != null) {
            return new Ieee1609Dot2Data(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        return new DERSequence(new ASN1EncodableVector());
    }
}
