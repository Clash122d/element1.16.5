// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.resolve;

import java.util.logging.Level;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.UUID;
import java.util.Objects;
import com.janboerman.invsee.mojangapi.ElectroidAPI;
import org.bukkit.plugin.Plugin;

public class NameElectroidAPIStrategy implements NameResolveStrategy
{
    private final Plugin plugin;
    private final ElectroidAPI electroidApi;
    
    public NameElectroidAPIStrategy(final Plugin plugin, final ElectroidAPI electroidApi) {
        this.plugin = Objects.requireNonNull(plugin);
        this.electroidApi = Objects.requireNonNull(electroidApi);
    }
    
    @Override
    public CompletableFuture<Optional<String>> resolveUserName(final UUID uniqueId) {
        return this.electroidApi.lookupUserName(uniqueId).handle((success, error) -> {
            if (error == null) {
                return success;
            }
            else {
                this.plugin.getLogger().log(Level.WARNING, "Could not request profile for uuid " + uniqueId + " from Electroid's Mojang API", error);
                return Optional.empty();
            }
        });
    }
}
