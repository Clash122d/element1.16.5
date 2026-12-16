// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.resolve;

import java.util.function.Supplier;
import java.util.Objects;
import java.lang.reflect.InvocationTargetException;
import org.bukkit.OfflinePlayer;
import com.janboerman.invsee.spigot.internal.CompletedEmpty;
import java.util.UUID;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.lang.reflect.Method;
import org.bukkit.Server;
import com.janboerman.invsee.spigot.api.Scheduler;
import org.bukkit.plugin.Plugin;

public class UUIDPaperCacheStrategy implements UUIDResolveStrategy
{
    private final Plugin plugin;
    private final Scheduler scheduler;
    private final Server server;
    private final Method method;
    
    public UUIDPaperCacheStrategy(final Plugin plugin, final Scheduler scheduler) {
        this.plugin = plugin;
        this.server = plugin.getServer();
        this.scheduler = scheduler;
        Method method;
        try {
            method = this.server.getClass().getMethod("getOfflinePlayerIfCached", String.class);
        }
        catch (final NoSuchMethodException e) {
            method = null;
        }
        this.method = method;
    }
    
    @Override
    public CompletableFuture<Optional<UUID>> resolveUniqueId(final String userName) {
        if (this.method == null) {
            return CompletedEmpty.the();
        }
        final Supplier<Optional<Object>> supplier = () -> {
            try {
                final OfflinePlayer offlinePlayer = (OfflinePlayer)this.method.invoke(this.server, userName);
                if (offlinePlayer == null) {
                    return Optional.empty();
                }
                else {
                    return (Optional<Object>)Optional.of(offlinePlayer.getUniqueId());
                }
            }
            catch (final IllegalAccessException | InvocationTargetException e) {
                e.printStackTrace();
                return Optional.empty();
            }
        };
        final Scheduler scheduler = this.scheduler;
        Objects.requireNonNull(scheduler);
        return CompletableFuture.supplyAsync((Supplier<Optional<UUID>>)supplier, scheduler::executeSyncGlobal);
    }
}
