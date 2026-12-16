// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1;

import java.util.NoSuchElementException;
import java.util.Enumeration;
import java.io.IOException;
import java.io.ByteArrayOutputStream;

public class BEROctetString extends ASN1OctetString
{
    private static final int DEFAULT_CHUNK_SIZE = 1000;
    private final int chunkSize;
    private final ASN1OctetString[] octs;
    
    private static byte[] toBytes(final ASN1OctetString[] array) {
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i = 0; i != array.length; ++i) {
            try {
                byteArrayOutputStream.write(array[i].getOctets());
            }
            catch (final IOException ex) {
                throw new IllegalArgumentException("exception converting octets " + ex.toString());
            }
        }
        return byteArrayOutputStream.toByteArray();
    }
    
    public BEROctetString(final byte[] array) {
        this(array, 1000);
    }
    
    public BEROctetString(final ASN1OctetString[] array) {
        this(array, 1000);
    }
    
    public BEROctetString(final byte[] array, final int n) {
        this(array, null, n);
    }
    
    public BEROctetString(final ASN1OctetString[] array, final int n) {
        this(toBytes(array), array, n);
    }
    
    private BEROctetString(final byte[] array, final ASN1OctetString[] octs, final int chunkSize) {
        super(array);
        this.octs = octs;
        this.chunkSize = chunkSize;
    }
    
    public Enumeration getObjects() {
        if (this.octs == null) {
            return new Enumeration() {
                int pos = 0;
                
                public boolean hasMoreElements() {
                    return this.pos < BEROctetString.this.string.length;
                }
                
                public Object nextElement() {
                    if (this.pos < BEROctetString.this.string.length) {
                        final int min = Math.min(BEROctetString.this.string.length - this.pos, BEROctetString.this.chunkSize);
                        final byte[] array = new byte[min];
                        System.arraycopy(BEROctetString.this.string, this.pos, array, 0, min);
                        this.pos += min;
                        return new DEROctetString(array);
                    }
                    throw new NoSuchElementException();
                }
            };
        }
        return new Enumeration() {
            int counter = 0;
            
            public boolean hasMoreElements() {
                return this.counter < BEROctetString.this.octs.length;
            }
            
            public Object nextElement() {
                if (this.counter < BEROctetString.this.octs.length) {
                    return BEROctetString.this.octs[this.counter++];
                }
                throw new NoSuchElementException();
            }
        };
    }
    
    @Override
    boolean isConstructed() {
        return true;
    }
    
    @Override
    int encodedLength() throws IOException {
        int n = 0;
        final Enumeration objects = this.getObjects();
        while (objects.hasMoreElements()) {
            n += ((ASN1Encodable)objects.nextElement()).toASN1Primitive().encodedLength();
        }
        return 2 + n + 2;
    }
    
    @Override
    void encode(final ASN1OutputStream asn1OutputStream, final boolean b) throws IOException {
        asn1OutputStream.writeEncodedIndef(b, 36, this.getObjects());
    }
    
    static BEROctetString fromSequence(final ASN1Sequence asn1Sequence) {
        final int size = asn1Sequence.size();
        final ASN1OctetString[] array = new ASN1OctetString[size];
        for (int i = 0; i < size; ++i) {
            array[i] = ASN1OctetString.getInstance(asn1Sequence.getObjectAt(i));
        }
        return new BEROctetString(array);
    }
}
