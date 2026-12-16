// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.bc;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERTaggedObject;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1TaggedObject;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.Certificate;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERBitString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1BitString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class SignatureCheck extends ASN1Object
{
    private final AlgorithmIdentifier signatureAlgorithm;
    private final ASN1Sequence certificates;
    private final ASN1BitString signatureValue;
    
    public SignatureCheck(final AlgorithmIdentifier signatureAlgorithm, final byte[] array) {
        this.signatureAlgorithm = signatureAlgorithm;
        this.certificates = null;
        this.signatureValue = new DERBitString(Arrays.clone(array));
    }
    
    public SignatureCheck(final AlgorithmIdentifier signatureAlgorithm, final Certificate[] array, final byte[] array2) {
        this.signatureAlgorithm = signatureAlgorithm;
        this.certificates = new DERSequence(array);
        this.signatureValue = new DERBitString(Arrays.clone(array2));
    }
    
    private SignatureCheck(final ASN1Sequence asn1Sequence) {
        this.signatureAlgorithm = AlgorithmIdentifier.getInstance(asn1Sequence.getObjectAt(0));
        int n = 1;
        if (asn1Sequence.getObjectAt(1) instanceof ASN1TaggedObject) {
            this.certificates = ASN1Sequence.getInstance(ASN1TaggedObject.getInstance(asn1Sequence.getObjectAt(n++)).getObject());
        }
        else {
            this.certificates = null;
        }
        this.signatureValue = DERBitString.getInstance(asn1Sequence.getObjectAt(n));
    }
    
    public static SignatureCheck getInstance(final Object o) {
        if (o instanceof SignatureCheck) {
            return (SignatureCheck)o;
        }
        if (o != null) {
            return new SignatureCheck(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    public ASN1BitString getSignature() {
        return new DERBitString(this.signatureValue.getBytes(), this.signatureValue.getPadBits());
    }
    
    public AlgorithmIdentifier getSignatureAlgorithm() {
        return this.signatureAlgorithm;
    }
    
    public Certificate[] getCertificates() {
        if (this.certificates == null) {
            return null;
        }
        final Certificate[] array = new Certificate[this.certificates.size()];
        for (int i = 0; i != array.length; ++i) {
            array[i] = Certificate.getInstance(this.certificates.getObjectAt(i));
        }
        return array;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector(3);
        asn1EncodableVector.add(this.signatureAlgorithm);
        if (this.certificates != null) {
            asn1EncodableVector.add(new DERTaggedObject(0, this.certificates));
        }
        asn1EncodableVector.add(this.signatureValue);
        return new DERSequence(asn1EncodableVector);
    }
}
