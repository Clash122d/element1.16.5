// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class CollectionElementMatcher<T> extends ElementMatcher.Junction.ForNonNullValues<Iterable<? extends T>>
{
    private final int index;
    private final ElementMatcher<? super T> matcher;
    
    public CollectionElementMatcher(final int index, final ElementMatcher<? super T> matcher) {
        this.index = index;
        this.matcher = matcher;
    }
    
    @Override
    protected boolean doMatch(final Iterable<? extends T> target) {
        final Iterator<? extends T> iterator = target.iterator();
        for (int index = 0; index < this.index; ++index) {
            if (!iterator.hasNext()) {
                return false;
            }
            iterator.next();
        }
        return iterator.hasNext() && this.matcher.matches((Object)iterator.next());
    }
    
    @Override
    public String toString() {
        return "with(" + this.index + " matches " + this.matcher + ")";
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.index == ((CollectionElementMatcher)o).index && this.matcher.equals(((CollectionElementMatcher)o).matcher)));
    }
    
    @Override
    public int hashCode() {
        return (super.hashCode() * 31 + this.index) * 31 + this.matcher.hashCode();
    }
}
