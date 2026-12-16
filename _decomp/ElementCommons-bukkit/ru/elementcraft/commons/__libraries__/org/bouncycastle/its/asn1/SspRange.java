// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.its.asn1;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERNull;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Null;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class SspRange extends ASN1Object
{
    private final boolean isAll;
    private final SequenceOfOctetString opaque;
    private final BitmapSspRange bitmapSspRange;
    
    private SspRange() {
        this.isAll = true;
        this.opaque = null;
        this.bitmapSspRange = null;
    }
    
    private SspRange(final SequenceOfOctetString opaque) {
        this.isAll = false;
        if (opaque.size() != 2) {
            this.opaque = opaque;
            this.bitmapSspRange = null;
        }
        else {
            this.opaque = SequenceOfOctetString.getInstance(opaque);
            BitmapSspRange instance;
            try {
                instance = BitmapSspRange.getInstance(opaque);
            }
            catch (final IllegalArgumentException ex) {
                instance = null;
            }
            this.bitmapSspRange = instance;
        }
    }
    
    public SspRange(final BitmapSspRange bitmapSspRange) {
        this.isAll = false;
        this.bitmapSspRange = bitmapSspRange;
        this.opaque = null;
    }
    
    public static SspRange getInstance(final Object o) {
        if (o == null) {
            return null;
        }
        if (o instanceof SspRange) {
            return (SspRange)o;
        }
        if (o instanceof ASN1Null) {
            return new SspRange();
        }
        if (o instanceof ASN1Sequence) {
            return new SspRange(SequenceOfOctetString.getInstance(o));
        }
        if (o instanceof byte[]) {
            try {
                return getInstance(ASN1Primitive.fromByteArray((byte[])o));
            }
            catch (final IOException ex) {
                throw new IllegalArgumentException("unable to parse encoded general name");
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + o.getClass().getName());
    }
    
    public boolean isAll() {
        return this.isAll;
    }
    
    public boolean maybeOpaque() {
        return this.opaque != null;
    }
    
    public BitmapSspRange getBitmapSspRange() {
        return this.bitmapSspRange;
    }
    
    public SequenceOfOctetString getOpaque() {
        return this.opaque;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        if (this.isAll) {
            return DERNull.INSTANCE;
        }
        if (this.bitmapSspRange != null) {
            return this.bitmapSspRange.toASN1Primitive();
        }
        return this.opaque.toASN1Primitive();
    }
}
