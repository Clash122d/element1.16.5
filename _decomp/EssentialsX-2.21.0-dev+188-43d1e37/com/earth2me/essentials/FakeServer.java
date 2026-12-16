// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import org.bukkit.permissions.Permissible;
import org.bukkit.event.EventPriority;
import org.bukkit.plugin.EventExecutor;
import org.bukkit.event.Listener;
import org.bukkit.plugin.UnknownDependencyException;
import org.bukkit.plugin.PluginLoader;
import org.bukkit.plugin.RegisteredListener;
import org.bukkit.advancement.Advancement;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Entity;
import org.bukkit.BanList;
import org.bukkit.UnsafeValues;
import org.bukkit.boss.BossBar;
import org.bukkit.boss.BarFlag;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BarColor;
import org.bukkit.generator.ChunkGenerator;
import java.awt.image.BufferedImage;
import org.bukkit.util.CachedServerIcon;
import org.bukkit.scoreboard.ScoreboardManager;
import org.bukkit.inventory.ItemFactory;
import org.bukkit.Warning;
import org.bukkit.inventory.Merchant;
import org.bukkit.inventory.Inventory;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.help.HelpMap;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.messaging.Messenger;
import org.bukkit.conversations.ConversationAbandonedEvent;
import org.bukkit.conversations.Conversation;
import org.bukkit.permissions.PermissionAttachmentInfo;
import org.bukkit.permissions.PermissionAttachment;
import org.bukkit.permissions.Permission;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.GameMode;
import org.bukkit.OfflinePlayer;
import java.util.Set;
import java.util.Map;
import org.bukkit.WorldCreator;
import org.bukkit.Location;
import org.bukkit.event.Event;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.Recipe;
import org.bukkit.command.CommandSender;
import org.bukkit.command.PluginCommand;
import java.util.logging.Logger;
import org.bukkit.map.MapView;
import java.util.UUID;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.ServicePriority;
import org.bukkit.plugin.ServicesManager;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.scheduler.BukkitWorker;
import java.util.concurrent.Future;
import java.util.concurrent.Callable;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitScheduler;
import java.io.File;
import java.util.Iterator;
import java.util.Collection;
import org.bukkit.Bukkit;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.bukkit.World;
import java.util.List;
import org.bukkit.Server;

public final class FakeServer implements Server
{
    private final List<World> worlds;
    private final PluginManager pluginManager;
    private final List<Player> players;
    
    private FakeServer() {
        this.worlds = new ArrayList<World>();
        this.pluginManager = (PluginManager)new FakePluginManager();
        this.players = new ArrayList<Player>();
        this.createWorld("testWorld", World.Environment.NORMAL);
    }
    
    public static FakeServer getServer() {
        if (Bukkit.getServer() == null) {
            Bukkit.setServer((Server)new FakeServer());
        }
        return (FakeServer)Bukkit.getServer();
    }
    
    public String getName() {
        return "Essentials Fake Server";
    }
    
    public String getVersion() {
        return "1.0";
    }
    
    public Collection<? extends Player> getOnlinePlayers() {
        return this.players;
    }
    
    public int getMaxPlayers() {
        return 100;
    }
    
    public int getPort() {
        return 25565;
    }
    
    public String getIp() {
        return "127.0.0.1";
    }
    
    public String getServerName() {
        return this.getName();
    }
    
    public String getServerId() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public int broadcastMessage(final String string) {
        int i = 0;
        for (final Player player : this.players) {
            player.sendMessage(string);
            ++i;
        }
        return i;
    }
    
    public String getUpdateFolder() {
        return "update";
    }
    
    public File getUpdateFolderFile() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean isHardcore() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Player getPlayer(final String string) {
        for (final Player player : this.players) {
            if (player.getName().equalsIgnoreCase(string)) {
                return player;
            }
        }
        return null;
    }
    
    public List<Player> matchPlayer(final String string) {
        final List<Player> matches = new ArrayList<Player>();
        for (final Player player : this.players) {
            if (player.getName().substring(0, Math.min(player.getName().length(), string.length())).equalsIgnoreCase(string)) {
                matches.add(player);
            }
        }
        return matches;
    }
    
    public PluginManager getPluginManager() {
        return this.pluginManager;
    }
    
    public BukkitScheduler getScheduler() {
        return (BukkitScheduler)new BukkitScheduler() {
            public int scheduleSyncDelayedTask(final Plugin plugin, final Runnable r, final long l) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public int scheduleSyncDelayedTask(final Plugin plugin, final BukkitRunnable bukkitRunnable, final long l) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public int scheduleSyncDelayedTask(final Plugin plugin, final Runnable r) {
                return -1;
            }
            
            public int scheduleSyncDelayedTask(final Plugin plugin, final BukkitRunnable bukkitRunnable) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public int scheduleSyncRepeatingTask(final Plugin plugin, final Runnable r, final long l, final long l1) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public int scheduleSyncRepeatingTask(final Plugin plugin, final BukkitRunnable bukkitRunnable, final long l, final long l1) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public int scheduleAsyncRepeatingTask(final Plugin plugin, final Runnable r, final long l, final long l1) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public <T> Future<T> callSyncMethod(final Plugin plugin, final Callable<T> clbl) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public void cancelTask(final int i) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public void cancelTasks(final Plugin plugin) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public void cancelAllTasks() {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public boolean isCurrentlyRunning(final int i) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public boolean isQueued(final int i) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public List<BukkitWorker> getActiveWorkers() {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public List<BukkitTask> getPendingTasks() {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public BukkitTask runTask(final Plugin plugin, final Runnable r) throws IllegalArgumentException {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public BukkitTask runTask(final Plugin plugin, final BukkitRunnable bukkitRunnable) throws IllegalArgumentException {
                return null;
            }
            
            public BukkitTask runTaskAsynchronously(final Plugin plugin, final Runnable r) throws IllegalArgumentException {
                r.run();
                return null;
            }
            
            public BukkitTask runTaskAsynchronously(final Plugin plugin, final BukkitRunnable bukkitRunnable) throws IllegalArgumentException {
                return null;
            }
            
            public BukkitTask runTaskLater(final Plugin plugin, final Runnable r, final long l) throws IllegalArgumentException {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public BukkitTask runTaskLater(final Plugin plugin, final BukkitRunnable bukkitRunnable, final long l) throws IllegalArgumentException {
                return null;
            }
            
            public BukkitTask runTaskLaterAsynchronously(final Plugin plugin, final Runnable r, final long l) throws IllegalArgumentException {
                r.run();
                return null;
            }
            
            public BukkitTask runTaskLaterAsynchronously(final Plugin plugin, final BukkitRunnable bukkitRunnable, final long l) throws IllegalArgumentException {
                return null;
            }
            
            public BukkitTask runTaskTimer(final Plugin plugin, final Runnable r, final long l, final long l1) throws IllegalArgumentException {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public BukkitTask runTaskTimer(final Plugin plugin, final BukkitRunnable bukkitRunnable, final long l, final long l1) throws IllegalArgumentException {
                return null;
            }
            
            public BukkitTask runTaskTimerAsynchronously(final Plugin plugin, final Runnable r, final long l, final long l1) throws IllegalArgumentException {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public BukkitTask runTaskTimerAsynchronously(final Plugin plugin, final BukkitRunnable bukkitRunnable, final long l, final long l1) throws IllegalArgumentException {
                return null;
            }
            
            public int scheduleAsyncDelayedTask(final Plugin plugin, final Runnable r, final long l) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public int scheduleAsyncDelayedTask(final Plugin plugin, final Runnable r) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
        };
    }
    
    public ServicesManager getServicesManager() {
        return (ServicesManager)new ServicesManager() {
            public <T> void register(final Class<T> service, final T provider, final Plugin plugin, final ServicePriority priority) {
            }
            
            public void unregisterAll(final Plugin plugin) {
            }
            
            public void unregister(final Class<?> service, final Object provider) {
            }
            
            public void unregister(final Object provider) {
            }
            
            public <T> T load(final Class<T> service) {
                return null;
            }
            
            public <T> RegisteredServiceProvider<T> getRegistration(final Class<T> service) {
                return null;
            }
            
            public List<RegisteredServiceProvider<?>> getRegistrations(final Plugin plugin) {
                return null;
            }
            
            public <T> Collection<RegisteredServiceProvider<T>> getRegistrations(final Class<T> service) {
                return null;
            }
            
            public Collection<Class<?>> getKnownServices() {
                return null;
            }
            
            public <T> boolean isProvidedFor(final Class<T> service) {
                return false;
            }
        };
    }
    
    public List<World> getWorlds() {
        return this.worlds;
    }
    
    public World createWorld(final String string, final World.Environment e) {
        final World w = (World)new FakeWorld(string, e);
        this.worlds.add(w);
        return w;
    }
    
    public World getWorld(final String string) {
        for (final World world : this.worlds) {
            if (world.getName().equalsIgnoreCase(string)) {
                return world;
            }
        }
        return null;
    }
    
    public World getWorld(final UUID uuid) {
        for (final World world : this.worlds) {
            if (world.getUID().equals(uuid)) {
                return world;
            }
        }
        return null;
    }
    
    public MapView getMap(final short id) {
        return null;
    }
    
    public void reload() {
    }
    
    public Logger getLogger() {
        return Logger.getLogger("Minecraft");
    }
    
    public PluginCommand getPluginCommand(final String string) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void savePlayers() {
    }
    
    public boolean dispatchCommand(final CommandSender cs, final String string) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean addRecipe(final Recipe recipe) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    void addPlayer(final Player base1) {
        this.players.add(base1);
        this.pluginManager.callEvent((Event)new PlayerJoinEvent(base1, (String)null));
    }
    
    OfflinePlayerStub createPlayer(final String name) {
        final OfflinePlayerStub player = new OfflinePlayerStub(name, (Server)this);
        player.setLocation(new Location((World)this.worlds.get(0), 0.0, 0.0, 0.0, 0.0f, 0.0f));
        return player;
    }
    
    public World createWorld(final WorldCreator creator) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean unloadWorld(final String string, final boolean bln) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean unloadWorld(final World world, final boolean bln) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Map<String, String[]> getCommandAliases() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public int getSpawnRadius() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void setSpawnRadius(final int i) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean getOnlineMode() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public MapView getMap(final int id) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public int getViewDistance() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean getAllowNether() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean hasWhitelist() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public MapView createMap(final World world) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean getAllowFlight() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void setWhitelist(final boolean bln) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Set<OfflinePlayer> getWhitelistedPlayers() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void reloadWhitelist() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Player getPlayerExact(final String string) {
        for (final Player player : this.players) {
            if (player.getName().equals(string)) {
                return player;
            }
        }
        return null;
    }
    
    public void shutdown() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public int broadcast(final String string, final String string1) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public OfflinePlayer getOfflinePlayer(final String string) {
        return this.createOPlayer(string);
    }
    
    private OfflinePlayer createOPlayer(final String string) {
        return (OfflinePlayer)new OfflinePlayer() {
            public boolean isOnline() {
                return false;
            }
            
            public String getName() {
                return string;
            }
            
            public boolean isBanned() {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public boolean isWhitelisted() {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public void setWhitelisted(final boolean bln) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public Player getPlayer() {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public boolean isOp() {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public Map<String, Object> serialize() {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public long getFirstPlayed() {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public void setOp(final boolean bln) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public long getLastPlayed() {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public boolean hasPlayedBefore() {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public Location getBedSpawnLocation() {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public UUID getUniqueId() {
                final String val$string = string;
                switch (val$string) {
                    case "testPlayer1": {
                        return UUID.fromString("3c9ebe1a-9098-43fd-bc0c-a369b76817ba");
                    }
                    case "testPlayer2": {
                        return UUID.fromString("2c9ebe1a-9098-43fd-bc0c-a369b76817ba");
                    }
                    case "npc1": {
                        return UUID.fromString("f4a37409-5c40-3b2c-9cd6-57d3c5abdc76");
                    }
                    default: {
                        throw new UnsupportedOperationException("Not supported yet.");
                    }
                }
            }
        };
    }
    
    public Set<String> getIPBans() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void banIP(final String string) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void unbanIP(final String string) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Set<OfflinePlayer> getBannedPlayers() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public GameMode getDefaultGameMode() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void setDefaultGameMode(final GameMode gamemode) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public ConsoleCommandSender getConsoleSender() {
        return (ConsoleCommandSender)new ConsoleCommandSender() {
            public void sendMessage(final String message) {
                System.out.println("Console message: " + message);
            }
            
            public void sendMessage(final String[] messages) {
                for (final String message : messages) {
                    System.out.println("Console message: " + message);
                }
            }
            
            public void sendMessage(final UUID uuid, final String message) {
                this.sendMessage(message);
            }
            
            public void sendMessage(final UUID uuid, final String[] messages) {
                this.sendMessage(messages);
            }
            
            public Server getServer() {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public String getName() {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public boolean isPermissionSet(final String name) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public boolean isPermissionSet(final Permission perm) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public boolean hasPermission(final String name) {
                return true;
            }
            
            public boolean hasPermission(final Permission perm) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public PermissionAttachment addAttachment(final Plugin plugin, final String name, final boolean value) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public PermissionAttachment addAttachment(final Plugin plugin) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public PermissionAttachment addAttachment(final Plugin plugin, final String name, final boolean value, final int ticks) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public PermissionAttachment addAttachment(final Plugin plugin, final int ticks) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public void removeAttachment(final PermissionAttachment attachment) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public void recalculatePermissions() {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public Set<PermissionAttachmentInfo> getEffectivePermissions() {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public boolean isOp() {
                return true;
            }
            
            public boolean isConversing() {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public void acceptConversationInput(final String input) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public void setOp(final boolean value) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public boolean beginConversation(final Conversation conversation) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public void abandonConversation(final Conversation conversation) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public void abandonConversation(final Conversation conversation, final ConversationAbandonedEvent details) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            
            public void sendRawMessage(final String message) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
        };
    }
    
    public Set<OfflinePlayer> getOperators() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public String getBukkitVersion() {
        return "Essentials Fake-Server";
    }
    
    public File getWorldContainer() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public OfflinePlayerStub[] getOfflinePlayers() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean getAllowEnd() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Messenger getMessenger() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void sendPluginMessage(final Plugin plugin, final String string, final byte[] bytes) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Set<String> getListeningPluginChannels() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public int getTicksPerAnimalSpawns() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public int getTicksPerMonsterSpawns() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public List<Recipe> getRecipesFor(final ItemStack is) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Iterator<Recipe> recipeIterator() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void clearRecipes() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void resetRecipes() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public HelpMap getHelpMap() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Inventory createInventory(final InventoryHolder ih, final InventoryType it) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Inventory createInventory(final InventoryHolder ih, final int i) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Inventory createInventory(final InventoryHolder ih, final int i, final String string) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Merchant createMerchant(final String s) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public String getWorldType() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean getGenerateStructures() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public long getConnectionThrottle() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public int getMonsterSpawnLimit() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public int getAnimalSpawnLimit() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public int getWaterAnimalSpawnLimit() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean isPrimaryThread() {
        return true;
    }
    
    public String getMotd() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Warning.WarningState getWarningState() {
        return Warning.WarningState.DEFAULT;
    }
    
    public int getAmbientSpawnLimit() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public String getShutdownMessage() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public ItemFactory getItemFactory() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public ScoreboardManager getScoreboardManager() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public CachedServerIcon getServerIcon() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public CachedServerIcon loadServerIcon(final File file) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public CachedServerIcon loadServerIcon(final BufferedImage bufferedImage) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public int getIdleTimeout() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void setIdleTimeout(final int i) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public ChunkGenerator.ChunkData createChunkData(final World world) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public BossBar createBossBar(final String s, final BarColor barColor, final BarStyle barStyle, final BarFlag... barFlags) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public UnsafeValues getUnsafe() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public BanList getBanList(final BanList.Type arg0) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Player getPlayer(final UUID arg0) {
        for (final Player player : this.players) {
            if (player.getUniqueId().equals(arg0)) {
                return player;
            }
        }
        return null;
    }
    
    public OfflinePlayer getOfflinePlayer(final UUID arg0) {
        if (arg0.toString().equalsIgnoreCase("3c9ebe1a-9098-43fd-bc0c-a369b76817ba")) {
            return this.createOPlayer("testPlayer1");
        }
        if (arg0.toString().equalsIgnoreCase("f4a37409-5c40-3b2c-9cd6-57d3c5abdc76")) {
            return this.createOPlayer("npc1");
        }
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Inventory createInventory(final InventoryHolder arg0, final InventoryType arg1, final String arg2) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void reloadData() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Entity getEntity(final UUID uuid) {
        return (Entity)this.getPlayer(uuid);
    }
    
    public Advancement getAdvancement(final NamespacedKey key) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Iterator<Advancement> advancementIterator() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    static class FakePluginManager implements PluginManager
    {
        final ArrayList<RegisteredListener> listeners;
        
        FakePluginManager() {
            this.listeners = new ArrayList<RegisteredListener>();
        }
        
        public void registerInterface(final Class<? extends PluginLoader> loader) throws IllegalArgumentException {
            throw new UnsupportedOperationException("Not supported yet.");
        }
        
        public Plugin getPlugin(final String name) {
            throw new UnsupportedOperationException("Not supported yet.");
        }
        
        public Plugin[] getPlugins() {
            throw new UnsupportedOperationException("Not supported yet.");
        }
        
        public boolean isPluginEnabled(final String name) {
            throw new UnsupportedOperationException("Not supported yet.");
        }
        
        public boolean isPluginEnabled(final Plugin plugin) {
            throw new UnsupportedOperationException("Not supported yet.");
        }
        
        public Plugin loadPlugin(final File file) throws UnknownDependencyException {
            throw new UnsupportedOperationException("Not supported yet.");
        }
        
        public Plugin[] loadPlugins(final File directory) {
            throw new UnsupportedOperationException("Not supported yet.");
        }
        
        public void disablePlugins() {
            throw new UnsupportedOperationException("Not supported yet.");
        }
        
        public void clearPlugins() {
            throw new UnsupportedOperationException("Not supported yet.");
        }
        
        public void callEvent(final Event event) throws IllegalStateException {
            Logger.getLogger("Minecraft").info("Called event " + event.getEventName());
            if (event instanceof PlayerJoinEvent) {
                for (final RegisteredListener listener : this.listeners) {
                    if (listener.getListener() instanceof FakeAccessor) {
                        final PlayerJoinEvent jEvent = (PlayerJoinEvent)event;
                        final FakeAccessor epl = (FakeAccessor)listener.getListener();
                        epl.onPlayerJoin(jEvent);
                        Logger.getLogger("Essentials").info("Sending join event to Essentials");
                        epl.getUser(jEvent.getPlayer());
                    }
                }
            }
        }
        
        public void registerEvents(final Listener listener, final Plugin plugin) {
            this.listeners.add(new RegisteredListener(listener, (EventExecutor)null, (EventPriority)null, plugin, false));
        }
        
        public void registerEvent(final Class<? extends Event> event, final Listener listener, final EventPriority priority, final EventExecutor executor, final Plugin plugin) {
            this.listeners.add(new RegisteredListener(listener, executor, priority, plugin, false));
        }
        
        public void registerEvent(final Class<? extends Event> event, final Listener listener, final EventPriority priority, final EventExecutor executor, final Plugin plugin, final boolean ignoreCancelled) {
            this.listeners.add(new RegisteredListener(listener, executor, priority, plugin, false));
        }
        
        public void enablePlugin(final Plugin plugin) {
            throw new UnsupportedOperationException("Not supported yet.");
        }
        
        public void disablePlugin(final Plugin plugin) {
            throw new UnsupportedOperationException("Not supported yet.");
        }
        
        public Permission getPermission(final String name) {
            throw new UnsupportedOperationException("Not supported yet.");
        }
        
        public void addPermission(final Permission perm) {
            throw new UnsupportedOperationException("Not supported yet.");
        }
        
        public void removePermission(final Permission perm) {
            throw new UnsupportedOperationException("Not supported yet.");
        }
        
        public void removePermission(final String name) {
            throw new UnsupportedOperationException("Not supported yet.");
        }
        
        public Set<Permission> getDefaultPermissions(final boolean op) {
            throw new UnsupportedOperationException("Not supported yet.");
        }
        
        public void recalculatePermissionDefaults(final Permission perm) {
            throw new UnsupportedOperationException("Not supported yet.");
        }
        
        public void subscribeToPermission(final String permission, final Permissible permissible) {
            throw new UnsupportedOperationException("Not supported yet.");
        }
        
        public void unsubscribeFromPermission(final String permission, final Permissible permissible) {
            throw new UnsupportedOperationException("Not supported yet.");
        }
        
        public Set<Permissible> getPermissionSubscriptions(final String permission) {
            throw new UnsupportedOperationException("Not supported yet.");
        }
        
        public void subscribeToDefaultPerms(final boolean op, final Permissible permissible) {
            throw new UnsupportedOperationException("Not supported yet.");
        }
        
        public void unsubscribeFromDefaultPerms(final boolean op, final Permissible permissible) {
            throw new UnsupportedOperationException("Not supported yet.");
        }
        
        public Set<Permissible> getDefaultPermSubscriptions(final boolean op) {
            throw new UnsupportedOperationException("Not supported yet.");
        }
        
        public Set<Permission> getPermissions() {
            throw new UnsupportedOperationException("Not supported yet.");
        }
        
        public boolean useTimings() {
            throw new UnsupportedOperationException("Not supported yet.");
        }
    }
}
