// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.multilib.bukkit;

import net.skinsrestorer.shadow.multilib.DataStorageImpl;
import org.bukkit.Bukkit;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import java.util.function.Consumer;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.Chunk;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.EventHandler;
import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.concurrent.ConcurrentHashMap;
import java.util.HashMap;
import java.util.function.BiConsumer;
import java.util.List;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.UUID;
import java.util.Map;
import net.skinsrestorer.shadow.multilib.MultiLibImpl;

public class BukkitImpl implements MultiLibImpl
{
    final Map<UUID, StoredData> data;
    final ScheduledThreadPoolExecutor scheduler;
    final BukkitDataStorageImpl dataStorage;
    final Map<String, List<BiConsumer<byte[], BiConsumer<String, byte[]>>>> notificationListeners;
    
    public BukkitImpl() {
        this.data = new HashMap<UUID, StoredData>();
        this.scheduler = new ScheduledThreadPoolExecutor(1);
        this.dataStorage = new BukkitDataStorageImpl();
        this.notificationListeners = new ConcurrentHashMap<String, List<BiConsumer<byte[], BiConsumer<String, byte[]>>>>();
        final JavaPlugin plugin = JavaPlugin.getProvidingPlugin((Class)this.getClass());
        plugin.getServer().getPluginManager().registerEvents((Listener)new Listener() {
            @EventHandler
            public void onDisable(final PluginDisableEvent event) {
                if (event.getPlugin() == plugin) {
                    BukkitImpl.this.data.forEach((key, value) -> value.save());
                }
            }
        }, (Plugin)plugin);
    }
    
    @Override
    public boolean isChunkExternal(final World world, final int cx, final int cz) {
        return false;
    }
    
    @Override
    public boolean isChunkExternal(final Location location) {
        return false;
    }
    
    @Override
    public boolean isChunkExternal(final Entity entity) {
        return false;
    }
    
    @Override
    public boolean isChunkExternal(final Block block) {
        return false;
    }
    
    @Override
    public boolean isChunkExternal(final Chunk chunk) {
        return false;
    }
    
    @Override
    public boolean isChunkLocal(final World world, final int cx, final int cz) {
        return true;
    }
    
    @Override
    public boolean isChunkLocal(final Location location) {
        return true;
    }
    
    @Override
    public boolean isChunkLocal(final Entity entity) {
        return true;
    }
    
    @Override
    public boolean isChunkLocal(final Block block) {
        return true;
    }
    
    @Override
    public boolean isChunkLocal(final Chunk chunk) {
        return true;
    }
    
    @Override
    public boolean isExternalPlayer(final Player player) {
        return false;
    }
    
    @Override
    public boolean isLocalPlayer(final Player player) {
        return true;
    }
    
    @NotNull
    @Override
    public String getLocalServerName() {
        return "bukkit";
    }
    
    @Override
    public String getExternalServerName(final Player player) {
        return null;
    }
    
    @Override
    public String getData(final Player player, final String key) {
        return this.data.containsKey(player.getUniqueId()) ? this.data.get(player.getUniqueId()).getData(player, key) : null;
    }
    
    @Override
    public void setData(final Player player, final String key, final String value) {
        this.data.computeIfAbsent(player.getUniqueId(), playerKey -> new StoredData(player.getUniqueId(), player.getLastLogin(), this.scheduler)).setData(player, key, value);
    }
    
    @Override
    public String getPersistentData(final Player player, final String key) {
        return this.data.containsKey(player.getUniqueId()) ? this.data.get(player.getUniqueId()).getPersistentData(key) : null;
    }
    
    @Override
    public void setPersistentData(final Player player, final String key, final String value) {
        this.data.computeIfAbsent(player.getUniqueId(), playerKey -> new StoredData(player.getUniqueId(), player.getLastLogin(), this.scheduler)).setPersistentData(key, value);
    }
    
    @Override
    public void on(final Plugin plugin, final String channel, final Consumer<byte[]> callback) {
        this.notificationListeners.computeIfAbsent(channel, key -> new ArrayList()).add((data, reply) -> callback.accept(data));
    }
    
    @Override
    public void on(final Plugin plugin, final String channel, final BiConsumer<byte[], BiConsumer<String, byte[]>> callbackWithReply) {
        this.notificationListeners.computeIfAbsent(channel, key -> new ArrayList()).add(callbackWithReply);
    }
    
    @Override
    public void notify(final String channel, final byte[] data) {
    }
    
    @Override
    public void notify(final Chunk chunk, final String channel, final byte[] data) {
    }
    
    @Override
    public void notifyOwningServer(final Chunk chunk, final String channel, final byte[] data) {
        this.processNotification(channel, data);
    }
    
    @Override
    public void notifyOwningServer(final Player player, final String channel, final byte[] data) {
        this.processNotification(channel, data);
    }
    
    void processNotification(final String channel, final byte[] data) {
        this.notificationListeners.getOrDefault(channel, Collections.emptyList()).forEach(listener -> listener.accept(data, (replyChannel, replyData) -> this.processNotification(replyChannel, replyData)));
    }
    
    @Override
    public void chatOnOtherServers(final Player player, final String message) {
    }
    
    @Override
    public Collection<? extends Player> getAllOnlinePlayers() {
        return Bukkit.getOnlinePlayers();
    }
    
    @Override
    public DataStorageImpl getDataStorage() {
        return this.dataStorage;
    }
}
