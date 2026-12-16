// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.resolve;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.Objects;
import java.util.UUID;
import java.util.Map;

public class NameInMemoryStrategy implements NameResolveStrategy
{
    private final Map<UUID, String> cache;
    
    public NameInMemoryStrategy(final Map<UUID, String> cache) {
        this.cache = Objects.requireNonNull(cache);
    }
    
    @Override
    public CompletableFuture<Optional<String>> resolveUserName(final UUID uniqueId) {
        return CompletableFuture.completedFuture(Optional.ofNullable(this.cache.get(uniqueId)));
    }
}
