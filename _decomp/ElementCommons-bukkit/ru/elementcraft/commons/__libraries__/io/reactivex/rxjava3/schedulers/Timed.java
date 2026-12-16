// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.schedulers;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import java.util.concurrent.TimeUnit;

public final class Timed<T>
{
    final T value;
    final long time;
    final TimeUnit unit;
    
    public Timed(@NonNull final T value, final long time, @NonNull final TimeUnit unit) {
        this.value = Objects.requireNonNull(value, "value is null");
        this.time = time;
        this.unit = Objects.requireNonNull(unit, "unit is null");
    }
    
    @NonNull
    public T value() {
        return this.value;
    }
    
    @NonNull
    public TimeUnit unit() {
        return this.unit;
    }
    
    public long time() {
        return this.time;
    }
    
    public long time(@NonNull final TimeUnit unit) {
        return unit.convert(this.time, this.unit);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other instanceof Timed) {
            final Timed<?> o = (Timed<?>)other;
            return Objects.equals(this.value, o.value) && this.time == o.time && Objects.equals(this.unit, o.unit);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int h = this.value.hashCode();
        h = h * 31 + (int)(this.time >>> 31 ^ this.time);
        h = h * 31 + this.unit.hashCode();
        return h;
    }
    
    @Override
    public String toString() {
        return "Timed[time=" + this.time + ", unit=" + this.unit + ", value=" + this.value + "]";
    }
}
