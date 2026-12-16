// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_20_4_R3;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTCompressedStreamTools;
import net.minecraft.nbt.NBTReadLimiter;
import com.janboerman.invsee.utils.StringHelper;
import java.util.concurrent.Executor;
import java.util.UUID;
import java.nio.file.Path;
import java.io.File;
import net.minecraft.world.level.storage.WorldNBTStorage;
import net.minecraft.ReportedException;
import java.io.IOException;
import java.util.logging.Level;
import java.util.Objects;
import com.janboerman.invsee.spigot.internal.PlayerFileHelper;
import org.bukkit.craftbukkit.v1_20_R3.CraftServer;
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
        final CraftServer craftServer = (CraftServer)this.plugin.getServer();
        final WorldNBTStorage worldNBTStorage = craftServer.getHandle().t;
        final File playerDirectory = HybridServerSupport.getPlayerDir(worldNBTStorage);
        if (!playerDirectory.exists() || !playerDirectory.isDirectory()) {
            return;
        }
        final File[] playerFiles = playerDirectory.listFiles((directory, fileName) -> PlayerFileHelper.isPlayerSaveFile(fileName));
        assert playerFiles != null : "playerFiles is not a directory?";
        for (File playerFile : playerFiles) {
            final Path filePath = playerFile.toPath();
            try {
                readName(result, filePath);
            }
            catch (final IOException | ReportedException e1) {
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
                        readName(result, filePath);
                    }
                    catch (final IOException | ReportedException e2) {
                        e2.addSuppressed(e1);
                        this.plugin.getLogger().log(Level.WARNING, "Error reading player's save file " + playerFile.getAbsolutePath(), (Throwable)e2);
                    }
                    return;
                });
            }
        }
    }
    
    @Override
    public void getWithPrefix(final String prefix, final Consumer<String> result) {
        final CraftServer craftServer = (CraftServer)this.plugin.getServer();
        final WorldNBTStorage worldNBTStorage = craftServer.getHandle().t;
        final File playerDirectory = HybridServerSupport.getPlayerDir(worldNBTStorage);
        if (!playerDirectory.exists() || !playerDirectory.isDirectory()) {
            return;
        }
        final File[] playerFiles = playerDirectory.listFiles((directory, fileName) -> PlayerFileHelper.isPlayerSaveFile(fileName));
        assert playerFiles != null : "playerFiles is not a directory?";
        for (File playerFile : playerFiles) {
            final Path filePath = playerFile.toPath();
            try {
                readName(prefix, result, filePath);
            }
            catch (final IOException | ReportedException e1) {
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
                        readName(prefix, result, filePath);
                    }
                    catch (final IOException | ReportedException e2) {
                        e2.addSuppressed(e1);
                        this.plugin.getLogger().log(Level.WARNING, "Error reading player's save file " + playerFile.getAbsolutePath(), (Throwable)e2);
                    }
                    return;
                });
            }
        }
    }
    
    private static UUID uuidFromFileName(final String fileName) {
        if (fileName == null | fileName.length() < 36) {
            return null;
        }
        try {
            return UUID.fromString(fileName.substring(0, 36));
        }
        catch (final IllegalArgumentException e) {
            return null;
        }
    }
    
    private static void readName(final Consumer<String> reader, final Path playerFile) throws IOException, ReportedException {
        final String name = readName(playerFile);
        if (name != null) {
            reader.accept(name);
        }
    }
    
    private static void readName(final String prefix, final Consumer<String> reader, final Path playerFile) throws IOException, ReportedException {
        final String name = readName(playerFile);
        if (name != null && StringHelper.startsWithIgnoreCase(name, prefix)) {
            reader.accept(name);
        }
    }
    
    private static String readName(final Path playerFile) throws IOException, ReportedException {
        final NBTTagCompound compound = NBTCompressedStreamTools.a(playerFile, NBTReadLimiter.a());
        if (compound.b("bukkit", 10)) {
            final NBTTagCompound bukkit = compound.p("bukkit");
            if (bukkit.b("lastKnownName", 8)) {
                return bukkit.l("lastKnownName");
            }
        }
        return null;
    }
}
