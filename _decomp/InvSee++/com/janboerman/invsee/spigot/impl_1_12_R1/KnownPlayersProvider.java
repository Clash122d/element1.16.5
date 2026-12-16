// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_12_R1;

import net.minecraft.server.v1_12_R1.NBTTagCompound;
import java.io.InputStream;
import net.minecraft.server.v1_12_R1.NBTCompressedStreamTools;
import java.io.FileInputStream;
import com.janboerman.invsee.utils.StringHelper;
import java.util.concurrent.Executor;
import java.util.UUID;
import java.io.File;
import net.minecraft.server.v1_12_R1.ReportedException;
import java.io.IOException;
import java.util.logging.Level;
import java.util.Objects;
import com.janboerman.invsee.spigot.internal.PlayerFileHelper;
import net.minecraft.server.v1_12_R1.WorldNBTStorage;
import org.bukkit.craftbukkit.v1_12_R1.CraftServer;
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
        final WorldNBTStorage worldNBTStorage = (WorldNBTStorage)craftServer.getHandle().playerFileData;
        final File playerDirectory = HybridServerSupport.getPlayerDir(worldNBTStorage);
        if (!playerDirectory.exists() || !playerDirectory.isDirectory()) {
            return;
        }
        final File[] listFiles;
        final File[] playerFiles = listFiles = playerDirectory.listFiles((directory, fileName) -> PlayerFileHelper.isPlayerSaveFile(fileName));
        for (final File playerFile : listFiles) {
            try {
                readName(result, playerFile);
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
                        readName(result, playerFile);
                    }
                    catch (final IOException | ReportedException e2) {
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
        final CraftServer craftServer = (CraftServer)this.plugin.getServer();
        final WorldNBTStorage worldNBTStorage = (WorldNBTStorage)craftServer.getHandle().playerFileData;
        final File playerDirectory = worldNBTStorage.getPlayerDir();
        if (!playerDirectory.exists() || !playerDirectory.isDirectory()) {
            return;
        }
        final File[] listFiles;
        final File[] playerFiles = listFiles = playerDirectory.listFiles((directory, fileName) -> PlayerFileHelper.isPlayerSaveFile(fileName));
        for (final File playerFile : listFiles) {
            try {
                readName(prefix, result, playerFile);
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
                        readName(prefix, result, playerFile);
                    }
                    catch (final IOException | ReportedException e2) {
                        e2.addSuppressed(e1);
                        this.plugin.getLogger().log(Level.WARNING, "Error reading player's save file " + playerFile.getAbsolutePath(), e2);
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
    
    private static void readName(final Consumer<String> reader, final File playerFile) throws IOException, ReportedException {
        final String name = readName(playerFile);
        if (name != null) {
            reader.accept(name);
        }
    }
    
    private static void readName(final String prefix, final Consumer<String> reader, final File playerFile) throws IOException, ReportedException {
        final String name = readName(playerFile);
        if (name != null && StringHelper.startsWithIgnoreCase(name, prefix)) {
            reader.accept(name);
        }
    }
    
    private static String readName(final File playerFile) throws IOException, ReportedException {
        final NBTTagCompound compound = NBTCompressedStreamTools.a((InputStream)new FileInputStream(playerFile));
        if (compound.hasKeyOfType("bukkit", 10)) {
            final NBTTagCompound bukkit = compound.getCompound("bukkit");
            if (bukkit.hasKeyOfType("lastKnownName", 8)) {
                return bukkit.getString("lastKnownName");
            }
        }
        return null;
    }
}
