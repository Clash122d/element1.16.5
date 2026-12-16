// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.ArrayList;
import java.nio.charset.StandardCharsets;
import java.net.URLEncoder;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import java.util.concurrent.TimeUnit;
import java.lang.ref.SoftReference;

public class StringUtils
{
    private static SoftReference<String[]> softCache;
    private static long softCacheCreatedNs;
    private static final char[] HEX;
    private static final int[] HEX_DECODE;
    private static final int TO_UPPER_CACHE_LENGTH = 2048;
    private static final int TO_UPPER_CACHE_MAX_ENTRY_LENGTH = 64;
    private static final String[][] TO_UPPER_CACHE;
    
    private StringUtils() {
    }
    
    private static String[] getCache() {
        if (StringUtils.softCache != null) {
            final String[] array = StringUtils.softCache.get();
            if (array != null) {
                return array;
            }
        }
        final long nanoTime = System.nanoTime();
        if (StringUtils.softCacheCreatedNs != 0L && nanoTime - StringUtils.softCacheCreatedNs < TimeUnit.SECONDS.toNanos(5L)) {
            return null;
        }
        try {
            final String[] referent = new String[SysProperties.OBJECT_CACHE_SIZE];
            StringUtils.softCache = new SoftReference<String[]>(referent);
            return referent;
        }
        finally {
            StringUtils.softCacheCreatedNs = System.nanoTime();
        }
    }
    
    public static String toUpperEnglish(final String anObject) {
        if (anObject.length() > 64) {
            return anObject.toUpperCase(Locale.ENGLISH);
        }
        final int n = anObject.hashCode() & 0x7FF;
        final String[] array = StringUtils.TO_UPPER_CACHE[n];
        if (array != null && array[0].equals(anObject)) {
            return array[1];
        }
        final String upperCase = anObject.toUpperCase(Locale.ENGLISH);
        StringUtils.TO_UPPER_CACHE[n] = new String[] { anObject, upperCase };
        return upperCase;
    }
    
    public static String toLowerEnglish(final String s) {
        return s.toLowerCase(Locale.ENGLISH);
    }
    
    public static String quoteStringSQL(final String s) {
        if (s == null) {
            return "NULL";
        }
        return quoteStringSQL(new StringBuilder(s.length() + 2), s).toString();
    }
    
    public static StringBuilder quoteStringSQL(final StringBuilder sb, final String s) {
        if (s == null) {
            return sb.append("NULL");
        }
        return quoteIdentifierOrLiteral(sb, s, '\'');
    }
    
    public static String decodeUnicodeStringSQL(final String s, final int n) {
        final int length = s.length();
        final StringBuilder sb = new StringBuilder(length);
        int i = 0;
        while (i < length) {
            int codePoint = s.codePointAt(i);
            i += Character.charCount(codePoint);
            if (codePoint == n) {
                if (i >= length) {
                    throw getFormatException(s, i);
                }
                codePoint = s.codePointAt(i);
                if (codePoint == n) {
                    i += Character.charCount(codePoint);
                }
                else {
                    if (i + 4 > length) {
                        throw getFormatException(s, i);
                    }
                    final char char1 = s.charAt(i);
                    try {
                        if (char1 == '+') {
                            if (i + 7 > length) {
                                throw getFormatException(s, i);
                            }
                            final int beginIndex = i + 1;
                            i += 7;
                            codePoint = Integer.parseUnsignedInt(s.substring(beginIndex, i), 16);
                        }
                        else {
                            final int beginIndex2 = i;
                            i += 4;
                            codePoint = Integer.parseUnsignedInt(s.substring(beginIndex2, i), 16);
                        }
                    }
                    catch (final NumberFormatException ex) {
                        throw getFormatException(s, i);
                    }
                }
            }
            sb.appendCodePoint(codePoint);
        }
        return sb.toString();
    }
    
    public static String javaEncode(final String s) {
        final StringBuilder sb = new StringBuilder(s.length());
        javaEncode(s, sb, false);
        return sb.toString();
    }
    
    public static void javaEncode(final String s, final StringBuilder sb, final boolean b) {
        for (int length = s.length(), i = 0; i < length; ++i) {
            final char char1 = s.charAt(i);
            switch (char1) {
                case 9: {
                    sb.append("\\t");
                    break;
                }
                case 10: {
                    sb.append("\\n");
                    break;
                }
                case 12: {
                    sb.append("\\f");
                    break;
                }
                case 13: {
                    sb.append("\\r");
                    break;
                }
                case 34: {
                    sb.append("\\\"");
                    break;
                }
                case 39: {
                    if (b) {
                        sb.append('\'');
                    }
                    sb.append('\'');
                    break;
                }
                case 92: {
                    sb.append("\\\\");
                    break;
                }
                default: {
                    if (char1 >= ' ' && char1 < '\u0080') {
                        sb.append(char1);
                        break;
                    }
                    sb.append("\\u").append(StringUtils.HEX[char1 >>> 12]).append(StringUtils.HEX[char1 >>> 8 & 0xF]).append(StringUtils.HEX[char1 >>> 4 & 0xF]).append(StringUtils.HEX[char1 & '\u000f']);
                    break;
                }
            }
        }
    }
    
    public static String addAsterisk(String string, int min) {
        if (string != null) {
            final int length = string.length();
            min = Math.min(min, length);
            string = new StringBuilder(length + 3).append(string, 0, min).append("[*]").append(string, min, length).toString();
        }
        return string;
    }
    
    private static DbException getFormatException(final String s, final int n) {
        return DbException.get(90095, addAsterisk(s, n));
    }
    
    public static String javaDecode(final String s) {
        final int length = s.length();
        final StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; ++i) {
            final char char1 = s.charAt(i);
            if (char1 == '\\') {
                if (i + 1 >= s.length()) {
                    throw getFormatException(s, i);
                }
                final char char2 = s.charAt(++i);
                switch (char2) {
                    case 116: {
                        sb.append('\t');
                        break;
                    }
                    case 114: {
                        sb.append('\r');
                        break;
                    }
                    case 110: {
                        sb.append('\n');
                        break;
                    }
                    case 98: {
                        sb.append('\b');
                        break;
                    }
                    case 102: {
                        sb.append('\f');
                        break;
                    }
                    case 35: {
                        sb.append('#');
                        break;
                    }
                    case 61: {
                        sb.append('=');
                        break;
                    }
                    case 58: {
                        sb.append(':');
                        break;
                    }
                    case 34: {
                        sb.append('\"');
                        break;
                    }
                    case 92: {
                        sb.append('\\');
                        break;
                    }
                    case 117: {
                        if (i + 4 >= length) {
                            throw getFormatException(s, i);
                        }
                        char c;
                        try {
                            c = (char)Integer.parseInt(s.substring(i + 1, i + 5), 16);
                        }
                        catch (final NumberFormatException ex) {
                            throw getFormatException(s, i);
                        }
                        i += 4;
                        sb.append(c);
                        break;
                    }
                    default: {
                        if (char2 >= '0' && char2 <= '9' && i + 2 < length) {
                            char c2;
                            try {
                                c2 = (char)Integer.parseInt(s.substring(i, i + 3), 8);
                            }
                            catch (final NumberFormatException ex2) {
                                throw getFormatException(s, i);
                            }
                            i += 2;
                            sb.append(c2);
                            break;
                        }
                        throw getFormatException(s, i);
                    }
                }
            }
            else {
                sb.append(char1);
            }
        }
        return sb.toString();
    }
    
    public static String quoteJavaString(final String s) {
        if (s == null) {
            return "null";
        }
        final StringBuilder append = new StringBuilder(s.length() + 2).append('\"');
        javaEncode(s, append, false);
        return append.append('\"').toString();
    }
    
    public static String quoteJavaStringArray(final String[] array) {
        if (array == null) {
            return "null";
        }
        final StringBuilder sb = new StringBuilder("new String[]{");
        for (int i = 0; i < array.length; ++i) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(quoteJavaString(array[i]));
        }
        return sb.append('}').toString();
    }
    
    public static String quoteJavaIntArray(final int[] array) {
        if (array == null) {
            return "null";
        }
        final StringBuilder sb = new StringBuilder("new int[]{");
        for (int i = 0; i < array.length; ++i) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(array[i]);
        }
        return sb.append('}').toString();
    }
    
    public static String urlEncode(final String s) {
        try {
            return URLEncoder.encode(s, "UTF-8");
        }
        catch (final Exception ex) {
            throw DbException.convert(ex);
        }
    }
    
    public static String urlDecode(final String str) {
        final int length = str.length();
        final byte[] bytes = new byte[length];
        int length2 = 0;
        for (int i = 0; i < length; ++i) {
            final char char1 = str.charAt(i);
            if (char1 == '+') {
                bytes[length2++] = 32;
            }
            else if (char1 == '%') {
                bytes[length2++] = (byte)Integer.parseInt(str.substring(i + 1, i + 3), 16);
                i += 2;
            }
            else {
                if (char1 > '\u007f' || char1 < ' ') {
                    throw new IllegalArgumentException("Unexpected char " + (int)char1 + " decoding " + str);
                }
                bytes[length2++] = (byte)char1;
            }
        }
        return new String(bytes, 0, length2, StandardCharsets.UTF_8);
    }
    
    public static String[] arraySplit(final String s, final char c, final boolean b) {
        if (s == null) {
            return null;
        }
        final int length = s.length();
        if (length == 0) {
            return new String[0];
        }
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        final StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; ++i) {
            final char char1 = s.charAt(i);
            if (char1 == c) {
                final String string = sb.toString();
                smallArrayList.add(b ? string.trim() : string);
                sb.setLength();
            }
            else if (char1 == '\\' && i < length - 1) {
                sb.append(s.charAt(++i));
            }
            else {
                sb.append(char1);
            }
        }
        final String string2 = sb.toString();
        smallArrayList.add(b ? string2.trim() : string2);
        return smallArrayList.toArray(new String[0]);
    }
    
    public static String arrayCombine(final String[] array, final char c) {
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < array.length; ++i) {
            if (i > 0) {
                sb.append(c);
            }
            final String s = array[i];
            if (s != null) {
                for (int j = 0; j < s.length(); ++j) {
                    final char char1 = s.charAt(j);
                    if (char1 == '\\' || char1 == c) {
                        sb.append('\\');
                    }
                    sb.append(char1);
                }
            }
        }
        return sb.toString();
    }
    
    public static String xmlAttr(final String str, final String s) {
        return " " + str + "=\"" + xmlText(s) + "\"";
    }
    
    public static String xmlNode(final String s, final String s2, final String s3) {
        return xmlNode(s, s2, s3, true);
    }
    
    public static String xmlNode(final String s, final String str, final String str2, final boolean b) {
        final StringBuilder sb = new StringBuilder();
        sb.append('<').append(s);
        if (str != null) {
            sb.append(str);
        }
        if (str2 == null) {
            sb.append("/>\n");
            return sb.toString();
        }
        sb.append('>');
        if (b && str2.indexOf(10) >= 0) {
            sb.append('\n');
            indent(sb, str2, 4, true);
        }
        else {
            sb.append(str2);
        }
        sb.append("</").append(s).append(">\n");
        return sb.toString();
    }
    
    public static StringBuilder indent(final StringBuilder sb, final String s, final int n, final boolean b) {
        int end;
        for (int i = 0, length = s.length(); i < length; i = end) {
            for (int j = 0; j < n; ++j) {
                sb.append(' ');
            }
            final int index = s.indexOf(10, i);
            end = ((index < 0) ? length : (index + 1));
            sb.append(s, i, end);
        }
        if (b && !s.endsWith("\n")) {
            sb.append('\n');
        }
        return sb;
    }
    
    public static String xmlComment(String string) {
        int index = 0;
        while (true) {
            index = string.indexOf("--", index);
            if (index < 0) {
                break;
            }
            string = string.substring(0, index + 1) + " " + string.substring(index + 1);
        }
        if (string.indexOf(10) >= 0) {
            return indent(new StringBuilder(string.length() + 18).append("<!--\n"), string, 4, true).append("-->\n").toString();
        }
        return "<!-- " + string + " -->\n";
    }
    
    public static String xmlCData(String string) {
        if (string.contains("]]>")) {
            return xmlText(string);
        }
        final boolean endsWith = string.endsWith("\n");
        string = "<![CDATA[" + string + "]]>";
        return endsWith ? (string + "\n") : string;
    }
    
    public static String xmlStartDoc() {
        return "<?xml version=\"1.0\"?>\n";
    }
    
    public static String xmlText(final String s) {
        return xmlText(s, false);
    }
    
    public static String xmlText(final String s, final boolean b) {
        final int length = s.length();
        final StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; ++i) {
            final char char1 = s.charAt(i);
            switch (char1) {
                case 60: {
                    sb.append("&lt;");
                    break;
                }
                case 62: {
                    sb.append("&gt;");
                    break;
                }
                case 38: {
                    sb.append("&amp;");
                    break;
                }
                case 39: {
                    sb.append("&#39;");
                    break;
                }
                case 34: {
                    sb.append("&quot;");
                    break;
                }
                case 10:
                case 13: {
                    if (b) {
                        sb.append("&#x").append(Integer.toHexString(char1)).append(';');
                        break;
                    }
                    sb.append(char1);
                    break;
                }
                case 9: {
                    sb.append(char1);
                    break;
                }
                default: {
                    if (char1 < ' ' || char1 > '\u007f') {
                        sb.append("&#x").append(Integer.toHexString(char1)).append(';');
                        break;
                    }
                    sb.append(char1);
                    break;
                }
            }
        }
        return sb.toString();
    }
    
    public static String replaceAll(final String s, final String s2, final String str) {
        int i = s.indexOf(s2);
        if (i < 0 || s2.isEmpty()) {
            return s;
        }
        final StringBuilder sb = new StringBuilder(s.length() - s2.length() + str.length());
        int start = 0;
        do {
            sb.append(s, start, i).append(str);
            start = i + s2.length();
            i = s.indexOf(s2, start);
        } while (i >= 0);
        sb.append(s, start, s.length());
        return sb.toString();
    }
    
    public static String quoteIdentifier(final String s) {
        return quoteIdentifierOrLiteral(new StringBuilder(s.length() + 2), s, '\"').toString();
    }
    
    public static StringBuilder quoteIdentifier(final StringBuilder sb, final String s) {
        return quoteIdentifierOrLiteral(sb, s, '\"');
    }
    
    private static StringBuilder quoteIdentifierOrLiteral(final StringBuilder sb, final String s, final char c) {
        final int length = sb.length();
        sb.append(c);
        int i = 0;
        final int length2 = s.length();
        while (i < length2) {
            final int codePoint = s.codePointAt(i);
            i += Character.charCount(codePoint);
            if (codePoint < 32 || codePoint > 127) {
                sb.setLength();
                sb.append("U&").append(c);
                int j = 0;
                while (j < length2) {
                    final int codePoint2 = s.codePointAt(j);
                    j += Character.charCount(codePoint2);
                    if (codePoint2 >= 32 && codePoint2 < 127) {
                        final char c2 = (char)codePoint2;
                        if (c2 == c || c2 == '\\') {
                            sb.append(c2);
                        }
                        sb.append(c2);
                    }
                    else if (codePoint2 <= 65535) {
                        appendHex(sb.append('\\'), codePoint2, 2);
                    }
                    else {
                        appendHex(sb.append("\\+"), codePoint2, 3);
                    }
                }
                break;
            }
            if (codePoint == c) {
                sb.append(c);
            }
            sb.append((char)codePoint);
        }
        return sb.append(c);
    }
    
    public static boolean isNullOrEmpty(final String s) {
        return s == null || s.isEmpty();
    }
    
    public static String pad(final String s, int n, final String s2, final boolean b) {
        if (n < 0) {
            n = 0;
        }
        if (n < s.length()) {
            return s.substring(0, n);
        }
        if (n == s.length()) {
            return s;
        }
        char char1;
        if (s2 == null || s2.isEmpty()) {
            char1 = ' ';
        }
        else {
            char1 = s2.charAt(0);
        }
        final StringBuilder sb = new StringBuilder(n);
        n -= s.length();
        if (b) {
            sb.append(s);
        }
        for (int i = 0; i < n; ++i) {
            sb.append(char1);
        }
        if (!b) {
            sb.append(s);
        }
        return sb.toString();
    }
    
    public static char[] cloneCharArray(final char[] original) {
        if (original == null) {
            return null;
        }
        final int length = original.length;
        if (length == 0) {
            return original;
        }
        return Arrays.copyOf(original, length);
    }
    
    public static String trim(final String s, final boolean b, final boolean b2, final String s2) {
        final char c = (s2 == null || s2.isEmpty()) ? ' ' : s2.charAt(0);
        int n = 0;
        int length = s.length();
        if (b) {
            while (n < length && s.charAt(n) == c) {
                ++n;
            }
        }
        if (b2) {
            while (length > n && s.charAt(length - 1) == c) {
                --length;
            }
        }
        return s.substring(n, length);
    }
    
    public static String trimSubstring(final String s, final int n) {
        return trimSubstring(s, n, s.length());
    }
    
    public static String trimSubstring(final String s, int n, int endIndex) {
        while (n < endIndex && s.charAt(n) <= ' ') {
            ++n;
        }
        while (n < endIndex && s.charAt(endIndex - 1) <= ' ') {
            --endIndex;
        }
        return s.substring(n, endIndex);
    }
    
    public static StringBuilder trimSubstring(final StringBuilder sb, final String s, int n, int end) {
        while (n < end && s.charAt(n) <= ' ') {
            ++n;
        }
        while (n < end && s.charAt(end - 1) <= ' ') {
            --end;
        }
        return sb.append(s, n, end);
    }
    
    public static String truncateString(String s, final int index) {
        if (s.length() > index) {
            s = ((index > 0) ? s.substring(0, Character.isSurrogatePair(s.charAt(index - 1), s.charAt(index)) ? (index - 1) : index) : "");
        }
        return s;
    }
    
    public static String cache(final String s) {
        if (!SysProperties.OBJECT_CACHE) {
            return s;
        }
        if (s == null) {
            return s;
        }
        if (s.isEmpty()) {
            return "";
        }
        final String[] cache = getCache();
        if (cache != null) {
            final int n = s.hashCode() & SysProperties.OBJECT_CACHE_SIZE - 1;
            final String anObject = cache[n];
            if (s.equals(anObject)) {
                return anObject;
            }
            cache[n] = s;
        }
        return s;
    }
    
    public static void clearCache() {
        StringUtils.softCache = null;
    }
    
    public static int parseUInt31(final String s, final int n, final int n2) {
        if (n2 > s.length() || n < 0 || n > n2) {
            throw new IndexOutOfBoundsException();
        }
        if (n == n2) {
            throw new NumberFormatException("");
        }
        int n3 = 0;
        for (int i = n; i < n2; ++i) {
            final char char1 = s.charAt(i);
            if (char1 < '0' || char1 > '9' || n3 > 214748364) {
                throw new NumberFormatException(s.substring(n, n2));
            }
            n3 = n3 * 10 + char1 - 48;
            if (n3 < 0) {
                throw new NumberFormatException(s.substring(n, n2));
            }
        }
        return n3;
    }
    
    public static byte[] convertHexToBytes(final String s) {
        final int length = s.length();
        if (length % 2 != 0) {
            throw DbException.get(90003, s);
        }
        final int n = length / 2;
        final byte[] array = new byte[n];
        int n2 = 0;
        final int[] hex_DECODE = StringUtils.HEX_DECODE;
        try {
            for (int i = 0; i < n; ++i) {
                final int n3 = hex_DECODE[s.charAt(i + i)] << 4 | hex_DECODE[s.charAt(i + i + 1)];
                n2 |= n3;
                array[i] = (byte)n3;
            }
        }
        catch (final ArrayIndexOutOfBoundsException ex) {
            throw DbException.get(90004, s);
        }
        if ((n2 & 0xFFFFFF00) != 0x0) {
            throw DbException.get(90004, s);
        }
        return array;
    }
    
    public static ByteArrayOutputStream convertHexWithSpacesToBytes(ByteArrayOutputStream byteArrayOutputStream, final String s, final int n, final int n2) {
        if (byteArrayOutputStream == null) {
            byteArrayOutputStream = new ByteArrayOutputStream(n2 - n >>> 1);
        }
        int n3 = 0;
        final int[] hex_DECODE = StringUtils.HEX_DECODE;
        try {
            int i = n;
        Label_0028:
            while (i < n2) {
                final char char1 = s.charAt(i++);
                if (char1 != ' ') {
                    while (i < n2) {
                        final char char2 = s.charAt(i++);
                        if (char2 != ' ') {
                            final int b = hex_DECODE[char1] << 4 | hex_DECODE[char2];
                            n3 |= b;
                            byteArrayOutputStream.write(b);
                            continue Label_0028;
                        }
                    }
                    if (((n3 | hex_DECODE[char1]) & 0xFFFFFF00) != 0x0) {
                        throw getHexStringException(90004, s, n, n2);
                    }
                    throw getHexStringException(90003, s, n, n2);
                }
            }
        }
        catch (final ArrayIndexOutOfBoundsException ex) {
            throw getHexStringException(90004, s, n, n2);
        }
        if ((n3 & 0xFFFFFF00) != 0x0) {
            throw getHexStringException(90004, s, n, n2);
        }
        return byteArrayOutputStream;
    }
    
    private static DbException getHexStringException(final int n, final String s, final int beginIndex, final int endIndex) {
        return DbException.get(n, s.substring(beginIndex, endIndex));
    }
    
    public static String convertBytesToHex(final byte[] array) {
        return convertBytesToHex(array, array.length);
    }
    
    public static String convertBytesToHex(final byte[] array, final int n) {
        final byte[] bytes = new byte[n * 2];
        final char[] hex = StringUtils.HEX;
        int i = 0;
        int n2 = 0;
        while (i < n) {
            final int n3 = array[i] & 0xFF;
            bytes[n2++] = (byte)hex[n3 >> 4];
            bytes[n2++] = (byte)hex[n3 & 0xF];
            ++i;
        }
        return new String(bytes, StandardCharsets.ISO_8859_1);
    }
    
    public static StringBuilder convertBytesToHex(final StringBuilder sb, final byte[] array) {
        return convertBytesToHex(sb, array, array.length);
    }
    
    public static StringBuilder convertBytesToHex(final StringBuilder sb, final byte[] array, final int n) {
        final char[] hex = StringUtils.HEX;
        for (int i = 0; i < n; ++i) {
            final int n2 = array[i] & 0xFF;
            sb.append(hex[n2 >>> 4]).append(hex[n2 & 0xF]);
        }
        return sb;
    }
    
    public static StringBuilder appendHex(final StringBuilder sb, final long n, final int n2) {
        final char[] hex = StringUtils.HEX;
        int i = n2 * 8;
        while (i > 0) {
            final char[] array = hex;
            i -= 4;
            final StringBuilder append = sb.append(array[(int)(n >> i) & 0xF]);
            final char[] array2 = hex;
            i -= 4;
            append.append(array2[(int)(n >> i) & 0xF]);
        }
        return sb;
    }
    
    public static boolean isNumber(final String s) {
        final int length = s.length();
        if (length == 0) {
            return false;
        }
        for (int i = 0; i < length; ++i) {
            if (!Character.isDigit(s.charAt(i))) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean isWhitespaceOrEmpty(final String s) {
        for (int i = 0; i < s.length(); ++i) {
            if (s.charAt(i) > ' ') {
                return false;
            }
        }
        return true;
    }
    
    public static StringBuilder appendTwoDigits(final StringBuilder sb, final int i) {
        if (i < 10) {
            sb.append('0');
        }
        return sb.append(i);
    }
    
    public static StringBuilder appendZeroPadded(final StringBuilder sb, int i, final long j) {
        final String string = Long.toString(j);
        for (i -= string.length(); i > 0; --i) {
            sb.append('0');
        }
        return sb.append(string);
    }
    
    public static String escapeMetaDataPattern(final String s) {
        if (s == null || s.isEmpty()) {
            return s;
        }
        return replaceAll(s, "\\", "\\\\");
    }
    
    static {
        HEX = "0123456789abcdef".toCharArray();
        HEX_DECODE = new int[103];
        TO_UPPER_CACHE = new String[2048][];
        for (int i = 0; i < StringUtils.HEX_DECODE.length; ++i) {
            StringUtils.HEX_DECODE[i] = -1;
        }
        for (int j = 0; j <= 9; ++j) {
            StringUtils.HEX_DECODE[j + 48] = j;
        }
        for (int k = 0; k <= 5; ++k) {
            StringUtils.HEX_DECODE[k + 97] = (StringUtils.HEX_DECODE[k + 65] = k + 10);
        }
    }
}
