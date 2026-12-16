// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

class DEROutputStream extends ASN1OutputStream
{
    DEROutputStream(final OutputStream outputStream) {
        super(outputStream);
    }
    
    @Override
    void writePrimitive(final ASN1Primitive asn1Primitive, final boolean b) throws IOException {
        asn1Primitive.toDERObject().encode(this, b);
    }
    
    @Override
    DEROutputStream getDERSubStream() {
        return this;
    }
    
    @Override
    ASN1OutputStream getDLSubStream() {
        return this;
    }
}
