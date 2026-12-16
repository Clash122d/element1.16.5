// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.reflect.fuzzy;

final class ClassTypeMatcher implements AbstractFuzzyMatcher<Class<?>>
{
    public static final ClassTypeMatcher MATCH_ALL;
    private final Class<?> matcher;
    private final MatchVariant variant;
    
    ClassTypeMatcher(final Class<?> matcher, final MatchVariant variant) {
        this.matcher = matcher;
        this.variant = variant;
    }
    
    @Override
    public boolean isMatch(final Class<?> input, final Object parent) {
        if (input == null) {
            throw new IllegalArgumentException("Input class cannot be NULL.");
        }
        if (this.matcher == null) {
            return this.variant != MatchVariant.MATCH_EXACT;
        }
        switch (this.variant.ordinal()) {
            case 0: {
                return this.matcher.equals(input);
            }
            case 2: {
                return this.matcher.isAssignableFrom(input);
            }
            case 1: {
                return input.isAssignableFrom(this.matcher);
            }
            default: {
                return false;
            }
        }
    }
    
    public Class<?> getMatcher() {
        return this.matcher;
    }
    
    public MatchVariant getMatchVariant() {
        return this.variant;
    }
    
    @Override
    public String toString() {
        switch (this.variant.ordinal()) {
            case 0: {
                return "{ type exactly " + this.matcher + " }";
            }
            case 1: {
                return "{ type " + this.matcher + " instanceof input }";
            }
            case 2: {
                return "{ type input instanceof " + this.matcher + " }";
            }
            default: {
                throw new IllegalArgumentException("Unknown match variant " + this.variant);
            }
        }
    }
    
    static {
        MATCH_ALL = new ClassTypeMatcher(null, MatchVariant.MATCH_SUPER);
    }
    
    enum MatchVariant
    {
        MATCH_EXACT, 
        MATCH_SUPER, 
        MATCH_DERIVED;
    }
}
