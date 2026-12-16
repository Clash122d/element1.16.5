// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple;

import java.util.Objects;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public class Triplet<U, V, W> implements Tuple
{
    private final U first;
    private final V second;
    private final W third;
    
    protected Triplet(final U first, final V second, final W third) {
        this.first = first;
        this.second = second;
        this.third = third;
    }
    
    public static <U, V, W> Triplet<U, V, W> of(final U first, final V second, final W third) {
        return new Triplet<U, V, W>(first, second, third);
    }
    
    public final U first() {
        return this.first;
    }
    
    public final V second() {
        return this.second;
    }
    
    public final W third() {
        return this.third;
    }
    
    @Override
    public final boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Triplet<?, ?, ?> triplet = (Triplet<?, ?, ?>)o;
        return Objects.equals(this.first(), triplet.first()) && Objects.equals(this.second(), triplet.second()) && Objects.equals(this.third(), triplet.third());
    }
    
    @Override
    public final int hashCode() {
        return Objects.hash(this.first(), this.second(), this.third());
    }
    
    @Override
    public final String toString() {
        return String.format("(%s, %s, %s)", this.first, this.second, this.third);
    }
    
    @Override
    public final int size() {
        return 3;
    }
    
    @Override
    public final Object[] toArray() {
        final Object[] array = { this.first, this.second, this.third };
        return array;
    }
}
