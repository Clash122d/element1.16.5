// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_20_1_R1;

import net.minecraft.nbt.NBTTagCompound;
import java.util.function.Supplier;
import java.io.File;
import net.minecraft.world.level.storage.WorldNBTStorage;
import java.util.Objects;
import com.janboerman.invsee.spigot.internal.CompletedEmpty;
import org.bukkit.craftbukkit.v1_20_R1.CraftServer;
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
        final WorldNBTStorage worldNBTStorage = craftServer.getHandle().s;
        final File playerDirectory = HybridServerSupport.getPlayerDir(worldNBTStorage);
        if (!playerDirectory.exists() || !playerDirectory.isDirectory()) {
            return CompletedEmpty.the();
        }
        final Supplier<Optional<String>> supplier = () -> {
            final NBTTagCompound compound = worldNBTStorage.getPlayerData(uniqueId.toString());
            if (compound.b("bukkit", 10)) {
                final NBTTagCompound bukkit = compound.p("bukkit");
                if (bukkit.b("lastKnownName", 8)) {
                    final String lastKnownName = bukkit.l("lastKnownName");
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
