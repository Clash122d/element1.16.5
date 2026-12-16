// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.matcher;

import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import java.lang.annotation.ElementType;
import com.comphenix.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import com.comphenix.net.bytebuddy.description.annotation.AnnotationDescription;

@HashCodeAndEqualsPlugin.Enhance
public class AnnotationTargetMatcher<T extends AnnotationDescription> extends ElementMatcher.Junction.ForNonNullValues<T>
{
    private final ElementType elementType;
    
    public AnnotationTargetMatcher(final ElementType elementType) {
        this.elementType = elementType;
    }
    
    @Override
    protected boolean doMatch(final T target) {
        return target.isSupportedOn(this.elementType);
    }
    
    @Override
    public String toString() {
        return "targetsElement(" + this.elementType + ")";
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.elementType.equals(((AnnotationTargetMatcher)o).elementType)));
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() * 31 + this.elementType.hashCode();
    }
}
