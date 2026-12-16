// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_20_6_R4;

import net.minecraft.nbt.NBTTagCompound;
import java.io.File;
import net.minecraft.world.level.storage.WorldNBTStorage;
import java.util.function.Supplier;
import java.util.Objects;
import com.janboerman.invsee.spigot.internal.CompletedEmpty;
import org.bukkit.craftbukkit.v1_20_R4.CraftServer;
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
        final WorldNBTStorage worldNBTStorage = craftServer.getHandle().t;
        final File playerDirectory = HybridServerSupport.getPlayerDir(worldNBTStorage);
        if (!playerDirectory.exists() || !playerDirectory.isDirectory()) {
            return CompletedEmpty.the();
        }
        final Supplier<Optional<Object>> supplier = () -> {
            final Optional<NBTTagCompound> optional = worldNBTStorage.load("InvSee++ Player", uniqueId.toString());
            return optional.map(compound -> {
                if (compound.b("bukkit", 10)) {
                    final NBTTagCompound bukkit = compound.p("bukkit");
                    if (bukkit.b("lastKnownName", 8)) {
                        return bukkit.l("lastKnownName");
                    }
                }
                return null;
            });
        };
        final Scheduler scheduler = this.scheduler;
        Objects.requireNonNull(scheduler);
        return CompletableFuture.supplyAsync((Supplier<Optional<String>>)supplier, scheduler::executeAsync);
    }
}
