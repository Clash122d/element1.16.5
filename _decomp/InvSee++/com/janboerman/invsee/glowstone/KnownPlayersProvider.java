// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.glowstone;

import net.glowstone.util.nbt.CompoundTag;
import com.janboerman.invsee.utils.StringHelper;
import java.util.concurrent.Executor;
import java.util.UUID;
import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.Objects;
import com.janboerman.invsee.spigot.internal.PlayerFileHelper;
import net.glowstone.io.nbt.NbtPlayerDataService;
import net.glowstone.GlowServer;
import java.util.function.Consumer;
import com.janboerman.invsee.spigot.api.Scheduler;
import org.bukkit.plugin.Plugin;
import com.janboerman.invsee.spigot.api.OfflinePlayerProvider;

public class KnownPlayersProvider implements OfflinePlayerProvider
{
    private final Plugin plugin;
    private final Scheduler scheduler;
    
    public KnownPlayersProvider(final Plugin plugin, final Scheduler scheduler) {
        this.plugin = plugin;
        this.scheduler = scheduler;
    }
    
    @Override
    public void getAll(final Consumer<String> result) {
        final GlowServer server = (GlowServer)this.plugin.getServer();
        final NbtPlayerDataService playerDataService = (NbtPlayerDataService)server.getPlayerDataService();
        final File playerDirectory = GlowstoneHacks.getPlayerDir(playerDataService);
        if (!playerDirectory.exists() || !playerDirectory.exists()) {
            return;
        }
        final File[] playerFiles = playerDirectory.listFiles((directory, fileName) -> PlayerFileHelper.isPlayerSaveFile(fileName));
        assert playerFiles != null : "playerFiles is not a directory?";
        for (final File playerFile : playerFiles) {
            try {
                readName(result, playerFile);
            }
            catch (final IOException e1) {
                final UUID playerId = uuidFromFileName(playerFile.getName());
                Executor executor2;
                if (playerId == null) {
                    final Scheduler scheduler = this.scheduler;
                    Objects.requireNonNull(scheduler);
                    executor2 = scheduler::executeSyncGlobal;
                }
                else {
                    executor2 = (runnable -> this.scheduler.executeSyncPlayer(playerId, runnable, null));
                }
                final Executor executor = executor2;
                executor.execute(() -> {
                    try {
                        readName(result, playerFile);
                    }
                    catch (final IOException e2) {
                        e2.addSuppressed(e1);
                        this.plugin.getLogger().log(Level.WARNING, "Error reading player's save file " + playerFile.getAbsolutePath(), e2);
                    }
                    return;
                });
            }
        }
    }
    
    @Override
    public void getWithPrefix(final String prefix, final Consumer<String> result) {
        final GlowServer server = (GlowServer)this.plugin.getServer();
        final NbtPlayerDataService playerDataService = (NbtPlayerDataService)server.getPlayerDataService();
        final File playerDirectory = GlowstoneHacks.getPlayerDir(playerDataService);
        if (!playerDirectory.exists() || !playerDirectory.exists()) {
            return;
        }
        final File[] playerFiles = playerDirectory.listFiles((directory, fileName) -> PlayerFileHelper.isPlayerSaveFile(fileName));
        assert playerFiles != null : "playerFiles is not a directory?";
        for (final File playerFile : playerFiles) {
            try {
                readName(prefix, result, playerFile);
            }
            catch (final IOException e1) {
                final UUID playerId = uuidFromFileName(playerFile.getName());
                Executor executor2;
                if (playerId == null) {
                    final Scheduler scheduler = this.scheduler;
                    Objects.requireNonNull(scheduler);
                    executor2 = scheduler::executeSyncGlobal;
                }
                else {
                    executor2 = (runnable -> this.scheduler.executeSyncPlayer(playerId, runnable, null));
                }
                final Executor executor = executor2;
                executor.execute(() -> {
                    try {
                        readName(prefix, result, playerFile);
                    }
                    catch (final IOException e2) {
                        e2.addSuppressed(e1);
                        this.plugin.getLogger().log(Level.WARNING, "Error reading player's save file " + playerFile.getAbsolutePath(), e2);
                    }
                    return;
                });
            }
        }
    }
    
    private static void readName(final Consumer<String> reader, final File playerFile) throws IOException {
        final String name = readName(playerFile);
        if (name != null) {
            reader.accept(name);
        }
    }
    
    private static void readName(final String prefix, final Consumer<String> reader, final File playerFile) throws IOException {
        final String name = readName(playerFile);
        if (name != null && StringHelper.startsWithIgnoreCase(name, prefix)) {
            reader.accept(name);
        }
    }
    
    private static UUID uuidFromFileName(final String fileName) {
        final String uuidChars = fileName.substring(0, 36);
        try {
            return UUID.fromString(uuidChars);
        }
        catch (final IllegalArgumentException e) {
            return null;
        }
    }
    
    private static String readName(final File playerFile) throws IOException {
        final CompoundTag root = GlowstoneHacks.readCompressed(playerFile);
        if (root.isCompound("bukkit")) {
            final CompoundTag bukkit = root.getCompound("bukkit");
            if (bukkit.isString("lastKnownName")) {
                return bukkit.getString("lastKnownName");
            }
        }
        return null;
    }
}
