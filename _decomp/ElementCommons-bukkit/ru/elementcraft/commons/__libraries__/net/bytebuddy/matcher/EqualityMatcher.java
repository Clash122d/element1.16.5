// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class EqualityMatcher<T> extends ElementMatcher.Junction.AbstractBase<T>
{
    private final Object value;
    
    public EqualityMatcher(final Object value) {
        this.value = value;
    }
    
    public boolean matches(@MaybeNull final T target) {
        return this.value.equals(target);
    }
    
    @Override
    public String toString() {
        return "is(" + this.value + ")";
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.value.equals(((EqualityMatcher)o).value));
    }
    
    @Override
    public int hashCode() {
        return this.getClass().hashCode() * 31 + this.value.hashCode();
    }
}
