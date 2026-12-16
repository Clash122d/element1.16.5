// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;

public class DERBMPString extends ASN1Primitive implements ASN1String
{
    private final char[] string;
    
    public static DERBMPString getInstance(final Object o) {
        if (o == null || o instanceof DERBMPString) {
            return (DERBMPString)o;
        }
        if (o instanceof byte[]) {
            try {
                return (DERBMPString)ASN1Primitive.fromByteArray((byte[])o);
            }
            catch (final Exception ex) {
                throw new IllegalArgumentException("encoding error in getInstance: " + ex.toString());
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + o.getClass().getName());
    }
    
    public static DERBMPString getInstance(final ASN1TaggedObject asn1TaggedObject, final boolean b) {
        final ASN1Primitive object = asn1TaggedObject.getObject();
        if (b || object instanceof DERBMPString) {
            return getInstance(object);
        }
        return new DERBMPString(ASN1OctetString.getInstance(object).getOctets());
    }
    
    DERBMPString(final byte[] array) {
        if (array == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        final int length = array.length;
        if (0x0 != (length & 0x1)) {
            throw new IllegalArgumentException("malformed BMPString encoding encountered");
        }
        final int n = length / 2;
        final char[] string = new char[n];
        for (int i = 0; i != n; ++i) {
            string[i] = (char)(array[2 * i] << 8 | (array[2 * i + 1] & 0xFF));
        }
        this.string = string;
    }
    
    DERBMPString(final char[] string) {
        if (string == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        this.string = string;
    }
    
    public DERBMPString(final String s) {
        if (s == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        this.string = s.toCharArray();
    }
    
    public String getString() {
        return new String(this.string);
    }
    
    @Override
    public String toString() {
        return this.getString();
    }
    
    @Override
    public int hashCode() {
        return Arrays.hashCode(this.string);
    }
    
    protected boolean asn1Equals(final ASN1Primitive asn1Primitive) {
        return asn1Primitive instanceof DERBMPString && Arrays.areEqual(this.string, ((DERBMPString)asn1Primitive).string);
    }
    
    @Override
    boolean isConstructed() {
        return false;
    }
    
    @Override
    int encodedLength() {
        return 1 + StreamUtil.calculateBodyLength(this.string.length * 2) + this.string.length * 2;
    }
    
    @Override
    void encode(final ASN1OutputStream asn1OutputStream, final boolean b) throws IOException {
        final int length = this.string.length;
        if (b) {
            asn1OutputStream.write(30);
        }
        asn1OutputStream.writeLength(length * 2);
        final byte[] array = new byte[8];
        int i = 0;
        while (i < (length & 0xFFFFFFFC)) {
            final char c = this.string[i];
            final char c2 = this.string[i + 1];
            final char c3 = this.string[i + 2];
            final char c4 = this.string[i + 3];
            i += 4;
            array[0] = (byte)(c >> 8);
            array[1] = (byte)c;
            array[2] = (byte)(c2 >> 8);
            array[3] = (byte)c2;
            array[4] = (byte)(c3 >> 8);
            array[5] = (byte)c3;
            array[6] = (byte)(c4 >> 8);
            array[7] = (byte)c4;
            asn1OutputStream.write(array, 0, 8);
        }
        if (i < length) {
            int n = 0;
            do {
                final char c5 = this.string[i];
                ++i;
                array[n++] = (byte)(c5 >> 8);
                array[n++] = (byte)c5;
            } while (i < length);
            asn1OutputStream.write(array, 0, n);
        }
    }
}
