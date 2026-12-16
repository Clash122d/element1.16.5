// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cmp;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Integer;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class PollReqContent extends ASN1Object
{
    private ASN1Sequence content;
    
    private PollReqContent(final ASN1Sequence content) {
        this.content = content;
    }
    
    public static PollReqContent getInstance(final Object o) {
        if (o instanceof PollReqContent) {
            return (PollReqContent)o;
        }
        if (o != null) {
            return new PollReqContent(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    public PollReqContent(final ASN1Integer asn1Integer) {
        this(new DERSequence(new DERSequence(asn1Integer)));
    }
    
    public PollReqContent(final ASN1Integer[] array) {
        this(new DERSequence(intsToSequence(array)));
    }
    
    public PollReqContent(final BigInteger bigInteger) {
        this(new ASN1Integer(bigInteger));
    }
    
    public PollReqContent(final BigInteger[] array) {
        this(intsToASN1(array));
    }
    
    public ASN1Integer[][] getCertReqIds() {
        final ASN1Integer[][] array = new ASN1Integer[this.content.size()][];
        for (int i = 0; i != array.length; ++i) {
            array[i] = sequenceToASN1IntegerArray((ASN1Sequence)this.content.getObjectAt(i));
        }
        return array;
    }
    
    public BigInteger[] getCertReqIdValues() {
        final BigInteger[] array = new BigInteger[this.content.size()];
        for (int i = 0; i != array.length; ++i) {
            array[i] = ASN1Integer.getInstance(ASN1Sequence.getInstance(this.content.getObjectAt(i)).getObjectAt(0)).getValue();
        }
        return array;
    }
    
    private static ASN1Integer[] sequenceToASN1IntegerArray(final ASN1Sequence asn1Sequence) {
        final ASN1Integer[] array = new ASN1Integer[asn1Sequence.size()];
        for (int i = 0; i != array.length; ++i) {
            array[i] = ASN1Integer.getInstance(asn1Sequence.getObjectAt(i));
        }
        return array;
    }
    
    private static DERSequence[] intsToSequence(final ASN1Integer[] array) {
        final DERSequence[] array2 = new DERSequence[array.length];
        for (int i = 0; i != array2.length; ++i) {
            array2[i] = new DERSequence(array[i]);
        }
        return array2;
    }
    
    private static ASN1Integer[] intsToASN1(final BigInteger[] array) {
        final ASN1Integer[] array2 = new ASN1Integer[array.length];
        for (int i = 0; i != array2.length; ++i) {
            array2[i] = new ASN1Integer(array[i]);
        }
        return array2;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        return this.content;
    }
}
