// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit;

import java.util.Optional;
import com.sk89q.worldedit.internal.command.CommandUtil;
import com.sk89q.worldedit.event.platform.CommandSuggestionEvent;
import com.destroystokyo.paper.event.server.AsyncTabCompleteEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.world.WorldInitEvent;
import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.sk89q.worldedit.util.lifecycle.Lifecycled;
import com.google.common.base.Preconditions;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.metadata.FixedMetadataValue;
import com.sk89q.worldedit.extent.inventory.BlockBag;
import com.sk89q.worldedit.session.SessionOwner;
import com.sk89q.worldedit.LocalSession;
import org.bukkit.entity.Player;
import com.sk89q.worldedit.event.platform.CommandEvent;
import com.google.common.base.Joiner;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.FileNotFoundException;
import com.sk89q.worldedit.event.platform.PlatformUnreadyEvent;
import com.fastasyncworldedit.core.Fawe;
import com.sk89q.worldedit.bukkit.adapter.AdapterLoadException;
import com.sk89q.worldedit.extension.platform.Capability;
import java.io.IOException;
import com.sk89q.worldedit.bukkit.adapter.BukkitImplLoader;
import org.bukkit.block.Biome;
import com.sk89q.worldedit.world.biome.BiomeType;
import org.bukkit.NamespacedKey;
import java.util.Iterator;
import com.sk89q.worldedit.world.item.ItemCategory;
import com.sk89q.worldedit.world.block.BlockCategory;
import org.bukkit.Tag;
import org.bukkit.Material;
import com.sk89q.worldedit.world.weather.WeatherTypes;
import com.sk89q.worldedit.world.gamemode.GameModes;
import java.util.Locale;
import org.bukkit.entity.EntityType;
import com.sk89q.worldedit.event.platform.PlatformReadyEvent;
import com.fastasyncworldedit.core.util.UpdateNotification;
import com.fastasyncworldedit.serverlib.ServerLib;
import com.sk89q.worldedit.bstats.bukkit.Metrics;
import com.sk89q.worldedit.bukkit.paperlib.PaperLib;
import org.bukkit.event.Listener;
import org.bukkit.plugin.messaging.PluginMessageListener;
import com.sk89q.wepif.PermissionsResolverManager;
import com.sk89q.worldedit.event.platform.PlatformsRegisteredEvent;
import com.fastasyncworldedit.bukkit.FaweBukkit;
import java.util.List;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.EditSession;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.world.World;
import com.sk89q.bukkit.util.ClassSourceValidator;
import java.nio.file.Path;
import org.bukkit.plugin.Plugin;
import com.sk89q.worldedit.internal.anvil.ChunkDeleter;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Paths;
import com.sk89q.util.yaml.YAMLProcessor;
import java.io.File;
import com.sk89q.worldedit.extension.platform.Platform;
import com.sk89q.worldedit.WorldEdit;
import org.bukkit.Bukkit;
import com.fastasyncworldedit.bukkit.BukkitPermissionAttachmentManager;
import com.sk89q.worldedit.bukkit.adapter.BukkitImplAdapter;
import com.sk89q.worldedit.util.lifecycle.SimpleLifecycled;
import org.apache.logging.log4j.Logger;
import org.bukkit.plugin.java.JavaPlugin;

public class WorldEditPlugin extends JavaPlugin
{
    private static final Logger LOGGER;
    public static final String CUI_PLUGIN_CHANNEL = "worldedit:cui";
    private static WorldEditPlugin INSTANCE;
    private static final int BSTATS_ID = 1403;
    private final SimpleLifecycled<BukkitImplAdapter> adapter;
    private BukkitServerInterface platform;
    private BukkitConfiguration config;
    private BukkitPermissionAttachmentManager permissionAttachmentManager;
    
    public WorldEditPlugin() {
        this.adapter = (SimpleLifecycled<BukkitImplAdapter>)SimpleLifecycled.invalid();
    }
    
    public void onLoad() {
        final Plugin[] plugins2;
        final Plugin[] plugins = plugins2 = Bukkit.getServer().getPluginManager().getPlugins();
        for (final Plugin p : plugins2) {
            if (p.getName().equals("WorldEdit")) {
                WorldEditPlugin.LOGGER.warn("You installed WorldEdit alongside FastAsyncWorldEdit. That is unneeded and will cause unforeseen issues, because FastAsyncWorldEdit already provides WorldEdit. Stop your server and delete the 'worldedit-bukkit' jar from your plugins folder.");
            }
        }
        WorldEditPlugin.INSTANCE = this;
        this.getDataFolder().mkdirs();
        final WorldEdit worldEdit = WorldEdit.getInstance();
        this.platform = new BukkitServerInterface(this, this.getServer());
        worldEdit.getPlatformManager().register(this.platform);
        this.migrateLegacyConfig();
        this.config = new BukkitConfiguration(new YAMLProcessor(new File(this.getDataFolder(), "worldedit-config.yml"), true), this);
        this.permissionAttachmentManager = new BukkitPermissionAttachmentManager(this);
        final Path delChunks = Paths.get(this.getDataFolder().getPath(), "delete_chunks.json");
        if (Files.exists(delChunks, new LinkOption[0])) {
            ChunkDeleter.runFromFile(delChunks, true);
        }
        if (this.getDataFolder().getParentFile().listFiles(file -> {
            if (file.getName().equals("DummyFawe.jar")) {
                file.delete();
                return true;
            }
            else {
                return false;
            }
        }).length > 0) {
            WorldEditPlugin.LOGGER.warn("DummyFawe detected and automatically deleted! This file is no longer necessary.");
        }
    }
    
    public void onEnable() {
        final ClassSourceValidator verifier = new ClassSourceValidator((Plugin)this);
        verifier.reportMismatches((List<Class<?>>)ImmutableList.of((Object)World.class, (Object)CommandManager.class, (Object)EditSession.class, (Object)Actor.class));
        new FaweBukkit((Plugin)this);
        this.config.load();
        WorldEdit.getInstance().getEventBus().post(new PlatformsRegisteredEvent());
        PermissionsResolverManager.initialize((Plugin)this);
        this.getServer().getMessenger().registerIncomingPluginChannel((Plugin)this, "worldedit:cui", (PluginMessageListener)new CUIChannelListener(this));
        this.getServer().getMessenger().registerOutgoingPluginChannel((Plugin)this, "worldedit:cui");
        this.getServer().getPluginManager().registerEvents((Listener)new WorldEditListener(this), (Plugin)this);
        if (PaperLib.isPaper()) {
            this.getServer().getPluginManager().registerEvents((Listener)new AsyncTabCompleteListener(), (Plugin)this);
        }
        this.initializeRegistries();
        if (Bukkit.getWorlds().isEmpty()) {
            this.setupPreWorldData();
            this.getServer().getPluginManager().registerEvents((Listener)new WorldInitListener(), (Plugin)this);
        }
        else {
            WorldEditPlugin.LOGGER.warn("Server reload detected. This may cause various issues with FastAsyncWorldEdit and dependent plugins. Reloading the server is not advised.");
            WorldEditPlugin.LOGGER.warn("For more information why reloading is bad, see https://madelinemiller.dev/blog/problem-with-reload/");
            try {
                this.setupPreWorldData();
                this.setupWorldData();
            }
            catch (final Throwable t) {}
        }
        new Metrics(this, 1403);
        ServerLib.checkUnsafeForks();
        UpdateNotification.doUpdateCheck();
    }
    
    private void setupPreWorldData() {
        this.loadAdapter();
        WorldEdit.getInstance().loadMappings();
    }
    
    private void setupWorldData() {
        this.setupTags();
        this.setupBiomes(false);
        WorldEdit.getInstance().getEventBus().post(new PlatformReadyEvent(this.platform));
    }
    
    private void initializeRegistries() {
        this.setupBiomes(true);
        final EntityType[] values = EntityType.values();
        for (int length = values.length, i = 0; i < length; ++i) {
            final EntityType entityType = values[i];
            final String mcid = entityType.getName();
            if (mcid != null) {
                final String lowerCaseMcId = mcid.toLowerCase(Locale.ROOT);
                com.sk89q.worldedit.world.entity.EntityType.REGISTRY.register("minecraft:" + lowerCaseMcId, new com.sk89q.worldedit.world.entity.EntityType("minecraft:" + lowerCaseMcId));
            }
        }
        GameModes.get("");
        WeatherTypes.get("");
    }
    
    private void setupTags() {
        try {
            for (final Tag<Material> blockTag : Bukkit.getTags("blocks", (Class)Material.class)) {
                BlockCategory.REGISTRY.register(blockTag.getKey().toString(), new BlockCategory(blockTag.getKey().toString()));
            }
            for (final Tag<Material> itemTag : Bukkit.getTags("items", (Class)Material.class)) {
                ItemCategory.REGISTRY.register(itemTag.getKey().toString(), new ItemCategory(itemTag.getKey().toString()));
            }
        }
        catch (final NoSuchMethodError ignored) {
            WorldEditPlugin.LOGGER.warn("The version of Spigot/Paper you are using doesn't support Tags. The usage of tags with WorldEdit will not work until you update.");
        }
    }
    
    private void setupBiomes(final boolean expectFail) {
        if (this.adapter.value().isPresent()) {
            for (final NamespacedKey biome : this.adapter.value().get().getRegisteredBiomes()) {
                BiomeType biomeType;
                if ((biomeType = BiomeType.REGISTRY.get(biome.toString())) == null) {
                    biomeType = new BiomeType(biome.toString());
                    BiomeType.REGISTRY.register(biome.toString(), biomeType);
                }
                biomeType.setLegacyId(this.adapter.value().get().getInternalBiomeId(biomeType));
            }
        }
        else {
            if (!expectFail) {
                WorldEditPlugin.LOGGER.warn("Failed to load biomes via adapter (not present). Will load via bukkit");
            }
            for (final Biome biome2 : Biome.values()) {
                if (!biome2.name().equals("CUSTOM")) {
                    final String lowerCaseBiome = biome2.getKey().toString().toLowerCase(Locale.ROOT);
                    if (BiomeType.REGISTRY.get(lowerCaseBiome) == null) {
                        BiomeType.REGISTRY.register(lowerCaseBiome, new BiomeType(lowerCaseBiome));
                    }
                }
            }
        }
    }
    
    private void loadAdapter() {
        final WorldEdit worldEdit = WorldEdit.getInstance();
        final BukkitImplLoader adapterLoader = new BukkitImplLoader();
        try {
            adapterLoader.addFromPath(this.getClass().getClassLoader());
        }
        catch (final IOException e) {
            WorldEditPlugin.LOGGER.warn("Failed to search path for Bukkit adapters");
        }
        try {
            adapterLoader.addFromJar(this.getFile());
        }
        catch (final IOException e) {
            WorldEditPlugin.LOGGER.warn("Failed to search " + this.getFile() + " for Bukkit adapters", (Throwable)e);
        }
        try {
            final BukkitImplAdapter bukkitAdapter = adapterLoader.loadAdapter();
            WorldEditPlugin.LOGGER.info("Using " + bukkitAdapter.getClass().getCanonicalName() + " as the Bukkit adapter");
            this.adapter.newValue(bukkitAdapter);
        }
        catch (final AdapterLoadException e2) {
            final Platform platform = worldEdit.getPlatformManager().queryCapability(Capability.WORLD_EDITING);
            if (platform instanceof BukkitServerInterface) {
                WorldEditPlugin.LOGGER.warn(e2.getMessage());
            }
            else {
                WorldEditPlugin.LOGGER.info("FastAsyncWorldEdit could not find a Bukkit adapter for this MC version, but it seems that you have another implementation of FastAsyncWorldEdit installed ({}) that handles the world editing.", (Object)platform.getPlatformName());
            }
            this.adapter.invalidate();
        }
    }
    
    public void onDisable() {
        Fawe.instance().onDisable();
        final WorldEdit worldEdit = WorldEdit.getInstance();
        worldEdit.getSessionManager().unload();
        if (this.platform != null) {
            worldEdit.getEventBus().post(new PlatformUnreadyEvent(this.platform));
            worldEdit.getPlatformManager().unregister(this.platform);
            this.platform.unregisterCommands();
        }
        if (this.config != null) {
            this.config.unload();
        }
        this.getServer().getScheduler().cancelTasks((Plugin)this);
    }
    
    protected void loadConfiguration() {
        this.config.unload();
        this.config.load();
        this.getPermissionsResolver().load();
    }
    
    protected void createDefaultConfiguration(final String name) {
        final File actual = new File(this.getDataFolder(), name);
        if (!actual.exists()) {
            try (final InputStream stream = this.getResource("defaults/" + name)) {
                if (stream == null) {
                    throw new FileNotFoundException();
                }
                this.copyDefaultConfig(stream, actual, name);
            }
            catch (final IOException e) {
                WorldEditPlugin.LOGGER.error("Unable to read default configuration: " + name);
            }
        }
    }
    
    private void migrateLegacyConfig() {
        final File legacy = new File(this.getDataFolder(), "config-legacy.yml");
        if (legacy.exists()) {
            try {
                legacy.renameTo(new File(this.getDataFolder(), "worldedit-config.yml"));
                WorldEditPlugin.LOGGER.info("Migrated config-legacy.yml to worldedit-config.yml");
            }
            catch (final Exception e) {
                WorldEditPlugin.LOGGER.error("Unable to rename legacy config file", (Throwable)e);
            }
        }
        this.createDefaultConfiguration("worldedit-config.yml");
    }
    
    private void copyDefaultConfig(final InputStream input, final File actual, final String name) {
        try {
            final FileOutputStream output = new FileOutputStream(actual);
            try {
                final byte[] buf = new byte[8192];
                int length;
                while ((length = input.read(buf)) > 0) {
                    output.write(buf, 0, length);
                }
                WorldEditPlugin.LOGGER.info("Default configuration file written: " + name);
                output.close();
            }
            catch (final Throwable t) {
                try {
                    output.close();
                }
                catch (final Throwable exception) {
                    t.addSuppressed(exception);
                }
                throw t;
            }
        }
        catch (final IOException e) {
            WorldEditPlugin.LOGGER.warn("Failed to write default config file", (Throwable)e);
        }
    }
    
    public boolean onCommand(final CommandSender sender, final Command cmd, final String commandLabel, final String[] args) {
        final String[] split = new String[args.length + 1];
        System.arraycopy(args, 0, split, 1, args.length);
        split[0] = (commandLabel.startsWith("fastasyncworldedit:") ? commandLabel.replace("fastasyncworldedit:", "") : commandLabel);
        final CommandEvent event = new CommandEvent(this.wrapCommandSender(sender), Joiner.on(" ").join((Object[])split));
        this.getWorldEdit().getEventBus().post(event);
        return true;
    }
    
    public LocalSession getSession(final Player player) {
        return WorldEdit.getInstance().getSessionManager().get(this.wrapPlayer(player));
    }
    
    public EditSession createEditSession(final Player player) {
        final com.sk89q.worldedit.entity.Player wePlayer = this.wrapPlayer(player);
        final LocalSession session = WorldEdit.getInstance().getSessionManager().get(wePlayer);
        final BlockBag blockBag = session.getBlockBag(wePlayer);
        final EditSession editSession = WorldEdit.getInstance().newEditSessionBuilder().locatableActor(wePlayer).maxBlocks(session.getBlockChangeLimit()).blockBag(blockBag).build();
        editSession.enableStandardMode();
        return editSession;
    }
    
    public void remember(final Player player, final EditSession editSession) {
        final com.sk89q.worldedit.entity.Player wePlayer = this.wrapPlayer(player);
        final LocalSession session = WorldEdit.getInstance().getSessionManager().get(wePlayer);
        session.remember(editSession);
        editSession.close();
        WorldEdit.getInstance().flushBlockBag(wePlayer, editSession);
    }
    
    public BukkitConfiguration getLocalConfiguration() {
        return this.config;
    }
    
    public PermissionsResolverManager getPermissionsResolver() {
        return PermissionsResolverManager.getInstance();
    }
    
    public BukkitPermissionAttachmentManager getPermissionAttachmentManager() {
        return this.permissionAttachmentManager;
    }
    
    public BukkitPlayer wrapPlayer(final Player player) {
        BukkitPlayer wePlayer = this.getCachedPlayer(player);
        if (wePlayer == null) {
            synchronized (player) {
                wePlayer = this.getCachedPlayer(player);
                if (wePlayer == null) {
                    wePlayer = new BukkitPlayer(this, player);
                    player.setMetadata("WE", (MetadataValue)new FixedMetadataValue((Plugin)this, (Object)wePlayer));
                    return wePlayer;
                }
            }
        }
        return wePlayer;
    }
    
    BukkitPlayer getCachedPlayer(final Player player) {
        final List<MetadataValue> meta = player.getMetadata("WE");
        if (meta.isEmpty()) {
            return null;
        }
        return (BukkitPlayer)meta.get(0).value();
    }
    
    BukkitPlayer reCachePlayer(final Player player) {
        synchronized (player) {
            final BukkitPlayer wePlayer = new BukkitPlayer(this, player);
            player.setMetadata("WE", (MetadataValue)new FixedMetadataValue((Plugin)this, (Object)wePlayer));
            return wePlayer;
        }
    }
    
    public Actor wrapCommandSender(final CommandSender sender) {
        if (sender instanceof final Player player) {
            return this.wrapPlayer(player);
        }
        if (this.config.commandBlockSupport && sender instanceof BlockCommandSender) {
            return new BukkitBlockCommandSender(this, (BlockCommandSender)sender);
        }
        return new BukkitCommandSender(this, sender);
    }
    
    public BukkitServerInterface getInternalPlatform() {
        return this.platform;
    }
    
    public WorldEdit getWorldEdit() {
        return WorldEdit.getInstance();
    }
    
    public static WorldEditPlugin getInstance() {
        return (WorldEditPlugin)Preconditions.checkNotNull((Object)WorldEditPlugin.INSTANCE);
    }
    
    Lifecycled<BukkitImplAdapter> getLifecycledBukkitImplAdapter() {
        return this.adapter;
    }
    
    public BukkitImplAdapter getBukkitImplAdapter() {
        return this.adapter.value().orElse(null);
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
    
    private class WorldInitListener implements Listener
    {
        private boolean loaded;
        
        private WorldInitListener() {
            this.loaded = false;
        }
        
        @EventHandler(priority = EventPriority.LOWEST)
        public void onWorldInit(final WorldInitEvent event) {
            if (this.loaded) {
                return;
            }
            this.loaded = true;
            WorldEditPlugin.this.setupWorldData();
        }
    }
    
    private class AsyncTabCompleteListener implements Listener
    {
        AsyncTabCompleteListener() {
        }
        
        @EventHandler(ignoreCancelled = true)
        public void onAsyncTabComplete(final AsyncTabCompleteEvent event) {
            if (!event.isCommand()) {
                return;
            }
            final String buffer = event.getBuffer();
            final int firstSpace = buffer.indexOf(32);
            if (firstSpace < 0) {
                return;
            }
            String label = buffer.substring(0, firstSpace);
            label = (label.startsWith("/") ? label.substring(1) : label);
            final Optional<org.enginehub.piston.Command> command = WorldEdit.getInstance().getPlatformManager().getPlatformCommandManager().getCommandManager().getCommand(label);
            if (!command.isPresent()) {
                return;
            }
            final CommandSuggestionEvent suggestEvent = new CommandSuggestionEvent(WorldEditPlugin.this.wrapCommandSender(event.getSender()), buffer);
            WorldEditPlugin.this.getWorldEdit().getEventBus().post(suggestEvent);
            event.setCompletions((List)CommandUtil.fixSuggestions(buffer, suggestEvent.getSuggestions()));
            event.setHandled(true);
        }
    }
}
