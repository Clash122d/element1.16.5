// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.cooldown;

import java.util.OptionalLong;
import java.util.concurrent.TimeUnit;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import javax.annotation.Nonnull;

public interface ComposedCooldownMap<I, O>
{
    @Nonnull
    default <I, O> ComposedCooldownMap<I, O> create(@Nonnull final Cooldown base, @Nonnull final Function<I, O> composeFunction) {
        Objects.requireNonNull(base, "base");
        Objects.requireNonNull(composeFunction, "composeFunction");
        return new ComposedCooldownMapImpl<I, O>(base, composeFunction);
    }
    
    @Nonnull
    Cooldown getBase();
    
    @Nonnull
    Cooldown get(@Nonnull final I p0);
    
    void put(@Nonnull final O p0, @Nonnull final Cooldown p1);
    
    @Nonnull
    Map<O, Cooldown> getAll();
    
    default boolean test(@Nonnull final I key) {
        return this.get(key).test();
    }
    
    default boolean testSilently(@Nonnull final I key) {
        return this.get(key).testSilently();
    }
    
    default long elapsed(@Nonnull final I key) {
        return this.get(key).elapsed();
    }
    
    default void reset(@Nonnull final I key) {
        this.get(key).reset();
    }
    
    default long remainingMillis(@Nonnull final I key) {
        return this.get(key).remainingMillis();
    }
    
    default long remainingTime(@Nonnull final I key, @Nonnull final TimeUnit unit) {
        return this.get(key).remainingTime(unit);
    }
    
    @Nonnull
    default OptionalLong getLastTested(@Nonnull final I key) {
        return this.get(key).getLastTested();
    }
    
    default void setLastTested(@Nonnull final I key, final long time) {
        this.get(key).setLastTested(time);
    }
}
