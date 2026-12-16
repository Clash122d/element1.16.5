// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.reflect.fuzzy;

@FunctionalInterface
public interface AbstractFuzzyMatcher<T>
{
    boolean isMatch(final T p0, final Object p1);
    
    default AbstractFuzzyMatcher<T> inverted() {
        return (value, parent) -> !this.isMatch(value, parent);
    }
    
    default AbstractFuzzyMatcher<T> and(final AbstractFuzzyMatcher<T> other) {
        return (value, parent) -> this.isMatch(value, parent) && other.isMatch(value, parent);
    }
    
    default AbstractFuzzyMatcher<T> or(final AbstractFuzzyMatcher<T> other) {
        return (value, parent) -> this.isMatch(value, parent) || other.isMatch(value, parent);
    }
}
