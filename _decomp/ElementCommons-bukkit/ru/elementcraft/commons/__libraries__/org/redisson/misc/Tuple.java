// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.misc;

import java.util.Objects;

public final class Tuple<T1, T2>
{
    private final T1 t1;
    private final T2 t2;
    
    public Tuple(final T1 t1, final T2 t2) {
        this.t1 = t1;
        this.t2 = t2;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Tuple<?, ?> tuple = (Tuple<?, ?>)o;
        return Objects.equals(this.t1, tuple.t1) && Objects.equals(this.t2, tuple.t2);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.t1, this.t2);
    }
    
    public T1 getT1() {
        return this.t1;
    }
    
    public T2 getT2() {
        return this.t2;
    }
}
