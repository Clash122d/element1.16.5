// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.matcher;

import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.Iterator;
import java.util.Collection;
import com.comphenix.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class CollectionSizeMatcher<T extends Iterable<?>> extends ElementMatcher.Junction.ForNonNullValues<T>
{
    private final int size;
    
    public CollectionSizeMatcher(final int size) {
        this.size = size;
    }
    
    @SuppressFBWarnings(value = { "DLS_DEAD_LOCAL_STORE" }, justification = "Iteration required to count size of an iterable.")
    @Override
    protected boolean doMatch(final T target) {
        if (target instanceof Collection) {
            return ((Collection)target).size() == this.size;
        }
        int size = 0;
        for (final Object ignored : target) {
            ++size;
        }
        return size == this.size;
    }
    
    @Override
    public String toString() {
        return "ofSize(" + this.size + ')';
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.size == ((CollectionSizeMatcher)o).size));
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() * 31 + this.size;
    }
}
