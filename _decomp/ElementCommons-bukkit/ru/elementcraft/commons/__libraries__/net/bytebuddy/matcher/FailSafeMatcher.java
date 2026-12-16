// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class FailSafeMatcher<T> extends ElementMatcher.Junction.AbstractBase<T>
{
    private final ElementMatcher<? super T> matcher;
    private final boolean fallback;
    
    public FailSafeMatcher(final ElementMatcher<? super T> matcher, final boolean fallback) {
        this.matcher = matcher;
        this.fallback = fallback;
    }
    
    public boolean matches(@MaybeNull final T target) {
        try {
            return this.matcher.matches(target);
        }
        catch (final Exception ignored) {
            return this.fallback;
        }
    }
    
    @Override
    public String toString() {
        return "failSafe(try(" + this.matcher + ") or " + this.fallback + ")";
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.fallback == ((FailSafeMatcher)o).fallback && this.matcher.equals(((FailSafeMatcher)o).matcher));
    }
    
    @Override
    public int hashCode() {
        return (this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + (this.fallback ? 1 : 0);
    }
}
