// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;

@HashCodeAndEqualsPlugin.Enhance
public class SuperTypeMatcher<T extends TypeDescription> extends ElementMatcher.Junction.ForNonNullValues<T>
{
    private final TypeDescription typeDescription;
    
    public SuperTypeMatcher(final TypeDescription typeDescription) {
        this.typeDescription = typeDescription;
    }
    
    @Override
    protected boolean doMatch(final T target) {
        return target.isAssignableFrom(this.typeDescription);
    }
    
    @Override
    public String toString() {
        return "isSuperTypeOf(" + this.typeDescription + ')';
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((SuperTypeMatcher)o).typeDescription)));
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() * 31 + this.typeDescription.hashCode();
    }
}
