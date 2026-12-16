// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.matcher;

import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import com.comphenix.net.bytebuddy.description.type.TypeDescription;
import com.comphenix.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import com.comphenix.net.bytebuddy.description.ByteCodeElement;

@HashCodeAndEqualsPlugin.Enhance
public class VisibilityMatcher<T extends ByteCodeElement> extends ElementMatcher.Junction.ForNonNullValues<T>
{
    private final TypeDescription typeDescription;
    
    public VisibilityMatcher(final TypeDescription typeDescription) {
        this.typeDescription = typeDescription;
    }
    
    @Override
    protected boolean doMatch(final T target) {
        return target.isVisibleTo(this.typeDescription);
    }
    
    @Override
    public String toString() {
        return "isVisibleTo(" + this.typeDescription + ")";
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((VisibilityMatcher)o).typeDescription)));
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() * 31 + this.typeDescription.hashCode();
    }
}
