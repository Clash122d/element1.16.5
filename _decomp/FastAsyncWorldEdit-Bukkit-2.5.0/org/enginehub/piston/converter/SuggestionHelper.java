// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.converter;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import java.util.List;
import java.util.stream.Stream;

public class SuggestionHelper
{
    public static List<String> limitByPrefix(final Stream<String> choices, final String input) {
        return choices.filter(byPrefix(input)).collect((Collector<? super String, ?, List<String>>)Collectors.toList());
    }
    
    public static Predicate<String> byPrefix(final String input) {
        return s -> s.length() > input.length() && startsWithIgnoreCase(s, input);
    }
    
    private static boolean startsWithIgnoreCase(final String whole, final String prefix) {
        return whole.regionMatches(true, 0, prefix, 0, prefix.length());
    }
    
    private SuggestionHelper() {
    }
}
