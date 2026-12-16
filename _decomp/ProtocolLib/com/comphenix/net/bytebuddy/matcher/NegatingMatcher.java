// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.matcher;

import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import com.comphenix.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class NegatingMatcher<T> extends ElementMatcher.Junction.AbstractBase<T>
{
    private final ElementMatcher<? super T> matcher;
    
    public NegatingMatcher(final ElementMatcher<? super T> matcher) {
        this.matcher = matcher;
    }
    
    public boolean matches(@MaybeNull final T target) {
        return !this.matcher.matches(target);
    }
    
    @Override
    public String toString() {
        return "not(" + this.matcher + ')';
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((NegatingMatcher)o).matcher));
    }
    
    @Override
    public int hashCode() {
        return this.getClass().hashCode() * 31 + this.matcher.hashCode();
    }
}
