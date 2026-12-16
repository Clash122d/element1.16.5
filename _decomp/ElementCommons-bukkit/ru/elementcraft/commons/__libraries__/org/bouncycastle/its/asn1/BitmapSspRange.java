// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.its.asn1;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DEROctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class BitmapSspRange extends ASN1Object
{
    private final byte[] sspValue;
    private final byte[] sspBitmask;
    
    private BitmapSspRange(final ASN1Sequence asn1Sequence) {
        if (asn1Sequence.size() != 2) {
            throw new IllegalArgumentException("expected sequence with sspValue and sspBitmask");
        }
        this.sspValue = Utils.octetStringFixed(ASN1OctetString.getInstance(asn1Sequence.getObjectAt(0)).getOctets());
        this.sspBitmask = Utils.octetStringFixed(ASN1OctetString.getInstance(asn1Sequence.getObjectAt(1)).getOctets());
    }
    
    public static BitmapSspRange getInstance(final Object o) {
        if (o instanceof BitmapSspRange) {
            return (BitmapSspRange)o;
        }
        if (o != null) {
            return new BitmapSspRange(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    public byte[] getSspValue() {
        return Arrays.clone(this.sspValue);
    }
    
    public byte[] getSspBitmask() {
        return Arrays.clone(this.sspBitmask);
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector();
        asn1EncodableVector.add(new DEROctetString(this.sspValue));
        asn1EncodableVector.add(new DEROctetString(this.sspBitmask));
        return new DERSequence(asn1EncodableVector);
    }
}
