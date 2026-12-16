// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1;

import java.util.Enumeration;
import java.io.IOException;
import java.io.OutputStream;

public class ASN1OutputStream
{
    private OutputStream os;
    
    public static ASN1OutputStream create(final OutputStream outputStream) {
        return new ASN1OutputStream(outputStream);
    }
    
    public static ASN1OutputStream create(final OutputStream outputStream, final String s) {
        if (s.equals("DER")) {
            return new DEROutputStream(outputStream);
        }
        if (s.equals("DL")) {
            return new DLOutputStream(outputStream);
        }
        return new ASN1OutputStream(outputStream);
    }
    
    @Deprecated
    public ASN1OutputStream(final OutputStream os) {
        this.os = os;
    }
    
    final void writeLength(final int n) throws IOException {
        if (n > 127) {
            int n2 = 1;
            int n3 = n;
            while ((n3 >>>= 8) != 0) {
                ++n2;
            }
            this.write((byte)(n2 | 0x80));
            for (int i = (n2 - 1) * 8; i >= 0; i -= 8) {
                this.write((byte)(n >> i));
            }
        }
        else {
            this.write((byte)n);
        }
    }
    
    final void write(final int n) throws IOException {
        this.os.write(n);
    }
    
    final void write(final byte[] b, final int off, final int len) throws IOException {
        this.os.write(b, off, len);
    }
    
    final void writeElements(final ASN1Encodable[] array) throws IOException {
        for (int length = array.length, i = 0; i < length; ++i) {
            this.writePrimitive(array[i].toASN1Primitive(), true);
        }
    }
    
    final void writeElements(final Enumeration enumeration) throws IOException {
        while (enumeration.hasMoreElements()) {
            this.writePrimitive(enumeration.nextElement().toASN1Primitive(), true);
        }
    }
    
    final void writeEncoded(final boolean b, final int n, final byte b2) throws IOException {
        if (b) {
            this.write(n);
        }
        this.writeLength(1);
        this.write(b2);
    }
    
    final void writeEncoded(final boolean b, final int n, final byte[] array) throws IOException {
        if (b) {
            this.write(n);
        }
        this.writeLength(array.length);
        this.write(array, 0, array.length);
    }
    
    final void writeEncoded(final boolean b, final int n, final byte[] array, final int n2, final int n3) throws IOException {
        if (b) {
            this.write(n);
        }
        this.writeLength(n3);
        this.write(array, n2, n3);
    }
    
    final void writeEncoded(final boolean b, final int n, final byte b2, final byte[] array) throws IOException {
        if (b) {
            this.write(n);
        }
        this.writeLength(1 + array.length);
        this.write(b2);
        this.write(array, 0, array.length);
    }
    
    final void writeEncoded(final boolean b, final int n, final byte b2, final byte[] array, final int n2, final int n3, final byte b3) throws IOException {
        if (b) {
            this.write(n);
        }
        this.writeLength(2 + n3);
        this.write(b2);
        this.write(array, n2, n3);
        this.write(b3);
    }
    
    final void writeEncoded(final boolean b, final int n, final int n2, final byte[] array) throws IOException {
        this.writeTag(b, n, n2);
        this.writeLength(array.length);
        this.write(array, 0, array.length);
    }
    
    final void writeEncodedIndef(final boolean b, final int n, final int n2, final byte[] array) throws IOException {
        this.writeTag(b, n, n2);
        this.write(128);
        this.write(array, 0, array.length);
        this.write(0);
        this.write(0);
    }
    
    final void writeEncodedIndef(final boolean b, final int n, final ASN1Encodable[] array) throws IOException {
        if (b) {
            this.write(n);
        }
        this.write(128);
        this.writeElements(array);
        this.write(0);
        this.write(0);
    }
    
    final void writeEncodedIndef(final boolean b, final int n, final Enumeration enumeration) throws IOException {
        if (b) {
            this.write(n);
        }
        this.write(128);
        this.writeElements(enumeration);
        this.write(0);
        this.write(0);
    }
    
    final void writeTag(final boolean b, final int n, int i) throws IOException {
        if (!b) {
            return;
        }
        if (i < 31) {
            this.write(n | i);
        }
        else {
            this.write(n | 0x1F);
            if (i < 128) {
                this.write(i);
            }
            else {
                final byte[] array = new byte[5];
                int length = array.length;
                array[--length] = (byte)(i & 0x7F);
                do {
                    i >>= 7;
                    array[--length] = (byte)((i & 0x7F) | 0x80);
                } while (i > 127);
                this.write(array, length, array.length - length);
            }
        }
    }
    
    public void writeObject(final ASN1Encodable asn1Encodable) throws IOException {
        if (null == asn1Encodable) {
            throw new IOException("null object detected");
        }
        this.writePrimitive(asn1Encodable.toASN1Primitive(), true);
        this.flushInternal();
    }
    
    public void writeObject(final ASN1Primitive asn1Primitive) throws IOException {
        if (null == asn1Primitive) {
            throw new IOException("null object detected");
        }
        this.writePrimitive(asn1Primitive, true);
        this.flushInternal();
    }
    
    void writePrimitive(final ASN1Primitive asn1Primitive, final boolean b) throws IOException {
        asn1Primitive.encode(this, b);
    }
    
    public void close() throws IOException {
        this.os.close();
    }
    
    public void flush() throws IOException {
        this.os.flush();
    }
    
    void flushInternal() throws IOException {
    }
    
    DEROutputStream getDERSubStream() {
        return new DEROutputStream(this.os);
    }
    
    ASN1OutputStream getDLSubStream() {
        return new DLOutputStream(this.os);
    }
}
