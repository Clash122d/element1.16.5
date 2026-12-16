// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1;

import java.io.IOException;

public class BERSequence extends ASN1Sequence
{
    public BERSequence() {
    }
    
    public BERSequence(final ASN1Encodable asn1Encodable) {
        super(asn1Encodable);
    }
    
    public BERSequence(final ASN1EncodableVector asn1EncodableVector) {
        super(asn1EncodableVector);
    }
    
    public BERSequence(final ASN1Encodable[] array) {
        super(array);
    }
    
    @Override
    int encodedLength() throws IOException {
        final int length = this.elements.length;
        int n = 0;
        for (int i = 0; i < length; ++i) {
            n += this.elements[i].toASN1Primitive().encodedLength();
        }
        return 2 + n + 2;
    }
    
    @Override
    void encode(final ASN1OutputStream asn1OutputStream, final boolean b) throws IOException {
        asn1OutputStream.writeEncodedIndef(b, 48, this.elements);
    }
}
