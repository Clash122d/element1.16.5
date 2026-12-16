// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.internal;

import java.util.concurrent.CompletionStage;
import com.janboerman.invsee.utils.Maybe;
import com.janboerman.invsee.utils.SynchronizedIterator;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.Configuration;
import org.bukkit.Server;
import com.janboerman.invsee.spigot.api.resolve.UUIDOfflineModeStrategy;
import com.janboerman.invsee.spigot.api.resolve.NameMojangAPIStrategy;
import com.janboerman.invsee.spigot.api.resolve.UUIDMojangAPIStrategy;
import com.janboerman.invsee.spigot.api.resolve.UUIDBungeeCordStrategy;
import com.janboerman.invsee.spigot.api.resolve.NamePermissionPluginStrategy;
import com.janboerman.invsee.spigot.api.resolve.UUIDPermissionPluginStrategy;
import java.util.logging.Level;
import com.janboerman.invsee.spigot.api.resolve.UUIDPaperCacheStrategy;
import com.janboerman.invsee.spigot.api.resolve.NameInMemoryStrategy;
import com.janboerman.invsee.spigot.api.resolve.UUIDInMemoryStrategy;
import com.janboerman.invsee.spigot.api.resolve.NameOnlinePlayerStrategy;
import com.janboerman.invsee.spigot.api.resolve.UUIDOnlinePlayerStrategy;
import java.util.ArrayList;
import com.janboerman.invsee.mojangapi.MojangAPI;
import java.util.Objects;
import java.util.LinkedHashMap;
import java.util.Collections;
import com.janboerman.invsee.utils.CaseInsensitiveMap;
import com.janboerman.invsee.spigot.api.Scheduler;
import org.bukkit.plugin.Plugin;
import com.janboerman.invsee.spigot.api.resolve.NameResolveStrategy;
import com.janboerman.invsee.spigot.api.resolve.UUIDResolveStrategy;
import java.util.List;
import java.util.UUID;
import java.util.Map;

public class NamesAndUUIDs
{
    protected static final boolean SPIGOT;
    protected static final boolean PAPER;
    private final Map<String, UUID> uuidCache;
    private final Map<String, UUID> uuidCacheView;
    private final Map<UUID, String> userNameCache;
    private final Map<UUID, String> userNameCacheView;
    public final List<UUIDResolveStrategy> uuidResolveStrategies;
    public final List<NameResolveStrategy> nameResolveStrategies;
    private boolean bungeeCord;
    private boolean bungeeCordOnline;
    private boolean velocity;
    private boolean velocityOnline;
    
    @Deprecated
    public NamesAndUUIDs(final Plugin plugin, final Scheduler scheduler) {
        this.uuidCache = Collections.synchronizedMap((Map<String, UUID>)new CaseInsensitiveMap<UUID>() {
            @Override
            protected boolean removeEldestEntry(final Map.Entry<String, UUID> eldest) {
                return this.size() > 200;
            }
        });
        this.uuidCacheView = Collections.unmodifiableMap((Map<? extends String, ? extends UUID>)this.uuidCache);
        this.userNameCache = Collections.synchronizedMap((Map<UUID, String>)new LinkedHashMap<UUID, String>() {
            @Override
            protected boolean removeEldestEntry(final Map.Entry<UUID, String> eldest) {
                return this.size() > 200;
            }
        });
        this.userNameCacheView = Collections.unmodifiableMap((Map<? extends UUID, ? extends String>)this.userNameCache);
        this.bungeeCord = false;
        this.bungeeCordOnline = false;
        this.velocity = false;
        this.velocityOnline = false;
        Objects.requireNonNull(scheduler);
        final MojangAPI mojangApi = new MojangAPI(scheduler::executeAsync);
        this.uuidResolveStrategies = Collections.synchronizedList(new ArrayList<UUIDResolveStrategy>(10));
        this.nameResolveStrategies = Collections.synchronizedList(new ArrayList<NameResolveStrategy>(10));
        final List<UUIDResolveStrategy> uuidResolveStrategies = this.uuidResolveStrategies;
        final Server server = plugin.getServer();
        Objects.requireNonNull(scheduler);
        uuidResolveStrategies.add(new UUIDOnlinePlayerStrategy(server, scheduler::executeSyncGlobal));
        final List<NameResolveStrategy> nameResolveStrategies = this.nameResolveStrategies;
        final Server server2 = plugin.getServer();
        Objects.requireNonNull(scheduler);
        nameResolveStrategies.add(new NameOnlinePlayerStrategy(server2, scheduler::executeSyncGlobal));
        this.uuidResolveStrategies.add(new UUIDInMemoryStrategy(this.uuidCache));
        this.nameResolveStrategies.add(new NameInMemoryStrategy(this.userNameCache));
        if (NamesAndUUIDs.SPIGOT) {
            final Configuration spigotConfig = (Configuration)plugin.getServer().spigot().getConfig();
            final ConfigurationSection settings = spigotConfig.getConfigurationSection("settings");
            if (settings != null) {
                final boolean boolean1 = settings.getBoolean("bungeecord", false);
                this.bungeeCordOnline = boolean1;
                this.bungeeCord = boolean1;
            }
        }
        if (NamesAndUUIDs.PAPER) {
            this.uuidResolveStrategies.add(new UUIDPaperCacheStrategy(plugin, scheduler));
            try {
                final YamlConfiguration paperConfig = plugin.getServer().spigot().getPaperConfig();
                final ConfigurationSection proxiesSection = paperConfig.getConfigurationSection("proxies");
                if (proxiesSection != null) {
                    final ConfigurationSection bungeeSection = proxiesSection.getConfigurationSection("bungee-cord");
                    if (bungeeSection != null) {
                        this.bungeeCordOnline = (this.bungeeCord && bungeeSection.getBoolean("online-mode", false));
                    }
                    final ConfigurationSection velocitySection = proxiesSection.getConfigurationSection("velocity");
                    if (velocitySection != null) {
                        this.velocity = velocitySection.getBoolean("enabled", false);
                        this.velocityOnline = (this.velocity && velocitySection.getBoolean("online-mode", false));
                    }
                }
            }
            catch (final UnsupportedOperationException e) {
                plugin.getLogger().log(Level.WARNING, "Server acts as if it supports the paper config api, but it actually doesn't!", e);
            }
        }
        this.uuidResolveStrategies.add(new UUIDPermissionPluginStrategy(plugin, scheduler));
        this.nameResolveStrategies.add(new NamePermissionPluginStrategy(plugin, scheduler));
        if (this.bungeeCord || this.velocity) {
            this.uuidResolveStrategies.add(new UUIDBungeeCordStrategy(plugin, scheduler));
        }
        if (this.onlineMode(plugin.getServer())) {
            this.uuidResolveStrategies.add(new UUIDMojangAPIStrategy(plugin, mojangApi));
            this.nameResolveStrategies.add(new NameMojangAPIStrategy(plugin, mojangApi));
        }
        else {
            this.uuidResolveStrategies.add(new UUIDOfflineModeStrategy());
        }
    }
    
    public final boolean onlineMode(final Server server) {
        return server.getOnlineMode() || this.bungeeCordOnline || this.velocityOnline;
    }
    
    public Map<String, UUID> getUuidCache() {
        return this.uuidCacheView;
    }
    
    public Map<UUID, String> getUserNameCache() {
        return this.userNameCacheView;
    }
    
    public void cacheNameAndUniqueId(final UUID uuid, final String userName) {
        this.userNameCache.put(uuid, userName);
        this.uuidCache.put(userName, uuid);
    }
    
    public CompletableFuture<Optional<UUID>> resolveUUID(final String username) {
        final CompletableFuture<Optional<UUID>> result = resolveUUID(username, new SynchronizedIterator<UUIDResolveStrategy>(this.uuidResolveStrategies.iterator()));
        result.thenAccept(optUuid -> optUuid.ifPresent(uuid -> this.cacheNameAndUniqueId(uuid, username)));
        return result;
    }
    
    public CompletableFuture<Optional<String>> resolveUserName(final UUID uniqueId) {
        final CompletableFuture<Optional<String>> result = resolveUserName(uniqueId, new SynchronizedIterator<NameResolveStrategy>(this.nameResolveStrategies.iterator()));
        result.thenAccept(optName -> optName.ifPresent(name -> this.cacheNameAndUniqueId(uniqueId, name)));
        return result;
    }
    
    private static CompletableFuture<Optional<UUID>> resolveUUID(final String userName, final SynchronizedIterator<UUIDResolveStrategy> strategies) {
        final Maybe<UUIDResolveStrategy> maybeStrat = strategies.moveNext();
        if (!maybeStrat.isPresent()) {
            return CompletedEmpty.the();
        }
        final UUIDResolveStrategy strategy = maybeStrat.get();
        return strategy.resolveUniqueId(userName).thenCompose(optionalUuid -> {
            if (optionalUuid.isPresent()) {
                return CompletableFuture.completedFuture(optionalUuid);
            }
            else {
                return (CompletableFuture<Optional>)resolveUUID(userName, strategies);
            }
        });
    }
    
    private static CompletableFuture<Optional<String>> resolveUserName(final UUID uniqueId, final SynchronizedIterator<NameResolveStrategy> strategies) {
        final Maybe<NameResolveStrategy> maybeStrat = strategies.moveNext();
        if (!maybeStrat.isPresent()) {
            return CompletedEmpty.the();
        }
        final NameResolveStrategy strategy = maybeStrat.get();
        return strategy.resolveUserName(uniqueId).thenCompose(optionalName -> {
            if (optionalName.isPresent()) {
                return CompletableFuture.completedFuture(optionalName);
            }
            else {
                return (CompletableFuture<Optional>)resolveUserName(uniqueId, strategies);
            }
        });
    }
    
    static {
        boolean configExists;
        try {
            Class.forName("org.spigotmc.SpigotConfig");
            configExists = true;
        }
        catch (final ClassNotFoundException e) {
            configExists = false;
        }
        SPIGOT = configExists;
        boolean paperParticleBuilder;
        try {
            Class.forName("com.destroystokyo.paper.ParticleBuilder");
            paperParticleBuilder = true;
        }
        catch (final ClassNotFoundException e2) {
            paperParticleBuilder = false;
        }
        PAPER = paperParticleBuilder;
    }
}
