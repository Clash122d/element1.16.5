// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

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
