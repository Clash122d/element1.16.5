// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util.function;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.Function;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.NonNull;

public class Tuple6<T1, T2, T3, T4, T5, T6> extends Tuple5<T1, T2, T3, T4, T5>
{
    private static final long serialVersionUID = 770306356087176830L;
    @NonNull
    final T6 t6;
    
    Tuple6(final T1 t1, final T2 t2, final T3 t3, final T4 t4, final T5 t5, final T6 t6) {
        super(t1, t2, t3, t4, t5);
        this.t6 = Objects.requireNonNull(t6, "t6");
    }
    
    public T6 getT6() {
        return this.t6;
    }
    
    @Override
    public <R> Tuple6<R, T2, T3, T4, T5, T6> mapT1(final Function<T1, R> mapper) {
        return new Tuple6<R, T2, T3, T4, T5, T6>(mapper.apply((T1)this.t1), (T2)this.t2, (T3)this.t3, (T4)this.t4, (T5)this.t5, this.t6);
    }
    
    @Override
    public <R> Tuple6<T1, R, T3, T4, T5, T6> mapT2(final Function<T2, R> mapper) {
        return new Tuple6<T1, R, T3, T4, T5, T6>((T1)this.t1, mapper.apply((T2)this.t2), (T3)this.t3, (T4)this.t4, (T5)this.t5, this.t6);
    }
    
    @Override
    public <R> Tuple6<T1, T2, R, T4, T5, T6> mapT3(final Function<T3, R> mapper) {
        return new Tuple6<T1, T2, R, T4, T5, T6>((T1)this.t1, (T2)this.t2, mapper.apply((T3)this.t3), (T4)this.t4, (T5)this.t5, this.t6);
    }
    
    @Override
    public <R> Tuple6<T1, T2, T3, R, T5, T6> mapT4(final Function<T4, R> mapper) {
        return new Tuple6<T1, T2, T3, R, T5, T6>((T1)this.t1, (T2)this.t2, (T3)this.t3, mapper.apply((T4)this.t4), (T5)this.t5, this.t6);
    }
    
    @Override
    public <R> Tuple6<T1, T2, T3, T4, R, T6> mapT5(final Function<T5, R> mapper) {
        return new Tuple6<T1, T2, T3, T4, R, T6>((T1)this.t1, (T2)this.t2, (T3)this.t3, (T4)this.t4, mapper.apply((T5)this.t5), this.t6);
    }
    
    public <R> Tuple6<T1, T2, T3, T4, T5, R> mapT6(final Function<T6, R> mapper) {
        return new Tuple6<T1, T2, T3, T4, T5, R>((T1)this.t1, (T2)this.t2, (T3)this.t3, (T4)this.t4, (T5)this.t5, mapper.apply(this.t6));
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
            case 4: {
                return this.t5;
            }
            case 5: {
                return this.t6;
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public Object[] toArray() {
        return new Object[] { this.t1, this.t2, this.t3, this.t4, this.t5, this.t6 };
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Tuple6)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final Tuple6 tuple6 = (Tuple6)o;
        return this.t6.equals(tuple6.t6);
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + this.t6.hashCode();
        return result;
    }
    
    @Override
    public int size() {
        return 6;
    }
}
