// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.crmf;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Integer;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class PKIPublicationInfo extends ASN1Object
{
    public static final ASN1Integer dontPublish;
    public static final ASN1Integer pleasePublish;
    private ASN1Integer action;
    private ASN1Sequence pubInfos;
    
    private PKIPublicationInfo(final ASN1Sequence asn1Sequence) {
        this.action = ASN1Integer.getInstance(asn1Sequence.getObjectAt(0));
        if (asn1Sequence.size() > 1) {
            this.pubInfos = ASN1Sequence.getInstance(asn1Sequence.getObjectAt(1));
        }
    }
    
    public static PKIPublicationInfo getInstance(final Object o) {
        if (o instanceof PKIPublicationInfo) {
            return (PKIPublicationInfo)o;
        }
        if (o != null) {
            return new PKIPublicationInfo(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    public PKIPublicationInfo(final BigInteger bigInteger) {
        this(new ASN1Integer(bigInteger));
    }
    
    public PKIPublicationInfo(final ASN1Integer action) {
        this.action = action;
    }
    
    public PKIPublicationInfo(final SinglePubInfo singlePubInfo) {
        this((singlePubInfo != null) ? new SinglePubInfo[] { singlePubInfo } : ((SinglePubInfo[])null));
    }
    
    public PKIPublicationInfo(final SinglePubInfo[] array) {
        this.action = PKIPublicationInfo.pleasePublish;
        if (array != null) {
            this.pubInfos = new DERSequence(array);
        }
        else {
            this.pubInfos = null;
        }
    }
    
    public ASN1Integer getAction() {
        return this.action;
    }
    
    public SinglePubInfo[] getPubInfos() {
        if (this.pubInfos == null) {
            return null;
        }
        final SinglePubInfo[] array = new SinglePubInfo[this.pubInfos.size()];
        for (int i = 0; i != array.length; ++i) {
            array[i] = SinglePubInfo.getInstance(this.pubInfos.getObjectAt(i));
        }
        return array;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector(2);
        asn1EncodableVector.add(this.action);
        if (this.pubInfos != null) {
            asn1EncodableVector.add(this.pubInfos);
        }
        return new DERSequence(asn1EncodableVector);
    }
    
    static {
        dontPublish = new ASN1Integer(0L);
        pleasePublish = new ASN1Integer(1L);
    }
}
