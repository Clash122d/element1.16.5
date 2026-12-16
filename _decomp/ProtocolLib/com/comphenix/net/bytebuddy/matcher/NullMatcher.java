// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.matcher;

import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import com.comphenix.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class NullMatcher<T> extends ElementMatcher.Junction.AbstractBase<T>
{
    private static final NullMatcher<?> INSTANCE;
    
    public static <T> ElementMatcher.Junction<T> make() {
        return (ElementMatcher.Junction<T>)NullMatcher.INSTANCE;
    }
    
    public boolean matches(@MaybeNull final T target) {
        return target == null;
    }
    
    @Override
    public String toString() {
        return "isNull()";
    }
    
    static {
        INSTANCE = new NullMatcher<Object>();
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass());
    }
    
    @Override
    public int hashCode() {
        return this.getClass().hashCode();
    }
}
