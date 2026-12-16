// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore;

import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcException;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.util.Map;
import java.text.MessageFormat;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.io.EOFException;
import java.nio.channels.FileChannel;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

public final class DataUtils
{
    public static final int ERROR_READING_FAILED = 1;
    public static final int ERROR_WRITING_FAILED = 2;
    public static final int ERROR_INTERNAL = 3;
    public static final int ERROR_CLOSED = 4;
    public static final int ERROR_UNSUPPORTED_FORMAT = 5;
    public static final int ERROR_FILE_CORRUPT = 6;
    public static final int ERROR_FILE_LOCKED = 7;
    public static final int ERROR_SERIALIZATION = 8;
    public static final int ERROR_CHUNK_NOT_FOUND = 9;
    public static final int ERROR_BLOCK_NOT_FOUND = 50;
    public static final int ERROR_TRANSACTION_CORRUPT = 100;
    public static final int ERROR_TRANSACTION_LOCKED = 101;
    public static final int ERROR_TOO_MANY_OPEN_TRANSACTIONS = 102;
    public static final int ERROR_TRANSACTION_ILLEGAL_STATE = 103;
    public static final int ERROR_TRANSACTION_TOO_BIG = 104;
    public static final int ERROR_TRANSACTIONS_DEADLOCK = 105;
    public static final int ERROR_UNKNOWN_DATA_TYPE = 106;
    public static final int PAGE_TYPE_LEAF = 0;
    public static final int PAGE_TYPE_NODE = 1;
    public static final int PAGE_COMPRESSED = 2;
    public static final int PAGE_COMPRESSED_HIGH = 6;
    public static final int PAGE_HAS_PAGE_NO = 8;
    public static final int MAX_VAR_INT_LEN = 5;
    public static final int MAX_VAR_LONG_LEN = 10;
    public static final int COMPRESSED_VAR_INT_MAX = 2097151;
    public static final long COMPRESSED_VAR_LONG_MAX = 562949953421311L;
    public static final int PAGE_LARGE = 2097152;
    public static final String META_CHUNK = "chunk.";
    public static final String META_ROOT = "root.";
    public static final String META_NAME = "name.";
    public static final String META_MAP = "map.";
    
    public static int getVarIntLen(final int n) {
        if ((n & 0xFFFFFF80) == 0x0) {
            return 1;
        }
        if ((n & 0xFFFFC000) == 0x0) {
            return 2;
        }
        if ((n & 0xFFE00000) == 0x0) {
            return 3;
        }
        if ((n & 0xF0000000) == 0x0) {
            return 4;
        }
        return 5;
    }
    
    public static int getVarLongLen(long n) {
        int n2 = 1;
        while (true) {
            n >>>= 7;
            if (n == 0L) {
                break;
            }
            ++n2;
        }
        return n2;
    }
    
    public static int readVarInt(final ByteBuffer byteBuffer) {
        final byte value = byteBuffer.get();
        if (value >= 0) {
            return value;
        }
        return readVarIntRest(byteBuffer, value);
    }
    
    private static int readVarIntRest(final ByteBuffer byteBuffer, int n) {
        final int n2 = n & 0x7F;
        n = byteBuffer.get();
        if (n >= 0) {
            return n2 | n << 7;
        }
        final int n3 = n2 | (n & 0x7F) << 7;
        n = byteBuffer.get();
        if (n >= 0) {
            return n3 | n << 14;
        }
        final int n4 = n3 | (n & 0x7F) << 14;
        n = byteBuffer.get();
        if (n >= 0) {
            return n4 | n << 21;
        }
        return n4 | ((n & 0x7F) << 21 | byteBuffer.get() << 28);
    }
    
    public static long readVarLong(final ByteBuffer byteBuffer) {
        final long n = byteBuffer.get();
        if (n >= 0L) {
            return n;
        }
        long n2 = n & 0x7FL;
        for (int i = 7; i < 64; i += 7) {
            final long n3 = byteBuffer.get();
            n2 |= (n3 & 0x7FL) << i;
            if (n3 >= 0L) {
                break;
            }
        }
        return n2;
    }
    
    public static void writeVarInt(final OutputStream outputStream, int n) throws IOException {
        while ((n & 0xFFFFFF80) != 0x0) {
            outputStream.write((byte)(n | 0x80));
            n >>>= 7;
        }
        outputStream.write((byte)n);
    }
    
    public static void writeVarInt(final ByteBuffer byteBuffer, int n) {
        while ((n & 0xFFFFFF80) != 0x0) {
            byteBuffer.put((byte)(n | 0x80));
            n >>>= 7;
        }
        byteBuffer.put((byte)n);
    }
    
    public static void writeStringData(final ByteBuffer byteBuffer, final String s, final int n) {
        for (int i = 0; i < n; ++i) {
            final char char1 = s.charAt(i);
            if (char1 < '\u0080') {
                byteBuffer.put((byte)char1);
            }
            else if (char1 >= '\u0800') {
                byteBuffer.put((byte)(0xE0 | char1 >> 12));
                byteBuffer.put((byte)(char1 >> 6 & 0x3F));
                byteBuffer.put((byte)(char1 & '?'));
            }
            else {
                byteBuffer.put((byte)(0xC0 | char1 >> 6));
                byteBuffer.put((byte)(char1 & '?'));
            }
        }
    }
    
    public static String readString(final ByteBuffer byteBuffer) {
        return readString(byteBuffer, readVarInt(byteBuffer));
    }
    
    public static String readString(final ByteBuffer byteBuffer, final int n) {
        final char[] value = new char[n];
        for (int i = 0; i < n; ++i) {
            final int n2 = byteBuffer.get() & 0xFF;
            if (n2 < 128) {
                value[i] = (char)n2;
            }
            else if (n2 >= 224) {
                value[i] = (char)(((n2 & 0xF) << 12) + ((byteBuffer.get() & 0x3F) << 6) + (byteBuffer.get() & 0x3F));
            }
            else {
                value[i] = (char)(((n2 & 0x1F) << 6) + (byteBuffer.get() & 0x3F));
            }
        }
        return new String(value);
    }
    
    public static void writeVarLong(final ByteBuffer byteBuffer, long n) {
        while ((n & 0xFFFFFFFFFFFFFF80L) != 0x0L) {
            byteBuffer.put((byte)(n | 0x80L));
            n >>>= 7;
        }
        byteBuffer.put((byte)n);
    }
    
    public static void writeVarLong(final OutputStream outputStream, long n) throws IOException {
        while ((n & 0xFFFFFFFFFFFFFF80L) != 0x0L) {
            outputStream.write((byte)(n | 0x80L));
            n >>>= 7;
        }
        outputStream.write((byte)n);
    }
    
    public static void copyWithGap(final Object o, final Object o2, final int n, final int n2) {
        if (n2 > 0) {
            System.arraycopy(o, 0, o2, 0, n2);
        }
        if (n2 < n) {
            System.arraycopy(o, n2, o2, n2 + 1, n - n2);
        }
    }
    
    public static void copyExcept(final Object o, final Object o2, final int n, final int n2) {
        if (n2 > 0 && n > 0) {
            System.arraycopy(o, 0, o2, 0, n2);
        }
        if (n2 < n) {
            System.arraycopy(o, n2 + 1, o2, n2, n - n2 - 1);
        }
    }
    
    public static void readFully(final FileChannel fileChannel, long l, final ByteBuffer byteBuffer) {
        try {
            do {
                final int read = fileChannel.read(byteBuffer, l);
                if (read < 0) {
                    throw new EOFException();
                }
                l += read;
            } while (byteBuffer.remaining() > 0);
            byteBuffer.rewind();
        }
        catch (final IOException ex) {
            long size;
            try {
                size = fileChannel.size();
            }
            catch (final IOException ex2) {
                size = -1L;
            }
            throw newMVStoreException(1, "Reading from file {0} failed at {1} (length {2}), read {3}, remaining {4}", fileChannel, l, size, byteBuffer.position(), byteBuffer.remaining(), ex);
        }
    }
    
    public static void writeFully(final FileChannel fileChannel, final long l, final ByteBuffer byteBuffer) {
        try {
            int n = 0;
            do {
                n += fileChannel.write(byteBuffer, l + n);
            } while (byteBuffer.remaining() > 0);
        }
        catch (final IOException ex) {
            throw newMVStoreException(2, "Writing to {0} failed; length {1} at {2}", fileChannel, byteBuffer.remaining(), l, ex);
        }
    }
    
    public static int encodeLength(final int i) {
        if (i <= 32) {
            return 0;
        }
        final int numberOfLeadingZeros = Integer.numberOfLeadingZeros(i);
        final int n = i << numberOfLeadingZeros + 1;
        int n2 = numberOfLeadingZeros + numberOfLeadingZeros;
        if ((n & Integer.MIN_VALUE) != 0x0) {
            --n2;
        }
        if (n << 1 != 0) {
            --n2;
        }
        return Math.min(31, 52 - n2);
    }
    
    public static int getPageChunkId(final long n) {
        return (int)(n >>> 38);
    }
    
    public static int getPageMapId(final long n) {
        return (int)(n >>> 38);
    }
    
    public static int getPageMaxLength(final long n) {
        return decodePageLength((int)(n >> 1 & 0x1FL));
    }
    
    public static int decodePageLength(final int n) {
        if (n == 31) {
            return 2097152;
        }
        return 2 + (n & 0x1) << (n >> 1) + 4;
    }
    
    public static int getPageOffset(final long n) {
        return (int)(n >> 6);
    }
    
    public static int getPageType(final long n) {
        return (int)n & 0x1;
    }
    
    public static boolean isLeafPosition(final long n) {
        return getPageType(n) == 0;
    }
    
    public static boolean isPageSaved(final long n) {
        return (n & 0xFFFFFFFFFFFFFFFEL) != 0x0L;
    }
    
    static boolean isPageRemoved(final long n) {
        return n == 1L;
    }
    
    public static long getPagePos(final int n, final int n2, final int n3, final int n4) {
        return (long)n << 38 | (long)n2 << 6 | (long)(encodeLength(n3) << 1) | (long)n4;
    }
    
    public static long getPagePos(final int n, final long n2) {
        return (n2 & 0x3FFFFFFFFFL) | (long)n << 38;
    }
    
    public static long getTocElement(final int n, final int n2, final int n3, final int n4) {
        return (long)n << 38 | (long)n2 << 6 | (long)(encodeLength(n3) << 1) | (long)n4;
    }
    
    public static short getCheckValue(final int n) {
        return (short)(n >> 16 ^ n);
    }
    
    public static StringBuilder appendMap(final StringBuilder sb, final HashMap<String, ?> hashMap) {
        final Object[] array = hashMap.keySet().toArray();
        Arrays.sort(array);
        final Object[] array2 = array;
        for (int length = array2.length, i = 0; i < length; ++i) {
            final String key = (String)array2[i];
            final Object value = hashMap.get(key);
            if (value instanceof Long) {
                appendMap(sb, key, (long)value);
            }
            else if (value instanceof Integer) {
                appendMap(sb, key, (int)value);
            }
            else {
                appendMap(sb, key, value.toString());
            }
        }
        return sb;
    }
    
    private static StringBuilder appendMapKey(final StringBuilder sb, final String str) {
        if (sb.length() > 0) {
            sb.append(',');
        }
        return sb.append(str).append(':');
    }
    
    public static void appendMap(final StringBuilder sb, final String s, final String str) {
        appendMapKey(sb, s);
        if (str.indexOf(44) < 0 && str.indexOf(34) < 0) {
            sb.append(str);
        }
        else {
            sb.append('\"');
            for (int i = 0; i < str.length(); ++i) {
                final char char1 = str.charAt(i);
                if (char1 == '\"') {
                    sb.append('\\');
                }
                sb.append(char1);
            }
            sb.append('\"');
        }
    }
    
    public static void appendMap(final StringBuilder sb, final String s, final long i) {
        appendMapKey(sb, s).append(Long.toHexString(i));
    }
    
    public static void appendMap(final StringBuilder sb, final String s, final int i) {
        appendMapKey(sb, s).append(Integer.toHexString(i));
    }
    
    private static int parseMapValue(final StringBuilder sb, final String s, int i, final int n) {
        while (i < n) {
            final char char1 = s.charAt(i++);
            if (char1 == ',') {
                break;
            }
            if (char1 == '\"') {
                while (i < n) {
                    char c = s.charAt(i++);
                    if (c == '\\') {
                        if (i == n) {
                            throw newMVStoreException(6, "Not a map: {0}", s);
                        }
                        c = s.charAt(i++);
                    }
                    else if (c == '\"') {
                        break;
                    }
                    sb.append(c);
                }
            }
            else {
                sb.append(char1);
            }
        }
        return i;
    }
    
    public static HashMap<String, String> parseMap(final String s) {
        final HashMap hashMap = new HashMap();
        final StringBuilder sb = new StringBuilder();
        int i = 0;
        final int length = s.length();
        while (i < length) {
            final int beginIndex = i;
            int index = s.indexOf(58, i);
            if (index < 0) {
                throw newMVStoreException(6, "Not a map: {0}", s);
            }
            final String substring = s.substring(beginIndex, index++);
            i = parseMapValue(sb, s, index, length);
            hashMap.put(substring, sb.toString());
            sb.setLength();
        }
        return hashMap;
    }
    
    static HashMap<String, String> parseChecksummedMap(final byte[] bytes) {
        int offset;
        int length;
        for (offset = 0, length = bytes.length; offset < length && bytes[offset] <= 32; ++offset) {}
        while (offset < length && bytes[length - 1] <= 32) {
            --length;
        }
        final String s = new String(bytes, offset, length - offset, StandardCharsets.ISO_8859_1);
        final HashMap hashMap = new HashMap();
        final StringBuilder sb = new StringBuilder();
        int i = 0;
        final int length2 = s.length();
        while (i < length2) {
            final int n = i;
            int index = s.indexOf(58, i);
            if (index < 0) {
                return null;
            }
            if (index - n == 8 && s.regionMatches(n, "fletcher", 0, 8)) {
                parseMapValue(sb, s, index + 1, length2);
                if ((int)Long.parseLong(sb.toString(), 16) == getFletcher32(bytes, offset, n - 1)) {
                    return hashMap;
                }
                return null;
            }
            else {
                final String substring = s.substring(n, index++);
                i = parseMapValue(sb, s, index, length2);
                hashMap.put(substring, sb.toString());
                sb.setLength();
            }
        }
        return null;
    }
    
    public static String getMapName(final String s) {
        return getFromMap(s, "name");
    }
    
    public static String getFromMap(final String s, final String other) {
        final int length = other.length();
        int i = 0;
        final int length2 = s.length();
        while (i < length2) {
            final int toffset = i;
            i = s.indexOf(58, i);
            if (i < 0) {
                throw newMVStoreException(6, "Not a map: {0}", s);
            }
            if (i++ - toffset == length && s.regionMatches(toffset, other, 0, length)) {
                final StringBuilder sb = new StringBuilder();
                parseMapValue(sb, s, i, length2);
                return sb.toString();
            }
            while (i < length2) {
                final char char1 = s.charAt(i++);
                if (char1 == ',') {
                    break;
                }
                if (char1 != '\"') {
                    continue;
                }
                while (i < length2) {
                    final char char2 = s.charAt(i++);
                    if (char2 == '\\') {
                        if (i++ == length2) {
                            throw newMVStoreException(6, "Not a map: {0}", s);
                        }
                        continue;
                    }
                    else {
                        if (char2 == '\"') {
                            break;
                        }
                        continue;
                    }
                }
            }
        }
        return null;
    }
    
    public static int getFletcher32(final byte[] array, final int n, final int n2) {
        int n3 = 65535;
        int n4 = 65535;
        int i = n;
        final int b = n + (n2 & 0xFFFFFFFE);
        while (i < b) {
            while (i < Math.min(i + 720, b)) {
                n4 += (n3 += ((array[i++] & 0xFF) << 8 | (array[i++] & 0xFF)));
            }
            n3 = (n3 & 0xFFFF) + (n3 >>> 16);
            n4 = (n4 & 0xFFFF) + (n4 >>> 16);
        }
        if ((n2 & 0x1) != 0x0) {
            n4 += (n3 += (array[i] & 0xFF) << 8);
        }
        return (n4 & 0xFFFF) + (n4 >>> 16) << 16 | (n3 & 0xFFFF) + (n3 >>> 16);
    }
    
    public static void checkArgument(final boolean b, final String s, final Object... array) {
        if (!b) {
            throw newIllegalArgumentException(s, array);
        }
    }
    
    public static IllegalArgumentException newIllegalArgumentException(final String s, final Object... array) {
        return initCause(new IllegalArgumentException(formatMessage(0, s, array)), array);
    }
    
    public static UnsupportedOperationException newUnsupportedOperationException(final String s) {
        return new UnsupportedOperationException(formatMessage(0, s, new Object[0]));
    }
    
    public static MVStoreException newMVStoreException(final int n, final String s, final Object... array) {
        return initCause(new MVStoreException(n, formatMessage(n, s, array)), array);
    }
    
    private static <T extends Exception> T initCause(final T t, final Object... array) {
        final int length = array.length;
        if (length > 0) {
            final Object o = array[length - 1];
            if (o instanceof Throwable) {
                t.initCause((Throwable)o);
            }
        }
        return t;
    }
    
    public static String formatMessage(final int i, final String pattern, Object... arguments) {
        arguments = arguments.clone();
        for (int j = 0; j < arguments.length; ++j) {
            final Object o = arguments[j];
            if (!(o instanceof Exception)) {
                String string = (o == null) ? "null" : o.toString();
                if (string.length() > 1000) {
                    string = string.substring(0, 1000) + "...";
                }
                arguments[j] = string;
            }
        }
        return MessageFormat.format(pattern, arguments) + " [" + 2 + "." + 1 + "." + 214 + "/" + i + "]";
    }
    
    public static long readHexLong(final Map<String, ?> map, final String s, final long n) {
        final Object value = map.get(s);
        if (value == null) {
            return n;
        }
        if (value instanceof Long) {
            return (long)value;
        }
        try {
            return parseHexLong((String)value);
        }
        catch (final NumberFormatException ex) {
            throw newMVStoreException(6, "Error parsing the value {0}", value, ex);
        }
    }
    
    public static long parseHexLong(final String s) {
        try {
            if (s.length() == 16) {
                return Long.parseLong(s.substring(0, 8), 16) << 32 | Long.parseLong(s.substring(8, 16), 16);
            }
            return Long.parseLong(s, 16);
        }
        catch (final NumberFormatException ex) {
            throw newMVStoreException(6, "Error parsing the value {0}", s, ex);
        }
    }
    
    public static int parseHexInt(final String s) {
        try {
            return (int)Long.parseLong(s, 16);
        }
        catch (final NumberFormatException ex) {
            throw newMVStoreException(6, "Error parsing the value {0}", s, ex);
        }
    }
    
    static int readHexInt(final Map<String, ?> map, final String s, final int n) {
        final Object value = map.get(s);
        if (value == null) {
            return n;
        }
        if (value instanceof Integer) {
            return (int)value;
        }
        try {
            return (int)Long.parseLong((String)value, 16);
        }
        catch (final NumberFormatException ex) {
            throw newMVStoreException(6, "Error parsing the value {0}", value, ex);
        }
    }
    
    static byte[] parseHexBytes(final Map<String, ?> map, final String s) {
        final Object value = map.get(s);
        if (value == null) {
            return null;
        }
        return StringUtils.convertHexToBytes((String)value);
    }
    
    static int getConfigParam(final Map<String, ?> map, final String s, final int n) {
        final Object value = map.get(s);
        if (value instanceof Number) {
            return ((Number)value).intValue();
        }
        if (value != null) {
            try {
                return Integer.decode(value.toString());
            }
            catch (final NumberFormatException ex) {}
        }
        return n;
    }
    
    public static IOException convertToIOException(Throwable cause) {
        if (cause instanceof IOException) {
            return (IOException)cause;
        }
        if (cause instanceof JdbcException && cause.getCause() != null) {
            cause = cause.getCause();
        }
        return new IOException(cause.toString(), cause);
    }
}
