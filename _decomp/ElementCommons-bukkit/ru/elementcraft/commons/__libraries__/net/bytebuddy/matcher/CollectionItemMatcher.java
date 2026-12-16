// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class CollectionItemMatcher<T> extends ElementMatcher.Junction.ForNonNullValues<Iterable<? extends T>>
{
    private final ElementMatcher<? super T> matcher;
    
    public CollectionItemMatcher(final ElementMatcher<? super T> matcher) {
        this.matcher = matcher;
    }
    
    @Override
    protected boolean doMatch(final Iterable<? extends T> target) {
        for (final T value : target) {
            if (this.matcher.matches(value)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public String toString() {
        return "whereOne(" + this.matcher + ")";
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((CollectionItemMatcher)o).matcher)));
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() * 31 + this.matcher.hashCode();
    }
}
