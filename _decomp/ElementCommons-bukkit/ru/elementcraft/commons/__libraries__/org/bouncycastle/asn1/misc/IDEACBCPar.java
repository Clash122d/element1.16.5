// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.misc;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DEROctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class IDEACBCPar extends ASN1Object
{
    ASN1OctetString iv;
    
    public static IDEACBCPar getInstance(final Object o) {
        if (o instanceof IDEACBCPar) {
            return (IDEACBCPar)o;
        }
        if (o != null) {
            return new IDEACBCPar(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    public IDEACBCPar(final byte[] array) {
        this.iv = new DEROctetString(array);
    }
    
    private IDEACBCPar(final ASN1Sequence asn1Sequence) {
        if (asn1Sequence.size() == 1) {
            this.iv = (ASN1OctetString)asn1Sequence.getObjectAt(0);
        }
        else {
            this.iv = null;
        }
    }
    
    public byte[] getIV() {
        if (this.iv != null) {
            return Arrays.clone(this.iv.getOctets());
        }
        return null;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector(1);
        if (this.iv != null) {
            asn1EncodableVector.add(this.iv);
        }
        return new DERSequence(asn1EncodableVector);
    }
}
