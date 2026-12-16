// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util.function;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.Function;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.NonNull;

public class Tuple3<T1, T2, T3> extends Tuple2<T1, T2>
{
    private static final long serialVersionUID = -4430274211524723033L;
    @NonNull
    final T3 t3;
    
    Tuple3(final T1 t1, final T2 t2, final T3 t3) {
        super(t1, t2);
        this.t3 = Objects.requireNonNull(t3, "t3");
    }
    
    public T3 getT3() {
        return this.t3;
    }
    
    @Override
    public <R> Tuple3<R, T2, T3> mapT1(final Function<T1, R> mapper) {
        return new Tuple3<R, T2, T3>(mapper.apply((T1)this.t1), (T2)this.t2, this.t3);
    }
    
    @Override
    public <R> Tuple3<T1, R, T3> mapT2(final Function<T2, R> mapper) {
        return new Tuple3<T1, R, T3>((T1)this.t1, mapper.apply((T2)this.t2), this.t3);
    }
    
    public <R> Tuple3<T1, T2, R> mapT3(final Function<T3, R> mapper) {
        return new Tuple3<T1, T2, R>((T1)this.t1, (T2)this.t2, mapper.apply(this.t3));
    }
    
    @Nullable
    @Override
    public Object get(final int index) {
        switch (index) {
            case 0: {
                return this.t1;
            }
            case 1: {
                return this.t2;
            }
            case 2: {
                return this.t3;
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public Object[] toArray() {
        return new Object[] { this.t1, this.t2, this.t3 };
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Tuple3)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final Tuple3 tuple3 = (Tuple3)o;
        return this.t3.equals(tuple3.t3);
    }
    
    @Override
    public int size() {
        return 3;
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + this.t3.hashCode();
        return result;
    }
}
