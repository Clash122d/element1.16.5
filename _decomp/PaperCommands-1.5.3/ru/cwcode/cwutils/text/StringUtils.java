// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.text;

import java.util.Collection;
import java.util.Arrays;
import java.util.Objects;
import java.util.Iterator;
import ru.cwcode.cwutils.numbers.NumbersUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.Comparator;

public class StringUtils
{
    public static final Comparator<StringIntEntry> SUGGESTION_COMPARATOR;
    private static final Pattern SAFE_STRING_PATTERN;
    
    public static int searchSimilarity(final String string, final String written) {
        if (string.equals(written)) {
            return Integer.MAX_VALUE;
        }
        if (string.startsWith(written)) {
            return 2147483646;
        }
        if (string.contains(written)) {
            return 2147483645;
        }
        int score = 0;
        int stringPointer = 0;
        final int stringLength = string.length();
        int writtenPointer = 0;
        final int writtenLength = written.length();
        final char[] writtenArray = written.toCharArray();
        final char[] stringArray = string.toCharArray();
        boolean applyMultiplier = true;
        while (writtenPointer < writtenLength && stringPointer < stringLength) {
            if (writtenArray[writtenPointer++] == stringArray[stringPointer]) {
                score += (applyMultiplier ? 10 : 1);
                ++stringPointer;
                applyMultiplier = true;
            }
            else {
                --score;
                applyMultiplier = false;
            }
        }
        return score;
    }
    
    public static int searchSimilarity(final String string, final String written, final boolean ignoreCase) {
        return ignoreCase ? searchSimilarity(string.toLowerCase(), written.toLowerCase()) : searchSimilarity(string, written);
    }
    
    public static List<String> getSuggestions(final List<String> variants, final String written) {
        return getSuggestions(variants, written, Integer.MAX_VALUE);
    }
    
    public static List<String> getSuggestions(final List<String> variants, final String written, int limit) {
        if (written.isEmpty()) {
            return variants;
        }
        final List<StringIntEntry> suggestions = new ArrayList<StringIntEntry>();
        for (final String x : variants) {
            final int similarity = searchSimilarity(x, written, true);
            if (similarity > 0) {
                suggestions.add(new StringIntEntry(x, similarity));
            }
        }
        suggestions.sort(StringUtils.SUGGESTION_COMPARATOR.reversed());
        final int scoreLimit = suggestions.isEmpty() ? 0 : suggestions.get(0).anInt;
        final List<String> limited = new ArrayList<String>(NumbersUtils.notGreater(limit, suggestions.size()));
        for (final StringIntEntry suggestion : suggestions) {
            if (limit-- == 0) {
                break;
            }
            if (suggestion.anInt < scoreLimit) {
                continue;
            }
            limited.add(suggestion.getString());
        }
        return limited;
    }
    
    public static List<String> splitEqually(final String text, final int size) {
        final List<String> ret = new ArrayList<String>((text.length() + size - 1) / size);
        for (int start = 0; start < text.length(); start += size) {
            ret.add(text.substring(start, Math.min(text.length(), start + size)));
        }
        return ret;
    }
    
    public static boolean isSafetyString(final String string) {
        return StringUtils.SAFE_STRING_PATTERN.matcher(string).find();
    }
    
    public static boolean containsIgnoreCase(final String source, final String toSearch) {
        return Objects.equals(source, toSearch) || source.toLowerCase().contains(toSearch.toLowerCase());
    }
    
    public static boolean startWithIgnoreCase(final String original, final String startWith) {
        return original.equals(startWith) || original.toLowerCase().startsWith(startWith.toLowerCase());
    }
    
    public static boolean endsWithIgnoreCase(final String original, final String endsWith) {
        return original.equals(endsWith) || original.toLowerCase().endsWith(endsWith.toLowerCase());
    }
    
    public static String[] safetySplit(final String arguments, final String regex) {
        final List<String> args = new ArrayList<String>(Arrays.asList(arguments.split(regex)));
        if (arguments.endsWith(regex)) {
            args.add("");
        }
        return args.toArray(new String[0]);
    }
    
    static {
        SUGGESTION_COMPARATOR = Comparator.comparingInt(StringIntEntry::getInt);
        SAFE_STRING_PATTERN = Pattern.compile("^[\\w\u0430-\u044f\u0410-\u042f]+[\\w\u0430-\u044f\u0410-\u042f\\s]*$");
    }
}
