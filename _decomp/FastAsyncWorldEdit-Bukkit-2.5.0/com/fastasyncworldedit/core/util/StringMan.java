// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import java.util.Comparator;
import java.lang.reflect.Array;
import java.util.Set;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Iterator;
import java.util.Collection;
import java.util.stream.IntStream;
import java.util.regex.Pattern;

public class StringMan
{
    private static final Pattern UUID_PATTERN;
    
    public static boolean containsAny(final CharSequence sequence, final String any) {
        return IntStream.range(0, sequence.length()).anyMatch(i -> any.indexOf(sequence.charAt(i)) != -1);
    }
    
    public static boolean containsIgnoreCase(final String haystack, final String needle) {
        final int length = needle.length();
        if (length == 0) {
            return true;
        }
        final char firstLo = Character.toLowerCase(needle.charAt(0));
        final char firstUp = Character.toUpperCase(needle.charAt(0));
        for (int i = haystack.length() - length; i >= 0; --i) {
            final char ch = haystack.charAt(i);
            if (ch == firstLo || ch == firstUp) {
                if (haystack.regionMatches(true, i, needle, 0, length)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static int findMatchingBracket(final CharSequence sequence, final int index) {
        final char startC = sequence.charAt(index);
        final char lookC = getMatchingBracket(startC);
        if (lookC == startC) {
            return -1;
        }
        final boolean forward = isBracketForwards(startC);
        final int increment = forward ? 1 : -1;
        final int end = forward ? sequence.length() : -1;
        int count = 0;
        for (int i = index + increment; i != end; i += increment) {
            final char c = sequence.charAt(i);
            if (c == startC) {
                ++count;
            }
            else if (c == lookC && count-- == 0) {
                return i;
            }
        }
        return -1;
    }
    
    public static String humanReadableByteCountBin(final long bytes) {
        final long b = (bytes == Long.MIN_VALUE) ? Long.MAX_VALUE : Math.abs(bytes);
        return (b < 1024L) ? (bytes + " B") : ((b <= 1048524L) ? String.format("%.1f KiB", bytes / 1024.0) : ((b <= 1073689395L) ? String.format("%.1f MiB", bytes / 1048576.0) : ((b <= 1099457940684L) ? String.format("%.1f GiB", bytes / 1.073741824E9) : ((b <= 1125844931261235L) ? String.format("%.1f TiB", bytes / 1.099511627776E12) : ((b <= 1152865209611504844L) ? String.format("%.1f PiB", (bytes >> 10) / 1.099511627776E12) : String.format("%.1f EiB", (bytes >> 20) / 1.099511627776E12))))));
    }
    
    public static String prettyFormat(final double d) {
        if (d == Double.MIN_VALUE || d == Double.NEGATIVE_INFINITY) {
            return "-\u221e";
        }
        if (d == Double.MAX_VALUE || d == Double.POSITIVE_INFINITY) {
            return "\u221e";
        }
        if (d == (long)d) {
            return String.format("%d", (long)d);
        }
        return String.format("%s", d);
    }
    
    public static boolean isBracketForwards(final char c) {
        return switch (c) {
            case '(',  '<',  '[',  '{' -> true;
            default -> false;
        };
    }
    
    public static char getMatchingBracket(final char c) {
        return switch (c) {
            case '[' -> ']';
            case '(' -> ')';
            case '{' -> '}';
            case '<' -> '>';
            case ']' -> '[';
            case ')' -> '(';
            case '}' -> '{';
            case '>' -> '<';
            default -> c;
        };
    }
    
    public static int parseInt(final CharSequence string) {
        int val = 0;
        int numIndex = 1;
        final int len = string.length();
        for (int i = len - 1; i >= 0; --i) {
            final char c = string.charAt(i);
            if (c == '-') {
                val = -val;
            }
            else {
                val += (c - '0') * numIndex;
                numIndex *= 10;
            }
        }
        return val;
    }
    
    public static String removeFromSet(final String string, final Collection<String> replacements) {
        final StringBuilder sb = new StringBuilder(string);
        int size = string.length();
        for (final String key : replacements) {
            if (size == 0) {
                break;
            }
            int nextSearchStart;
            for (int start = sb.indexOf(key, 0); start > -1; start = sb.indexOf(key, nextSearchStart)) {
                final int end = start + key.length();
                nextSearchStart = start;
                sb.delete(start, end);
                size -= end - start;
            }
        }
        return sb.toString();
    }
    
    public static int indexOf(final String input, final int start, final char... values) {
        for (int i = start; i < input.length(); ++i) {
            for (final char c : values) {
                if (c == input.charAt(i)) {
                    return i;
                }
            }
        }
        return -1;
    }
    
    public static String toProperCase(final String s) {
        return s.substring(0, 1).toUpperCase(Locale.ROOT) + s.substring(1);
    }
    
    public static List<String> split(final String input, final char delim) {
        final List<String> result = new ArrayList<String>();
        int start = 0;
        int bracket = 0;
        boolean inQuotes = false;
        for (int current = 0; current < input.length(); ++current) {
            final char currentChar = input.charAt(current);
            final boolean atLastChar = current == input.length() - 1;
            if (!atLastChar) {
                if (bracket > 0 || (currentChar == '{' && ++bracket > 0)) {
                    continue;
                }
                if (current == 125 && --bracket <= 0) {
                    continue;
                }
            }
            if (currentChar == '\"') {
                inQuotes = !inQuotes;
            }
            if (atLastChar) {
                result.add(input.substring(start));
            }
            else if (currentChar == delim && !inQuotes) {
                String toAdd = input.substring(start, current);
                if (toAdd.startsWith("\"")) {
                    toAdd = toAdd.substring(1, toAdd.length() - 1);
                }
                result.add(toAdd);
                start = current + 1;
            }
        }
        return result;
    }
    
    public static int intersection(final Set<String> options, final String[] toCheck) {
        int count = 0;
        for (final String check : toCheck) {
            if (options.contains(check)) {
                ++count;
            }
        }
        return count;
    }
    
    public static String padRight(final String s, final int n) {
        return String.format("%1$-" + n, s);
    }
    
    public static String padLeft(final String s, final int n) {
        return String.format("%1$" + n, s);
    }
    
    public static String getString(final Object obj) {
        if (obj == null) {
            return "null";
        }
        if (obj.getClass() == String.class) {
            return (String)obj;
        }
        if (obj.getClass().isArray()) {
            final StringBuilder result = new StringBuilder();
            String prefix = "";
            for (int i = 0; i < Array.getLength(obj); ++i) {
                result.append(prefix).append(getString(Array.get(obj, i)));
                prefix = ",";
            }
            return "{ " + result + " }";
        }
        if (obj instanceof Collection) {
            final StringBuilder result = new StringBuilder();
            String prefix = "";
            for (final Object element : (Collection)obj) {
                result.append(prefix).append(getString(element));
                prefix = ",";
            }
            return "( " + result + " )";
        }
        return obj.toString();
    }
    
    public static String replaceFirst(final char c, final String s) {
        if (s == null) {
            return "";
        }
        if (s.isEmpty()) {
            return s;
        }
        char[] chars = s.toCharArray();
        final char[] newChars = new char[chars.length];
        int used = 0;
        boolean found = false;
        for (final char cc : chars) {
            if (!found && c == cc) {
                found = true;
            }
            else {
                newChars[used++] = cc;
            }
        }
        if (found) {
            chars = new char[newChars.length - 1];
            System.arraycopy(newChars, 0, chars, 0, chars.length);
            return String.valueOf(chars);
        }
        return s;
    }
    
    public static String replaceAll(final String string, final Object... pairs) {
        final StringBuilder sb = new StringBuilder(string);
        for (int i = 0; i < pairs.length; i += 2) {
            final String key = "" + pairs[i];
            final String value = "" + pairs[i + 1];
            int nextSearchStart;
            for (int start = sb.indexOf(key, 0); start > -1; start = sb.indexOf(key, nextSearchStart)) {
                final int end = start + key.length();
                nextSearchStart = start + value.length();
                sb.replace(start, end, value);
            }
        }
        return sb.toString();
    }
    
    public static boolean isAlphanumeric(final String str) {
        for (int i = 0; i < str.length(); ++i) {
            final char c = str.charAt(i);
            if (c < '0' || (c >= ':' && c <= '@') || (c > 'Z' && c <= '`') || c > 'z') {
                return false;
            }
        }
        return true;
    }
    
    public static boolean isAlphanumericUnd(final CharSequence str) {
        for (int i = 0; i < str.length(); ++i) {
            final char c = str.charAt(i);
            if (c < '0' || (c >= ':' && c <= '@') || (c > 'Z' && c <= '`' && c != '_') || c > 'z') {
                return false;
            }
        }
        return true;
    }
    
    public static boolean isAlpha(final String str) {
        for (int i = 0; i < str.length(); ++i) {
            final char c = str.charAt(i);
            if (c <= '@' || (c > 'Z' && c <= '`') || c > 'z') {
                return false;
            }
        }
        return true;
    }
    
    public static String join(final Collection<?> collection, final String delimiter) {
        return join(collection.toArray(), delimiter);
    }
    
    public static String joinOrdered(final Collection<?> collection, final String delimiter) {
        final Object[] array = collection.toArray();
        Arrays.sort(array, Comparator.comparingInt(Object::hashCode));
        return join(array, delimiter);
    }
    
    public static String join(final Collection<?> collection, final char delimiter) {
        return join(collection.toArray(), "" + delimiter);
    }
    
    public static boolean isAsciiPrintable(final char c) {
        return c >= ' ' && c < '\u007f';
    }
    
    public static boolean isAsciiPrintable(final String s) {
        for (final char c : s.toCharArray()) {
            if (!isAsciiPrintable(c)) {
                return false;
            }
        }
        return true;
    }
    
    public static Comparator<String> blockStateComparator(final String input) {
        return Comparator.comparingInt(o -> blockStateStringDistance(input, o));
    }
    
    public static boolean blockStateMatches(final String input, final String item) {
        return blockStateStringDistance(input, item) != Integer.MAX_VALUE;
    }
    
    public static int blockStateStringDistance(final String input, final String item) {
        int distance = 0;
        boolean sequentail = false;
        int j = 0;
        int i = 0;
    Label_0010:
        while (i < input.length()) {
            final char ai = input.charAt(i);
            while (j < item.length()) {
                final char bj = item.charAt(j++);
                if (sequentail) {
                    switch (bj) {
                        case ':':
                        case '_': {
                            sequentail = false;
                            if (bj == ai) {
                                break;
                            }
                            continue;
                        }
                        default: {
                            continue;
                        }
                    }
                }
                else if (bj != ai) {
                    ++distance;
                    switch (bj) {
                        case ':':
                        case '_': {
                            continue;
                        }
                        default: {
                            sequentail = true;
                            continue;
                        }
                    }
                }
                ++i;
                continue Label_0010;
            }
            return Integer.MAX_VALUE;
        }
        return distance;
    }
    
    public static int getLevenshteinDistance(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n == 0) {
            return m;
        }
        if (m == 0) {
            return n;
        }
        if (n > m) {
            final String tmp = s;
            s = t;
            t = tmp;
            n = m;
            m = t.length();
        }
        int[] p = new int[n + 1];
        int[] d = new int[n + 1];
        for (int i = 0; i <= n; ++i) {
            p[i] = i;
        }
        for (int j = 1; j <= m; ++j) {
            final char t_j = t.charAt(j - 1);
            d[0] = j;
            for (int i = 1; i <= n; ++i) {
                final int cost = (s.charAt(i - 1) != t_j) ? 1 : 0;
                d[i] = Math.min(Math.min(d[i - 1] + 1, p[i] + 1), p[i - 1] + cost);
            }
            final int[] _d = p;
            p = d;
            d = _d;
        }
        return p[n];
    }
    
    public static <T> String join(final Collection<T> arr, final String delimiter, final Function<T, String> funx) {
        final StringBuilder result = new StringBuilder();
        int i = 0;
        for (final T obj : arr) {
            if (i > 0) {
                result.append(delimiter);
            }
            result.append(funx.apply(obj));
            ++i;
        }
        return result.toString();
    }
    
    public static String join(final Object[] array, final String delimiter) {
        switch (array.length) {
            case 0: {
                return "";
            }
            case 1: {
                return array[0].toString();
            }
            default: {
                final StringBuilder result = new StringBuilder();
                for (int i = 0, j = array.length; i < j; ++i) {
                    if (i > 0) {
                        result.append(delimiter);
                    }
                    result.append(array[i]);
                }
                return result.toString();
            }
        }
    }
    
    public static Integer toInteger(final String string, int start, final int end) {
        int value = 0;
        final char char0 = string.charAt(0);
        boolean negative;
        if (char0 == '-') {
            negative = true;
            ++start;
        }
        else {
            negative = false;
        }
        int i = start;
        while (i < end) {
            final char c = string.charAt(i);
            switch (c) {
                case '0':
                case '1':
                case '2':
                case '3':
                case '4':
                case '5':
                case '6':
                case '7':
                case '8':
                case '9': {
                    value = value * 10 + c - 48;
                    ++i;
                    continue;
                }
                default: {
                    return null;
                }
            }
        }
        return negative ? (-value) : value;
    }
    
    public static String join(final int[] array, final String delimiter) {
        final Integer[] wrapped = Arrays.stream(array).boxed().toArray(Integer[]::new);
        return join(wrapped, delimiter);
    }
    
    public static boolean isEqualToAny(final String a, final String... args) {
        for (final String arg : args) {
            if (isEqual(a, arg)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isEqualIgnoreCaseToAny(final String a, final String... args) {
        for (final String arg : args) {
            if (isEqualIgnoreCase(a, arg)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isEqual(final String a, final String b) {
        return a.equals(b) || (a != null && b != null && a.length() == b.length() && a.hashCode() == b.hashCode() && a.equals(b));
    }
    
    public static boolean isEqualIgnoreCase(final String a, final String b) {
        return a.equals(b) || (a != null && b != null && a.length() == b.length() && a.equalsIgnoreCase(b));
    }
    
    public static String repeat(final String s, final int n) {
        return IntStream.range(0, n).mapToObj(i -> s).collect((Collector<? super Object, ?, String>)Collectors.joining());
    }
    
    public static boolean containsUuid(final String str) {
        return StringMan.UUID_PATTERN.matcher(str).find();
    }
    
    static {
        UUID_PATTERN = Pattern.compile("[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}");
    }
}
