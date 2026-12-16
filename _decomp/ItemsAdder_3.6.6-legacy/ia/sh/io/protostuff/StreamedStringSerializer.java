// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.io.protostuff;

public final class StreamedStringSerializer
{
    private StreamedStringSerializer() {
    }
    
    public static LinkedBuffer writeInt(final int n, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        if (n == Integer.MIN_VALUE) {
            final int length = StringSerializer.INT_MIN_VALUE.length;
            writeSession.size += length;
            if (linkedBuffer.offset + length > linkedBuffer.buffer.length) {
                linkedBuffer.offset = writeSession.flush(linkedBuffer.buffer, linkedBuffer.start, linkedBuffer.offset - linkedBuffer.start);
            }
            System.arraycopy(StringSerializer.INT_MIN_VALUE, 0, linkedBuffer.buffer, linkedBuffer.offset, length);
            linkedBuffer.offset += length;
            return linkedBuffer;
        }
        final int n2 = (n < 0) ? (StringSerializer.stringSize(-n) + 1) : StringSerializer.stringSize(n);
        writeSession.size += n2;
        if (linkedBuffer.offset + n2 > linkedBuffer.buffer.length) {
            linkedBuffer.offset = writeSession.flush(linkedBuffer.buffer, linkedBuffer.start, linkedBuffer.offset - linkedBuffer.start);
        }
        StringSerializer.putBytesFromInt(n, linkedBuffer.offset, n2, linkedBuffer.buffer);
        linkedBuffer.offset += n2;
        return linkedBuffer;
    }
    
    public static LinkedBuffer writeLong(final long n, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        if (n == Long.MIN_VALUE) {
            final int length = StringSerializer.LONG_MIN_VALUE.length;
            writeSession.size += length;
            if (linkedBuffer.offset + length > linkedBuffer.buffer.length) {
                linkedBuffer.offset = writeSession.flush(linkedBuffer.buffer, linkedBuffer.start, linkedBuffer.offset - linkedBuffer.start);
            }
            System.arraycopy(StringSerializer.LONG_MIN_VALUE, 0, linkedBuffer.buffer, linkedBuffer.offset, length);
            linkedBuffer.offset += length;
            return linkedBuffer;
        }
        final int n2 = (n < 0L) ? (StringSerializer.stringSize(-n) + 1) : StringSerializer.stringSize(n);
        writeSession.size += n2;
        if (linkedBuffer.offset + n2 > linkedBuffer.buffer.length) {
            linkedBuffer.offset = writeSession.flush(linkedBuffer.buffer, linkedBuffer.start, linkedBuffer.offset - linkedBuffer.start);
        }
        StringSerializer.putBytesFromLong(n, linkedBuffer.offset, n2, linkedBuffer.buffer);
        linkedBuffer.offset += n2;
        return linkedBuffer;
    }
    
    public static LinkedBuffer writeFloat(final float f, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        return writeAscii(Float.toString(f), writeSession, linkedBuffer);
    }
    
    public static LinkedBuffer writeDouble(final double d, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        return writeAscii(Double.toString(d), writeSession, linkedBuffer);
    }
    
    public static LinkedBuffer writeUTF8(final CharSequence charSequence, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        final int length = charSequence.length();
        if (length == 0) {
            return linkedBuffer;
        }
        final byte[] buffer = linkedBuffer.buffer;
        final int length2 = buffer.length;
        int offset = linkedBuffer.offset;
        int i = 0;
        do {
            final char char1 = charSequence.charAt(i++);
            if (char1 < '\u0080') {
                if (offset == length2) {
                    writeSession.size += offset - linkedBuffer.offset;
                    offset = (linkedBuffer.offset = writeSession.flush(buffer, linkedBuffer.start, offset - linkedBuffer.start));
                }
                buffer[offset++] = (byte)char1;
            }
            else if (char1 < '\u0800') {
                if (offset + 2 > length2) {
                    writeSession.size += offset - linkedBuffer.offset;
                    offset = (linkedBuffer.offset = writeSession.flush(buffer, linkedBuffer.start, offset - linkedBuffer.start));
                }
                buffer[offset++] = (byte)(0xC0 | (char1 >> 6 & 0x1F));
                buffer[offset++] = (byte)(0x80 | (char1 >> 0 & 0x3F));
            }
            else if (Character.isHighSurrogate(char1) && i < length && Character.isLowSurrogate(charSequence.charAt(i))) {
                if (offset + 4 > buffer.length) {
                    writeSession.size += offset - linkedBuffer.offset;
                    offset = (linkedBuffer.offset = writeSession.flush(buffer, linkedBuffer.start, offset - linkedBuffer.start));
                }
                final int codePoint = Character.toCodePoint(char1, charSequence.charAt(i));
                buffer[offset++] = (byte)(0xF0 | (codePoint >> 18 & 0x7));
                buffer[offset++] = (byte)(0x80 | (codePoint >> 12 & 0x3F));
                buffer[offset++] = (byte)(0x80 | (codePoint >> 6 & 0x3F));
                buffer[offset++] = (byte)(0x80 | (codePoint >> 0 & 0x3F));
                ++i;
            }
            else {
                if (offset + 3 > length2) {
                    writeSession.size += offset - linkedBuffer.offset;
                    offset = (linkedBuffer.offset = writeSession.flush(buffer, linkedBuffer.start, offset - linkedBuffer.start));
                }
                buffer[offset++] = (byte)(0xE0 | (char1 >> 12 & 0xF));
                buffer[offset++] = (byte)(0x80 | (char1 >> 6 & 0x3F));
                buffer[offset++] = (byte)(0x80 | (char1 >> 0 & 0x3F));
            }
        } while (i < length);
        writeSession.size += offset - linkedBuffer.offset;
        linkedBuffer.offset = offset;
        return linkedBuffer;
    }
    
    public static LinkedBuffer writeAscii(final CharSequence charSequence, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        final int length = charSequence.length();
        if (length == 0) {
            return linkedBuffer;
        }
        int offset = linkedBuffer.offset;
        final int length2 = linkedBuffer.buffer.length;
        final byte[] buffer = linkedBuffer.buffer;
        writeSession.size += length;
        if (offset + length > length2) {
            int n = 0;
            final int start = linkedBuffer.start;
            final int n2 = length2 - start;
            int n3 = length2 - offset;
            int n4 = length - n3;
            while (n3-- > 0) {
                buffer[offset++] = (byte)charSequence.charAt(n++);
            }
            offset = writeSession.flush(buffer, start, n2);
            while (n4-- > 0) {
                if (offset == length2) {
                    offset = writeSession.flush(buffer, start, n2);
                }
                buffer[offset++] = (byte)charSequence.charAt(n++);
            }
        }
        else {
            for (int i = 0; i < length; ++i) {
                buffer[offset++] = (byte)charSequence.charAt(i);
            }
        }
        linkedBuffer.offset = offset;
        return linkedBuffer;
    }
    
    private static void flushAndReset(LinkedBuffer next, final WriteSession writeSession) {
        do {
            final int n;
            if ((n = next.offset - next.start) > 0) {
                next.offset = writeSession.flush(next, next.buffer, next.start, n);
            }
        } while ((next = next.next) != null);
    }
    
    public static LinkedBuffer writeUTF8FixedDelimited(final CharSequence charSequence, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        return writeUTF8FixedDelimited(charSequence, false, writeSession, linkedBuffer);
    }
    
    public static LinkedBuffer writeUTF8FixedDelimited(final CharSequence charSequence, final boolean b, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        final int size = writeSession.size;
        final int length = charSequence.length();
        int n = linkedBuffer.offset + 2;
        if (n + length > linkedBuffer.buffer.length) {
            linkedBuffer.offset = writeSession.flush(linkedBuffer.buffer, linkedBuffer.start, linkedBuffer.offset - linkedBuffer.start);
            n = linkedBuffer.offset + 2;
            if (length == 0) {
                StringSerializer.writeFixed2ByteInt(0, linkedBuffer.buffer, n - 2, b);
                linkedBuffer.offset = n;
                writeSession.size += 2;
                return linkedBuffer;
            }
            if (n + length > linkedBuffer.buffer.length) {
                linkedBuffer.offset = n;
                final LinkedBuffer writeUTF8 = StringSerializer.writeUTF8(charSequence, 0, length, linkedBuffer.buffer, n, linkedBuffer.buffer.length, writeSession, linkedBuffer);
                StringSerializer.writeFixed2ByteInt(writeSession.size - size, linkedBuffer.buffer, n - 2, b);
                writeSession.size += 2;
                assert writeUTF8 != linkedBuffer;
                flushAndReset(linkedBuffer, writeSession);
                return linkedBuffer;
            }
        }
        else if (length == 0) {
            StringSerializer.writeFixed2ByteInt(0, linkedBuffer.buffer, n - 2, b);
            linkedBuffer.offset = n;
            writeSession.size += 2;
            return linkedBuffer;
        }
        linkedBuffer.offset = n;
        final LinkedBuffer writeUTF9 = StringSerializer.writeUTF8(charSequence, 0, length, writeSession, linkedBuffer);
        StringSerializer.writeFixed2ByteInt(writeSession.size - size, linkedBuffer.buffer, n - 2, b);
        writeSession.size += 2;
        if (writeUTF9 != linkedBuffer) {
            flushAndReset(linkedBuffer, writeSession);
        }
        return linkedBuffer;
    }
    
    private static LinkedBuffer writeUTF8OneByteDelimited(final CharSequence charSequence, final int n, final int n2, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        final int size = writeSession.size;
        int offset = linkedBuffer.offset + 1;
        if (offset + n2 > linkedBuffer.buffer.length) {
            linkedBuffer.offset = writeSession.flush(linkedBuffer.buffer, linkedBuffer.start, linkedBuffer.offset - linkedBuffer.start);
            offset = linkedBuffer.offset + 1;
        }
        linkedBuffer.offset = offset;
        final LinkedBuffer writeUTF8 = StringSerializer.writeUTF8(charSequence, n, n2, writeSession, linkedBuffer);
        linkedBuffer.buffer[offset - 1] = (byte)(writeSession.size - size);
        ++writeSession.size;
        if (writeUTF8 != linkedBuffer) {
            flushAndReset(linkedBuffer, writeSession);
        }
        return linkedBuffer;
    }
    
    private static LinkedBuffer writeUTF8VarDelimited(final CharSequence charSequence, final int n, final int n2, final int n3, int n4, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        final int size = writeSession.size;
        int n5 = linkedBuffer.offset;
        int n6 = n5 + n4;
        if (n6 + n2 > linkedBuffer.buffer.length) {
            n5 = writeSession.flush(linkedBuffer.buffer, linkedBuffer.start, linkedBuffer.offset - linkedBuffer.start);
            n6 = n5 + n4;
            if (n6 + n2 > linkedBuffer.buffer.length) {
                linkedBuffer.offset = n6;
                final LinkedBuffer writeUTF8 = StringSerializer.writeUTF8(charSequence, n, n2, linkedBuffer.buffer, n6, linkedBuffer.buffer.length, writeSession, linkedBuffer);
                int n7 = writeSession.size - size;
                if (n7 < n3) {
                    writeSession.size += --n4;
                    int n8 = ++n5;
                    while (--n4 > 0) {
                        linkedBuffer.buffer[n8++] = (byte)((n7 & 0x7F) | 0x80);
                        n7 >>>= 7;
                    }
                    linkedBuffer.buffer[n8] = (byte)n7;
                    linkedBuffer.offset = writeSession.flush(linkedBuffer, linkedBuffer.buffer, n5, linkedBuffer.offset - n5);
                    assert writeUTF8 != linkedBuffer;
                    flushAndReset(linkedBuffer.next, writeSession);
                    return linkedBuffer;
                }
                else {
                    writeSession.size += n4;
                    while (--n4 > 0) {
                        linkedBuffer.buffer[n5++] = (byte)((n7 & 0x7F) | 0x80);
                        n7 >>>= 7;
                    }
                    linkedBuffer.buffer[n5] = (byte)n7;
                    assert writeUTF8 != linkedBuffer;
                    flushAndReset(linkedBuffer, writeSession);
                    return linkedBuffer;
                }
            }
        }
        linkedBuffer.offset = n6;
        final LinkedBuffer writeUTF9 = StringSerializer.writeUTF8(charSequence, n, n2, writeSession, linkedBuffer);
        int n9 = writeSession.size - size;
        if (n9 < n3) {
            if (writeUTF9 != linkedBuffer || n4 != 2) {
                writeSession.size += --n4;
                final int n10 = n5;
                int n11 = ++n5;
                while (--n4 > 0) {
                    linkedBuffer.buffer[n11++] = (byte)((n9 & 0x7F) | 0x80);
                    n9 >>>= 7;
                }
                linkedBuffer.buffer[n11] = (byte)n9;
                if (n10 == linkedBuffer.start) {
                    linkedBuffer.offset = writeSession.flush(linkedBuffer, linkedBuffer.buffer, n5, linkedBuffer.offset - n5);
                }
                else {
                    linkedBuffer.offset = writeSession.flush(linkedBuffer.buffer, linkedBuffer.start, n10 - linkedBuffer.start, linkedBuffer.buffer, n5, linkedBuffer.offset - n5);
                }
                if (writeUTF9 != linkedBuffer) {
                    flushAndReset(linkedBuffer.next, writeSession);
                }
                return linkedBuffer;
            }
            System.arraycopy(linkedBuffer.buffer, n6, linkedBuffer.buffer, n6 - 1, linkedBuffer.offset - n6);
            --n4;
            --linkedBuffer.offset;
        }
        writeSession.size += n4;
        while (--n4 > 0) {
            linkedBuffer.buffer[n5++] = (byte)((n9 & 0x7F) | 0x80);
            n9 >>>= 7;
        }
        linkedBuffer.buffer[n5] = (byte)n9;
        if (writeUTF9 != linkedBuffer) {
            flushAndReset(linkedBuffer, writeSession);
        }
        return linkedBuffer;
    }
    
    public static LinkedBuffer writeUTF8VarDelimited(final CharSequence charSequence, final WriteSession writeSession, final LinkedBuffer linkedBuffer) {
        final int length = charSequence.length();
        if (length == 0) {
            if (linkedBuffer.offset == linkedBuffer.buffer.length) {
                linkedBuffer.offset = writeSession.flush(linkedBuffer.buffer, linkedBuffer.start, linkedBuffer.offset - linkedBuffer.start);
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
}
