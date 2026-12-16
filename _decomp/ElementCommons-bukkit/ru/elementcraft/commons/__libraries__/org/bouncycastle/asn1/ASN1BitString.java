// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1;

import java.io.EOFException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.io.Streams;
import java.io.InputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;

public abstract class ASN1BitString extends ASN1Primitive implements ASN1String
{
    private static final char[] table;
    protected final byte[] data;
    protected final int padBits;
    
    protected static int getPadBits(final int n) {
        int n2 = 0;
        for (int i = 3; i >= 0; --i) {
            if (i != 0) {
                if (n >> i * 8 != 0) {
                    n2 = (n >> i * 8 & 0xFF);
                    break;
                }
            }
            else if (n != 0) {
                n2 = (n & 0xFF);
                break;
            }
        }
        if (n2 == 0) {
            return 0;
        }
        int n3 = 1;
        while (((n2 <<= 1) & 0xFF) != 0x0) {
            ++n3;
        }
        return 8 - n3;
    }
    
    protected static byte[] getBytes(final int n) {
        if (n == 0) {
            return new byte[0];
        }
        int n2 = 4;
        for (int n3 = 3; n3 >= 1 && (n & 255 << n3 * 8) == 0x0; --n3) {
            --n2;
        }
        final byte[] array = new byte[n2];
        for (int i = 0; i < n2; ++i) {
            array[i] = (byte)(n >> i * 8 & 0xFF);
        }
        return array;
    }
    
    protected ASN1BitString(final byte b, final int padBits) {
        if (padBits > 7 || padBits < 0) {
            throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
        }
        this.data = new byte[] { b };
        this.padBits = padBits;
    }
    
    public ASN1BitString(final byte[] array, final int padBits) {
        if (array == null) {
            throw new NullPointerException("'data' cannot be null");
        }
        if (array.length == 0 && padBits != 0) {
            throw new IllegalArgumentException("zero length data with non-zero pad bits");
        }
        if (padBits > 7 || padBits < 0) {
            throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
        }
        this.data = Arrays.clone(array);
        this.padBits = padBits;
    }
    
    public String getString() {
        final StringBuffer sb = new StringBuffer("#");
        byte[] encoded;
        try {
            encoded = this.getEncoded();
        }
        catch (final IOException ex) {
            throw new ASN1ParsingException("Internal error encoding BitString: " + ex.getMessage(), ex);
        }
        for (int i = 0; i != encoded.length; ++i) {
            sb.append(ASN1BitString.table[encoded[i] >>> 4 & 0xF]);
            sb.append(ASN1BitString.table[encoded[i] & 0xF]);
        }
        return sb.toString();
    }
    
    public int intValue() {
        int n = 0;
        final int min = Math.min(4, this.data.length - 1);
        for (int i = 0; i < min; ++i) {
            n |= (this.data[i] & 0xFF) << 8 * i;
        }
        if (0 <= min && min < 4) {
            n |= ((byte)(this.data[min] & 255 << this.padBits) & 0xFF) << 8 * min;
        }
        return n;
    }
    
    public byte[] getOctets() {
        if (this.padBits != 0) {
            throw new IllegalStateException("attempt to get non-octet aligned data from BIT STRING");
        }
        return Arrays.clone(this.data);
    }
    
    public byte[] getBytes() {
        if (0 == this.data.length) {
            return this.data;
        }
        final byte[] clone;
        final byte[] array = clone = Arrays.clone(this.data);
        final int n = this.data.length - 1;
        clone[n] &= (byte)(255 << this.padBits);
        return array;
    }
    
    public int getPadBits() {
        return this.padBits;
    }
    
    @Override
    public String toString() {
        return this.getString();
    }
    
    @Override
    public int hashCode() {
        int length = this.data.length;
        if (--length < 0) {
            return 1;
        }
        return Arrays.hashCode(this.data, 0, length) * 257 ^ (byte)(this.data[length] & 255 << this.padBits) ^ this.padBits;
    }
    
    @Override
    boolean asn1Equals(final ASN1Primitive asn1Primitive) {
        if (!(asn1Primitive instanceof ASN1BitString)) {
            return false;
        }
        final ASN1BitString asn1BitString = (ASN1BitString)asn1Primitive;
        if (this.padBits != asn1BitString.padBits) {
            return false;
        }
        final byte[] data = this.data;
        final byte[] data2 = asn1BitString.data;
        int length = data.length;
        if (length != data2.length) {
            return false;
        }
        if (--length < 0) {
            return true;
        }
        for (int i = 0; i < length; ++i) {
            if (data[i] != data2[i]) {
                return false;
            }
        }
        return (byte)(data[length] & 255 << this.padBits) == (byte)(data2[length] & 255 << this.padBits);
    }
    
    static ASN1BitString fromInputStream(final int n, final InputStream inputStream) throws IOException {
        if (n < 1) {
            throw new IllegalArgumentException("truncated BIT STRING detected");
        }
        final int read = inputStream.read();
        final byte[] array = new byte[n - 1];
        if (array.length != 0) {
            if (Streams.readFully(inputStream, array) != array.length) {
                throw new EOFException("EOF encountered in middle of BIT STRING");
            }
            if (read > 0 && read < 8 && array[array.length - 1] != (byte)(array[array.length - 1] & 255 << read)) {
                return new DLBitString(array, read);
            }
        }
        return new DERBitString(array, read);
    }
    
    public ASN1Primitive getLoadedObject() {
        return this.toASN1Primitive();
    }
    
    @Override
    ASN1Primitive toDERObject() {
        return new DERBitString(this.data, this.padBits);
    }
    
    @Override
    ASN1Primitive toDLObject() {
        return new DLBitString(this.data, this.padBits);
    }
    
    @Override
    abstract void encode(final ASN1OutputStream p0, final boolean p1) throws IOException;
    
    static {
        table = new char[] { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F' };
    }
}
