// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.resolve;

import java.util.logging.Level;
import java.util.UUID;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.Objects;
import com.janboerman.invsee.mojangapi.MojangAPI;
import org.bukkit.plugin.Plugin;

public class UUIDMojangAPIStrategy implements UUIDResolveStrategy
{
    private final Plugin plugin;
    private final MojangAPI mojangApi;
    
    public UUIDMojangAPIStrategy(final Plugin plugin, final MojangAPI mojangApi) {
        this.plugin = Objects.requireNonNull(plugin);
        this.mojangApi = Objects.requireNonNull(mojangApi);
    }
    
    @Override
    public CompletableFuture<Optional<UUID>> resolveUniqueId(final String userName) {
        return this.mojangApi.lookupUniqueId(userName).handle((success, error) -> {
            if (error == null) {
                return success;
            }
            else {
                this.plugin.getLogger().log(Level.WARNING, "Could not request profile for name " + userName + " from Mojang's REST API", error);
                return Optional.empty();
            }
        });
    }
}
