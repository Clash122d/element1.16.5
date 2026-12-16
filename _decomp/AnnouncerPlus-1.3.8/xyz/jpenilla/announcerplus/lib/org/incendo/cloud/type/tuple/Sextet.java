// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple;

import java.util.Objects;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public class Sextet<U, V, W, X, Y, Z> implements Tuple
{
    private final U first;
    private final V second;
    private final W third;
    private final X fourth;
    private final Y fifth;
    private final Z sixth;
    
    protected Sextet(final U first, final V second, final W third, final X fourth, final Y fifth, final Z sixth) {
        this.first = first;
        this.second = second;
        this.third = third;
        this.fourth = fourth;
        this.fifth = fifth;
        this.sixth = sixth;
    }
    
    public static <U, V, W, X, Y, Z> Sextet<U, V, W, X, Y, Z> of(final U first, final V second, final W third, final X fourth, final Y fifth, final Z sixth) {
        return new Sextet<U, V, W, X, Y, Z>(first, second, third, fourth, fifth, sixth);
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
    
    public final Z sixth() {
        return this.sixth;
    }
    
    @Override
    public final boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Sextet<?, ?, ?, ?, ?, ?> sextet = (Sextet<?, ?, ?, ?, ?, ?>)o;
        return Objects.equals(this.first(), sextet.first()) && Objects.equals(this.second(), sextet.second()) && Objects.equals(this.third(), sextet.third()) && Objects.equals(this.fourth(), sextet.fourth()) && Objects.equals(this.fifth(), sextet.fifth()) && Objects.equals(this.sixth(), sextet.sixth());
    }
    
    @Override
    public final int hashCode() {
        return Objects.hash(this.first(), this.second(), this.third(), this.fourth(), this.fifth(), this.sixth());
    }
    
    @Override
    public final String toString() {
        return String.format("(%s, %s, %s, %s, %s, %s)", this.first, this.second, this.third, this.fourth, this.fifth, this.sixth);
    }
    
    @Override
    public final int size() {
        return 6;
    }
    
    @Override
    public final Object[] toArray() {
        final Object[] array = { this.first, this.second, this.third, this.fourth, this.fifth, this.sixth };
        return array;
    }
}
