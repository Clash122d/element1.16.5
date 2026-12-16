// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.its.asn1;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DEROctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class SequenceOfOctetString extends ASN1Object
{
    private byte[][] octetStrings;
    
    private SequenceOfOctetString(final ASN1Sequence asn1Sequence) {
        this.octetStrings = toByteArrays(asn1Sequence);
    }
    
    public static SequenceOfOctetString getInstance(final Object o) {
        if (o instanceof SequenceOfOctetString) {
            return (SequenceOfOctetString)o;
        }
        if (o != null) {
            return new SequenceOfOctetString(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    public int size() {
        return this.octetStrings.length;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector();
        for (int i = 0; i != this.octetStrings.length; ++i) {
            asn1EncodableVector.add(new DEROctetString(Arrays.clone(this.octetStrings[i])));
        }
        return new DERSequence(asn1EncodableVector);
    }
    
    static byte[][] toByteArrays(final ASN1Sequence asn1Sequence) {
        final byte[][] array = new byte[asn1Sequence.size()][];
        for (int i = 0; i != asn1Sequence.size(); ++i) {
            array[i] = ASN1OctetString.getInstance(asn1Sequence.getObjectAt(i)).getOctets();
        }
        return array;
    }
}
