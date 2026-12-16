// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.misc;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DEROctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Integer;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class CAST5CBCParameters extends ASN1Object
{
    ASN1Integer keyLength;
    ASN1OctetString iv;
    
    public static CAST5CBCParameters getInstance(final Object o) {
        if (o instanceof CAST5CBCParameters) {
            return (CAST5CBCParameters)o;
        }
        if (o != null) {
            return new CAST5CBCParameters(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    public CAST5CBCParameters(final byte[] array, final int n) {
        this.iv = new DEROctetString(Arrays.clone(array));
        this.keyLength = new ASN1Integer(n);
    }
    
    private CAST5CBCParameters(final ASN1Sequence asn1Sequence) {
        this.iv = (ASN1OctetString)asn1Sequence.getObjectAt(0);
        this.keyLength = (ASN1Integer)asn1Sequence.getObjectAt(1);
    }
    
    public byte[] getIV() {
        return Arrays.clone(this.iv.getOctets());
    }
    
    public int getKeyLength() {
        return this.keyLength.intValueExact();
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector(2);
        asn1EncodableVector.add(this.iv);
        asn1EncodableVector.add(this.keyLength);
        return new DERSequence(asn1EncodableVector);
    }
}
