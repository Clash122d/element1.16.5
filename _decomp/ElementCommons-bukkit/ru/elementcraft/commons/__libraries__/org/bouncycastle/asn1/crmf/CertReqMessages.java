// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.crmf;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class CertReqMessages extends ASN1Object
{
    private ASN1Sequence content;
    
    private CertReqMessages(final ASN1Sequence content) {
        this.content = content;
    }
    
    public static CertReqMessages getInstance(final Object o) {
        if (o instanceof CertReqMessages) {
            return (CertReqMessages)o;
        }
        if (o != null) {
            return new CertReqMessages(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    public CertReqMessages(final CertReqMsg certReqMsg) {
        this.content = new DERSequence(certReqMsg);
    }
    
    public CertReqMessages(final CertReqMsg[] array) {
        this.content = new DERSequence(array);
    }
    
    public CertReqMsg[] toCertReqMsgArray() {
        final CertReqMsg[] array = new CertReqMsg[this.content.size()];
        for (int i = 0; i != array.length; ++i) {
            array[i] = CertReqMsg.getInstance(this.content.getObjectAt(i));
        }
        return array;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        return this.content;
    }
}
