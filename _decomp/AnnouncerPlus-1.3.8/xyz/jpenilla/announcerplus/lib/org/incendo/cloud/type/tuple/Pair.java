// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple;

import java.util.Objects;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public class Pair<U, V> implements Tuple
{
    private final U first;
    private final V second;
    
    protected Pair(final U first, final V second) {
        this.first = first;
        this.second = second;
    }
    
    public static <U, V> Pair<U, V> of(final U first, final V second) {
        return new Pair<U, V>(first, second);
    }
    
    public final U first() {
        return this.first;
    }
    
    public final V second() {
        return this.second;
    }
    
    @Override
    public final boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Pair<?, ?> pair = (Pair<?, ?>)o;
        return Objects.equals(this.first(), pair.first()) && Objects.equals(this.second(), pair.second());
    }
    
    @Override
    public final int hashCode() {
        return Objects.hash(this.first(), this.second());
    }
    
    @Override
    public final String toString() {
        return String.format("(%s, %s)", this.first, this.second);
    }
    
    @Override
    public final int size() {
        return 2;
    }
    
    @Override
    public final Object[] toArray() {
        final Object[] array = { this.first, this.second };
        return array;
    }
}
