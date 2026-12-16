// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1TaggedObject;
import java.util.Enumeration;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class TimeStampTokenEvidence extends ASN1Object
{
    private TimeStampAndCRL[] timeStampAndCRLs;
    
    public TimeStampTokenEvidence(final TimeStampAndCRL[] array) {
        this.timeStampAndCRLs = this.copy(array);
    }
    
    public TimeStampTokenEvidence(final TimeStampAndCRL timeStampAndCRL) {
        (this.timeStampAndCRLs = new TimeStampAndCRL[1])[0] = timeStampAndCRL;
    }
    
    private TimeStampTokenEvidence(final ASN1Sequence asn1Sequence) {
        this.timeStampAndCRLs = new TimeStampAndCRL[asn1Sequence.size()];
        int n = 0;
        final Enumeration objects = asn1Sequence.getObjects();
        while (objects.hasMoreElements()) {
            this.timeStampAndCRLs[n++] = TimeStampAndCRL.getInstance(objects.nextElement());
        }
    }
    
    public static TimeStampTokenEvidence getInstance(final ASN1TaggedObject asn1TaggedObject, final boolean b) {
        return getInstance(ASN1Sequence.getInstance(asn1TaggedObject, b));
    }
    
    public static TimeStampTokenEvidence getInstance(final Object o) {
        if (o instanceof TimeStampTokenEvidence) {
            return (TimeStampTokenEvidence)o;
        }
        if (o != null) {
            return new TimeStampTokenEvidence(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    public TimeStampAndCRL[] toTimeStampAndCRLArray() {
        return this.copy(this.timeStampAndCRLs);
    }
    
    private TimeStampAndCRL[] copy(final TimeStampAndCRL[] array) {
        final TimeStampAndCRL[] array2 = new TimeStampAndCRL[array.length];
        System.arraycopy(array, 0, array2, 0, array2.length);
        return array2;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector(this.timeStampAndCRLs.length);
        for (int i = 0; i != this.timeStampAndCRLs.length; ++i) {
            asn1EncodableVector.add(this.timeStampAndCRLs[i]);
        }
        return new DERSequence(asn1EncodableVector);
    }
}
