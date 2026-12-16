// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple;

import java.util.Objects;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public class Quintet<U, V, W, X, Y> implements Tuple
{
    private final U first;
    private final V second;
    private final W third;
    private final X fourth;
    private final Y fifth;
    
    protected Quintet(final U first, final V second, final W third, final X fourth, final Y fifth) {
        this.first = first;
        this.second = second;
        this.third = third;
        this.fourth = fourth;
        this.fifth = fifth;
    }
    
    public static <U, V, W, X, Y> Quintet<U, V, W, X, Y> of(final U first, final V second, final W third, final X fourth, final Y fifth) {
        return new Quintet<U, V, W, X, Y>(first, second, third, fourth, fifth);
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
    
    public final Y fifth() {
        return this.fifth;
    }
    
    @Override
    public final boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Quintet<?, ?, ?, ?, ?> quintet = (Quintet<?, ?, ?, ?, ?>)o;
        return Objects.equals(this.first(), quintet.first()) && Objects.equals(this.second(), quintet.second()) && Objects.equals(this.third(), quintet.third()) && Objects.equals(this.fourth(), quintet.fourth()) && Objects.equals(this.fifth(), quintet.fifth());
    }
    
    @Override
    public final int hashCode() {
        return Objects.hash(this.first(), this.second(), this.third(), this.fourth(), this.fifth());
    }
    
    @Override
    public final String toString() {
        return String.format("(%s, %s, %s, %s, %s)", this.first, this.second, this.third, this.fourth, this.fifth);
    }
    
    @Override
    public final int size() {
        return 5;
    }
    
    @Override
    public final Object[] toArray() {
        final Object[] array = { this.first, this.second, this.third, this.fourth, this.fifth };
        return array;
    }
}
