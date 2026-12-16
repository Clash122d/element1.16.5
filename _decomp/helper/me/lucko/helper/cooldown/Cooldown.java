// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.cooldown;

import java.util.OptionalLong;
import me.lucko.helper.time.Time;
import javax.annotation.Nonnull;
import me.lucko.helper.scheduler.Ticks;
import com.google.gson.JsonObject;
import java.util.concurrent.TimeUnit;
import com.google.common.base.Preconditions;
import com.google.gson.JsonElement;
import me.lucko.helper.gson.GsonSerializable;

public interface Cooldown extends GsonSerializable
{
    default Cooldown deserialize(final JsonElement element) {
        Preconditions.checkArgument(element.isJsonObject());
        final JsonObject object = element.getAsJsonObject();
        Preconditions.checkArgument(object.has("lastTested"));
        Preconditions.checkArgument(object.has("timeout"));
        final long lastTested = object.get("lastTested").getAsLong();
        final long timeout = object.get("timeout").getAsLong();
        final Cooldown c = of(timeout, TimeUnit.MILLISECONDS);
        c.setLastTested(lastTested);
        return c;
    }
    
    @Nonnull
    default Cooldown ofTicks(final long ticks) {
        return new CooldownImpl(Ticks.to(ticks, TimeUnit.MILLISECONDS), TimeUnit.MILLISECONDS);
    }
    
    @Nonnull
    default Cooldown of(final long amount, @Nonnull final TimeUnit unit) {
        return new CooldownImpl(amount, unit);
    }
    
    default boolean test() {
        if (!this.testSilently()) {
            return false;
        }
        this.reset();
        return true;
    }
    
    default boolean testSilently() {
        return this.elapsed() > this.getTimeout();
    }
    
    default long elapsed() {
        return Time.nowMillis() - this.getLastTested().orElse(0L);
    }
    
    default void reset() {
        this.setLastTested(Time.nowMillis());
    }
    
    default long remainingMillis() {
        final long diff = this.elapsed();
        return (diff > this.getTimeout()) ? 0L : (this.getTimeout() - diff);
    }
    
    default long remainingTime(final TimeUnit unit) {
        return Math.max(0L, unit.convert(this.remainingMillis(), TimeUnit.MILLISECONDS));
    }
    
    @Nonnull
    OptionalLong getLastTested();
    
    void setLastTested(final long p0);
    
    long getTimeout();
    
    @Nonnull
    Cooldown copy();
}
