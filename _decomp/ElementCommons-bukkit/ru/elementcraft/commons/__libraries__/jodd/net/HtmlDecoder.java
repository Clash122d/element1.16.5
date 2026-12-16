// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.net;

import java.util.Iterator;
import java.util.Enumeration;
import java.io.InputStream;
import java.util.Arrays;
import java.util.function.Function;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.jodd.util.StringUtil;
import java.util.HashMap;
import java.io.Closeable;
import ru.elementcraft.commons.__libraries__.jodd.io.IOUtil;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.jodd.util.CharUtil;
import ru.elementcraft.commons.__libraries__.jodd.util.BinarySearchBase;
import java.util.Map;

public class HtmlDecoder
{
    private static final Map<String, char[]> ENTITY_MAP;
    private static final char[][] ENTITY_NAMES;
    
    public static String decode(final String html) {
        int ndx = html.indexOf(38);
        if (ndx == -1) {
            return html;
        }
        final StringBuilder result = new StringBuilder(html.length());
        int lastIndex = 0;
        final int len = html.length();
    Label_0224:
        while (ndx != -1) {
            result.append(html.substring(lastIndex, ndx));
            lastIndex = ndx;
            while (html.charAt(lastIndex) != ';') {
                if (++lastIndex == len) {
                    lastIndex = ndx;
                    break Label_0224;
                }
            }
            if (html.charAt(ndx + 1) == '#') {
                final char c = html.charAt(ndx + 2);
                int radix;
                if (c == 'x' || c == 'X') {
                    radix = 16;
                    ndx += 3;
                }
                else {
                    radix = 10;
                    ndx += 2;
                }
                final String number = html.substring(ndx, lastIndex);
                final int i = Integer.parseInt(number, radix);
                result.append((char)i);
                ++lastIndex;
            }
            else {
                final String encodeToken = html.substring(ndx + 1, lastIndex);
                final char[] replacement = HtmlDecoder.ENTITY_MAP.get(encodeToken);
                if (replacement == null) {
                    result.append('&');
                    lastIndex = ndx + 1;
                }
                else {
                    result.append(replacement);
                    ++lastIndex;
                }
            }
            ndx = html.indexOf(38, lastIndex);
        }
        result.append(html.substring(lastIndex));
        return result.toString();
    }
    
    public static String detectName(final char[] input, int ndx) {
        final Ptr ptr = new Ptr();
        int firstIndex = 0;
        int lastIndex = HtmlDecoder.ENTITY_NAMES.length - 1;
        final int len = input.length;
        char[] lastName = null;
        final BinarySearchBase binarySearch = new BinarySearchBase() {
            @Override
            protected int compare(final int index) {
                final char[] name = HtmlDecoder.ENTITY_NAMES[index];
                if (ptr.offset >= name.length) {
                    return -1;
                }
                return name[ptr.offset] - ptr.c;
            }
        };
        while (true) {
            ptr.c = input[ndx];
            if (!CharUtil.isAlphaOrDigit(ptr.c)) {
                return (lastName != null) ? new String(lastName) : null;
            }
            firstIndex = binarySearch.findFirst(firstIndex, lastIndex);
            if (firstIndex < 0) {
                return (lastName != null) ? new String(lastName) : null;
            }
            final char[] element = HtmlDecoder.ENTITY_NAMES[firstIndex];
            if (element.length == ptr.offset + 1) {
                lastName = HtmlDecoder.ENTITY_NAMES[firstIndex];
            }
            lastIndex = binarySearch.findLast(firstIndex, lastIndex);
            if (firstIndex == lastIndex) {
                for (int i = ptr.offset; i < element.length; ++i) {
                    if (ndx == input.length || element[i] != input[ndx]) {
                        return (lastName != null) ? new String(lastName) : null;
                    }
                    ++ndx;
                }
                return new String(element);
            }
            final Ptr ptr2 = ptr;
            ++ptr2.offset;
            if (++ndx == len) {
                return (lastName != null) ? new String(lastName) : null;
            }
        }
    }
    
    public static char[] lookup(final String name) {
        return HtmlDecoder.ENTITY_MAP.get(name);
    }
    
    static {
        final Properties entityReferences = new Properties();
        final String propertiesName = HtmlDecoder.class.getSimpleName() + ".properties";
        final InputStream is = HtmlDecoder.class.getResourceAsStream(propertiesName);
        try {
            entityReferences.load(is);
        }
        catch (final Exception ex) {
            throw new IllegalStateException("Can't load properties", ex);
        }
        finally {
            IOUtil.close(is);
        }
        ENTITY_MAP = new HashMap<String, char[]>(entityReferences.size());
        final Enumeration<String> keys = (Enumeration<String>)entityReferences.propertyNames();
        while (keys.hasMoreElements()) {
            final String name = keys.nextElement();
            final String values = entityReferences.getProperty(name);
            final String[] array = StringUtil.splitc(values, ',');
            final String hex = array[0];
            final char value = (char)Integer.parseInt(hex, 16);
            char[] chars;
            if (array.length == 2) {
                final String hex2 = array[1];
                final char value2 = (char)Integer.parseInt(hex2, 16);
                chars = new char[] { value, value2 };
            }
            else {
                chars = new char[] { value };
            }
            HtmlDecoder.ENTITY_MAP.put(name, chars);
        }
        ENTITY_NAMES = new char[HtmlDecoder.ENTITY_MAP.size()][];
        int i = 0;
        for (final String name2 : HtmlDecoder.ENTITY_MAP.keySet()) {
            HtmlDecoder.ENTITY_NAMES[i++] = name2.toCharArray();
        }
        Arrays.sort(HtmlDecoder.ENTITY_NAMES, Comparator.comparing((Function<? super char[], ? extends Comparable>)String::new));
    }
    
    private static final class Ptr
    {
        public int offset;
        public char c;
    }
}
