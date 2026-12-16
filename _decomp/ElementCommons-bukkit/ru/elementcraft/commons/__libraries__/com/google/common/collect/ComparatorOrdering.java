// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.collect;

import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtCompatible;
import java.io.Serializable;

@ElementTypesAreNonnullByDefault
@GwtCompatible(serializable = true)
final class ComparatorOrdering<T> extends Ordering<T> implements Serializable
{
    final Comparator<T> comparator;
    private static final long serialVersionUID = 0L;
    
    ComparatorOrdering(final Comparator<T> comparator) {
        this.comparator = Preconditions.checkNotNull(comparator);
    }
    
    @Override
    public int compare(@ParametricNullness final T a, @ParametricNullness final T b) {
        return this.comparator.compare(a, b);
    }
    
    @Override
    public boolean equals(@CheckForNull final Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof ComparatorOrdering) {
            final ComparatorOrdering<?> that = (ComparatorOrdering<?>)object;
            return this.comparator.equals(that.comparator);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return this.comparator.hashCode();
    }
    
    @Override
    public String toString() {
        return this.comparator.toString();
    }
}
