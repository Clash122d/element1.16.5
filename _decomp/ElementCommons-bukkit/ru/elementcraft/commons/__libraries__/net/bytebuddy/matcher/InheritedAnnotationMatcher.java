// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;

@HashCodeAndEqualsPlugin.Enhance
public class InheritedAnnotationMatcher<T extends TypeDescription> extends ElementMatcher.Junction.ForNonNullValues<T>
{
    private final ElementMatcher<? super AnnotationList> matcher;
    
    public InheritedAnnotationMatcher(final ElementMatcher<? super AnnotationList> matcher) {
        this.matcher = matcher;
    }
    
    @Override
    protected boolean doMatch(final T target) {
        return this.matcher.matches(target.getInheritedAnnotations());
    }
    
    @Override
    public String toString() {
        return "inheritsAnnotations(" + this.matcher + ")";
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((InheritedAnnotationMatcher)o).matcher)));
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() * 31 + this.matcher.hashCode();
    }
}
