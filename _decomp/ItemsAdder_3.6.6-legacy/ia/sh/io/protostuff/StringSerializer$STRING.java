// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.io.protostuff;

import java.io.UnsupportedEncodingException;
import java.io.UTFDataFormatException;

public final class StringSerializer$STRING
{
    static final boolean CESU8_COMPAT;
    
    private StringSerializer$STRING() {
    }
    
    public static String deser(final byte[] array) {
        return deser(array, 0, array.length);
    }
    
    public static String deser(final byte[] bytes, final int offset, final int length) {
        String s;
        try {
            s = new String(bytes, offset, length, "UTF-8");
            if (StringSerializer$STRING.CESU8_COMPAT && s.indexOf(65533) != -1) {
                try {
                    return readUTF(bytes, offset, length);
                }
                catch (final UTFDataFormatException ex) {
                    return s;
                }
            }
        }
        catch (final UnsupportedEncodingException cause) {
            throw new RuntimeException(cause);
        }
        return s;
    }
    
    static String deserCustomOnly(final byte[] array) {
        try {
            return readUTF(array, 0, array.length);
        }
        catch (final UTFDataFormatException cause) {
            throw new RuntimeException(cause);
        }
    }
    
    public static byte[] ser(final String s) {
        try {
            return s.getBytes("UTF-8");
        }
        catch (final UnsupportedEncodingException cause) {
            throw new RuntimeException(cause);
        }
    }
    
    private static String readUTF(final byte[] array, final int n, final int n2) {
        final char[] value = new char[n2];
        int i = 0;
        int count = 0;
        while (i < n2) {
            final int n3 = array[n + i] & 0xFF;
            if (n3 > 127) {
                break;
            }
            value[count++] = (char)n3;
            ++i;
        }
        while (i < n2) {
            final int n4 = array[n + i] & 0xFF;
            final int n5 = n4 >> 4;
            if (n5 <= 7) {
                value[count++] = (char)n4;
                ++i;
            }
            else if (n5 == 12 || n5 == 13) {
                i += 2;
                if (i > n2) {
                    throw new UTFDataFormatException("Malformed input: Partial character at end");
                }
                final byte b = array[n + i - 1];
                if ((b & 0xC0) != 0x80) {
                    throw new UTFDataFormatException("Malformed input around byte " + i);
                }
                value[count++] = (char)((n4 & 0x1F) << 6 | (b & 0x3F));
            }
            else if (n5 == 14) {
                i += 3;
                if (i > n2) {
                    throw new UTFDataFormatException("Malformed input: Partial character at end");
                }
                final byte b2 = array[n + i - 2];
                final byte b3 = array[n + i - 1];
                if ((b2 & 0xC0) != 0x80 || (b3 & 0xC0) != 0x80) {
                    throw new UTFDataFormatException("Malformed input around byte " + (i - 1));
                }
                value[count++] = (char)((n4 & 0xF) << 12 | (b2 & 0x3F) << 6 | (b3 & 0x3F));
            }
            else {
                if (n4 >> 3 != 30) {
                    throw new UTFDataFormatException("Malformed input at byte " + i);
                }
                i += 4;
                if (i > n2) {
                    throw new UTFDataFormatException("Malformed input: Partial character at end");
                }
                final int n6 = (n4 & 0x7) << 18 | (array[n + i - 3] & 0x3F) << 12 | (array[n + i - 2] & 0x3F) << 6 | (array[n + i - 1] & 0x3F);
                value[count++] = StringSerializer.highSurrogate(n6);
                value[count++] = StringSerializer.lowSurrogate(n6);
            }
        }
        return new String(value, 0, count);
    }
    
    static {
        CESU8_COMPAT = Boolean.getBoolean("ia.sh.io.protostuff.cesu8_compat");
    }
}
