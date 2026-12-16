// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1;

import java.io.IOException;

public class DERBitString extends ASN1BitString
{
    public static DERBitString getInstance(final Object o) {
        if (o == null || o instanceof DERBitString) {
            return (DERBitString)o;
        }
        if (o instanceof DLBitString) {
            return new DERBitString(((DLBitString)o).data, ((DLBitString)o).padBits);
        }
        if (o instanceof byte[]) {
            try {
                return (DERBitString)ASN1Primitive.fromByteArray((byte[])o);
            }
            catch (final Exception ex) {
                throw new IllegalArgumentException("encoding error in getInstance: " + ex.toString());
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + o.getClass().getName());
    }
    
    public static DERBitString getInstance(final ASN1TaggedObject asn1TaggedObject, final boolean b) {
        final ASN1Primitive object = asn1TaggedObject.getObject();
        if (b || object instanceof DERBitString) {
            return getInstance(object);
        }
        return fromOctetString(ASN1OctetString.getInstance(object).getOctets());
    }
    
    protected DERBitString(final byte b, final int n) {
        super(b, n);
    }
    
    public DERBitString(final byte[] array, final int n) {
        super(array, n);
    }
    
    public DERBitString(final byte[] array) {
        this(array, 0);
    }
    
    public DERBitString(final int n) {
        super(ASN1BitString.getBytes(n), ASN1BitString.getPadBits(n));
    }
    
    public DERBitString(final ASN1Encodable asn1Encodable) throws IOException {
        super(asn1Encodable.toASN1Primitive().getEncoded("DER"), 0);
    }
    
    @Override
    boolean isConstructed() {
        return false;
    }
    
    @Override
    int encodedLength() {
        return 1 + StreamUtil.calculateBodyLength(this.data.length + 1) + this.data.length + 1;
    }
    
    @Override
    void encode(final ASN1OutputStream asn1OutputStream, final boolean b) throws IOException {
        final int length = this.data.length;
        if (length == 0 || 0 == this.padBits || this.data[length - 1] == (byte)(this.data[length - 1] & 255 << this.padBits)) {
            asn1OutputStream.writeEncoded(b, 3, (byte)this.padBits, this.data);
        }
        else {
            asn1OutputStream.writeEncoded(b, 3, (byte)this.padBits, this.data, 0, length - 1, (byte)(this.data[length - 1] & 255 << this.padBits));
        }
    }
    
    @Override
    ASN1Primitive toDERObject() {
        return this;
    }
    
    @Override
    ASN1Primitive toDLObject() {
        return this;
    }
    
    static DERBitString fromOctetString(final byte[] array) {
        if (array.length < 1) {
            throw new IllegalArgumentException("truncated BIT STRING detected");
        }
        final byte b = array[0];
        final byte[] array2 = new byte[array.length - 1];
        if (array2.length != 0) {
            System.arraycopy(array, 1, array2, 0, array.length - 1);
        }
        return new DERBitString(array2, b);
    }
}
