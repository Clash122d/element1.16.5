// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.node;

import java.util.Optional;
import net.luckperms.api.node.metadata.NodeMetadataKey;
import net.luckperms.api.context.ImmutableContextSet;
import java.time.Duration;
import java.time.Instant;
import java.util.Collection;
import net.luckperms.api.LuckPermsProvider;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface Node
{
    default NodeBuilder<?, ?> builder(final String key) {
        return LuckPermsProvider.get().getNodeBuilderRegistry().forKey(key);
    }
    
    NodeType<?> getType();
    
    String getKey();
    
    boolean getValue();
    
    default boolean isNegated() {
        return !this.getValue();
    }
    
    Collection<String> resolveShorthand();
    
    boolean hasExpiry();
    
    Instant getExpiry();
    
    boolean hasExpired();
    
    Duration getExpiryDuration();
    
    ImmutableContextSet getContexts();
    
     <T> Optional<T> getMetadata(final NodeMetadataKey<T> p0);
    
    default <T> T metadata(final NodeMetadataKey<T> key) throws IllegalStateException {
        return this.getMetadata(key).orElseThrow(() -> {
            new IllegalStateException("Node '" + this.getKey() + "' does not have '" + key.name() + "' attached.");
            return;
        });
    }
    
    boolean equals(final Object p0);
    
    boolean equals(final Node p0, final NodeEqualityPredicate p1);
    
    NodeBuilder<?, ?> toBuilder();
}
