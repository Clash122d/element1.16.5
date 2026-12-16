// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util.function;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.Function;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.NonNull;

public class Tuple7<T1, T2, T3, T4, T5, T6, T7> extends Tuple6<T1, T2, T3, T4, T5, T6>
{
    private static final long serialVersionUID = -8002391247456579281L;
    @NonNull
    final T7 t7;
    
    Tuple7(final T1 t1, final T2 t2, final T3 t3, final T4 t4, final T5 t5, final T6 t6, final T7 t7) {
        super(t1, t2, t3, t4, t5, t6);
        this.t7 = Objects.requireNonNull(t7, "t7");
    }
    
    public T7 getT7() {
        return this.t7;
    }
    
    @Override
    public <R> Tuple7<R, T2, T3, T4, T5, T6, T7> mapT1(final Function<T1, R> mapper) {
        return new Tuple7<R, T2, T3, T4, T5, T6, T7>(mapper.apply((T1)this.t1), (T2)this.t2, (T3)this.t3, (T4)this.t4, (T5)this.t5, (T6)this.t6, this.t7);
    }
    
    @Override
    public <R> Tuple7<T1, R, T3, T4, T5, T6, T7> mapT2(final Function<T2, R> mapper) {
        return new Tuple7<T1, R, T3, T4, T5, T6, T7>((T1)this.t1, mapper.apply((T2)this.t2), (T3)this.t3, (T4)this.t4, (T5)this.t5, (T6)this.t6, this.t7);
    }
    
    @Override
    public <R> Tuple7<T1, T2, R, T4, T5, T6, T7> mapT3(final Function<T3, R> mapper) {
        return new Tuple7<T1, T2, R, T4, T5, T6, T7>((T1)this.t1, (T2)this.t2, mapper.apply((T3)this.t3), (T4)this.t4, (T5)this.t5, (T6)this.t6, this.t7);
    }
    
    @Override
    public <R> Tuple7<T1, T2, T3, R, T5, T6, T7> mapT4(final Function<T4, R> mapper) {
        return new Tuple7<T1, T2, T3, R, T5, T6, T7>((T1)this.t1, (T2)this.t2, (T3)this.t3, mapper.apply((T4)this.t4), (T5)this.t5, (T6)this.t6, this.t7);
    }
    
    @Override
    public <R> Tuple7<T1, T2, T3, T4, R, T6, T7> mapT5(final Function<T5, R> mapper) {
        return new Tuple7<T1, T2, T3, T4, R, T6, T7>((T1)this.t1, (T2)this.t2, (T3)this.t3, (T4)this.t4, mapper.apply((T5)this.t5), (T6)this.t6, this.t7);
    }
    
    @Override
    public <R> Tuple7<T1, T2, T3, T4, T5, R, T7> mapT6(final Function<T6, R> mapper) {
        return new Tuple7<T1, T2, T3, T4, T5, R, T7>((T1)this.t1, (T2)this.t2, (T3)this.t3, (T4)this.t4, (T5)this.t5, mapper.apply((T6)this.t6), this.t7);
    }
    
    public <R> Tuple7<T1, T2, T3, T4, T5, T6, R> mapT7(final Function<T7, R> mapper) {
        return new Tuple7<T1, T2, T3, T4, T5, T6, R>((T1)this.t1, (T2)this.t2, (T3)this.t3, (T4)this.t4, (T5)this.t5, (T6)this.t6, mapper.apply(this.t7));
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
            default: {
                return null;
            }
        }
    }
    
    @Override
    public Object[] toArray() {
        return new Object[] { this.t1, this.t2, this.t3, this.t4, this.t5, this.t6, this.t7 };
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Tuple7)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final Tuple7 tuple7 = (Tuple7)o;
        return this.t7.equals(tuple7.t7);
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + this.t7.hashCode();
        return result;
    }
    
    @Override
    public int size() {
        return 7;
    }
}
