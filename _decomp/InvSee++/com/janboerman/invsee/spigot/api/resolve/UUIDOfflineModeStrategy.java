// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.resolve;

import java.nio.charset.StandardCharsets;
import java.util.UUID;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class UUIDOfflineModeStrategy implements UUIDResolveStrategy
{
    @Override
    public CompletableFuture<Optional<UUID>> resolveUniqueId(final String userName) {
        return CompletableFuture.completedFuture(Optional.of(UUID.nameUUIDFromBytes(("OfflinePlayer:" + userName).getBytes(StandardCharsets.UTF_8))));
    }
}
