// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1;

import java.io.IOException;

public class DERSet extends ASN1Set
{
    private int bodyLength;
    
    public static DERSet convert(final ASN1Set set) {
        return (DERSet)set.toDERObject();
    }
    
    public DERSet() {
        this.bodyLength = -1;
    }
    
    public DERSet(final ASN1Encodable asn1Encodable) {
        super(asn1Encodable);
        this.bodyLength = -1;
    }
    
    public DERSet(final ASN1EncodableVector asn1EncodableVector) {
        super(asn1EncodableVector, true);
        this.bodyLength = -1;
    }
    
    public DERSet(final ASN1Encodable[] array) {
        super(array, true);
        this.bodyLength = -1;
    }
    
    DERSet(final boolean b, final ASN1Encodable[] array) {
        super(checkSorted(b), array);
        this.bodyLength = -1;
    }
    
    private int getBodyLength() throws IOException {
        if (this.bodyLength < 0) {
            final int length = this.elements.length;
            int bodyLength = 0;
            for (int i = 0; i < length; ++i) {
                bodyLength += this.elements[i].toASN1Primitive().toDERObject().encodedLength();
            }
            this.bodyLength = bodyLength;
        }
        return this.bodyLength;
    }
    
    @Override
    int encodedLength() throws IOException {
        final int bodyLength = this.getBodyLength();
        return 1 + StreamUtil.calculateBodyLength(bodyLength) + bodyLength;
    }
    
    @Override
    void encode(final ASN1OutputStream asn1OutputStream, final boolean b) throws IOException {
        if (b) {
            asn1OutputStream.write(49);
        }
        final DEROutputStream derSubStream = asn1OutputStream.getDERSubStream();
        final int length = this.elements.length;
        if (this.bodyLength >= 0 || length > 16) {
            asn1OutputStream.writeLength(this.getBodyLength());
            for (int i = 0; i < length; ++i) {
                this.elements[i].toASN1Primitive().toDERObject().encode(derSubStream, true);
            }
        }
        else {
            int bodyLength = 0;
            final ASN1Primitive[] array = new ASN1Primitive[length];
            for (int j = 0; j < length; ++j) {
                final ASN1Primitive derObject = this.elements[j].toASN1Primitive().toDERObject();
                array[j] = derObject;
                bodyLength += derObject.encodedLength();
            }
            asn1OutputStream.writeLength(this.bodyLength = bodyLength);
            for (int k = 0; k < length; ++k) {
                array[k].encode(derSubStream, true);
            }
        }
    }
    
    @Override
    ASN1Primitive toDERObject() {
        return this.isSorted ? this : super.toDERObject();
    }
    
    @Override
    ASN1Primitive toDLObject() {
        return this;
    }
    
    private static boolean checkSorted(final boolean b) {
        if (!b) {
            throw new IllegalStateException("DERSet elements should always be in sorted order");
        }
        return b;
    }
}
