// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.cooldown;

import java.util.OptionalLong;
import java.util.concurrent.TimeUnit;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nonnull;

public interface CooldownMap<T>
{
    @Nonnull
    default <T> CooldownMap<T> create(@Nonnull final Cooldown base) {
        Objects.requireNonNull(base, "base");
        return new CooldownMapImpl<T>(base);
    }
    
    @Nonnull
    Cooldown getBase();
    
    @Nonnull
    Cooldown get(@Nonnull final T p0);
    
    void put(@Nonnull final T p0, @Nonnull final Cooldown p1);
    
    @Nonnull
    Map<T, Cooldown> getAll();
    
    default boolean test(@Nonnull final T key) {
        return this.get(key).test();
    }
    
    default boolean testSilently(@Nonnull final T key) {
        return this.get(key).testSilently();
    }
    
    default long elapsed(@Nonnull final T key) {
        return this.get(key).elapsed();
    }
    
    default void reset(@Nonnull final T key) {
        this.get(key).reset();
    }
    
    default long remainingMillis(@Nonnull final T key) {
        return this.get(key).remainingMillis();
    }
    
    default long remainingTime(@Nonnull final T key, @Nonnull final TimeUnit unit) {
        return this.get(key).remainingTime(unit);
    }
    
    @Nonnull
    default OptionalLong getLastTested(@Nonnull final T key) {
        return this.get(key).getLastTested();
    }
    
    default void setLastTested(@Nonnull final T key, final long time) {
        this.get(key).setLastTested(time);
    }
}
