// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.its.asn1;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class SequenceOfRectangularRegion extends ASN1Object
{
    private final RectangularRegion[] sequence;
    
    private SequenceOfRectangularRegion(final ASN1Sequence asn1Sequence) {
        this.sequence = new RectangularRegion[asn1Sequence.size()];
        for (int i = 0; i != asn1Sequence.size(); ++i) {
            this.sequence[i] = RectangularRegion.getInstance(asn1Sequence.getObjectAt(i));
        }
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        return new DERSequence(this.sequence);
    }
}
