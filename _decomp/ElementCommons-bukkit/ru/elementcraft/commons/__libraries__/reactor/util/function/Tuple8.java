// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util.function;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.Function;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.NonNull;

public class Tuple8<T1, T2, T3, T4, T5, T6, T7, T8> extends Tuple7<T1, T2, T3, T4, T5, T6, T7>
{
    private static final long serialVersionUID = -8746796646535446242L;
    @NonNull
    final T8 t8;
    
    Tuple8(final T1 t1, final T2 t2, final T3 t3, final T4 t4, final T5 t5, final T6 t6, final T7 t7, final T8 t8) {
        super(t1, t2, t3, t4, t5, t6, t7);
        this.t8 = Objects.requireNonNull(t8, "t8");
    }
    
    public T8 getT8() {
        return this.t8;
    }
    
    @Override
    public <R> Tuple8<R, T2, T3, T4, T5, T6, T7, T8> mapT1(final Function<T1, R> mapper) {
        return new Tuple8<R, T2, T3, T4, T5, T6, T7, T8>(mapper.apply((T1)this.t1), (T2)this.t2, (T3)this.t3, (T4)this.t4, (T5)this.t5, (T6)this.t6, (T7)this.t7, this.t8);
    }
    
    @Override
    public <R> Tuple8<T1, R, T3, T4, T5, T6, T7, T8> mapT2(final Function<T2, R> mapper) {
        return new Tuple8<T1, R, T3, T4, T5, T6, T7, T8>((T1)this.t1, mapper.apply((T2)this.t2), (T3)this.t3, (T4)this.t4, (T5)this.t5, (T6)this.t6, (T7)this.t7, this.t8);
    }
    
    @Override
    public <R> Tuple8<T1, T2, R, T4, T5, T6, T7, T8> mapT3(final Function<T3, R> mapper) {
        return new Tuple8<T1, T2, R, T4, T5, T6, T7, T8>((T1)this.t1, (T2)this.t2, mapper.apply((T3)this.t3), (T4)this.t4, (T5)this.t5, (T6)this.t6, (T7)this.t7, this.t8);
    }
    
    @Override
    public <R> Tuple8<T1, T2, T3, R, T5, T6, T7, T8> mapT4(final Function<T4, R> mapper) {
        return new Tuple8<T1, T2, T3, R, T5, T6, T7, T8>((T1)this.t1, (T2)this.t2, (T3)this.t3, mapper.apply((T4)this.t4), (T5)this.t5, (T6)this.t6, (T7)this.t7, this.t8);
    }
    
    @Override
    public <R> Tuple8<T1, T2, T3, T4, R, T6, T7, T8> mapT5(final Function<T5, R> mapper) {
        return new Tuple8<T1, T2, T3, T4, R, T6, T7, T8>((T1)this.t1, (T2)this.t2, (T3)this.t3, (T4)this.t4, mapper.apply((T5)this.t5), (T6)this.t6, (T7)this.t7, this.t8);
    }
    
    @Override
    public <R> Tuple8<T1, T2, T3, T4, T5, R, T7, T8> mapT6(final Function<T6, R> mapper) {
        return new Tuple8<T1, T2, T3, T4, T5, R, T7, T8>((T1)this.t1, (T2)this.t2, (T3)this.t3, (T4)this.t4, (T5)this.t5, mapper.apply((T6)this.t6), (T7)this.t7, this.t8);
    }
    
    @Override
    public <R> Tuple8<T1, T2, T3, T4, T5, T6, R, T8> mapT7(final Function<T7, R> mapper) {
        return new Tuple8<T1, T2, T3, T4, T5, T6, R, T8>((T1)this.t1, (T2)this.t2, (T3)this.t3, (T4)this.t4, (T5)this.t5, (T6)this.t6, mapper.apply((T7)this.t7), this.t8);
    }
    
    public <R> Tuple8<T1, T2, T3, T4, T5, T6, T7, R> mapT8(final Function<T8, R> mapper) {
        return new Tuple8<T1, T2, T3, T4, T5, T6, T7, R>((T1)this.t1, (T2)this.t2, (T3)this.t3, (T4)this.t4, (T5)this.t5, (T6)this.t6, (T7)this.t7, mapper.apply(this.t8));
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
            case 6: {
                return this.t7;
            }
            case 7: {
                return this.t8;
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public Object[] toArray() {
        return new Object[] { this.t1, this.t2, this.t3, this.t4, this.t5, this.t6, this.t7, this.t8 };
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Tuple8)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final Tuple8 tuple8 = (Tuple8)o;
        return this.t8.equals(tuple8.t8);
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + this.t8.hashCode();
        return result;
    }
    
    @Override
    public int size() {
        return 8;
    }
}
