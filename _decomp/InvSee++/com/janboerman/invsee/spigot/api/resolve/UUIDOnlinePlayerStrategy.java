// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.resolve;

import org.bukkit.entity.Player;
import java.util.UUID;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.Objects;
import java.util.concurrent.Executor;
import org.bukkit.Server;

public class UUIDOnlinePlayerStrategy implements UUIDResolveStrategy
{
    private final Server server;
    private final Executor syncExecutor;
    
    public UUIDOnlinePlayerStrategy(final Server server, final Executor syncExecutor) {
        this.server = Objects.requireNonNull(server);
        this.syncExecutor = Objects.requireNonNull(syncExecutor);
    }
    
    @Override
    public CompletableFuture<Optional<UUID>> resolveUniqueId(final String userName) {
        return CompletableFuture.supplyAsync(() -> {
            final Player player = this.server.getPlayerExact(userName);
            if (player == null) {
                return Optional.empty();
            }
            else {
                return (Optional<Object>)Optional.of(player.getUniqueId());
            }
        }, this.syncExecutor);
    }
}
