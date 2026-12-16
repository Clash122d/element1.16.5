// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.matcher;

import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import com.comphenix.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class ClassLoaderParentMatcher<T extends ClassLoader> extends ElementMatcher.Junction.AbstractBase<T>
{
    @MaybeNull
    @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
    private final ClassLoader classLoader;
    
    public ClassLoaderParentMatcher(@MaybeNull final ClassLoader classLoader) {
        this.classLoader = classLoader;
    }
    
    public boolean matches(@MaybeNull final T target) {
        for (ClassLoader current = this.classLoader; current != null; current = current.getParent()) {
            if (current == target) {
                return true;
            }
        }
        return target == null;
    }
    
    @Override
    public String toString() {
        return "isParentOf(" + this.classLoader + ')';
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null) {
            return false;
        }
        if (this.getClass() != o.getClass()) {
            return false;
        }
        final ClassLoader classLoader = this.classLoader;
        final ClassLoader classLoader2 = ((ClassLoaderParentMatcher)o).classLoader;
        final ClassLoader classLoader4;
        final ClassLoader classLoader3 = classLoader4 = classLoader;
        if (classLoader2 != null) {
            if (classLoader4 != null) {
                if (!classLoader3.equals(classLoader2)) {
                    return false;
                }
                return true;
            }
        }
        else if (classLoader4 == null) {
            return true;
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        final int n = this.getClass().hashCode() * 31;
        final ClassLoader classLoader = this.classLoader;
        if (classLoader != null) {
            final int n2 = n + classLoader.hashCode();
        }
        return n;
    }
}
