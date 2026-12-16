// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util.function;

import java.util.Collections;
import java.util.Iterator;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.Function;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.NonNull;
import java.io.Serializable;

public class Tuple2<T1, T2> implements Iterable<Object>, Serializable
{
    private static final long serialVersionUID = -3518082018884860684L;
    @NonNull
    final T1 t1;
    @NonNull
    final T2 t2;
    
    Tuple2(final T1 t1, final T2 t2) {
        this.t1 = Objects.requireNonNull(t1, "t1");
        this.t2 = Objects.requireNonNull(t2, "t2");
    }
    
    public T1 getT1() {
        return this.t1;
    }
    
    public T2 getT2() {
        return this.t2;
    }
    
    public <R> Tuple2<R, T2> mapT1(final Function<T1, R> mapper) {
        return new Tuple2<R, T2>(mapper.apply(this.t1), this.t2);
    }
    
    public <R> Tuple2<T1, R> mapT2(final Function<T2, R> mapper) {
        return new Tuple2<T1, R>(this.t1, mapper.apply(this.t2));
    }
    
    @Nullable
    public Object get(final int index) {
        switch (index) {
            case 0: {
                return this.t1;
            }
            case 1: {
                return this.t2;
            }
            default: {
                return null;
            }
        }
    }
    
    public List<Object> toList() {
        return Arrays.asList(this.toArray());
    }
    
    public Object[] toArray() {
        return new Object[] { this.t1, this.t2 };
    }
    
    @Override
    public Iterator<Object> iterator() {
        return Collections.unmodifiableList((List<?>)this.toList()).iterator();
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Tuple2<?, ?> tuple2 = (Tuple2<?, ?>)o;
        return this.t1.equals(tuple2.t1) && this.t2.equals(tuple2.t2);
    }
    
    @Override
    public int hashCode() {
        int result = this.size();
        result = 31 * result + this.t1.hashCode();
        result = 31 * result + this.t2.hashCode();
        return result;
    }
    
    public int size() {
        return 2;
    }
    
    @Override
    public final String toString() {
        return Tuples.tupleStringRepresentation(this.toArray()).insert(0, '[').append(']').toString();
    }
}
