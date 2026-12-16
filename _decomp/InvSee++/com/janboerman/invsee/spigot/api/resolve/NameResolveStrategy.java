// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.resolve;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.UUID;

public interface NameResolveStrategy
{
    CompletableFuture<Optional<String>> resolveUserName(final UUID uniqueId);
}
