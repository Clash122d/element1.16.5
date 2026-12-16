// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import java.io.Reader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.io.BufferedReader;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.HandlerList;
import com.google.common.cache.Cache;
import org.bukkit.plugin.Plugin;
import com.loohp.imageframe.ImageFrame;
import org.bukkit.Bukkit;
import java.util.concurrent.ConcurrentHashMap;
import com.google.common.cache.CacheBuilder;
import java.util.Set;
import java.util.UUID;
import java.util.Map;
import java.io.File;
import com.google.gson.Gson;
import org.bukkit.event.Listener;

public class IFPlayerManager implements AutoCloseable, Listener
{
    public static final Gson GSON;
    private final File dataFolder;
    private final Map<UUID, IFPlayer> loadedPlayers;
    private final Set<IFPlayer> persistentLoadedPlayers;
    
    public IFPlayerManager(final File dataFolder) {
        this.dataFolder = dataFolder;
        final Cache<UUID, IFPlayer> playersCache = (Cache<UUID, IFPlayer>)CacheBuilder.newBuilder().weakValues().build();
        this.loadedPlayers = playersCache.asMap();
        this.persistentLoadedPlayers = (Set<IFPlayer>)ConcurrentHashMap.newKeySet();
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)ImageFrame.plugin);
    }
    
    public File getDataFolder() {
        return this.dataFolder;
    }
    
    @Override
    public void close() {
        HandlerList.unregisterAll((Listener)this);
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onJoin(final PlayerJoinEvent event) {
        Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> this.persistentLoadedPlayers.add(this.getIFPlayer(event.getPlayer().getUniqueId())));
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onQuit(final PlayerQuitEvent event) {
        final IFPlayer ifPlayer = this.loadedPlayers.get(event.getPlayer().getUniqueId());
        if (ifPlayer != null) {
            Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> {
                try {
                    ifPlayer.save();
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
                this.persistentLoadedPlayers.remove(ifPlayer);
            });
        }
    }
    
    public IFPlayer getIFPlayer(final UUID uuid) {
        return this.loadedPlayers.computeIfAbsent(uuid, k -> {
            this.dataFolder.mkdirs();
            new File(this.dataFolder, uuid + ".json");
            final File file2;
            final File file = file2;
            if (file.exists()) {
                try {
                    new BufferedReader(new InputStreamReader(Files.newInputStream(file.toPath(), new OpenOption[0]), StandardCharsets.UTF_8));
                    final BufferedReader bufferedReader;
                    try (final BufferedReader reader = bufferedReader) {
                        IFPlayer.load(this, (JsonObject)IFPlayerManager.GSON.fromJson((Reader)reader, (Class)JsonObject.class));
                        return;
                    }
                }
                catch (final Exception e) {
                    new RuntimeException("Unable to load ImageFrame player data from " + file.getAbsolutePath(), e);
                    throw;
                }
            }
            try {
                return IFPlayer.create(this, uuid);
            }
            catch (final Exception e2) {
                new RuntimeException("Unable to create ImageFrame player data for " + uuid, e2);
                throw;
            }
        });
    }
    
    static {
        GSON = new GsonBuilder().setPrettyPrinting().serializeNulls().create();
    }
}
