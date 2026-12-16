// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.io.protostuff;

import java.nio.ByteBuffer;
import java.io.UnsupportedEncodingException;
import java.io.DataOutput;
import java.io.OutputStream;

public final class ByteString
{
    private final byte[] bytes;
    public static final String EMPTY_STRING = "";
    public static final byte[] EMPTY_BYTE_ARRAY;
    public static final ByteString EMPTY;
    private volatile int hash;
    
    static ByteString wrap(final byte[] array) {
        return new ByteString(array);
    }
    
    byte[] getBytes() {
        return this.bytes;
    }
    
    public static void writeTo(final OutputStream outputStream, final ByteString byteString) {
        outputStream.write(byteString.bytes);
    }
    
    public static void writeTo(final DataOutput dataOutput, final ByteString byteString) {
        dataOutput.write(byteString.bytes);
    }
    
    public static void writeTo(final Output output, final ByteString byteString, final int n, final boolean b) {
        output.writeByteArray(n, byteString.bytes, b);
    }
    
    @Override
    public String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), this.size());
    }
    
    private ByteString(final byte[] bytes) {
        this.hash = 0;
        this.bytes = bytes;
    }
    
    public byte byteAt(final int n) {
        return this.bytes[n];
    }
    
    public int size() {
        return this.bytes.length;
    }
    
    public boolean isEmpty() {
        return this.bytes.length == 0;
    }
    
    public static ByteString copyFrom(final byte[] array, final int n, final int n2) {
        final byte[] array2 = new byte[n2];
        System.arraycopy(array, n, array2, 0, n2);
        return new ByteString(array2);
    }
    
    public static ByteString copyFrom(final byte[] array) {
        return copyFrom(array, 0, array.length);
    }
    
    public static ByteString copyFrom(final String s, final String s2) {
        try {
            return new ByteString(s.getBytes(s2));
        }
        catch (final UnsupportedEncodingException cause) {
            throw new RuntimeException(s2 + " not supported?", cause);
        }
    }
    
    public static ByteString copyFromUtf8(final String s) {
        return new ByteString(StringSerializer$STRING.ser(s));
    }
    
    public void copyTo(final byte[] array, final int n) {
        System.arraycopy(this.bytes, 0, array, n, this.bytes.length);
    }
    
    public void copyTo(final byte[] array, final int n, final int n2, final int n3) {
        System.arraycopy(this.bytes, n, array, n2, n3);
    }
    
    public byte[] toByteArray() {
        final int length = this.bytes.length;
        final byte[] array = new byte[length];
        System.arraycopy(this.bytes, 0, array, 0, length);
        return array;
    }
    
    public ByteBuffer asReadOnlyByteBuffer() {
        return ByteBuffer.wrap(this.bytes).asReadOnlyBuffer();
    }
    
    public String toStringUtf8() {
        return StringSerializer$STRING.deser(this.bytes);
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o instanceof ByteString && equals(this, (ByteString)o, false));
    }
    
    public static boolean equals(final ByteString byteString, final ByteString byteString2, final boolean b) {
        final int length = byteString.bytes.length;
        if (length != byteString2.bytes.length) {
            return false;
        }
        if (b) {
            final int hash = byteString.hash;
            final int hash2 = byteString2.hash;
            if (hash != 0 && hash2 != 0 && hash != hash2) {
                return false;
            }
        }
        final byte[] bytes = byteString.bytes;
        final byte[] bytes2 = byteString2.bytes;
        for (int i = 0; i < length; ++i) {
            if (bytes[i] != bytes2[i]) {
                return false;
            }
        }
        return true;
    }
    
    public boolean equals(final byte[] array) {
        return this.equals(array, 0, array.length);
    }
    
    public boolean equals(final byte[] array, int n, final int n2) {
        final byte[] bytes = this.bytes;
        if (n2 != bytes.length) {
            return false;
        }
        int i = 0;
        while (i < n2) {
            if (bytes[i++] != array[n++]) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int hashCode() {
        int hash = this.hash;
        if (hash == 0) {
            final byte[] bytes = this.bytes;
            for (int n = hash = this.bytes.length, i = 0; i < n; ++i) {
                hash = hash * 31 + bytes[i];
            }
            if (hash == 0) {
                hash = 1;
            }
            this.hash = hash;
        }
        return hash;
    }
    
    public static String stringDefaultValue(final String s) {
        try {
            return new String(s.getBytes("ISO-8859-1"), "UTF-8");
        }
        catch (final UnsupportedEncodingException cause) {
            throw new IllegalStateException("Java VM does not support a standard character set.", cause);
        }
    }
    
    public static ByteString bytesDefaultValue(final String s) {
        return new ByteString(byteArrayDefaultValue(s));
    }
    
    public static byte[] byteArrayDefaultValue(final String s) {
        try {
            return s.getBytes("ISO-8859-1");
        }
        catch (final UnsupportedEncodingException cause) {
            throw new IllegalStateException("Java VM does not support a standard character set.", cause);
        }
    }
    
    static {
        EMPTY_BYTE_ARRAY = new byte[0];
        EMPTY = new ByteString(ByteString.EMPTY_BYTE_ARRAY);
    }
}
