// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.reflect.fuzzy;

import java.util.regex.Pattern;

final class ClassRegexMatcher implements AbstractFuzzyMatcher<Class<?>>
{
    private final Pattern regex;
    
    public ClassRegexMatcher(final Pattern regex) {
        this.regex = regex;
    }
    
    @Override
    public boolean isMatch(final Class<?> value, final Object parent) {
        return value != null && this.regex != null && this.regex.matcher(value.getCanonicalName()).matches();
    }
    
    @Override
    public String toString() {
        return "{ type matches \"" + this.regex.pattern() + "\" }";
    }
}
