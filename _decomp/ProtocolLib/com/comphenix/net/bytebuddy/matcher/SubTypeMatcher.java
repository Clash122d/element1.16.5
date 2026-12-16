// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.matcher;

import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import com.comphenix.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import com.comphenix.net.bytebuddy.description.type.TypeDescription;

@HashCodeAndEqualsPlugin.Enhance
public class SubTypeMatcher<T extends TypeDescription> extends ElementMatcher.Junction.ForNonNullValues<T>
{
    private final TypeDescription typeDescription;
    
    public SubTypeMatcher(final TypeDescription typeDescription) {
        this.typeDescription = typeDescription;
    }
    
    @Override
    protected boolean doMatch(final T target) {
        return target.isAssignableTo(this.typeDescription);
    }
    
    @Override
    public String toString() {
        return "isSubTypeOf(" + this.typeDescription + ')';
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((SubTypeMatcher)o).typeDescription)));
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() * 31 + this.typeDescription.hashCode();
    }
}
