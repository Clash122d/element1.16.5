// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple;

import java.util.Objects;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public class Quartet<U, V, W, X> implements Tuple
{
    private final U first;
    private final V second;
    private final W third;
    private final X fourth;
    
    protected Quartet(final U first, final V second, final W third, final X fourth) {
        this.first = first;
        this.second = second;
        this.third = third;
        this.fourth = fourth;
    }
    
    public static <U, V, W, X> Quartet<U, V, W, X> of(final U first, final V second, final W third, final X fourth) {
        return new Quartet<U, V, W, X>(first, second, third, fourth);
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
    
    public final X fourth() {
        return this.fourth;
    }
    
    @Override
    public final boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Quartet<?, ?, ?, ?> quartet = (Quartet<?, ?, ?, ?>)o;
        return Objects.equals(this.first(), quartet.first()) && Objects.equals(this.second(), quartet.second()) && Objects.equals(this.third(), quartet.third()) && Objects.equals(this.fourth(), quartet.fourth());
    }
    
    @Override
    public final int hashCode() {
        return Objects.hash(this.first(), this.second(), this.third(), this.fourth());
    }
    
    @Override
    public final String toString() {
        return String.format("(%s, %s, %s, %s)", this.first, this.second, this.third, this.fourth);
    }
    
    @Override
    public final int size() {
        return 4;
    }
    
    @Override
    public final Object[] toArray() {
        final Object[] array = { this.first, this.second, this.third, this.fourth };
        return array;
    }
}
