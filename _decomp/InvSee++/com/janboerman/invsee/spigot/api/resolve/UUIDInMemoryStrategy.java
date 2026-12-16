// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.resolve;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.Objects;
import java.util.UUID;
import java.util.Map;

public class UUIDInMemoryStrategy implements UUIDResolveStrategy
{
    private final Map<String, UUID> cache;
    
    public UUIDInMemoryStrategy(final Map<String, UUID> cache) {
        this.cache = Objects.requireNonNull(cache);
    }
    
    @Override
    public CompletableFuture<Optional<UUID>> resolveUniqueId(final String userName) {
        return CompletableFuture.completedFuture(Optional.ofNullable(this.cache.get(userName)));
    }
}
