// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_12_R1;

import net.minecraft.server.v1_12_R1.NBTTagCompound;
import java.util.function.Supplier;
import java.io.File;
import java.util.Objects;
import com.janboerman.invsee.spigot.internal.CompletedEmpty;
import net.minecraft.server.v1_12_R1.WorldNBTStorage;
import org.bukkit.craftbukkit.v1_12_R1.CraftServer;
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
        final CraftServer craftServer = (CraftServer)this.plugin.getServer();
        final WorldNBTStorage worldNBTStorage = (WorldNBTStorage)craftServer.getHandle().playerFileData;
        final File playerDirectory = HybridServerSupport.getPlayerDir(worldNBTStorage);
        if (!playerDirectory.exists() || !playerDirectory.isDirectory()) {
            return CompletedEmpty.the();
        }
        final Supplier<Optional<String>> supplier = () -> {
            final NBTTagCompound compound = worldNBTStorage.getPlayerData(uniqueId.toString());
            if (compound.hasKeyOfType("bukkit", 10)) {
                final NBTTagCompound bukkit = compound.getCompound("bukkit");
                if (bukkit.hasKeyOfType("lastKnownName", 8)) {
                    final String lastKnownName = bukkit.getString("lastKnownName");
                    return Optional.of(lastKnownName);
                }
            }
            return Optional.empty();
        };
        final Scheduler scheduler = this.scheduler;
        Objects.requireNonNull(scheduler);
        return CompletableFuture.supplyAsync(supplier, scheduler::executeAsync);
    }
}
