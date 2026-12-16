// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.reflect.fuzzy;

import java.util.Set;

final class ClassSetMatcher implements AbstractFuzzyMatcher<Class<?>>
{
    private final Set<Class<?>> classes;
    
    public ClassSetMatcher(final Set<Class<?>> classes) {
        this.classes = classes;
    }
    
    @Override
    public boolean isMatch(final Class<?> value, final Object parent) {
        return this.classes.contains(value);
    }
    
    @Override
    public String toString() {
        return "{ type any of " + this.classes + " }";
    }
}
