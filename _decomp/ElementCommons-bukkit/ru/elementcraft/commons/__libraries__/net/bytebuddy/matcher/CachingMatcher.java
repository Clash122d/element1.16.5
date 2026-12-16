// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher;

import java.util.Iterator;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.concurrent.ConcurrentMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance(permitSubclassEquality = true)
public class CachingMatcher<T> extends ElementMatcher.Junction.AbstractBase<T>
{
    private static final Object NULL_VALUE;
    private final ElementMatcher<? super T> matcher;
    @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
    protected final ConcurrentMap<? super T, Boolean> map;
    
    public CachingMatcher(final ElementMatcher<? super T> matcher, final ConcurrentMap<? super T, Boolean> map) {
        this.matcher = matcher;
        this.map = map;
    }
    
    public boolean matches(@MaybeNull final T target) {
        Boolean cached = this.map.get((target == null) ? CachingMatcher.NULL_VALUE : target);
        if (cached == null) {
            cached = this.onCacheMiss(target);
        }
        return cached;
    }
    
    protected boolean onCacheMiss(@MaybeNull final T target) {
        final boolean cached = this.matcher.matches(target);
        this.map.put((target == null) ? CachingMatcher.NULL_VALUE : target, cached);
        return cached;
    }
    
    @Override
    public String toString() {
        return "cached(" + this.matcher + ")";
    }
    
    static {
        NULL_VALUE = new Object();
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o instanceof CachingMatcher && this.matcher.equals(((CachingMatcher)o).matcher));
    }
    
    @Override
    public int hashCode() {
        return CachingMatcher.class.hashCode() * 31 + this.matcher.hashCode();
    }
    
    @SuppressFBWarnings(value = { "EQ_DOESNT_OVERRIDE_EQUALS" }, justification = "Equality does not consider eviction size.")
    public static class WithInlineEviction<S> extends CachingMatcher<S>
    {
        private final int evictionSize;
        
        public WithInlineEviction(final ElementMatcher<? super S> matcher, final ConcurrentMap<? super S, Boolean> map, final int evictionSize) {
            super((ElementMatcher<? super Object>)matcher, (ConcurrentMap<? super Object, Boolean>)map);
            this.evictionSize = evictionSize;
        }
        
        @Override
        protected boolean onCacheMiss(@MaybeNull final S target) {
            if (this.map.size() >= this.evictionSize) {
                final Iterator<?> iterator = this.map.entrySet().iterator();
                iterator.next();
                iterator.remove();
            }
            return super.onCacheMiss(target);
        }
    }
}
