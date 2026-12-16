// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util.function;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.Function;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.NonNull;

public class Tuple4<T1, T2, T3, T4> extends Tuple3<T1, T2, T3>
{
    private static final long serialVersionUID = -4898704078143033129L;
    @NonNull
    final T4 t4;
    
    Tuple4(final T1 t1, final T2 t2, final T3 t3, final T4 t4) {
        super(t1, t2, t3);
        this.t4 = Objects.requireNonNull(t4, "t4");
    }
    
    public T4 getT4() {
        return this.t4;
    }
    
    @Override
    public <R> Tuple4<R, T2, T3, T4> mapT1(final Function<T1, R> mapper) {
        return new Tuple4<R, T2, T3, T4>(mapper.apply((T1)this.t1), (T2)this.t2, (T3)this.t3, this.t4);
    }
    
    @Override
    public <R> Tuple4<T1, R, T3, T4> mapT2(final Function<T2, R> mapper) {
        return new Tuple4<T1, R, T3, T4>((T1)this.t1, mapper.apply((T2)this.t2), (T3)this.t3, this.t4);
    }
    
    @Override
    public <R> Tuple4<T1, T2, R, T4> mapT3(final Function<T3, R> mapper) {
        return new Tuple4<T1, T2, R, T4>((T1)this.t1, (T2)this.t2, mapper.apply((T3)this.t3), this.t4);
    }
    
    public <R> Tuple4<T1, T2, T3, R> mapT4(final Function<T4, R> mapper) {
        return new Tuple4<T1, T2, T3, R>((T1)this.t1, (T2)this.t2, (T3)this.t3, mapper.apply(this.t4));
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
            case 3: {
                return this.t4;
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public Object[] toArray() {
        return new Object[] { this.t1, this.t2, this.t3, this.t4 };
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Tuple4)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final Tuple4 tuple4 = (Tuple4)o;
        return this.t4.equals(tuple4.t4);
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + this.t4.hashCode();
        return result;
    }
    
    @Override
    public int size() {
        return 4;
    }
}
