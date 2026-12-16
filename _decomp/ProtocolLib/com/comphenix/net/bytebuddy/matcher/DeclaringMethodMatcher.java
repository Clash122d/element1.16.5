// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.matcher;

import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import com.comphenix.net.bytebuddy.description.method.MethodDescription;
import com.comphenix.net.bytebuddy.description.method.MethodList;
import com.comphenix.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import com.comphenix.net.bytebuddy.description.type.TypeDefinition;

@HashCodeAndEqualsPlugin.Enhance
public class DeclaringMethodMatcher<T extends TypeDefinition> extends ElementMatcher.Junction.ForNonNullValues<T>
{
    private final ElementMatcher<? super MethodList<?>> matcher;
    
    public DeclaringMethodMatcher(final ElementMatcher<? super MethodList<? extends MethodDescription>> matcher) {
        this.matcher = (ElementMatcher<? super MethodList<?>>)matcher;
    }
    
    @Override
    protected boolean doMatch(final T target) {
        return this.matcher.matches(target.getDeclaredMethods());
    }
    
    @Override
    public String toString() {
        return "declaresMethods(" + this.matcher + ")";
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((DeclaringMethodMatcher)o).matcher)));
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() * 31 + this.matcher.hashCode();
    }
}
