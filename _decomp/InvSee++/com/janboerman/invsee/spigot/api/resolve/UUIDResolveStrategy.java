// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.resolve;

import java.util.UUID;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public interface UUIDResolveStrategy
{
    CompletableFuture<Optional<UUID>> resolveUniqueId(final String userName);
}
