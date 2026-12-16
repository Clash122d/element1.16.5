// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard;

import com.sk89q.worldguard.protection.flags.Flags;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import com.sk89q.worldedit.util.task.Task;
import com.sk89q.minecraft.util.commands.CommandException;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldguard.protection.flags.registry.FlagRegistry;
import com.google.common.base.Preconditions;
import java.io.IOException;
import com.sk89q.worldguard.util.profile.cache.HashMapCache;
import java.util.logging.Level;
import com.sk89q.worldguard.util.profile.cache.SQLiteCache;
import java.io.File;
import com.google.common.util.concurrent.MoreExecutors;
import com.sk89q.worldguard.util.concurrent.EvenMoreExecutors;
import com.sk89q.worldedit.util.task.SimpleSupervisor;
import com.sk89q.worldguard.util.WorldGuardExceptionConverter;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.sk89q.worldguard.util.profile.resolver.ProfileService;
import com.sk89q.worldguard.util.profile.cache.ProfileCache;
import com.sk89q.worldedit.util.task.Supervisor;
import com.sk89q.worldguard.protection.flags.registry.SimpleFlagRegistry;
import com.sk89q.worldguard.internal.platform.WorldGuardPlatform;
import java.util.logging.Logger;

public final class WorldGuard
{
    public static final Logger logger;
    private static String version;
    private static final WorldGuard instance;
    private WorldGuardPlatform platform;
    private final SimpleFlagRegistry flagRegistry;
    private final Supervisor supervisor;
    private ProfileCache profileCache;
    private ProfileService profileService;
    private ListeningExecutorService executorService;
    private WorldGuardExceptionConverter exceptionConverter;
    
    public static WorldGuard getInstance() {
        return WorldGuard.instance;
    }
    
    private WorldGuard() {
        this.flagRegistry = new SimpleFlagRegistry();
        this.supervisor = (Supervisor)new SimpleSupervisor();
        this.exceptionConverter = new WorldGuardExceptionConverter();
    }
    
    public void setup() {
        this.executorService = MoreExecutors.listeningDecorator(EvenMoreExecutors.newBoundedCachedThreadPool(0, 1, 20, "WorldGuard Task Executor - %s"));
        final File cacheDir = new File(this.getPlatform().getConfigDir().toFile(), "cache");
        cacheDir.mkdirs();
        try {
            this.profileCache = new SQLiteCache(new File(cacheDir, "profiles.sqlite"));
        }
        catch (final IOException | UnsatisfiedLinkError ignored) {
            WorldGuard.logger.log(Level.WARNING, "Failed to initialize SQLite profile cache. Cache is memory-only.");
            this.profileCache = new HashMapCache();
        }
        this.profileService = this.getPlatform().createProfileService(this.profileCache);
        this.getPlatform().load();
    }
    
    public WorldGuardPlatform getPlatform() {
        Preconditions.checkNotNull((Object)this.platform);
        return this.platform;
    }
    
    public void setPlatform(final WorldGuardPlatform platform) {
        Preconditions.checkNotNull((Object)platform);
        this.platform = platform;
    }
    
    public FlagRegistry getFlagRegistry() {
        return this.flagRegistry;
    }
    
    public Supervisor getSupervisor() {
        return this.supervisor;
    }
    
    public ListeningExecutorService getExecutorService() {
        return this.executorService;
    }
    
    public ProfileService getProfileService() {
        return this.profileService;
    }
    
    public ProfileCache getProfileCache() {
        return this.profileCache;
    }
    
    public WorldGuardExceptionConverter getExceptionConverter() {
        return this.exceptionConverter;
    }
    
    public LocalPlayer checkPlayer(final Actor sender) throws CommandException {
        if (sender instanceof LocalPlayer) {
            return (LocalPlayer)sender;
        }
        throw new CommandException("A player is expected.");
    }
    
    public void disable() {
        this.executorService.shutdown();
        try {
            WorldGuard.logger.log(Level.INFO, "Shutting down executor and cancelling any pending tasks...");
            final List<Task<?>> tasks = this.supervisor.getTasks();
            if (!tasks.isEmpty()) {
                final StringBuilder builder = new StringBuilder("Known tasks:");
                for (final Task<?> task : tasks) {
                    builder.append("\n");
                    builder.append(task.getName());
                    task.cancel(true);
                }
                WorldGuard.logger.log(Level.INFO, builder.toString());
            }
            this.executorService.awaitTermination(5L, TimeUnit.SECONDS);
        }
        catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        this.platform.unload();
    }
    
    public static String getVersion() {
        if (WorldGuard.version != null) {
            return WorldGuard.version;
        }
        Package p = WorldGuard.class.getPackage();
        if (p == null) {
            p = Package.getPackage("com.sk89q.worldguard");
        }
        if (p == null) {
            WorldGuard.version = "(unknown)";
        }
        else {
            WorldGuard.version = p.getImplementationVersion();
            if (WorldGuard.version == null) {
                WorldGuard.version = "(unknown)";
            }
        }
        return WorldGuard.version;
    }
    
    static {
        logger = Logger.getLogger(WorldGuard.class.getCanonicalName());
        instance = new WorldGuard();
        Flags.registerAll();
    }
}
