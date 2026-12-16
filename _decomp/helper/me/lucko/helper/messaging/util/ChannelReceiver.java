// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.messaging.util;

import java.util.OptionalLong;
import java.util.Optional;
import javax.annotation.Nonnull;
import java.util.concurrent.TimeUnit;

public final class ChannelReceiver<T>
{
    private T value;
    private long timestamp;
    private final long expiryMillis;
    
    public ChannelReceiver(final long expiryDuration, @Nonnull final TimeUnit unit) {
        this.timestamp = 0L;
        this.expiryMillis = unit.toMillis(expiryDuration);
    }
    
    public void set(final T value) {
        this.value = value;
        this.timestamp = System.currentTimeMillis();
    }
    
    public Optional<T> getLastKnownValue() {
        return Optional.ofNullable(this.value);
    }
    
    public Optional<T> getValue() {
        final long now = System.currentTimeMillis();
        final long diff = now - this.timestamp;
        if (diff > this.expiryMillis) {
            return Optional.empty();
        }
        return this.getLastKnownValue();
    }
    
    public OptionalLong getLastReceivedTimestamp() {
        return (this.timestamp == 0L) ? OptionalLong.empty() : OptionalLong.of(this.timestamp);
    }
    
    @Override
    public String toString() {
        return "ChannelReceiver{value=" + this.value + ", timestamp=" + this.timestamp + ", expiryMillis=" + this.expiryMillis + '}';
    }
}
