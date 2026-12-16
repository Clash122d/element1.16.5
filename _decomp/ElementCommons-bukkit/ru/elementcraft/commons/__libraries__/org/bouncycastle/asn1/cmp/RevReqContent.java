// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cmp;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class RevReqContent extends ASN1Object
{
    private ASN1Sequence content;
    
    private RevReqContent(final ASN1Sequence content) {
        this.content = content;
    }
    
    public static RevReqContent getInstance(final Object o) {
        if (o instanceof RevReqContent) {
            return (RevReqContent)o;
        }
        if (o != null) {
            return new RevReqContent(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    public RevReqContent(final RevDetails revDetails) {
        this.content = new DERSequence(revDetails);
    }
    
    public RevReqContent(final RevDetails[] array) {
        this.content = new DERSequence(array);
    }
    
    public RevDetails[] toRevDetailsArray() {
        final RevDetails[] array = new RevDetails[this.content.size()];
        for (int i = 0; i != array.length; ++i) {
            array[i] = RevDetails.getInstance(this.content.getObjectAt(i));
        }
        return array;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        return this.content;
    }
}
