// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.util;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.MatchResult;
import java.util.function.Function;
import java.util.regex.Pattern;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
public final class StringUtils
{
    private StringUtils() {
    }
    
    public static int countCharOccurrences(final String haystack, final char needle) {
        int occurrences = 0;
        for (int i = 0; i < haystack.length(); ++i) {
            if (haystack.charAt(i) == needle) {
                ++occurrences;
            }
        }
        return occurrences;
    }
    
    public static String replaceAll(final String string, final Pattern pattern, final Function<MatchResult, String> replacer) {
        final Matcher matcher = pattern.matcher(string);
        matcher.reset();
        boolean result = matcher.find();
        if (result) {
            final StringBuffer sb = new StringBuffer();
            do {
                final String replacement = replacer.apply(matcher);
                matcher.appendReplacement(sb, replacement);
                result = matcher.find();
            } while (result);
            matcher.appendTail(sb);
            return sb.toString();
        }
        return string;
    }
    
    public static String trimBeforeLastSpace(final String suggestion, final String input) {
        final int lastSpace = input.lastIndexOf(32);
        if (lastSpace == -1) {
            return suggestion;
        }
        if (suggestion.toLowerCase(Locale.ROOT).startsWith(input.toLowerCase(Locale.ROOT).substring(0, lastSpace))) {
            return suggestion.substring(lastSpace + 1);
        }
        return null;
    }
    
    public static String trimBeforeLastSpace(final String suggestion, final CommandInput commandInput) {
        String input;
        if (commandInput.isEmpty(true)) {
            input = "";
        }
        else {
            input = commandInput.copy().skipWhitespace().remainingInput();
        }
        return trimBeforeLastSpace(suggestion, input);
    }
}
