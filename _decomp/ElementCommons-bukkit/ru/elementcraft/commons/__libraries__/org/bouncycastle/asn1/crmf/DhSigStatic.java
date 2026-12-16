// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.crmf;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DEROctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.IssuerAndSerialNumber;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class DhSigStatic extends ASN1Object
{
    private final IssuerAndSerialNumber issuerAndSerial;
    private final ASN1OctetString hashValue;
    
    public DhSigStatic(final byte[] array) {
        this(null, array);
    }
    
    public DhSigStatic(final IssuerAndSerialNumber issuerAndSerial, final byte[] array) {
        this.issuerAndSerial = issuerAndSerial;
        this.hashValue = new DEROctetString(Arrays.clone(array));
    }
    
    public static DhSigStatic getInstance(final Object o) {
        if (o instanceof DhSigStatic) {
            return (DhSigStatic)o;
        }
        if (o != null) {
            return new DhSigStatic(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    private DhSigStatic(final ASN1Sequence asn1Sequence) {
        if (asn1Sequence.size() == 1) {
            this.issuerAndSerial = null;
            this.hashValue = ASN1OctetString.getInstance(asn1Sequence.getObjectAt(0));
        }
        else {
            if (asn1Sequence.size() != 2) {
                throw new IllegalArgumentException("sequence wrong length for DhSigStatic");
            }
            this.issuerAndSerial = IssuerAndSerialNumber.getInstance(asn1Sequence.getObjectAt(0));
            this.hashValue = ASN1OctetString.getInstance(asn1Sequence.getObjectAt(1));
        }
    }
    
    public IssuerAndSerialNumber getIssuerAndSerial() {
        return this.issuerAndSerial;
    }
    
    public byte[] getHashValue() {
        return Arrays.clone(this.hashValue.getOctets());
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector(2);
        if (this.issuerAndSerial != null) {
            asn1EncodableVector.add(this.issuerAndSerial);
        }
        asn1EncodableVector.add(this.hashValue);
        return new DERSequence(asn1EncodableVector);
    }
}
