// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DEROctetString;
import java.util.Enumeration;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class EncryptedPrivateKeyInfo extends ASN1Object
{
    private AlgorithmIdentifier algId;
    private ASN1OctetString data;
    
    private EncryptedPrivateKeyInfo(final ASN1Sequence asn1Sequence) {
        final Enumeration objects = asn1Sequence.getObjects();
        this.algId = AlgorithmIdentifier.getInstance(objects.nextElement());
        this.data = ASN1OctetString.getInstance(objects.nextElement());
    }
    
    public EncryptedPrivateKeyInfo(final AlgorithmIdentifier algId, final byte[] array) {
        this.algId = algId;
        this.data = new DEROctetString(array);
    }
    
    public static EncryptedPrivateKeyInfo getInstance(final Object o) {
        if (o instanceof EncryptedPrivateKeyInfo) {
            return (EncryptedPrivateKeyInfo)o;
        }
        if (o != null) {
            return new EncryptedPrivateKeyInfo(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    public AlgorithmIdentifier getEncryptionAlgorithm() {
        return this.algId;
    }
    
    public byte[] getEncryptedData() {
        return this.data.getOctets();
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector(2);
        asn1EncodableVector.add(this.algId);
        asn1EncodableVector.add(this.data);
        return new DERSequence(asn1EncodableVector);
    }
}
