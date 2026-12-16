// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.reflect.fuzzy;

import java.util.regex.Pattern;
import java.util.Set;
import com.google.common.collect.Sets;

public class FuzzyMatchers
{
    private static final AbstractFuzzyMatcher<Class<?>> MATCH_ALL;
    
    private FuzzyMatchers() {
    }
    
    public static AbstractFuzzyMatcher<Class<?>> matchArray(final AbstractFuzzyMatcher<Class<?>> componentMatcher) {
        return (value, parent) -> value.isArray() && componentMatcher.isMatch(value.getComponentType(), parent);
    }
    
    public static AbstractFuzzyMatcher<Class<?>> except(final Class<?> clazz) {
        return (value, parent) -> !clazz.isAssignableFrom(value);
    }
    
    public static AbstractFuzzyMatcher<Class<?>> assignable(final Class<?> clazz) {
        return (value, parent) -> clazz.isAssignableFrom(value);
    }
    
    @SafeVarargs
    public static AbstractFuzzyMatcher<Class<?>> and(final AbstractFuzzyMatcher<Class<?>>... matchers) {
        return (value, parent) -> {
            final int length = matchers.length;
            int i = 0;
            while (i < length) {
                final AbstractFuzzyMatcher<Class<?>> matcher = matchers[i];
                if (!matcher.isMatch(value, parent)) {
                    return false;
                }
                else {
                    ++i;
                }
            }
            return true;
        };
    }
    
    public static AbstractFuzzyMatcher<Class<?>> matchAll() {
        return FuzzyMatchers.MATCH_ALL;
    }
    
    public static AbstractFuzzyMatcher<Class<?>> matchExact(final Class<?> matcher) {
        return new ClassTypeMatcher(matcher, ClassTypeMatcher.MatchVariant.MATCH_EXACT);
    }
    
    public static AbstractFuzzyMatcher<Class<?>> matchAnyOf(final Class<?>... classes) {
        return matchAnyOf(Sets.newHashSet((Object[])classes));
    }
    
    public static AbstractFuzzyMatcher<Class<?>> matchAnyOf(final Set<Class<?>> classes) {
        return new ClassSetMatcher(classes);
    }
    
    public static AbstractFuzzyMatcher<Class<?>> matchSuper(final Class<?> matcher) {
        return new ClassTypeMatcher(matcher, ClassTypeMatcher.MatchVariant.MATCH_SUPER);
    }
    
    public static AbstractFuzzyMatcher<Class<?>> matchDerived(final Class<?> matcher) {
        return new ClassTypeMatcher(matcher, ClassTypeMatcher.MatchVariant.MATCH_DERIVED);
    }
    
    public static AbstractFuzzyMatcher<Class<?>> matchRegex(final Pattern regex) {
        return new ClassRegexMatcher(regex);
    }
    
    public static AbstractFuzzyMatcher<Class<?>> matchRegex(final String regex) {
        return matchRegex(Pattern.compile(regex));
    }
    
    static boolean checkPattern(final Pattern a, final Pattern b) {
        if (a == null) {
            return b == null;
        }
        return b != null && (a == b || a.pattern().equals(b.pattern()));
    }
    
    static {
        MATCH_ALL = ((value, parent) -> true);
    }
}
