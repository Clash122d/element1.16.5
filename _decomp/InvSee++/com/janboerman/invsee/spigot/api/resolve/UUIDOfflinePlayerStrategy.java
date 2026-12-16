// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.resolve;

import java.util.function.Function;
import org.bukkit.OfflinePlayer;
import java.util.UUID;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.Objects;
import org.bukkit.Server;

@Deprecated
public class UUIDOfflinePlayerStrategy implements UUIDResolveStrategy
{
    private final Server server;
    
    public UUIDOfflinePlayerStrategy(final Server server) {
        this.server = Objects.requireNonNull(server);
    }
    
    @Override
    public CompletableFuture<Optional<UUID>> resolveUniqueId(final String userName) {
        return CompletableFuture.completedFuture(Optional.of(this.server.getOfflinePlayer(userName)).map((Function<? super OfflinePlayer, ? extends UUID>)OfflinePlayer::getUniqueId));
    }
}
