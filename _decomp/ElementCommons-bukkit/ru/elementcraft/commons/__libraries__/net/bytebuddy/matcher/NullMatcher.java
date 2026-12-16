// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class NullMatcher<T> extends ElementMatcher.Junction.AbstractBase<T>
{
    private static final NullMatcher<?> INSTANCE;
    
    public static <T> ElementMatcher.Junction<T> make() {
        return (ElementMatcher.Junction<T>)NullMatcher.INSTANCE;
    }
    
    public boolean matches(@MaybeNull final T target) {
        return target == null;
    }
    
    @Override
    public String toString() {
        return "isNull()";
    }
    
    static {
        INSTANCE = new NullMatcher<Object>();
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass());
    }
    
    @Override
    public int hashCode() {
        return this.getClass().hashCode();
    }
}
