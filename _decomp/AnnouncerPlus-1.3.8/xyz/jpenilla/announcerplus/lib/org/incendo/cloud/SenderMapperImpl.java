// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud;

import java.util.Objects;
import java.util.function.Function;

final class SenderMapperImpl<A, B> implements SenderMapper<A, B>
{
    static final SenderMapper<?, ?> IDENTITY;
    private final Function<A, B> map;
    private final Function<B, A> reverse;
    
    SenderMapperImpl(final Function<A, B> map, final Function<B, A> reverse) {
        this.map = Objects.requireNonNull(map, "map function");
        this.reverse = Objects.requireNonNull(reverse, "reverse function");
    }
    
    @Override
    public B map(final A base) {
        return this.map.apply(base);
    }
    
    @Override
    public A reverse(final B mapped) {
        return this.reverse.apply(mapped);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SenderMapperImpl<?, ?> that = (SenderMapperImpl<?, ?>)o;
        return Objects.equals(this.map, that.map) && Objects.equals(this.reverse, that.reverse);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.map, this.reverse);
    }
    
    @Override
    public String toString() {
        return "SenderMapperImpl{map=" + this.map + ", reverse=" + this.reverse + '}';
    }
    
    static {
        IDENTITY = new SenderMapperImpl<Object, Object>(Function.identity(), Function.identity());
    }
}
