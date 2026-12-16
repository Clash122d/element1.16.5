// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cmp;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class PKIMessages extends ASN1Object
{
    private ASN1Sequence content;
    
    private PKIMessages(final ASN1Sequence content) {
        this.content = content;
    }
    
    public static PKIMessages getInstance(final Object o) {
        if (o instanceof PKIMessages) {
            return (PKIMessages)o;
        }
        if (o != null) {
            return new PKIMessages(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    public PKIMessages(final PKIMessage pkiMessage) {
        this.content = new DERSequence(pkiMessage);
    }
    
    public PKIMessages(final PKIMessage[] array) {
        this.content = new DERSequence(array);
    }
    
    public PKIMessage[] toPKIMessageArray() {
        final PKIMessage[] array = new PKIMessage[this.content.size()];
        for (int i = 0; i != array.length; ++i) {
            array[i] = PKIMessage.getInstance(this.content.getObjectAt(i));
        }
        return array;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        return this.content;
    }
}
