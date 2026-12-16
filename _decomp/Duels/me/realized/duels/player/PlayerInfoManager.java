// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.player;

import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import lombok.Generated;
import org.bukkit.entity.Player;
import java.io.Writer;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.FileOutputStream;
import me.realized.duels.util.PlayerUtil;
import java.util.function.Predicate;
import org.bukkit.entity.Entity;
import java.util.Iterator;
import java.io.Reader;
import org.bukkit.World;
import java.io.IOException;
import me.realized.duels.util.Log;
import me.realized.duels.data.LocationData;
import me.realized.duels.data.PlayerData;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.type.TypeReference;
import me.realized.duels.util.json.JsonUtil;
import java.io.InputStream;
import java.io.InputStreamReader;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Charsets;
import java.io.FileInputStream;
import me.realized.duels.util.io.FileUtil;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import java.util.HashMap;
import org.bukkit.Location;
import me.realized.duels.hook.hooks.EssentialsHook;
import me.realized.duels.teleport.Teleport;
import java.util.UUID;
import java.util.Map;
import java.io.File;
import me.realized.duels.config.Config;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.util.Loadable;

public class PlayerInfoManager implements Loadable
{
    private static final String CACHE_FILE_NAME = "player-cache.json";
    private static final String LOBBY_FILE_NAME = "lobby.json";
    private static final String ERROR_LOBBY_LOAD = "Could not load lobby location!";
    private static final String ERROR_LOBBY_SAVE = "Could not save lobby location!";
    private static final String ERROR_LOBBY_DEFAULT = "Lobby location was not set, using %s's spawn location as default. Use the command /duels setlobby in-game to set the lobby location.";
    private final DuelsPlugin plugin;
    private final Config config;
    private final File cacheFile;
    private final File lobbyFile;
    private final Map<UUID, PlayerInfo> cache;
    private Teleport teleport;
    private EssentialsHook essentials;
    private Location lobby;
    
    public PlayerInfoManager(final DuelsPlugin plugin) {
        this.cache = new HashMap<UUID, PlayerInfo>();
        this.plugin = plugin;
        this.config = plugin.getConfiguration();
        this.cacheFile = new File(plugin.getDataFolder(), "player-cache.json");
        this.lobbyFile = new File(plugin.getDataFolder(), "lobby.json");
        plugin.doSyncAfter(() -> Bukkit.getPluginManager().registerEvents((Listener)new PlayerInfoListener(), (Plugin)plugin), 1L);
    }
    
    @Override
    public void handleLoad() throws IOException {
        this.teleport = this.plugin.getTeleport();
        this.essentials = this.plugin.getHookManager().getHook(EssentialsHook.class);
        if (FileUtil.checkNonEmpty(this.cacheFile, false)) {
            try (final Reader reader = new InputStreamReader(new FileInputStream(this.cacheFile), Charsets.UTF_8)) {
                final Map<UUID, PlayerData> data = (Map<UUID, PlayerData>)JsonUtil.getObjectMapper().readValue(reader, (TypeReference)new TypeReference<HashMap<UUID, PlayerData>>() {});
                if (data != null) {
                    for (final Map.Entry<UUID, PlayerData> entry : data.entrySet()) {
                        this.cache.put(entry.getKey(), entry.getValue().toPlayerInfo());
                    }
                }
            }
            this.cacheFile.delete();
        }
        if (FileUtil.checkNonEmpty(this.lobbyFile, false)) {
            try (final Reader reader = new InputStreamReader(new FileInputStream(this.lobbyFile), Charsets.UTF_8)) {
                this.lobby = ((LocationData)JsonUtil.getObjectMapper().readValue(reader, (Class)LocationData.class)).toLocation();
            }
            catch (final IOException ex) {
                Log.error(this, "Could not load lobby location!", ex);
            }
        }
        if (this.lobby == null || this.lobby.getWorld() == null) {
            final World world = Bukkit.getWorlds().get(0);
            this.lobby = world.getSpawnLocation();
            Log.warn(this, String.format("Lobby location was not set, using %s's spawn location as default. Use the command /duels setlobby in-game to set the lobby location.", world.getName()));
        }
    }
    
    @Override
    public void handleUnload() throws IOException {
        Bukkit.getOnlinePlayers().stream().filter(Entity::isDead).forEach(player -> {
            final PlayerInfo info = this.remove(player);
            if (info != null) {
                player.spigot().respawn();
                this.teleport.tryTeleport(player, info.getLocation());
                PlayerUtil.reset(player);
                info.restore(player);
            }
            return;
        });
        if (this.cache.isEmpty()) {
            return;
        }
        final Map<UUID, PlayerData> data = new HashMap<UUID, PlayerData>();
        for (final Map.Entry<UUID, PlayerInfo> entry : this.cache.entrySet()) {
            data.put(entry.getKey(), PlayerData.fromPlayerInfo(entry.getValue()));
        }
        try (final Writer writer = new OutputStreamWriter(new FileOutputStream(this.cacheFile), Charsets.UTF_8)) {
            JsonUtil.getObjectWriter().writeValue(writer, (Object)data);
            writer.flush();
        }
        this.cache.clear();
    }
    
    public boolean setLobby(final Player player) {
        final Location lobby = player.getLocation().clone();
        try (final Writer writer = new OutputStreamWriter(new FileOutputStream(this.lobbyFile), Charsets.UTF_8)) {
            JsonUtil.getObjectWriter().writeValue(writer, (Object)LocationData.fromLocation(lobby));
            writer.flush();
            this.lobby = lobby;
            return true;
        }
        catch (final IOException ex) {
            Log.error(this, "Could not save lobby location!", ex);
            return false;
        }
    }
    
    public PlayerInfo get(final Player player) {
        return this.cache.get(player.getUniqueId());
    }
    
    public void create(final Player player, final boolean excludeInventory) {
        final PlayerInfo info = new PlayerInfo(player, excludeInventory);
        if (!this.config.isTeleportToLastLocation()) {
            info.setLocation(this.lobby.clone());
        }
        this.cache.put(player.getUniqueId(), info);
    }
    
    public void create(final Player player) {
        this.create(player, false);
    }
    
    public PlayerInfo remove(final Player player) {
        return this.cache.remove(player.getUniqueId());
    }
    
    @Generated
    public Location getLobby() {
        return this.lobby;
    }
    
    private class PlayerInfoListener implements Listener
    {
        @EventHandler(priority = EventPriority.HIGHEST)
        public void on(final PlayerJoinEvent event) {
            final Player player = event.getPlayer();
            if (player.isDead()) {
                return;
            }
            final PlayerInfo info = PlayerInfoManager.this.remove(player);
            if (info == null) {
                return;
            }
            PlayerInfoManager.this.teleport.tryTeleport(player, info.getLocation());
            info.restore(player);
        }
        
        @EventHandler(priority = EventPriority.HIGHEST)
        public void on(final PlayerRespawnEvent event) {
            final Player player = event.getPlayer();
            final PlayerInfo info = PlayerInfoManager.this.get(player);
            if (info == null) {
                return;
            }
            event.setRespawnLocation(info.getLocation());
            if (PlayerInfoManager.this.essentials != null) {
                PlayerInfoManager.this.essentials.setBackLocation(player, event.getRespawnLocation());
            }
            PlayerInfoManager.this.plugin.doSyncAfter(() -> {
                if (!(!player.isOnline())) {
                    PlayerInfoManager.this.remove(player);
                    info.restore(player);
                }
            }, 1L);
        }
    }
}
