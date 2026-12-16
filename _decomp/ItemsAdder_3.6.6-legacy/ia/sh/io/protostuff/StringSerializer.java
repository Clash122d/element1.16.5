// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.io.protostuff;

public final class StringSerializer
{
    static final int[] sizeTable;
    static final char[] DigitTens;
    static final char[] DigitOnes;
    static final char[] digits;
    static final byte[] INT_MIN_VALUE;
    static final byte[] LONG_MIN_VALUE;
    static final int TWO_BYTE_LOWER_LIMIT = 128;
    static final int ONE_BYTE_EXCLUSIVE = 43;
    static final int THREE_BYTE_LOWER_LIMIT = 16384;
    static final int TWO_BYTE_EXCLUSIVE = 5462;
    static final int FOUR_BYTE_LOWER_LIMIT = 2097152;
    static final int THREE_BYTE_EXCLUSIVE = 699051;
    static final int FIVE_BYTE_LOWER_LIMIT = 268435456;
    static final int FOUR_BYTE_EXCLUSIVE = 89478486;
    
    private StringSerializer() {
    }
    
    static void putBytesFromInt(int i, final int n, final int n2, final byte[] array) {
        int n3 = n + n2;
        int n4 = 0;
        if (i < 0) {
            n4 = 45;
            i = -i;
        }
        while (i >= 65536) {
            final int n5 = i / 100;
            final int n6 = i - ((n5 << 6) + (n5 << 5) + (n5 << 2));
            i = n5;
            array[--n3] = (byte)StringSerializer.DigitOnes[n6];
            array[--n3] = (byte)StringSerializer.DigitTens[n6];
        }
        do {
            final int n7 = i * 52429 >>> 19;
            array[--n3] = (byte)StringSerializer.digits[i - ((n7 << 3) + (n7 << 1))];
            i = n7;
        } while (i != 0);
        if (n4 != 0) {
            array[--n3] = (byte)n4;
        }
    }
    
    static void putBytesFromLong(long n, final int n2, final int n3, final byte[] array) {
        int n4 = n2 + n3;
        int n5 = 0;
        if (n < 0L) {
            n5 = 45;
            n = -n;
        }
        while (n > 2147483647L) {
            final long n6 = n / 100L;
            final int n7 = (int)(n - ((n6 << 6) + (n6 << 5) + (n6 << 2)));
            n = n6;
            array[--n4] = (byte)StringSerializer.DigitOnes[n7];
            array[--n4] = (byte)StringSerializer.DigitTens[n7];
        }
        int i;
        int n8;
        int n9;
        for (i = (int)n; i >= 65536; i = n8, array[--n4] = (byte)StringSerializer.DigitOnes[n9], array[--n4] = (byte)StringSerializer.DigitTens[n9]) {
            n8 = i / 100;
            n9 = i - ((n8 << 6) + (n8 << 5) + (n8 << 2));
        }
        do {
            final int n10 = i * 52429 >>> 19;
            array[--n4] = (byte)StringSerializer.digits[i - ((n10 << 3) + (n10 << 1))];
            i = n10;
        } while (i != 0);
        if (n5 != 0) {
            array[--n4] = (byte)n5;
        }
    }
    
    static int stringSize(final int i) {
        int n;
        for (n = 0; i > StringSerializer.sizeTable[n]; ++n) {}
        return n + 1;
    }
    
    static int stringSize(final long n) {
        long n2 = 10L;
        for (int i = 1; i < 19; ++i) {
            if (n < n2) {
                return i;
            }
            n2 *= 10L;
        }
        return 19;
    }
    
    public static LinkedBuffer writeInt(final int n, final WriteSession writeSession, LinkedBuffer linkedBuffer) {
        if (n == Integer.MIN_VALUE) {
            final int length = StringSerializer.INT_MIN_VALUE.length;
            if (linkedBuffer.offset + length > linkedBuffer.buffer.length) {
                linkedBuffer = new LinkedBuffer(writeSession.nextBufferSize, linkedBuffer);
            }
            System.arraycopy(StringSerializer.INT_MIN_VALUE, 0, linkedBuffer.buffer, linkedBuffer.offset, length);
            final LinkedBuffer linkedBuffer2 = linkedBuffer;
            linkedBuffer2.offset += length;
            writeSession.size += length;
            return linkedBuffer;
        }
        final int n2 = (n < 0) ? (stringSize(-n) + 1) : stringSize(n);
        if (linkedBuffer.offset + n2 > linkedBuffer.buffer.length) {
            linkedBuffer = new LinkedBuffer(writeSession.nextBufferSize, linkedBuffer);
        }
        putBytesFromInt(n, linkedBuffer.offset, n2, linkedBuffer.buffer);
        final LinkedBuffer linkedBuffer3 = linkedBuffer;
        linkedBuffer3.offset += n2;
        writeSession.size += n2;
        return linkedBuffer;
    }
    
    public static LinkedBuffer writeLong(final long n, final WriteSession writeSession, LinkedBuffer linkedBuffer) {
        if (n == Long.MIN_VALUE) {
            final int length = StringSerializer.LONG_MIN_VALUE.length;
            if (linkedBuffer.offset + length > linkedBuffer.buffer.length) {
                linkedBuffer = new LinkedBuffer(writeSession.nextBufferSize, linkedBuffer);
            }
            System.arraycopy(StringSerializer.LONG_MIN_VALUE, 0, linkedBuffer.buffer, linkedBuffer.offset, length);
            final LinkedBuffer linkedBuffer2 = linkedBuffer;
            linkedBuffer2.offset += length;
            writeSession.size += length;
            return linkedBuffer;
        }
        final int n2 = (n < 0L) ? (stringSize(-n) + 1) : stringSize(n);
        if (linkedBuffer.offset + n2 > linkedBuffer.buffer.length) {
            linkedBuffer = new LinkedBuffer(writeSession.nextBufferSize, linkedBuffer);
        }
        putBytesFromLong(n, linkedBuffer.offset, n2, linkedBuffer.buffer);
        final LinkedBuffer linkedBuffer3 = linkedBuffer;
        linkedBuffer3.offset += n2;
        writeSession.size += n2;
        return linkedBuffer;
    }
    
    public static LinkedBuffer writeFloat(final float f, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        return writeAscii(Float.toString(f), writeSession, linkedBuffer);
    }
    
    public static LinkedBuffer writeDouble(final double d, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        return writeAscii(Double.toString(d), writeSession, linkedBuffer);
    }
    
    public static int computeUTF8Size(final CharSequence charSequence, final int n, final int n2) {
        int n3 = n2;
        for (int i = n; i < n2; ++i) {
            final char char1 = charSequence.charAt(i);
            if (char1 >= '\u0080') {
                if (char1 < '\u0800') {
                    ++n3;
                }
                else {
                    n3 += 2;
                }
            }
        }
        return n3;
    }
    
    static LinkedBuffer writeUTF8(final CharSequence charSequence, int n, final int n2, byte[] array, int offset, int n3, final WriteSession writeSession, LinkedBuffer linkedBuffer) {
        char char1 = '\0';
        while (true) {
            if (n != n2 && offset != n3 && (char1 = charSequence.charAt(n++)) < '\u0080') {
                array[offset++] = (byte)char1;
            }
            else {
                if (n == n2 && char1 < '\u0080') {
                    break;
                }
                if (offset == n3) {
                    writeSession.size += offset - linkedBuffer.offset;
                    linkedBuffer.offset = offset;
                    if (linkedBuffer.next == null) {
                        offset = 0;
                        n3 = writeSession.nextBufferSize;
                        array = new byte[n3];
                        linkedBuffer = new LinkedBuffer(array, 0, linkedBuffer);
                    }
                    else {
                        linkedBuffer = linkedBuffer.next;
                        offset = (linkedBuffer.offset = linkedBuffer.start);
                        array = linkedBuffer.buffer;
                        n3 = array.length;
                    }
                }
                else if (char1 < '\u0800') {
                    if (offset == n3) {
                        writeSession.size += offset - linkedBuffer.offset;
                        linkedBuffer.offset = offset;
                        if (linkedBuffer.next == null) {
                            offset = 0;
                            n3 = writeSession.nextBufferSize;
                            array = new byte[n3];
                            linkedBuffer = new LinkedBuffer(array, 0, linkedBuffer);
                        }
                        else {
                            linkedBuffer = linkedBuffer.next;
                            offset = (linkedBuffer.offset = linkedBuffer.start);
                            array = linkedBuffer.buffer;
                            n3 = array.length;
                        }
                    }
                    array[offset++] = (byte)(0xC0 | (char1 >> 6 & 0x1F));
                    if (offset == n3) {
                        writeSession.size += offset - linkedBuffer.offset;
                        linkedBuffer.offset = offset;
                        if (linkedBuffer.next == null) {
                            offset = 0;
                            n3 = writeSession.nextBufferSize;
                            array = new byte[n3];
                            linkedBuffer = new LinkedBuffer(array, 0, linkedBuffer);
                        }
                        else {
                            linkedBuffer = linkedBuffer.next;
                            offset = (linkedBuffer.offset = linkedBuffer.start);
                            array = linkedBuffer.buffer;
                            n3 = array.length;
                        }
                    }
                    array[offset++] = (byte)(0x80 | (char1 >> 0 & 0x3F));
                }
                else if (Character.isHighSurrogate(char1) && n < n2 && Character.isLowSurrogate(charSequence.charAt(n))) {
                    if (offset == n3) {
                        writeSession.size += offset - linkedBuffer.offset;
                        linkedBuffer.offset = offset;
                        if (linkedBuffer.next == null) {
                            offset = 0;
                            n3 = writeSession.nextBufferSize;
                            array = new byte[n3];
                            linkedBuffer = new LinkedBuffer(array, 0, linkedBuffer);
                        }
                        else {
                            linkedBuffer = linkedBuffer.next;
                            offset = (linkedBuffer.offset = linkedBuffer.start);
                            array = linkedBuffer.buffer;
                            n3 = array.length;
                        }
                    }
                    final int codePoint = Character.toCodePoint(char1, charSequence.charAt(n));
                    array[offset++] = (byte)(0xF0 | (codePoint >> 18 & 0x7));
                    if (offset == n3) {
                        writeSession.size += offset - linkedBuffer.offset;
                        linkedBuffer.offset = offset;
                        if (linkedBuffer.next == null) {
                            offset = 0;
                            n3 = writeSession.nextBufferSize;
                            array = new byte[n3];
                            linkedBuffer = new LinkedBuffer(array, 0, linkedBuffer);
                        }
                        else {
                            linkedBuffer = linkedBuffer.next;
                            offset = (linkedBuffer.offset = linkedBuffer.start);
                            array = linkedBuffer.buffer;
                            n3 = array.length;
                        }
                    }
                    array[offset++] = (byte)(0x80 | (codePoint >> 12 & 0x3F));
                    if (offset == n3) {
                        writeSession.size += offset - linkedBuffer.offset;
                        linkedBuffer.offset = offset;
                        if (linkedBuffer.next == null) {
                            offset = 0;
                            n3 = writeSession.nextBufferSize;
                            array = new byte[n3];
                            linkedBuffer = new LinkedBuffer(array, 0, linkedBuffer);
                        }
                        else {
                            linkedBuffer = linkedBuffer.next;
                            offset = (linkedBuffer.offset = linkedBuffer.start);
                            array = linkedBuffer.buffer;
                            n3 = array.length;
                        }
                    }
                    array[offset++] = (byte)(0x80 | (codePoint >> 6 & 0x3F));
                    if (offset == n3) {
                        writeSession.size += offset - linkedBuffer.offset;
                        linkedBuffer.offset = offset;
                        if (linkedBuffer.next == null) {
                            offset = 0;
                            n3 = writeSession.nextBufferSize;
                            array = new byte[n3];
                            linkedBuffer = new LinkedBuffer(array, 0, linkedBuffer);
                        }
                        else {
                            linkedBuffer = linkedBuffer.next;
                            offset = (linkedBuffer.offset = linkedBuffer.start);
                            array = linkedBuffer.buffer;
                            n3 = array.length;
                        }
                    }
                    array[offset++] = (byte)(0x80 | (codePoint >> 0 & 0x3F));
                    ++n;
                }
                else {
                    if (offset == n3) {
                        writeSession.size += offset - linkedBuffer.offset;
                        linkedBuffer.offset = offset;
                        if (linkedBuffer.next == null) {
                            offset = 0;
                            n3 = writeSession.nextBufferSize;
                            array = new byte[n3];
                            linkedBuffer = new LinkedBuffer(array, 0, linkedBuffer);
                        }
                        else {
                            linkedBuffer = linkedBuffer.next;
                            offset = (linkedBuffer.offset = linkedBuffer.start);
                            array = linkedBuffer.buffer;
                            n3 = array.length;
                        }
                    }
                    array[offset++] = (byte)(0xE0 | (char1 >> 12 & 0xF));
                    if (offset == n3) {
                        writeSession.size += offset - linkedBuffer.offset;
                        linkedBuffer.offset = offset;
                        if (linkedBuffer.next == null) {
                            offset = 0;
                            n3 = writeSession.nextBufferSize;
                            array = new byte[n3];
                            linkedBuffer = new LinkedBuffer(array, 0, linkedBuffer);
                        }
                        else {
                            linkedBuffer = linkedBuffer.next;
                            offset = (linkedBuffer.offset = linkedBuffer.start);
                            array = linkedBuffer.buffer;
                            n3 = array.length;
                        }
                    }
                    array[offset++] = (byte)(0x80 | (char1 >> 6 & 0x3F));
                    if (offset == n3) {
                        writeSession.size += offset - linkedBuffer.offset;
                        linkedBuffer.offset = offset;
                        if (linkedBuffer.next == null) {
                            offset = 0;
                            n3 = writeSession.nextBufferSize;
                            array = new byte[n3];
                            linkedBuffer = new LinkedBuffer(array, 0, linkedBuffer);
                        }
                        else {
                            linkedBuffer = linkedBuffer.next;
                            offset = (linkedBuffer.offset = linkedBuffer.start);
                            array = linkedBuffer.buffer;
                            n3 = array.length;
                        }
                    }
                    array[offset++] = (byte)(0x80 | (char1 >> 0 & 0x3F));
                }
                char1 = '\0';
            }
        }
        writeSession.size += offset - linkedBuffer.offset;
        linkedBuffer.offset = offset;
        return linkedBuffer;
    }
    
    static LinkedBuffer writeUTF8(final CharSequence charSequence, int n, final int n2, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        final byte[] buffer = linkedBuffer.buffer;
        int char1 = 0;
        int offset = linkedBuffer.offset;
        int n3 = offset + n2;
        while (true) {
            if (n != n2 && (char1 = charSequence.charAt(n++)) < 128) {
                buffer[offset++] = (byte)char1;
            }
            else {
                if (n == n2 && char1 < 128) {
                    writeSession.size += offset - linkedBuffer.offset;
                    linkedBuffer.offset = offset;
                    return linkedBuffer;
                }
                if (char1 < 2048) {
                    if (++n3 > buffer.length) {
                        writeSession.size += offset - linkedBuffer.offset;
                        linkedBuffer.offset = offset;
                        return writeUTF8(charSequence, n - 1, n2, buffer, offset, buffer.length, writeSession, linkedBuffer);
                    }
                    buffer[offset++] = (byte)(0xC0 | (char1 >> 6 & 0x1F));
                    buffer[offset++] = (byte)(0x80 | (char1 >> 0 & 0x3F));
                }
                else if (Character.isHighSurrogate((char)char1) && n < n2 && Character.isLowSurrogate(charSequence.charAt(n))) {
                    n3 += 3;
                    if (n3 > buffer.length) {
                        writeSession.size += offset - linkedBuffer.offset;
                        linkedBuffer.offset = offset;
                        return writeUTF8(charSequence, n - 1, n2, buffer, offset, buffer.length, writeSession, linkedBuffer);
                    }
                    final int codePoint = Character.toCodePoint((char)char1, charSequence.charAt(n));
                    buffer[offset++] = (byte)(0xF0 | (codePoint >> 18 & 0x7));
                    buffer[offset++] = (byte)(0x80 | (codePoint >> 12 & 0x3F));
                    buffer[offset++] = (byte)(0x80 | (codePoint >> 6 & 0x3F));
                    buffer[offset++] = (byte)(0x80 | (codePoint >> 0 & 0x3F));
                    ++n;
                }
                else {
                    n3 += 2;
                    if (n3 > buffer.length) {
                        writeSession.size += offset - linkedBuffer.offset;
                        linkedBuffer.offset = offset;
                        return writeUTF8(charSequence, n - 1, n2, buffer, offset, buffer.length, writeSession, linkedBuffer);
                    }
                    buffer[offset++] = (byte)(0xE0 | (char1 >> 12 & 0xF));
                    buffer[offset++] = (byte)(0x80 | (char1 >> 6 & 0x3F));
                    buffer[offset++] = (byte)(0x80 | (char1 >> 0 & 0x3F));
                }
                char1 = 0;
            }
        }
    }
    
    public static LinkedBuffer writeUTF8(final CharSequence charSequence, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        final int length = charSequence.length();
        if (length == 0) {
            return linkedBuffer;
        }
        return (linkedBuffer.offset + length > linkedBuffer.buffer.length) ? writeUTF8(charSequence, 0, length, linkedBuffer.buffer, linkedBuffer.offset, linkedBuffer.buffer.length, writeSession, linkedBuffer) : writeUTF8(charSequence, 0, length, writeSession, linkedBuffer);
    }
    
    public static LinkedBuffer writeAscii(final CharSequence charSequence, final WriteSession writeSession, LinkedBuffer linkedBuffer) {
        final int length = charSequence.length();
        if (length == 0) {
            return linkedBuffer;
        }
        byte[] buffer = linkedBuffer.buffer;
        int offset = linkedBuffer.offset;
        int n = linkedBuffer.buffer.length;
        writeSession.size += length;
        if (offset + length > n) {
            for (int i = 0; i < length; ++i) {
                if (offset == n) {
                    linkedBuffer.offset = offset;
                    offset = 0;
                    n = writeSession.nextBufferSize;
                    buffer = new byte[n];
                    linkedBuffer = new LinkedBuffer(buffer, 0, linkedBuffer);
                }
                buffer[offset++] = (byte)charSequence.charAt(i);
            }
        }
        else {
            for (int j = 0; j < length; ++j) {
                buffer[offset++] = (byte)charSequence.charAt(j);
            }
        }
        linkedBuffer.offset = offset;
        return linkedBuffer;
    }
    
    static void writeFixed2ByteInt(final int n, final byte[] array, int n2, final boolean b) {
        if (b) {
            array[n2++] = (byte)n;
            array[n2] = (byte)(n >>> 8 & 0xFF);
        }
        else {
            array[n2++] = (byte)(n >>> 8 & 0xFF);
            array[n2] = (byte)n;
        }
    }
    
    public static LinkedBuffer writeUTF8FixedDelimited(final CharSequence charSequence, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        return writeUTF8FixedDelimited(charSequence, false, writeSession, linkedBuffer);
    }
    
    public static LinkedBuffer writeUTF8FixedDelimited(final CharSequence charSequence, final boolean b, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        final int size = writeSession.size;
        final int length = charSequence.length();
        final int offset = linkedBuffer.offset + 2;
        if (offset > linkedBuffer.buffer.length) {
            final LinkedBuffer linkedBuffer2 = new LinkedBuffer((length + 2 > writeSession.nextBufferSize) ? (length + 2) : writeSession.nextBufferSize, linkedBuffer);
            linkedBuffer2.offset = 2;
            if (length == 0) {
                writeFixed2ByteInt(0, linkedBuffer2.buffer, 0, b);
                writeSession.size += 2;
                return linkedBuffer2;
            }
            final LinkedBuffer writeUTF8 = writeUTF8(charSequence, 0, length, writeSession, linkedBuffer2);
            writeFixed2ByteInt(writeSession.size - size, linkedBuffer2.buffer, 0, b);
            writeSession.size += 2;
            return writeUTF8;
        }
        else {
            if (length == 0) {
                writeFixed2ByteInt(0, linkedBuffer.buffer, linkedBuffer.offset, b);
                linkedBuffer.offset = offset;
                writeSession.size += 2;
                return linkedBuffer;
            }
            if (offset + length > linkedBuffer.buffer.length) {
                linkedBuffer.offset = offset;
                final LinkedBuffer writeUTF9 = writeUTF8(charSequence, 0, length, linkedBuffer.buffer, offset, linkedBuffer.buffer.length, writeSession, linkedBuffer);
                writeFixed2ByteInt(writeSession.size - size, linkedBuffer.buffer, offset - 2, b);
                writeSession.size += 2;
                return writeUTF9;
            }
            linkedBuffer.offset = offset;
            final LinkedBuffer writeUTF10 = writeUTF8(charSequence, 0, length, writeSession, linkedBuffer);
            writeFixed2ByteInt(writeSession.size - size, linkedBuffer.buffer, offset - 2, b);
            writeSession.size += 2;
            return writeUTF10;
        }
    }
    
    private static LinkedBuffer writeUTF8OneByteDelimited(final CharSequence charSequence, final int n, final int n2, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        final int size = writeSession.size;
        if (linkedBuffer.offset == linkedBuffer.buffer.length) {
            final LinkedBuffer linkedBuffer2 = new LinkedBuffer((n2 + 1 > writeSession.nextBufferSize) ? (n2 + 1) : writeSession.nextBufferSize, linkedBuffer);
            linkedBuffer2.offset = 1;
            final LinkedBuffer writeUTF8 = writeUTF8(charSequence, n, n2, writeSession, linkedBuffer2);
            linkedBuffer2.buffer[0] = (byte)(writeSession.size - size);
            ++writeSession.size;
            return writeUTF8;
        }
        final int n3 = linkedBuffer.offset + 1;
        if (n3 + n2 > linkedBuffer.buffer.length) {
            linkedBuffer.offset = n3;
            final byte[] buffer = linkedBuffer.buffer;
            final LinkedBuffer writeUTF9 = writeUTF8(charSequence, n, n2, buffer, n3, buffer.length, writeSession, linkedBuffer);
            buffer[n3 - 1] = (byte)(writeSession.size - size);
            ++writeSession.size;
            return writeUTF9;
        }
        linkedBuffer.offset = n3;
        final LinkedBuffer writeUTF10 = writeUTF8(charSequence, n, n2, writeSession, linkedBuffer);
        linkedBuffer.buffer[n3 - 1] = (byte)(writeSession.size - size);
        ++writeSession.size;
        return writeUTF10;
    }
    
    private static LinkedBuffer writeUTF8VarDelimited(final CharSequence charSequence, final int n, final int n2, final int n3, int n4, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        final int size = writeSession.size;
        int offset = linkedBuffer.offset;
        final int n5 = offset + n4;
        if (n5 > linkedBuffer.buffer.length) {
            final LinkedBuffer linkedBuffer2 = new LinkedBuffer((n2 + n4 > writeSession.nextBufferSize) ? (n2 + n4) : writeSession.nextBufferSize, linkedBuffer);
            int start = linkedBuffer2.start;
            final int n6 = linkedBuffer2.offset = start + n4;
            final LinkedBuffer writeUTF8 = writeUTF8(charSequence, n, n2, writeSession, linkedBuffer2);
            int n7 = writeSession.size - size;
            if (n7 < n3) {
                System.arraycopy(linkedBuffer2.buffer, n6, linkedBuffer2.buffer, n6 - 1, linkedBuffer2.offset - n6);
                --n4;
                final LinkedBuffer linkedBuffer3 = linkedBuffer2;
                --linkedBuffer3.offset;
            }
            writeSession.size += n4;
            while (--n4 > 0) {
                linkedBuffer2.buffer[start++] = (byte)((n7 & 0x7F) | 0x80);
                n7 >>>= 7;
            }
            linkedBuffer2.buffer[start] = (byte)n7;
            return writeUTF8;
        }
        if (n5 + n2 > linkedBuffer.buffer.length) {
            linkedBuffer.offset = n5;
            final LinkedBuffer writeUTF9 = writeUTF8(charSequence, n, n2, linkedBuffer.buffer, n5, linkedBuffer.buffer.length, writeSession, linkedBuffer);
            int n8 = writeSession.size - size;
            if (n8 < n3) {
                System.arraycopy(linkedBuffer.buffer, n5, linkedBuffer.buffer, n5 - 1, linkedBuffer.offset - n5);
                --n4;
                --linkedBuffer.offset;
            }
            writeSession.size += n4;
            while (--n4 > 0) {
                linkedBuffer.buffer[offset++] = (byte)((n8 & 0x7F) | 0x80);
                n8 >>>= 7;
            }
            linkedBuffer.buffer[offset] = (byte)n8;
            return writeUTF9;
        }
        linkedBuffer.offset = n5;
        final LinkedBuffer writeUTF10 = writeUTF8(charSequence, n, n2, writeSession, linkedBuffer);
        int n9 = writeSession.size - size;
        if (n9 < n3) {
            System.arraycopy(linkedBuffer.buffer, n5, linkedBuffer.buffer, n5 - 1, linkedBuffer.offset - n5);
            --n4;
            --linkedBuffer.offset;
        }
        writeSession.size += n4;
        while (--n4 > 0) {
            linkedBuffer.buffer[offset++] = (byte)((n9 & 0x7F) | 0x80);
            n9 >>>= 7;
        }
        linkedBuffer.buffer[offset] = (byte)n9;
        return writeUTF10;
    }
    
    public static LinkedBuffer writeUTF8VarDelimited(final CharSequence charSequence, final WriteSession writeSession, LinkedBuffer linkedBuffer) {
        final int length = charSequence.length();
        if (length == 0) {
            if (linkedBuffer.offset == linkedBuffer.buffer.length) {
                linkedBuffer = new LinkedBuffer(writeSession.nextBufferSize, linkedBuffer);
            }
            linkedBuffer.buffer[linkedBuffer.offset++] = 0;
            ++writeSession.size;
            return linkedBuffer;
        }
        if (length < 43) {
            return writeUTF8OneByteDelimited(charSequence, 0, length, writeSession, linkedBuffer);
        }
        if (length < 5462) {
            return writeUTF8VarDelimited(charSequence, 0, length, 128, 2, writeSession, linkedBuffer);
        }
        if (length < 699051) {
            return writeUTF8VarDelimited(charSequence, 0, length, 16384, 3, writeSession, linkedBuffer);
        }
        if (length < 89478486) {
            return writeUTF8VarDelimited(charSequence, 0, length, 2097152, 4, writeSession, linkedBuffer);
        }
        return writeUTF8VarDelimited(charSequence, 0, length, 268435456, 5, writeSession, linkedBuffer);
    }
    
    public static char highSurrogate(final int n) {
        return (char)((n >>> 10) + 55232);
    }
    
    public static char lowSurrogate(final int n) {
        return (char)((n & 0x3FF) + 56320);
    }
    
    static {
        sizeTable = new int[] { 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, Integer.MAX_VALUE };
        DigitTens = new char[] { '0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '2', '2', '2', '2', '2', '2', '2', '2', '2', '2', '3', '3', '3', '3', '3', '3', '3', '3', '3', '3', '4', '4', '4', '4', '4', '4', '4', '4', '4', '4', '5', '5', '5', '5', '5', '5', '5', '5', '5', '5', '6', '6', '6', '6', '6', '6', '6', '6', '6', '6', '7', '7', '7', '7', '7', '7', '7', '7', '7', '7', '8', '8', '8', '8', '8', '8', '8', '8', '8', '8', '9', '9', '9', '9', '9', '9', '9', '9', '9', '9' };
        DigitOnes = new char[] { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9' };
        digits = new char[] { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z' };
        INT_MIN_VALUE = new byte[] { 45, 50, 49, 52, 55, 52, 56, 51, 54, 52, 56 };
        LONG_MIN_VALUE = new byte[] { 45, 57, 50, 50, 51, 51, 55, 50, 48, 51, 54, 56, 53, 52, 55, 55, 53, 56, 48, 56 };
    }
}
