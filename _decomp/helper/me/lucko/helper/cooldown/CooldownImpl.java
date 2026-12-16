// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.cooldown;

import javax.annotation.Nonnull;
import me.lucko.helper.gson.JsonBuilder;
import com.google.gson.JsonElement;
import java.util.OptionalLong;
import java.util.concurrent.TimeUnit;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
class CooldownImpl implements Cooldown
{
    private long lastTested;
    private final long timeout;
    
    CooldownImpl(final long amount, final TimeUnit unit) {
        this.timeout = unit.toMillis(amount);
        this.lastTested = 0L;
    }
    
    @Override
    public OptionalLong getLastTested() {
        return (this.lastTested == 0L) ? OptionalLong.empty() : OptionalLong.of(this.lastTested);
    }
    
    @Override
    public void setLastTested(final long time) {
        if (time <= 0L) {
            this.lastTested = 0L;
        }
        else {
            this.lastTested = time;
        }
    }
    
    @Override
    public long getTimeout() {
        return this.timeout;
    }
    
    @Override
    public CooldownImpl copy() {
        return new CooldownImpl(this.timeout, TimeUnit.MILLISECONDS);
    }
    
    @Nonnull
    @Override
    public JsonElement serialize() {
        return (JsonElement)JsonBuilder.object().add("lastTested", this.lastTested).add("timeout", this.timeout).build();
    }
}
