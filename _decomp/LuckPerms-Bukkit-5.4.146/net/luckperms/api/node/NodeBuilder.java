// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.node;

import net.luckperms.api.node.metadata.NodeMetadataKey;
import net.luckperms.api.context.ContextSet;
import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.time.temporal.TemporalAmount;
import java.time.temporal.TemporalAccessor;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface NodeBuilder<N extends ScopedNode<N, B>, B extends NodeBuilder<N, B>>
{
    B value(final boolean p0);
    
    B negated(final boolean p0);
    
    B expiry(final long p0);
    
    B expiry(final TemporalAccessor p0);
    
    B expiry(final TemporalAmount p0);
    
    default B expiry(final long duration, final TimeUnit unit) {
        if (duration <= 0L) {
            throw new IllegalArgumentException("duration must be positive");
        }
        final long seconds = Objects.requireNonNull(unit, "unit").toSeconds(duration);
        return this.expiry(Duration.ofSeconds(seconds));
    }
    
    B clearExpiry();
    
    B context(final ContextSet p0);
    
    B withContext(final String p0, final String p1);
    
    B withContext(final ContextSet p0);
    
     <T> B withMetadata(final NodeMetadataKey<T> p0, final T p1);
    
    N build();
}
