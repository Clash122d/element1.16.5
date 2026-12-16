// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.matcher;

import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import com.comphenix.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class ClassLoaderHierarchyMatcher<T extends ClassLoader> extends ElementMatcher.Junction.AbstractBase<T>
{
    private final ElementMatcher<? super ClassLoader> matcher;
    
    public ClassLoaderHierarchyMatcher(final ElementMatcher<? super ClassLoader> matcher) {
        this.matcher = matcher;
    }
    
    public boolean matches(@MaybeNull final T target) {
        for (ClassLoader current = target; current != null; current = current.getParent()) {
            if (this.matcher.matches(current)) {
                return true;
            }
        }
        return this.matcher.matches(null);
    }
    
    @Override
    public String toString() {
        return "hasChild(" + this.matcher + ')';
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((ClassLoaderHierarchyMatcher)o).matcher));
    }
    
    @Override
    public int hashCode() {
        return this.getClass().hashCode() * 31 + this.matcher.hashCode();
    }
}
