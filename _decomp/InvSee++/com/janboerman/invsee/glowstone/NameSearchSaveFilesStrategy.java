// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.glowstone;

import net.glowstone.util.nbt.CompoundTag;
import java.util.function.Supplier;
import java.util.Objects;
import java.io.IOException;
import com.janboerman.invsee.utils.Rethrow;
import java.io.File;
import com.janboerman.invsee.spigot.internal.CompletedEmpty;
import net.glowstone.io.nbt.NbtPlayerDataService;
import net.glowstone.GlowServer;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.UUID;
import com.janboerman.invsee.spigot.api.Scheduler;
import org.bukkit.plugin.Plugin;
import com.janboerman.invsee.spigot.api.resolve.NameResolveStrategy;

public class NameSearchSaveFilesStrategy implements NameResolveStrategy
{
    private final Plugin plugin;
    private final Scheduler scheduler;
    
    public NameSearchSaveFilesStrategy(final Plugin plugin, final Scheduler scheduler) {
        this.plugin = plugin;
        this.scheduler = scheduler;
    }
    
    @Override
    public CompletableFuture<Optional<String>> resolveUserName(final UUID uniqueId) {
        final GlowServer server = (GlowServer)this.plugin.getServer();
        final NbtPlayerDataService playerDataService = (NbtPlayerDataService)server.getPlayerDataService();
        final File playerDirectory = GlowstoneHacks.getPlayerDir(playerDataService);
        if (!playerDirectory.exists() || !playerDirectory.isDirectory()) {
            return CompletedEmpty.the();
        }
        final File playerFile = new File(playerDirectory, uniqueId.toString() + ".dat");
        if (!playerFile.exists() || playerFile.isDirectory()) {
            return CompletedEmpty.the();
        }
        final Supplier<Optional<String>> supplier = () -> {
            try {
                final CompoundTag compound = GlowstoneHacks.readCompressed(playerFile);
                if (compound.isCompound("bukkit")) {
                    final CompoundTag bukkit = compound.getCompound("bukkit");
                    if (bukkit.isString("lastKnownName")) {
                        return Optional.of(bukkit.getString("lastKnownName"));
                    }
                }
                return Optional.empty();
            }
            catch (final IOException e) {
                return (Optional<String>)Rethrow.unchecked(e);
            }
        };
        final Scheduler scheduler = this.scheduler;
        Objects.requireNonNull(scheduler);
        return CompletableFuture.supplyAsync(supplier, scheduler::executeAsync);
    }
}
