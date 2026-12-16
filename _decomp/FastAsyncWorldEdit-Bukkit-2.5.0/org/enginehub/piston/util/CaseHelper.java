// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.util;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import com.google.common.collect.Streams;
import com.google.common.base.Splitter;

public class CaseHelper
{
    private static final Splitter CAPITAL_SPLITTER;
    
    public static String titleToSpacedLower(final String titleCase) {
        return Streams.stream(CaseHelper.CAPITAL_SPLITTER.split((CharSequence)titleCase)).map(x -> {
            final int firstCp = Character.toLowerCase(x.codePointAt(0));
            final IntStream restCp = x.codePoints().skip(1L);
            return (StringBuilder)Streams.concat(new IntStream[] { IntStream.of(firstCp), restCp }).collect(() -> new StringBuilder(x.length()), StringBuilder::appendCodePoint, StringBuilder::append);
        }).collect((Collector<? super Object, ?, String>)Collectors.joining(" "));
    }
    
    public static String titleToCamel(final String titleCase) {
        final int firstCp = Character.toLowerCase(titleCase.codePointAt(0));
        final IntStream restCp = titleCase.codePoints().skip(1L);
        return Streams.concat(new IntStream[] { IntStream.of(firstCp), restCp }).collect(() -> new StringBuilder(titleCase.length()), StringBuilder::appendCodePoint, StringBuilder::append).toString();
    }
    
    public static String camelToTitle(final String camelCase) {
        final StringBuilder out = new StringBuilder(camelCase.length());
        final int capital = Character.toUpperCase(camelCase.codePointAt(0));
        out.appendCodePoint(capital).append(camelCase, camelCase.offsetByCodePoints(0, 1), camelCase.length());
        return out.toString();
    }
    
    static {
        CAPITAL_SPLITTER = Splitter.onPattern("(?<!^|\\s)(?=\\p{Lu})").omitEmptyStrings();
    }
}
