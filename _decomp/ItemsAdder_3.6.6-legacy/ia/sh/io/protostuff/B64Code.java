// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.io.protostuff;

public final class B64Code
{
    static final byte pad = 61;
    static final byte[] nibble2code;
    static final byte[] code2nibble;
    
    private B64Code() {
    }
    
    public static byte[] encode(final byte[] array) {
        return encode(array, 0, array.length);
    }
    
    public static byte[] encode(final byte[] array, final int n, final int n2) {
        final byte[] array2 = new byte[(n2 + 2) / 3 * 4];
        encode(array, n, n2, array2, 0);
        return array2;
    }
    
    public static char[] cencode(final byte[] array) {
        return cencode(array, 0, array.length);
    }
    
    public static char[] cencode(final byte[] array, final int n, final int n2) {
        final char[] array2 = new char[(n2 + 2) / 3 * 4];
        cencode(array, n, n2, array2, 0);
        return array2;
    }
    
    private static void encode(final byte[] array, int i, final int n, final byte[] array2, int n2) {
        int n3;
        byte b;
        byte b2;
        byte b3;
        for (n3 = n % 3; i < i + (n - n3); b = array[i++], b2 = array[i++], b3 = array[i++], array2[n2++] = B64Code.nibble2code[b >>> 2 & 0x3F], array2[n2++] = B64Code.nibble2code[(b << 4 & 0x3F) | (b2 >>> 4 & 0xF)], array2[n2++] = B64Code.nibble2code[(b2 << 2 & 0x3F) | (b3 >>> 6 & 0x3)], array2[n2++] = B64Code.nibble2code[b3 & 0x3F]) {}
        switch (n3) {
            case 0: {
                break;
            }
            case 1: {
                final byte b4 = array[i++];
                array2[n2++] = B64Code.nibble2code[b4 >>> 2 & 0x3F];
                array2[n2++] = B64Code.nibble2code[b4 << 4 & 0x3F];
                array2[n2++] = 61;
                array2[n2++] = 61;
                break;
            }
            case 2: {
                final byte b5 = array[i++];
                final byte b6 = array[i++];
                array2[n2++] = B64Code.nibble2code[b5 >>> 2 & 0x3F];
                array2[n2++] = B64Code.nibble2code[(b5 << 4 & 0x3F) | (b6 >>> 4 & 0xF)];
                array2[n2++] = B64Code.nibble2code[b6 << 2 & 0x3F];
                array2[n2++] = 61;
                break;
            }
            default: {
                throw new IllegalStateException("should not happen");
            }
        }
    }
    
    private static void cencode(final byte[] array, int i, final int n, final char[] array2, int n2) {
        int n3;
        byte b;
        byte b2;
        byte b3;
        for (n3 = n % 3; i < i + (n - n3); b = array[i++], b2 = array[i++], b3 = array[i++], array2[n2++] = (char)B64Code.nibble2code[b >>> 2 & 0x3F], array2[n2++] = (char)B64Code.nibble2code[(b << 4 & 0x3F) | (b2 >>> 4 & 0xF)], array2[n2++] = (char)B64Code.nibble2code[(b2 << 2 & 0x3F) | (b3 >>> 6 & 0x3)], array2[n2++] = (char)B64Code.nibble2code[b3 & 0x3F]) {}
        switch (n3) {
            case 0: {
                break;
            }
            case 1: {
                final byte b4 = array[i++];
                array2[n2++] = (char)B64Code.nibble2code[b4 >>> 2 & 0x3F];
                array2[n2++] = (char)B64Code.nibble2code[b4 << 4 & 0x3F];
                array2[n2++] = '=';
                array2[n2++] = '=';
                break;
            }
            case 2: {
                final byte b5 = array[i++];
                final byte b6 = array[i++];
                array2[n2++] = (char)B64Code.nibble2code[b5 >>> 2 & 0x3F];
                array2[n2++] = (char)B64Code.nibble2code[(b5 << 4 & 0x3F) | (b6 >>> 4 & 0xF)];
                array2[n2++] = (char)B64Code.nibble2code[b6 << 2 & 0x3F];
                array2[n2++] = '=';
                break;
            }
            default: {
                throw new IllegalStateException("should not happen");
            }
        }
    }
    
    public static LinkedBuffer encode(final byte[] array, int n, int n2, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        final int n3 = (n2 + 2) / 3 * 4;
        writeSession.size += n3;
        final int n4 = linkedBuffer.buffer.length - linkedBuffer.offset;
        if (n3 <= n4) {
            encode(array, n, n2, linkedBuffer.buffer, linkedBuffer.offset);
            linkedBuffer.offset += n3;
            return linkedBuffer;
        }
        int n5 = n4 / 4;
        if (n5 == 0) {
            if (n3 > writeSession.nextBufferSize) {
                final byte[] array2 = new byte[n3];
                encode(array, n, n2, array2, 0);
                return new LinkedBuffer(writeSession.nextBufferSize, new LinkedBuffer(array2, 0, n3, linkedBuffer));
            }
            final byte[] array3 = new byte[writeSession.nextBufferSize];
            encode(array, n, n2, array3, 0);
            return new LinkedBuffer(array3, 0, n3, linkedBuffer);
        }
        else {
            final int n6 = n;
            final byte[] buffer = linkedBuffer.buffer;
            int offset = linkedBuffer.offset;
            while (n5-- > 0) {
                final byte b = array[n++];
                final byte b2 = array[n++];
                final byte b3 = array[n++];
                buffer[offset++] = B64Code.nibble2code[b >>> 2 & 0x3F];
                buffer[offset++] = B64Code.nibble2code[(b << 4 & 0x3F) | (b2 >>> 4 & 0xF)];
                buffer[offset++] = B64Code.nibble2code[(b2 << 2 & 0x3F) | (b3 >>> 6 & 0x3)];
                buffer[offset++] = B64Code.nibble2code[b3 & 0x3F];
            }
            n2 -= n - n6;
            final int n7 = n3 - (offset - linkedBuffer.offset);
            linkedBuffer.offset = offset;
            if (n7 > writeSession.nextBufferSize) {
                final byte[] array4 = new byte[n7];
                encode(array, n, n2, array4, 0);
                return new LinkedBuffer(writeSession.nextBufferSize, new LinkedBuffer(array4, 0, n7, linkedBuffer));
            }
            final byte[] array5 = new byte[writeSession.nextBufferSize];
            encode(array, n, n2, array5, 0);
            return new LinkedBuffer(array5, 0, n7, linkedBuffer);
        }
    }
    
    public static LinkedBuffer sencode(final byte[] array, int i, final int n, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        final int n2 = (n + 2) / 3 * 4;
        writeSession.size += n2;
        final int n3 = linkedBuffer.buffer.length - linkedBuffer.offset;
        if (n2 > n3) {
            byte[] buffer;
            int offset;
            int n4;
            int n5;
            byte b;
            byte b2;
            byte b3;
            for (buffer = linkedBuffer.buffer, offset = linkedBuffer.offset, n4 = n % 3, n5 = n3 / 4; i < i + (n - n4); b = array[i++], b2 = array[i++], b3 = array[i++], buffer[offset++] = B64Code.nibble2code[b >>> 2 & 0x3F], buffer[offset++] = B64Code.nibble2code[(b << 4 & 0x3F) | (b2 >>> 4 & 0xF)], buffer[offset++] = B64Code.nibble2code[(b2 << 2 & 0x3F) | (b3 >>> 6 & 0x3)], buffer[offset++] = B64Code.nibble2code[b3 & 0x3F], --n5) {
                if (n5 == 0) {
                    offset = writeSession.flush(buffer, linkedBuffer.start, offset - linkedBuffer.start);
                    n5 = (buffer.length - offset) / 4;
                }
            }
            switch (n4) {
                case 0: {
                    break;
                }
                case 1: {
                    if (n5 == 0) {
                        offset = writeSession.flush(buffer, linkedBuffer.start, offset - linkedBuffer.start);
                    }
                    final byte b4 = array[i++];
                    buffer[offset++] = B64Code.nibble2code[b4 >>> 2 & 0x3F];
                    buffer[offset++] = B64Code.nibble2code[b4 << 4 & 0x3F];
                    buffer[offset++] = 61;
                    buffer[offset++] = 61;
                    break;
                }
                case 2: {
                    if (n5 == 0) {
                        offset = writeSession.flush(buffer, linkedBuffer.start, offset - linkedBuffer.start);
                    }
                    final byte b5 = array[i++];
                    final byte b6 = array[i++];
                    buffer[offset++] = B64Code.nibble2code[b5 >>> 2 & 0x3F];
                    buffer[offset++] = B64Code.nibble2code[(b5 << 4 & 0x3F) | (b6 >>> 4 & 0xF)];
                    buffer[offset++] = B64Code.nibble2code[b6 << 2 & 0x3F];
                    buffer[offset++] = 61;
                    break;
                }
                default: {
                    throw new IllegalStateException("should not happen");
                }
            }
            linkedBuffer.offset = offset;
            return linkedBuffer;
        }
        encode(array, i, n, linkedBuffer.buffer, linkedBuffer.offset);
        linkedBuffer.offset += n2;
        return linkedBuffer;
    }
    
    public static byte[] decode(final byte[] array) {
        return decode(array, 0, array.length);
    }
    
    public static byte[] cdecode(final char[] array) {
        return cdecode(array, 0, array.length);
    }
    
    public static byte[] decode(final byte[] array, final int n, final int n2) {
        if (n2 == 0) {
            return ByteString.EMPTY_BYTE_ARRAY;
        }
        if (n2 % 4 != 0) {
            throw new IllegalArgumentException("Input block size is not 4");
        }
        int n3 = n2;
        int n4 = n + n2;
        while (array[--n4] == 61) {
            --n3;
        }
        final int n5 = n3 * 3 / 4;
        final byte[] array2 = new byte[n5];
        decode(array, n, n2, array2, 0, n5);
        return array2;
    }
    
    public static byte[] cdecode(final char[] array, final int n, final int n2) {
        if (n2 == 0) {
            return ByteString.EMPTY_BYTE_ARRAY;
        }
        if (n2 % 4 != 0) {
            throw new IllegalArgumentException("Input block size is not 4");
        }
        int n3 = n2;
        int n4 = n + n2;
        while (array[--n4] == '=') {
            --n3;
        }
        final int n5 = n3 * 3 / 4;
        final byte[] array2 = new byte[n5];
        cdecode(array, n, n2, array2, 0, n5);
        return array2;
    }
    
    public static int decodeTo(final byte[] array, final int n, final byte[] array2, final int n2, final int n3) {
        if (n3 == 0) {
            return 0;
        }
        if (n3 % 4 != 0) {
            throw new IllegalArgumentException("Input block size is not 4");
        }
        int n4 = n3;
        int n5 = n2 + n3;
        while (array2[--n5] == 61) {
            --n4;
        }
        final int n6 = n4 * 3 / 4;
        assert array.length - n >= n6;
        decode(array2, n2, n3, array, n, n6);
        return n6;
    }
    
    private static void decode(final byte[] array, int i, final int n, final byte[] array2, int j, final int n2) {
        final int n3 = n2 / 3 * 3;
        try {
            while (j < n3) {
                final byte b = B64Code.code2nibble[array[i++]];
                final byte b2 = B64Code.code2nibble[array[i++]];
                final byte b3 = B64Code.code2nibble[array[i++]];
                final byte b4 = B64Code.code2nibble[array[i++]];
                if (b < 0 || b2 < 0 || b3 < 0 || b4 < 0) {
                    throw new IllegalArgumentException("Not B64 encoded");
                }
                array2[j++] = (byte)(b << 2 | b2 >>> 4);
                array2[j++] = (byte)(b2 << 4 | b3 >>> 2);
                array2[j++] = (byte)(b3 << 6 | b4);
            }
            if (n2 != j) {
                switch (n2 % 3) {
                    case 0: {
                        break;
                    }
                    case 1: {
                        final byte b5 = B64Code.code2nibble[array[i++]];
                        final byte b6 = B64Code.code2nibble[array[i++]];
                        if (b5 < 0 || b6 < 0) {
                            throw new IllegalArgumentException("Not B64 encoded");
                        }
                        array2[j++] = (byte)(b5 << 2 | b6 >>> 4);
                        break;
                    }
                    case 2: {
                        final byte b7 = B64Code.code2nibble[array[i++]];
                        final byte b8 = B64Code.code2nibble[array[i++]];
                        final byte b9 = B64Code.code2nibble[array[i++]];
                        if (b7 < 0 || b8 < 0 || b9 < 0) {
                            throw new IllegalArgumentException("Not B64 encoded");
                        }
                        array2[j++] = (byte)(b7 << 2 | b8 >>> 4);
                        array2[j++] = (byte)(b8 << 4 | b9 >>> 2);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("should not happen");
                    }
                }
            }
        }
        catch (final IndexOutOfBoundsException ex) {
            throw new IllegalArgumentException("char " + i + " was not B64 encoded");
        }
    }
    
    private static void cdecode(final char[] array, int i, final int n, final byte[] array2, int j, final int n2) {
        final int n3 = n2 / 3 * 3;
        try {
            while (j < n3) {
                final byte b = B64Code.code2nibble[array[i++]];
                final byte b2 = B64Code.code2nibble[array[i++]];
                final byte b3 = B64Code.code2nibble[array[i++]];
                final byte b4 = B64Code.code2nibble[array[i++]];
                if (b < 0 || b2 < 0 || b3 < 0 || b4 < 0) {
                    throw new IllegalArgumentException("Not B64 encoded");
                }
                array2[j++] = (byte)(b << 2 | b2 >>> 4);
                array2[j++] = (byte)(b2 << 4 | b3 >>> 2);
                array2[j++] = (byte)(b3 << 6 | b4);
            }
            if (n2 != j) {
                switch (n2 % 3) {
                    case 0: {
                        break;
                    }
                    case 1: {
                        final byte b5 = B64Code.code2nibble[array[i++]];
                        final byte b6 = B64Code.code2nibble[array[i++]];
                        if (b5 < 0 || b6 < 0) {
                            throw new IllegalArgumentException("Not B64 encoded");
                        }
                        array2[j++] = (byte)(b5 << 2 | b6 >>> 4);
                        break;
                    }
                    case 2: {
                        final byte b7 = B64Code.code2nibble[array[i++]];
                        final byte b8 = B64Code.code2nibble[array[i++]];
                        final byte b9 = B64Code.code2nibble[array[i++]];
                        if (b7 < 0 || b8 < 0 || b9 < 0) {
                            throw new IllegalArgumentException("Not B64 encoded");
                        }
                        array2[j++] = (byte)(b7 << 2 | b8 >>> 4);
                        array2[j++] = (byte)(b8 << 4 | b9 >>> 2);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("should not happen");
                    }
                }
            }
        }
        catch (final IndexOutOfBoundsException ex) {
            throw new IllegalArgumentException("char " + i + " was not B64 encoded");
        }
    }
    
    public static byte[] decode(final String s) {
        return decode(s, 0, s.length());
    }
    
    public static byte[] decode(final String s, final int n, final int n2) {
        if (n2 == 0) {
            return new byte[0];
        }
        if (n2 % 4 != 0) {
            throw new IllegalArgumentException("Input block size is not 4");
        }
        int n3 = n2;
        int n4 = n + n2;
        while (s.charAt(--n4) == '=') {
            --n3;
        }
        final int n5 = n3 * 3 / 4;
        final byte[] array = new byte[n5];
        decode(s, n, n2, array, 0, n5);
        return array;
    }
    
    public static int decodeTo(final byte[] array, final int n, final String s, final int n2, final int n3) {
        if (n3 == 0) {
            return 0;
        }
        if (n3 % 4 != 0) {
            throw new IllegalArgumentException("Input block size is not 4");
        }
        int n4 = n3;
        int n5 = n2 + n3;
        while (s.charAt(--n5) == '=') {
            --n4;
        }
        final int n6 = n4 * 3 / 4;
        assert array.length - n >= n6;
        decode(s, n2, n3, array, n, n6);
        return n6;
    }
    
    private static void decode(final String s, int i, final int n, final byte[] array, int j, final int n2) {
        final int n3 = n2 / 3 * 3;
        try {
            while (j < n3) {
                final byte b = B64Code.code2nibble[s.charAt(i++)];
                final byte b2 = B64Code.code2nibble[s.charAt(i++)];
                final byte b3 = B64Code.code2nibble[s.charAt(i++)];
                final byte b4 = B64Code.code2nibble[s.charAt(i++)];
                if (b < 0 || b2 < 0 || b3 < 0 || b4 < 0) {
                    throw new IllegalArgumentException("Not B64 encoded");
                }
                array[j++] = (byte)(b << 2 | b2 >>> 4);
                array[j++] = (byte)(b2 << 4 | b3 >>> 2);
                array[j++] = (byte)(b3 << 6 | b4);
            }
            if (n2 != j) {
                switch (n2 % 3) {
                    case 0: {
                        break;
                    }
                    case 1: {
                        final byte b5 = B64Code.code2nibble[s.charAt(i++)];
                        final byte b6 = B64Code.code2nibble[s.charAt(i++)];
                        if (b5 < 0 || b6 < 0) {
                            throw new IllegalArgumentException("Not B64 encoded");
                        }
                        array[j++] = (byte)(b5 << 2 | b6 >>> 4);
                        break;
                    }
                    case 2: {
                        final byte b7 = B64Code.code2nibble[s.charAt(i++)];
                        final byte b8 = B64Code.code2nibble[s.charAt(i++)];
                        final byte b9 = B64Code.code2nibble[s.charAt(i++)];
                        if (b7 < 0 || b8 < 0 || b9 < 0) {
                            throw new IllegalArgumentException("Not B64 encoded");
                        }
                        array[j++] = (byte)(b7 << 2 | b8 >>> 4);
                        array[j++] = (byte)(b8 << 4 | b9 >>> 2);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("should not happen");
                    }
                }
            }
        }
        catch (final IndexOutOfBoundsException ex) {
            throw new IllegalArgumentException("char " + i + " was not B64 encoded");
        }
    }
    
    static {
        nibble2code = new byte[] { 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47 };
        code2nibble = new byte[256];
        for (int i = 0; i < 256; ++i) {
            B64Code.code2nibble[i] = -1;
        }
        for (byte b = 0; b < 64; ++b) {
            B64Code.code2nibble[B64Code.nibble2code[b]] = b;
        }
        B64Code.code2nibble[61] = 0;
    }
}
