// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.lang;

import java.util.regex.PatternSyntaxException;
import java.util.regex.Pattern;
import java.lang.reflect.Method;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.awt.Color;
import java.util.ArrayList;
import com.twelvemonkeys.util.StringTokenIterator;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.text.DateFormat;
import java.util.Date;
import java.io.UnsupportedEncodingException;
import java.nio.charset.UnsupportedCharsetException;

public final class StringUtil
{
    public static final String DELIMITER_STRING = ", \t\n\r\f";
    
    private StringUtil() {
    }
    
    public static String decode(final byte[] bytes, final int offset, final int length, final String s) {
        try {
            return new String(bytes, offset, length, s);
        }
        catch (final UnsupportedEncodingException ex) {
            throw new UnsupportedCharsetException(s);
        }
    }
    
    public static String valueOf(final Object o) {
        return (o != null) ? o.toString() : null;
    }
    
    public static String toUpperCase(final String s) {
        if (s != null) {
            return s.toUpperCase();
        }
        return null;
    }
    
    public static String toLowerCase(final String s) {
        if (s != null) {
            return s.toLowerCase();
        }
        return null;
    }
    
    public static boolean isEmpty(final String s) {
        return s == null || s.trim().length() == 0;
    }
    
    public static boolean isEmpty(final String[] array) {
        if (array == null) {
            return true;
        }
        for (int length = array.length, i = 0; i < length; ++i) {
            if (!isEmpty(array[i])) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean contains(final String s, final String str) {
        return s != null && str != null && s.indexOf(str) >= 0;
    }
    
    public static boolean containsIgnoreCase(final String s, final String s2) {
        return indexOfIgnoreCase(s, s2, 0) >= 0;
    }
    
    public static boolean contains(final String s, final int ch) {
        return s != null && s.indexOf(ch) >= 0;
    }
    
    public static boolean containsIgnoreCase(final String s, final int n) {
        return s != null && (s.indexOf(Character.toLowerCase((char)n)) >= 0 || s.indexOf(Character.toUpperCase((char)n)) >= 0);
    }
    
    public static int indexOfIgnoreCase(final String s, final String s2) {
        return indexOfIgnoreCase(s, s2, 0);
    }
    
    public static int indexOfIgnoreCase(final String s, final String other, final int n) {
        if (s == null || other == null) {
            return -1;
        }
        if (other.length() == 0) {
            return n;
        }
        if (other.length() > s.length()) {
            return -1;
        }
        final char lowerCase = Character.toLowerCase(other.charAt(0));
        final char upperCase = Character.toUpperCase(other.charAt(0));
        int n2 = 0;
        int n3 = 0;
        for (int i = n; i <= s.length() - other.length(); ++i) {
            n2 = ((n2 >= 0 && n2 <= i) ? s.indexOf(lowerCase, i) : n2);
            n3 = ((n3 >= 0 && n3 <= i) ? s.indexOf(upperCase, i) : n3);
            if (n2 < 0) {
                if (n3 < 0) {
                    return -1;
                }
                i = n3;
            }
            else if (n3 < 0) {
                i = n2;
            }
            else {
                i = ((n2 < n3) ? n2 : n3);
            }
            if (other.length() == 1) {
                return i;
            }
            if (i > s.length() - other.length()) {
                return -1;
            }
            if (s.charAt(i + other.length() - 1) == Character.toLowerCase(other.charAt(other.length() - 1)) || s.charAt(i + other.length() - 1) == Character.toUpperCase(other.charAt(other.length() - 1))) {
                if (other.length() <= 2 || s.regionMatches(true, i + 1, other, 1, other.length() - 2)) {
                    return i;
                }
            }
        }
        return -1;
    }
    
    public static int lastIndexOfIgnoreCase(final String s, final String s2) {
        return lastIndexOfIgnoreCase(s, s2, (s != null) ? (s.length() - 1) : -1);
    }
    
    public static int lastIndexOfIgnoreCase(final String s, final String other, final int n) {
        if (s == null || other == null) {
            return -1;
        }
        if (other.length() == 0) {
            return n;
        }
        if (other.length() > s.length()) {
            return -1;
        }
        final char lowerCase = Character.toLowerCase(other.charAt(0));
        final char upperCase = Character.toUpperCase(other.charAt(0));
        int n2 = n;
        int n3 = n;
        for (int i = n; i >= 0; --i) {
            n2 = ((n2 >= 0 && n2 >= i) ? s.lastIndexOf(lowerCase, i) : n2);
            n3 = ((n3 >= 0 && n3 >= i) ? s.lastIndexOf(upperCase, i) : n3);
            if (n2 < 0) {
                if (n3 < 0) {
                    return -1;
                }
                i = n3;
            }
            else if (n3 < 0) {
                i = n2;
            }
            else {
                i = ((n2 > n3) ? n2 : n3);
            }
            if (other.length() == 1) {
                return i;
            }
            if (i <= s.length() - other.length()) {
                if (s.charAt(i + other.length() - 1) == Character.toLowerCase(other.charAt(other.length() - 1)) || s.charAt(i + other.length() - 1) == Character.toUpperCase(other.charAt(other.length() - 1))) {
                    if (other.length() <= 2 || s.regionMatches(true, i + 1, other, 1, other.length() - 2)) {
                        return i;
                    }
                }
            }
        }
        return -1;
    }
    
    public static int indexOfIgnoreCase(final String s, final int n) {
        return indexOfIgnoreCase(s, n, 0);
    }
    
    public static int indexOfIgnoreCase(final String s, final int n, final int n2) {
        if (s == null) {
            return -1;
        }
        final char lowerCase = Character.toLowerCase((char)n);
        final char upperCase = Character.toUpperCase((char)n);
        final int index = s.indexOf(lowerCase, n2);
        final int index2 = s.indexOf(upperCase, n2);
        if (index < 0) {
            return index2;
        }
        if (index2 < 0) {
            return index;
        }
        return (index < index2) ? index : index2;
    }
    
    public static int lastIndexOfIgnoreCase(final String s, final int n) {
        return lastIndexOfIgnoreCase(s, n, (s != null) ? s.length() : -1);
    }
    
    public static int lastIndexOfIgnoreCase(final String s, final int n, final int n2) {
        if (s == null) {
            return -1;
        }
        final char lowerCase = Character.toLowerCase((char)n);
        final char upperCase = Character.toUpperCase((char)n);
        final int lastIndex = s.lastIndexOf(lowerCase, n2);
        final int lastIndex2 = s.lastIndexOf(upperCase, n2);
        if (lastIndex < 0) {
            return lastIndex2;
        }
        if (lastIndex2 < 0) {
            return lastIndex;
        }
        return (lastIndex > lastIndex2) ? lastIndex : lastIndex2;
    }
    
    public static String ltrim(final String s) {
        if (s == null || s.length() == 0) {
            return s;
        }
        int i = 0;
        while (i < s.length()) {
            if (!Character.isWhitespace(s.charAt(i))) {
                if (i == 0) {
                    return s;
                }
                return s.substring(i);
            }
            else {
                ++i;
            }
        }
        return "";
    }
    
    public static String rtrim(final String s) {
        if (s == null || s.length() == 0) {
            return s;
        }
        int i = s.length();
        while (i > 0) {
            if (!Character.isWhitespace(s.charAt(i - 1))) {
                if (i == s.length()) {
                    return s;
                }
                return s.substring(0, i);
            }
            else {
                --i;
            }
        }
        return "";
    }
    
    public static String replace(final String s, final String str, final String str2) {
        if (str.length() == 0) {
            return s;
        }
        int beginIndex = 0;
        final StringBuilder sb = new StringBuilder();
        int index;
        while ((index = s.indexOf(str, beginIndex)) != -1) {
            sb.append(s.substring(beginIndex, index));
            sb.append(str2);
            beginIndex = index + str.length();
        }
        sb.append(s.substring(beginIndex));
        return sb.toString();
    }
    
    public static String replaceIgnoreCase(final String s, final String s2, final String str) {
        if (s2.length() == 0) {
            return s;
        }
        int n = 0;
        final StringBuilder sb = new StringBuilder();
        int indexOfIgnoreCase;
        while ((indexOfIgnoreCase = indexOfIgnoreCase(s, s2, n)) != -1) {
            sb.append(s.substring(n, indexOfIgnoreCase));
            sb.append(str);
            n = indexOfIgnoreCase + s2.length();
        }
        sb.append(s.substring(n));
        return sb.toString();
    }
    
    public static String cut(final String s, final int n, String str) {
        if (s == null) {
            return null;
        }
        if (str == null) {
            str = "";
        }
        if (s.length() > n) {
            return s.substring(0, s.lastIndexOf(32, n - str.length())) + str;
        }
        return s;
    }
    
    public static String capitalize(final String s, final int n) {
        if (n < 0) {
            throw new IndexOutOfBoundsException("Negative index not allowed: " + n);
        }
        if (s == null || s.length() <= n) {
            return s;
        }
        if (Character.isUpperCase(s.charAt(n))) {
            return s;
        }
        final char[] charArray = s.toCharArray();
        charArray[n] = Character.toUpperCase(charArray[n]);
        return new String(charArray);
    }
    
    public static String capitalize(final String s) {
        return capitalize(s, 0);
    }
    
    @Deprecated
    static String formatNumber(final long lng, final int n) throws IllegalArgumentException {
        final StringBuilder sb = new StringBuilder();
        if (lng >= Math.pow(10.0, n)) {
            throw new IllegalArgumentException("The number to format cannot contain more digits than the length argument specifies!");
        }
        for (int n2 = n; n2 > 1 && lng < Math.pow(10.0, n2 - 1); --n2) {
            sb.append('0');
        }
        sb.append(lng);
        return sb.toString();
    }
    
    public static String pad(final String s, final int n, final String s2, final boolean b) {
        if (s2 == null || s2.length() == 0) {
            throw new IllegalArgumentException("Pad string: \"" + s2 + "\"");
        }
        if (s.length() >= n) {
            return s;
        }
        final int start = n - s.length();
        final StringBuilder s3 = new StringBuilder(s2);
        while (s3.length() < start) {
            s3.append((CharSequence)s3);
        }
        if (s3.length() > start) {
            s3.delete(start, s3.length());
        }
        return b ? s3.append(s).toString() : s3.insert(0, s).toString();
    }
    
    public static Date toDate(final String s) {
        return toDate(s, DateFormat.getInstance());
    }
    
    public static Date toDate(final String s, final String pattern) {
        return toDate(s, new SimpleDateFormat(pattern));
    }
    
    public static Date toDate(final String source, final DateFormat dateFormat) {
        try {
            synchronized (dateFormat) {
                return dateFormat.parse(source);
            }
        }
        catch (final ParseException ex) {
            throw new IllegalArgumentException(ex.getMessage() + " at pos " + ex.getErrorOffset());
        }
    }
    
    public static Timestamp toTimestamp(final String s) {
        return Timestamp.valueOf(s);
    }
    
    public static String[] toStringArray(final String s, final String s2) {
        if (isEmpty(s)) {
            return new String[0];
        }
        final StringTokenIterator stringTokenIterator = new StringTokenIterator(s, s2);
        final ArrayList list = new ArrayList();
        while (stringTokenIterator.hasMoreElements()) {
            list.add(stringTokenIterator.nextToken());
        }
        return (String[])list.toArray(new String[list.size()]);
    }
    
    public static String[] toStringArray(final String s) {
        return toStringArray(s, ", \t\n\r\f");
    }
    
    public static int[] toIntArray(final String s, final String s2, final int radix) {
        if (isEmpty(s)) {
            return new int[0];
        }
        final String[] stringArray = toStringArray(s, s2);
        final int[] array = new int[stringArray.length];
        for (int i = 0; i < array.length; ++i) {
            array[i] = Integer.parseInt(stringArray[i], radix);
        }
        return array;
    }
    
    public static int[] toIntArray(final String s) {
        return toIntArray(s, ", \t\n\r\f", 10);
    }
    
    public static int[] toIntArray(final String s, final String s2) {
        return toIntArray(s, s2, 10);
    }
    
    public static long[] toLongArray(final String s, final String s2) {
        if (isEmpty(s)) {
            return new long[0];
        }
        final String[] stringArray = toStringArray(s, s2);
        final long[] array = new long[stringArray.length];
        for (int i = 0; i < array.length; ++i) {
            array[i] = Long.parseLong(stringArray[i]);
        }
        return array;
    }
    
    public static long[] toLongArray(final String s) {
        return toLongArray(s, ", \t\n\r\f");
    }
    
    public static double[] toDoubleArray(final String s, final String s2) {
        if (isEmpty(s)) {
            return new double[0];
        }
        final String[] stringArray = toStringArray(s, s2);
        final double[] array = new double[stringArray.length];
        for (int i = 0; i < array.length; ++i) {
            array[i] = Double.valueOf(stringArray[i]);
        }
        return array;
    }
    
    public static double[] toDoubleArray(final String s) {
        return toDoubleArray(s, ", \t\n\r\f");
    }
    
    public static Color toColor(final String s) {
        if (s == null) {
            return null;
        }
        if (s.charAt(0) != '#') {
            try {
                final Class<Color> clazz = Color.class;
                Field field = null;
                try {
                    field = clazz.getField(s);
                }
                catch (final Exception ex) {}
                if (field == null) {
                    field = clazz.getField(s.toLowerCase());
                }
                final int modifiers = field.getModifiers();
                if (Modifier.isPublic(modifiers) && Modifier.isStatic(modifiers)) {
                    return (Color)field.get(null);
                }
            }
            catch (final NoSuchFieldException ex2) {
                throw new IllegalArgumentException("No such color: " + s);
            }
            catch (final SecurityException ex3) {}
            catch (final IllegalAccessException ex4) {}
            catch (final IllegalArgumentException ex5) {}
            return null;
        }
        int int1 = 0;
        int int2 = 0;
        int int3 = 0;
        int int4 = -1;
        if (s.length() >= 7) {
            int n = 1;
            if (s.length() >= 9) {
                int4 = Integer.parseInt(s.substring(n, n + 2), 16);
                n += 2;
            }
            int1 = Integer.parseInt(s.substring(n, n + 2), 16);
            int2 = Integer.parseInt(s.substring(n + 2, n + 4), 16);
            int3 = Integer.parseInt(s.substring(n + 4, n + 6), 16);
        }
        else if (s.length() >= 4) {
            int n2 = 1;
            if (s.length() >= 5) {
                int4 = Integer.parseInt(s.substring(n2, ++n2), 16) * 16;
            }
            int1 = Integer.parseInt(s.substring(n2, ++n2), 16) * 16;
            int2 = Integer.parseInt(s.substring(n2, ++n2), 16) * 16;
            int3 = Integer.parseInt(s.substring(n2, ++n2), 16) * 16;
        }
        if (int4 != -1) {
            return new Color(int1, int2, int3, int4);
        }
        return new Color(int1, int2, int3);
    }
    
    public static String toColorString(final Color color) {
        if (color == null) {
            return null;
        }
        final StringBuilder sb = new StringBuilder(Integer.toHexString(color.getRGB()));
        for (int i = sb.length(); i < 8; ++i) {
            sb.insert(0, '0');
        }
        if (sb.charAt() == 'f' && sb.charAt() == 'f') {
            sb.delete(0, 2);
        }
        return sb.insert(0, '#').toString();
    }
    
    public static boolean isNumber(final String s) {
        if (isEmpty(s)) {
            return false;
        }
        final char char1 = s.charAt(0);
        if (char1 != '-' && !Character.isDigit(char1)) {
            return false;
        }
        for (int i = 1; i < s.length(); ++i) {
            if (!Character.isDigit(s.charAt(i))) {
                return false;
            }
        }
        return true;
    }
    
    static String ensureIncludesAt(final String str, final String s, final int n) {
        final StringBuilder sb = new StringBuilder(str);
        try {
            if (!str.substring(n, n + s.length()).equalsIgnoreCase(s)) {
                sb.insert(n, s);
            }
        }
        catch (final Exception ex) {}
        return sb.toString();
    }
    
    static String ensureExcludesAt(final String str, final String anotherString, final int start) {
        final StringBuilder sb = new StringBuilder(str);
        try {
            if (!str.substring(start + 1, start + anotherString.length() + 1).equalsIgnoreCase(anotherString)) {
                sb.delete(start, start + anotherString.length());
            }
        }
        catch (final Exception ex) {}
        return sb.toString();
    }
    
    public static String substring(final String s, final String str, final String str2, final int n) {
        final int n2 = s.indexOf(str, (n < 0) ? 0 : n) + str.length();
        if (n2 < 0) {
            return null;
        }
        final int index = s.indexOf(str2, n2);
        if (index < 0) {
            return null;
        }
        return s.substring(n2, index);
    }
    
    @Deprecated
    static String removeSubstring(final String s, final char c, final char c2, final int n) {
        final StringBuilder sb = new StringBuilder();
        int n2 = 0;
        for (final char c3 : s.toCharArray()) {
            if (n2 == 0) {
                if (c3 == c) {
                    n2 = 1;
                }
                else {
                    sb.append(c3);
                }
            }
            else if (c3 == c2) {
                n2 = 0;
            }
        }
        return sb.toString();
    }
    
    static String removeSubstrings(final String s, final char c, final char c2) {
        final StringBuilder sb = new StringBuilder();
        int n = 0;
        for (final char c3 : s.toCharArray()) {
            if (n == 0) {
                if (c3 == c) {
                    n = 1;
                }
                else {
                    sb.append(c3);
                }
            }
            else if (c3 == c2) {
                n = 0;
            }
        }
        return sb.toString();
    }
    
    public static String getFirstElement(final String s, final String str) {
        if (str == null) {
            throw new IllegalArgumentException("delimiter == null");
        }
        if (isEmpty(s)) {
            return s;
        }
        final int index = s.indexOf(str);
        if (index >= 0) {
            return s.substring(0, index);
        }
        return s;
    }
    
    public static String getLastElement(final String s, final String str) {
        if (str == null) {
            throw new IllegalArgumentException("delimiter == null");
        }
        if (isEmpty(s)) {
            return s;
        }
        final int lastIndex = s.lastIndexOf(str);
        if (lastIndex >= 0) {
            return s.substring(lastIndex + 1);
        }
        return s;
    }
    
    public static String toCSVString(final Object[] array) {
        return toCSVString(array, ", ");
    }
    
    public static String toCSVString(final Object[] array, final String str) {
        if (array == null) {
            return "";
        }
        if (str == null) {
            throw new IllegalArgumentException("delimiter == null");
        }
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < array.length; ++i) {
            if (i > 0) {
                sb.append(str);
            }
            sb.append(array[i]);
        }
        return sb.toString();
    }
    
    public static String deepToString(final Object o) {
        return deepToString(o, false, 1);
    }
    
    public static String deepToString(final Object obj, final boolean b, final int n) {
        if (obj == null) {
            return null;
        }
        if (!b && !isIdentityToString(obj)) {
            return obj.toString();
        }
        final StringBuilder sb = new StringBuilder();
        if (obj.getClass().isArray()) {
            Class<?> obj2;
            for (obj2 = obj.getClass(); obj2.isArray(); obj2 = obj2.getComponentType()) {
                sb.append('[');
                sb.append(Array.getLength(obj));
                sb.append(']');
            }
            sb.insert(0, obj2);
            sb.append(" {hashCode=");
            sb.append(Integer.toHexString(obj.hashCode()));
            sb.append("}");
        }
        else {
            if (isIdentityToString(obj)) {
                sb.append(" {");
            }
            else {
                sb.append(" {toString=");
                sb.append(obj.toString());
                sb.append(", ");
            }
            sb.append("hashCode=");
            sb.append(Integer.toHexString(obj.hashCode()));
            for (final Method method : obj.getClass().getMethods()) {
                if (Modifier.isPublic(method.getModifiers())) {
                    final String name = method.getName();
                    String str = null;
                    if (!name.equals("getClass") && name.length() > 3 && name.startsWith("get") && Character.isUpperCase(name.charAt(3))) {
                        str = name.substring(3);
                    }
                    else if (name.length() > 2 && name.startsWith("is") && Character.isUpperCase(name.charAt(2))) {
                        str = name.substring(2);
                    }
                    if (str != null) {
                        if (str.length() > 1 && Character.isLowerCase(str.charAt(1))) {
                            str = Character.toLowerCase(str.charAt(0)) + str.substring(1);
                        }
                        final Class<?>[] parameterTypes = method.getParameterTypes();
                        final boolean b2 = parameterTypes != null && parameterTypes.length > 0;
                        if (!Void.TYPE.equals(method.getReturnType()) && !b2) {
                            try {
                                final Object invoke = method.invoke(obj, new Object[0]);
                                sb.append(", ");
                                sb.append(str);
                                sb.append('=');
                                if (n != 0 && invoke != null && isIdentityToString(invoke)) {
                                    sb.append(deepToString(invoke, b, (n > 0) ? (n - 1) : -1));
                                }
                                else {
                                    sb.append(invoke);
                                }
                            }
                            catch (final Exception ex) {}
                        }
                    }
                }
            }
            sb.append('}');
            sb.insert(0, obj.getClass().getName());
        }
        return sb.toString();
    }
    
    private static boolean isIdentityToString(final Object o) {
        try {
            if (o.getClass().getMethod("toString", (Class<?>[])new Class[0]).getDeclaringClass() == Object.class) {
                return true;
            }
        }
        catch (final Exception ex) {}
        return false;
    }
    
    public static String identityToString(final Object o) {
        if (o == null) {
            return null;
        }
        return o.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(o));
    }
    
    public boolean matches(final String input, final String regex) throws PatternSyntaxException {
        return Pattern.matches(regex, input);
    }
    
    public String replaceFirst(final String input, final String regex, final String replacement) {
        return Pattern.compile(regex).matcher(input).replaceFirst(replacement);
    }
    
    public String replaceAll(final String input, final String regex, final String replacement) {
        return Pattern.compile(regex).matcher(input).replaceAll(replacement);
    }
    
    public String[] split(final String input, final String regex, final int limit) {
        return Pattern.compile(regex).split(input, limit);
    }
    
    public String[] split(final String s, final String s2) {
        return this.split(s, s2, 0);
    }
    
    public static String camelToLisp(final String s) {
        if (s == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (s.length() == 0) {
            return s;
        }
        StringBuilder sb = null;
        int beginIndex = 0;
        int n = 0;
        int n2 = 0;
        for (int i = 1; i < s.length(); ++i) {
            final char char1 = s.charAt(i);
            if (Character.isUpperCase(char1)) {
                if (sb == null) {
                    sb = new StringBuilder(s.length() + 3);
                }
                if (n2 != 0) {
                    n2 = 0;
                    sb.append(s.substring(beginIndex, i));
                    if (char1 != '-') {
                        sb.append('-');
                    }
                    beginIndex = i;
                }
                else {
                    final char char2 = s.charAt(i - 1);
                    if (i == beginIndex || Character.isUpperCase(char2)) {
                        n = 1;
                    }
                    else {
                        sb.append(s.substring(beginIndex, i).toLowerCase());
                        if (char2 != '-') {
                            sb.append('-');
                        }
                        sb.append(Character.toLowerCase(char1));
                        beginIndex = i + 1;
                    }
                }
            }
            else if (Character.isDigit(char1)) {
                if (sb == null) {
                    sb = new StringBuilder(s.length() + 3);
                }
                if (n != 0) {
                    n = 0;
                    sb.append(s.substring(beginIndex, i).toLowerCase());
                    if (char1 != '-') {
                        sb.append('-');
                    }
                    beginIndex = i;
                }
                else {
                    final char char3 = s.charAt(i - 1);
                    if (i == beginIndex || Character.isDigit(char3)) {
                        n2 = 1;
                    }
                    else {
                        sb.append(s.substring(beginIndex, i).toLowerCase());
                        if (char3 != '-') {
                            sb.append('-');
                        }
                        sb.append(Character.toLowerCase(char1));
                        beginIndex = i + 1;
                    }
                }
            }
            else if (n2 != 0) {
                n2 = 0;
                sb.append(s.substring(beginIndex, i));
                if (char1 != '-') {
                    sb.append('-');
                }
                beginIndex = i;
            }
            else if (n != 0) {
                n = 0;
                sb.append(s.substring(beginIndex, i - 1).toLowerCase());
                if (char1 != '-') {
                    sb.append('-');
                }
                beginIndex = i - 1;
            }
        }
        if (sb != null) {
            sb.append(s.substring(beginIndex).toLowerCase());
            return sb.toString();
        }
        return Character.isUpperCase(s.charAt(0)) ? s.toLowerCase() : s;
    }
    
    public static String lispToCamel(final String s) {
        return lispToCamel(s, false);
    }
    
    public static String lispToCamel(final String s, final boolean b) {
        if (s == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (s.length() == 0) {
            return s;
        }
        StringBuilder sb = null;
        int index = 0;
        for (int i = 0; i < s.length(); ++i) {
            if (s.charAt(i) == '-') {
                if (sb == null) {
                    sb = new StringBuilder(s.length() - 1);
                }
                if (index != 0 || b) {
                    sb.append(Character.toUpperCase(s.charAt(index)));
                    ++index;
                }
                sb.append(s.substring(index, i).toLowerCase());
                index = i + 1;
            }
        }
        if (sb != null) {
            sb.append(Character.toUpperCase(s.charAt(index)));
            sb.append(s.substring(index + 1).toLowerCase());
            return sb.toString();
        }
        if (b && !Character.isUpperCase(s.charAt(0))) {
            return capitalize(s, 0);
        }
        if (!b && Character.isUpperCase(s.charAt(0))) {
            return Character.toLowerCase(s.charAt(0)) + s.substring(1);
        }
        return s;
    }
    
    public static String reverse(final String s) {
        final char[] array = new char[s.length()];
        s.getChars(0, array.length, array, 0);
        for (int i = 0; i < array.length / 2; ++i) {
            final char c = array[i];
            array[i] = array[array.length - 1 - i];
            array[array.length - 1 - i] = c;
        }
        return new String(array);
    }
}
