// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.Iterator;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class CollectionOneToOneMatcher<T> extends ElementMatcher.Junction.ForNonNullValues<Iterable<? extends T>>
{
    private final List<? extends ElementMatcher<? super T>> matchers;
    
    public CollectionOneToOneMatcher(final List<? extends ElementMatcher<? super T>> matchers) {
        this.matchers = matchers;
    }
    
    @Override
    protected boolean doMatch(final Iterable<? extends T> target) {
        if (target instanceof Collection && ((Collection)target).size() != this.matchers.size()) {
            return false;
        }
        final Iterator<? extends ElementMatcher<? super T>> iterator = this.matchers.iterator();
        for (final T value : target) {
            if (!iterator.hasNext() || !((ElementMatcher)iterator.next()).matches(value)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public String toString() {
        final StringBuilder stringBuilder = new StringBuilder("containing(");
        boolean first = true;
        for (final Object value : this.matchers) {
            if (first) {
                first = false;
            }
            else {
                stringBuilder.append(", ");
            }
            stringBuilder.append(value);
        }
        return stringBuilder.append(')').toString();
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.matchers.equals(((CollectionOneToOneMatcher)o).matchers)));
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() * 31 + this.matchers.hashCode();
    }
}
