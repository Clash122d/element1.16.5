// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class BooleanMatcher<T> extends ElementMatcher.Junction.AbstractBase<T>
{
    private static final BooleanMatcher<?> TRUE;
    private static final BooleanMatcher<?> FALSE;
    protected final boolean matches;
    
    public static <T> ElementMatcher.Junction<T> of(final boolean matches) {
        return (ElementMatcher.Junction<T>)(matches ? BooleanMatcher.TRUE : BooleanMatcher.FALSE);
    }
    
    public BooleanMatcher(final boolean matches) {
        this.matches = matches;
    }
    
    public boolean matches(@MaybeNull final T target) {
        return this.matches;
    }
    
    @Override
    public String toString() {
        return Boolean.toString(this.matches);
    }
    
    static {
        TRUE = new BooleanMatcher<Object>(true);
        FALSE = new BooleanMatcher<Object>(false);
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.matches == ((BooleanMatcher)o).matches);
    }
    
    @Override
    public int hashCode() {
        return this.getClass().hashCode() * 31 + (this.matches ? 1 : 0);
    }
}
