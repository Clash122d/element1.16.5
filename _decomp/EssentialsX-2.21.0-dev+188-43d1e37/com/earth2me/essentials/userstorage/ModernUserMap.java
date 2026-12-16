// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.userstorage;

import java.util.Map;
import java.io.File;
import com.earth2me.essentials.OfflinePlayerStub;
import org.bukkit.entity.Player;
import java.util.concurrent.ExecutionException;
import java.util.logging.Level;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import com.earth2me.essentials.utils.NumberUtil;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.ConcurrentMap;
import com.google.common.cache.LoadingCache;
import net.ess3.api.IEssentials;
import com.earth2me.essentials.User;
import java.util.UUID;
import com.google.common.cache.CacheLoader;

public class ModernUserMap extends CacheLoader<UUID, User> implements IUserMap
{
    private final transient IEssentials ess;
    private final transient ModernUUIDCache uuidCache;
    private final transient LoadingCache<UUID, User> userCache;
    private final boolean debugPrintStackWithWarn;
    private final long debugMaxWarnsPerType;
    private final boolean debugLogCache;
    private final ConcurrentMap<String, AtomicLong> debugNonPlayerWarnCounts;
    
    public ModernUserMap(final IEssentials ess) {
        this.ess = ess;
        this.uuidCache = new ModernUUIDCache(ess);
        this.userCache = (LoadingCache<UUID, User>)CacheBuilder.newBuilder().maximumSize((long)ess.getSettings().getMaxUserCacheCount()).expireAfterAccess(ess.getSettings().getMaxUserCacheValueExpiry(), TimeUnit.SECONDS).softValues().build((CacheLoader)this);
        final String printStackProperty = System.getProperty("net.essentialsx.usermap.print-stack", "false");
        final String maxWarnProperty = System.getProperty("net.essentialsx.usermap.max-warns", "10");
        final String logCacheProperty = System.getProperty("net.essentialsx.usermap.log-cache", "false");
        this.debugMaxWarnsPerType = (NumberUtil.isLong(maxWarnProperty) ? Long.parseLong(maxWarnProperty) : -1L);
        this.debugPrintStackWithWarn = Boolean.parseBoolean(printStackProperty);
        this.debugLogCache = Boolean.parseBoolean(logCacheProperty);
        this.debugNonPlayerWarnCounts = new ConcurrentHashMap<String, AtomicLong>();
    }
    
    public Set<UUID> getAllUserUUIDs() {
        return this.uuidCache.getCachedUUIDs();
    }
    
    public long getCachedCount() {
        return this.userCache.size();
    }
    
    public int getUserCount() {
        return this.uuidCache.getCacheSize();
    }
    
    public User getUser(final UUID uuid) {
        if (uuid == null) {
            return null;
        }
        try {
            return (User)this.userCache.get((Object)uuid);
        }
        catch (final ExecutionException e) {
            if (this.ess.getSettings().isDebug()) {
                this.ess.getLogger().log(Level.WARNING, "Exception while getting user for " + uuid, e);
            }
            return null;
        }
    }
    
    public User getUser(final Player base) {
        final User user = this.loadUncachedUser(base);
        this.userCache.put((Object)user.getUUID(), (Object)user);
        this.debugLogCache(user);
        return user;
    }
    
    public User getUser(final String name) {
        if (name == null) {
            return null;
        }
        final User user = this.getUser(this.uuidCache.getCachedUUID(name));
        if (user != null && user.getBase() instanceof OfflinePlayerStub) {
            if (user.getLastAccountName() != null) {
                ((OfflinePlayerStub)user.getBase()).setName(user.getLastAccountName());
            }
            else {
                ((OfflinePlayerStub)user.getBase()).setName(name);
            }
        }
        return user;
    }
    
    public void addCachedNpcName(final UUID uuid, final String name) {
        if (uuid == null || name == null) {
            return;
        }
        this.uuidCache.updateCache(uuid, name);
    }
    
    public User load(final UUID uuid) throws Exception {
        final User user = this.loadUncachedUser(uuid);
        if (user != null) {
            this.debugLogCache(user);
            return user;
        }
        throw new Exception("User not found!");
    }
    
    public User loadUncachedUser(final Player base) {
        if (base == null) {
            return null;
        }
        User user = this.getUser(base.getUniqueId());
        if (user == null) {
            this.debugLogUncachedNonPlayer(base);
            user = new User(base, this.ess);
        }
        else if (!base.equals((Object)user.getBase())) {
            if (this.ess.getSettings().isDebug()) {
                this.ess.getLogger().log(Level.INFO, "Essentials updated the underlying Player object for " + user.getUUID());
            }
            user.update(base);
        }
        this.uuidCache.updateCache(user.getUUID(), user.getName());
        return user;
    }
    
    public User loadUncachedUser(final UUID uuid) {
        User user = (User)this.userCache.getIfPresent((Object)uuid);
        if (user != null) {
            return user;
        }
        Player player = this.ess.getServer().getPlayer(uuid);
        if (player != null) {
            user = new User(player, this.ess);
            this.uuidCache.updateCache(uuid, player.getName());
            return user;
        }
        final File userFile = this.getUserFile(uuid);
        if (userFile.exists()) {
            player = (Player)new OfflinePlayerStub(uuid, this.ess.getServer());
            user = new User(player, this.ess);
            final String accName = user.getLastAccountName();
            ((OfflinePlayerStub)player).setName(accName);
            this.uuidCache.updateCache(uuid, (accName == null || this.uuidCache.getNameCache().containsKey(accName)) ? null : accName);
            return user;
        }
        return null;
    }
    
    public Map<String, UUID> getNameCache() {
        return this.uuidCache.getNameCache();
    }
    
    public String getSanitizedName(final String name) {
        return this.uuidCache.getSanitizedName(name);
    }
    
    public void blockingSave() {
        this.uuidCache.blockingSave();
    }
    
    public void invalidate(final UUID uuid) {
        this.userCache.invalidate((Object)uuid);
        this.uuidCache.removeCache(uuid);
    }
    
    private File getUserFile(final UUID uuid) {
        return new File(new File(this.ess.getDataFolder(), "userdata"), uuid.toString() + ".yml");
    }
    
    public void shutdown() {
        this.uuidCache.shutdown();
    }
    
    private void debugLogCache(final User user) {
        if (!this.debugLogCache) {
            return;
        }
        final Throwable throwable = new Throwable();
        this.ess.getLogger().log(Level.INFO, String.format("Caching user %s (%s)", user.getName(), user.getUUID()), throwable);
    }
    
    private void debugLogUncachedNonPlayer(final Player base) {
        final String typeName = base.getClass().getName();
        final long count = this.debugNonPlayerWarnCounts.computeIfAbsent(typeName, name -> new AtomicLong(0L)).getAndIncrement();
        if (this.debugMaxWarnsPerType < 0L || count <= this.debugMaxWarnsPerType) {
            final Throwable throwable = this.debugPrintStackWithWarn ? new Throwable() : null;
            this.ess.getLogger().log(Level.INFO, "Created a User for " + base.getName() + " (" + base.getUniqueId() + ") for non Bukkit type: " + typeName, throwable);
            if (count == this.debugMaxWarnsPerType) {
                this.ess.getLogger().log(Level.WARNING, "Essentials will not log any more warnings for " + typeName + ". Please report this to the EssentialsX team.");
            }
        }
    }
}
