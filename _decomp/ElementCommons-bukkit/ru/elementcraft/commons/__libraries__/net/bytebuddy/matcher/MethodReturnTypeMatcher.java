// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;

@HashCodeAndEqualsPlugin.Enhance
public class MethodReturnTypeMatcher<T extends MethodDescription> extends ElementMatcher.Junction.ForNonNullValues<T>
{
    private final ElementMatcher<? super TypeDescription.Generic> matcher;
    
    public MethodReturnTypeMatcher(final ElementMatcher<? super TypeDescription.Generic> matcher) {
        this.matcher = matcher;
    }
    
    @Override
    protected boolean doMatch(final T target) {
        return this.matcher.matches(target.getReturnType());
    }
    
    @Override
    public String toString() {
        return "returns(" + this.matcher + ")";
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((MethodReturnTypeMatcher)o).matcher)));
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() * 31 + this.matcher.hashCode();
    }
}
