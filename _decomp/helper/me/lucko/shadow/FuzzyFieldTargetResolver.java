// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.shadow;

import java.util.regex.Matcher;
import java.util.Optional;
import java.lang.reflect.Method;
import java.util.regex.Pattern;

final class FuzzyFieldTargetResolver implements TargetResolver
{
    static final FuzzyFieldTargetResolver INSTANCE;
    private static final Pattern GETTER_PATTERN;
    private static final Pattern GETTER_IS_PATTERN;
    private static final Pattern SETTER_PATTERN;
    
    private FuzzyFieldTargetResolver() {
    }
    
    @Override
    public Optional<String> lookupField(final Method shadowMethod, final Class<? extends Shadow> shadowClass, final Class<?> targetClass) {
        final String methodName = shadowMethod.getName();
        Matcher matcher = FuzzyFieldTargetResolver.GETTER_PATTERN.matcher(methodName);
        if (matcher.matches()) {
            return Optional.of(methodName.substring(3, 4).toLowerCase() + methodName.substring(4));
        }
        matcher = FuzzyFieldTargetResolver.GETTER_IS_PATTERN.matcher(methodName);
        if (matcher.matches()) {
            return Optional.of(methodName.substring(2, 3).toLowerCase() + methodName.substring(3));
        }
        matcher = FuzzyFieldTargetResolver.SETTER_PATTERN.matcher(methodName);
        if (matcher.matches()) {
            return Optional.of(methodName.substring(3, 4).toLowerCase() + methodName.substring(4));
        }
        return Optional.empty();
    }
    
    static {
        INSTANCE = new FuzzyFieldTargetResolver();
        GETTER_PATTERN = Pattern.compile("(get)[A-Z].*");
        GETTER_IS_PATTERN = Pattern.compile("(is)[A-Z].*");
        SETTER_PATTERN = Pattern.compile("(set)[A-Z].*");
    }
}
