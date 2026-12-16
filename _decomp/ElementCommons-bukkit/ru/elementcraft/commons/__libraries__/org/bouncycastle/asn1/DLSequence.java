// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1;

import java.io.IOException;

public class DLSequence extends ASN1Sequence
{
    private int bodyLength;
    
    public DLSequence() {
        this.bodyLength = -1;
    }
    
    public DLSequence(final ASN1Encodable asn1Encodable) {
        super(asn1Encodable);
        this.bodyLength = -1;
    }
    
    public DLSequence(final ASN1EncodableVector asn1EncodableVector) {
        super(asn1EncodableVector);
        this.bodyLength = -1;
    }
    
    public DLSequence(final ASN1Encodable[] array) {
        super(array);
        this.bodyLength = -1;
    }
    
    DLSequence(final ASN1Encodable[] array, final boolean b) {
        super(array, b);
        this.bodyLength = -1;
    }
    
    private int getBodyLength() throws IOException {
        if (this.bodyLength < 0) {
            final int length = this.elements.length;
            int bodyLength = 0;
            for (int i = 0; i < length; ++i) {
                bodyLength += this.elements[i].toASN1Primitive().toDLObject().encodedLength();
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
            asn1OutputStream.write(48);
        }
        final ASN1OutputStream dlSubStream = asn1OutputStream.getDLSubStream();
        final int length = this.elements.length;
        if (this.bodyLength >= 0 || length > 16) {
            asn1OutputStream.writeLength(this.getBodyLength());
            for (int i = 0; i < length; ++i) {
                dlSubStream.writePrimitive(this.elements[i].toASN1Primitive(), true);
            }
        }
        else {
            int bodyLength = 0;
            final ASN1Primitive[] array = new ASN1Primitive[length];
            for (int j = 0; j < length; ++j) {
                final ASN1Primitive dlObject = this.elements[j].toASN1Primitive().toDLObject();
                array[j] = dlObject;
                bodyLength += dlObject.encodedLength();
            }
            asn1OutputStream.writeLength(this.bodyLength = bodyLength);
            for (int k = 0; k < length; ++k) {
                dlSubStream.writePrimitive(array[k], true);
            }
        }
    }
    
    @Override
    ASN1Primitive toDLObject() {
        return this;
    }
}
