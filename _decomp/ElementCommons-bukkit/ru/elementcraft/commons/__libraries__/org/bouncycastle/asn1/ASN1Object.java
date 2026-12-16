// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Encodable;

public abstract class ASN1Object implements ASN1Encodable, Encodable
{
    public void encodeTo(final OutputStream outputStream) throws IOException {
        ASN1OutputStream.create(outputStream).writeObject(this);
    }
    
    public void encodeTo(final OutputStream outputStream, final String s) throws IOException {
        ASN1OutputStream.create(outputStream, s).writeObject(this);
    }
    
    public byte[] getEncoded() throws IOException {
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.encodeTo(byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }
    
    public byte[] getEncoded(final String s) throws IOException {
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.encodeTo(byteArrayOutputStream, s);
        return byteArrayOutputStream.toByteArray();
    }
    
    @Override
    public int hashCode() {
        return this.toASN1Primitive().hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o || (o instanceof ASN1Encodable && this.toASN1Primitive().equals(((ASN1Encodable)o).toASN1Primitive()));
    }
    
    protected static boolean hasEncodedTagValue(final Object o, final int n) {
        return o instanceof byte[] && ((byte[])o)[0] == n;
    }
    
    public abstract ASN1Primitive toASN1Primitive();
}
