// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.icao;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import java.util.Enumeration;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Integer;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class DataGroupHash extends ASN1Object
{
    ASN1Integer dataGroupNumber;
    ASN1OctetString dataGroupHashValue;
    
    public static DataGroupHash getInstance(final Object o) {
        if (o instanceof DataGroupHash) {
            return (DataGroupHash)o;
        }
        if (o != null) {
            return new DataGroupHash(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    private DataGroupHash(final ASN1Sequence asn1Sequence) {
        final Enumeration objects = asn1Sequence.getObjects();
        this.dataGroupNumber = ASN1Integer.getInstance(objects.nextElement());
        this.dataGroupHashValue = ASN1OctetString.getInstance(objects.nextElement());
    }
    
    public DataGroupHash(final int n, final ASN1OctetString dataGroupHashValue) {
        this.dataGroupNumber = new ASN1Integer(n);
        this.dataGroupHashValue = dataGroupHashValue;
    }
    
    public int getDataGroupNumber() {
        return this.dataGroupNumber.intValueExact();
    }
    
    public ASN1OctetString getDataGroupHashValue() {
        return this.dataGroupHashValue;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector(2);
        asn1EncodableVector.add(this.dataGroupNumber);
        asn1EncodableVector.add(this.dataGroupHashValue);
        return new DERSequence(asn1EncodableVector);
    }
}
