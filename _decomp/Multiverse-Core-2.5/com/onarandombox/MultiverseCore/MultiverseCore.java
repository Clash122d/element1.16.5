// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore;

import com.onarandombox.MultiverseCore.api.MultiverseCoreConfig;
import org.bukkit.entity.Entity;
import org.bukkit.ChatColor;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import com.onarandombox.MultiverseCore.commands.GamerulesCommand;
import com.onarandombox.MultiverseCore.commands.GameruleCommand;
import com.onarandombox.MultiverseCore.commands.ScriptCommand;
import com.onarandombox.MultiverseCore.commands.CheckCommand;
import com.onarandombox.MultiverseCore.commands.GeneratorCommand;
import com.onarandombox.MultiverseCore.commands.SilentCommand;
import com.onarandombox.MultiverseCore.commands.DebugCommand;
import com.onarandombox.MultiverseCore.commands.EnvironmentCommand;
import com.onarandombox.MultiverseCore.commands.AnchorCommand;
import com.onarandombox.MultiverseCore.commands.ConfigCommand;
import com.onarandombox.MultiverseCore.commands.ModifyClearCommand;
import com.onarandombox.MultiverseCore.commands.ModifyRemoveCommand;
import com.onarandombox.MultiverseCore.commands.ModifySetCommand;
import com.onarandombox.MultiverseCore.commands.ModifyAddCommand;
import com.onarandombox.MultiverseCore.commands.PurgeCommand;
import com.onarandombox.MultiverseCore.commands.ModifyCommand;
import com.onarandombox.MultiverseCore.commands.ConfirmCommand;
import com.onarandombox.MultiverseCore.commands.RegenCommand;
import com.onarandombox.MultiverseCore.commands.DeleteCommand;
import com.onarandombox.MultiverseCore.commands.RemoveCommand;
import com.onarandombox.MultiverseCore.commands.LoadCommand;
import com.onarandombox.MultiverseCore.commands.UnloadCommand;
import com.onarandombox.MultiverseCore.commands.SpawnCommand;
import com.onarandombox.MultiverseCore.commands.WhoCommand;
import com.onarandombox.MultiverseCore.commands.TeleportCommand;
import com.onarandombox.MultiverseCore.commands.CoordCommand;
import com.onarandombox.MultiverseCore.commands.SetSpawnCommand;
import com.onarandombox.MultiverseCore.commands.ReloadCommand;
import com.onarandombox.MultiverseCore.commands.ImportCommand;
import com.onarandombox.MultiverseCore.commands.CloneCommand;
import com.onarandombox.MultiverseCore.commands.CreateCommand;
import com.onarandombox.MultiverseCore.commands.InfoCommand;
import com.onarandombox.MultiverseCore.commands.ListCommand;
import com.onarandombox.MultiverseCore.commands.VersionCommand;
import com.pneumaticraft.commandhandler.multiverse.Command;
import com.onarandombox.MultiverseCore.commands.HelpCommand;
import org.bukkit.Location;
import org.bukkit.Difficulty;
import me.main__.util.SerializationConfig.NoSuchPropertyException;
import org.bukkit.GameMode;
import java.util.Collection;
import java.util.Collections;
import org.bukkit.configuration.ConfigurationSection;
import java.util.LinkedHashMap;
import org.bukkit.configuration.InvalidConfigurationException;
import java.io.IOException;
import org.bukkit.configuration.Configuration;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.PluginManager;
import com.onarandombox.MultiverseCore.listeners.MVMapListener;
import com.onarandombox.MultiverseCore.destination.AnchorDestination;
import com.onarandombox.MultiverseCore.destination.BedDestination;
import com.onarandombox.MultiverseCore.destination.CannonDestination;
import com.onarandombox.MultiverseCore.destination.PlayerDestination;
import com.onarandombox.MultiverseCore.destination.ExactDestination;
import com.onarandombox.MultiverseCore.api.MVDestination;
import com.onarandombox.MultiverseCore.destination.WorldDestination;
import java.util.Iterator;
import java.util.Set;
import com.onarandombox.MultiverseCore.api.MultiverseWorld;
import java.util.HashSet;
import org.bukkit.World;
import org.mcstats.Metrics;
import com.onarandombox.MultiverseCore.listeners.MVPlayerChatListener;
import com.onarandombox.MultiverseCore.listeners.MVAsyncPlayerChatListener;
import java.util.logging.Level;
import com.pneumaticraft.commandhandler.multiverse.PermissionsInterface;
import com.onarandombox.MultiverseCore.utils.MVMessaging;
import org.bukkit.event.Listener;
import com.onarandombox.MultiverseCore.listeners.MVWorldInitListener;
import com.onarandombox.MultiverseCore.utils.VaultHandler;
import com.onarandombox.MultiverseCore.utils.SimpleSafeTTeleporter;
import com.onarandombox.MultiverseCore.utils.SimpleLocationManipulation;
import com.onarandombox.MultiverseCore.utils.SimpleBlockSafety;
import org.bukkit.plugin.Plugin;
import me.main__.util.SerializationConfig.SerializationConfig;
import com.dumptruckman.minecraft.util.Logging;
import org.bukkit.plugin.PluginDescriptionFile;
import org.bukkit.Server;
import org.bukkit.plugin.PluginLoader;
import com.onarandombox.MultiverseCore.utils.WorldManager;
import java.io.File;
import com.onarandombox.MultiverseCore.utils.UnsafeCallWrapper;
import com.onarandombox.MultiverseCore.api.SafeTTeleporter;
import com.onarandombox.MultiverseCore.api.LocationManipulation;
import com.onarandombox.MultiverseCore.api.BlockSafety;
import com.onarandombox.MultiverseCore.api.MultiverseMessaging;
import com.onarandombox.MultiverseCore.destination.DestinationFactory;
import buscript.Buscript;
import com.onarandombox.MultiverseCore.utils.MVEconomist;
import com.onarandombox.MultiverseCore.utils.MVPlayerSession;
import java.util.HashMap;
import com.onarandombox.MultiverseCore.listeners.MVChatListener;
import com.onarandombox.MultiverseCore.listeners.MVWorldListener;
import com.onarandombox.MultiverseCore.listeners.MVPortalListener;
import com.onarandombox.MultiverseCore.listeners.MVWeatherListener;
import com.onarandombox.MultiverseCore.listeners.MVEntityListener;
import com.onarandombox.MultiverseCore.listeners.MVPlayerListener;
import com.onarandombox.MultiverseCore.api.MVWorldManager;
import org.bukkit.configuration.file.FileConfiguration;
import com.onarandombox.MultiverseCore.utils.MVPermissions;
import com.pneumaticraft.commandhandler.multiverse.CommandHandler;
import com.onarandombox.MultiverseCore.utils.AnchorManager;
import java.util.Map;
import com.onarandombox.MultiverseCore.api.Core;
import com.onarandombox.MultiverseCore.api.MVPlugin;
import org.bukkit.plugin.java.JavaPlugin;

public class MultiverseCore extends JavaPlugin implements MVPlugin, Core
{
    private static final int PROTOCOL = 20;
    private static Map<String, String> teleportQueue;
    private AnchorManager anchorManager;
    private volatile MultiverseCoreConfiguration config;
    private CommandHandler commandHandler;
    private static final String LOG_TAG = "[Multiverse-Core]";
    private MVPermissions ph;
    private FileConfiguration multiverseConfig;
    private final MVWorldManager worldManager;
    private final MVPlayerListener playerListener;
    private final MVEntityListener entityListener;
    private final MVWeatherListener weatherListener;
    private final MVPortalListener portalListener;
    private final MVWorldListener worldListener;
    private MVChatListener chatListener;
    private HashMap<String, MVPlayerSession> playerSessions;
    private MVEconomist economist;
    private Buscript buscript;
    private int pluginCount;
    private DestinationFactory destFactory;
    private MultiverseMessaging messaging;
    private BlockSafety blockSafety;
    private LocationManipulation locationManipulation;
    private SafeTTeleporter safeTTeleporter;
    private UnsafeCallWrapper unsafeCallWrapper;
    private File serverFolder;
    private static final char PATH_SEPARATOR = '\uf8ff';
    
    static {
        MultiverseCore.teleportQueue = new HashMap<String, String>();
    }
    
    public MultiverseCore() {
        this.anchorManager = new AnchorManager(this);
        this.multiverseConfig = null;
        this.worldManager = new WorldManager(this);
        this.playerListener = new MVPlayerListener(this);
        this.entityListener = new MVEntityListener(this);
        this.weatherListener = new MVWeatherListener(this);
        this.portalListener = new MVPortalListener(this);
        this.worldListener = new MVWorldListener(this);
        this.serverFolder = new File(System.getProperty("user.dir"));
    }
    
    @Deprecated
    public MultiverseCore(final PluginLoader loader, final Server server, final PluginDescriptionFile description, final File dataFolder, final File file) {
        super(loader, server, description, dataFolder, file);
        this.anchorManager = new AnchorManager(this);
        this.multiverseConfig = null;
        this.worldManager = new WorldManager(this);
        this.playerListener = new MVPlayerListener(this);
        this.entityListener = new MVEntityListener(this);
        this.weatherListener = new MVWeatherListener(this);
        this.portalListener = new MVPortalListener(this);
        this.worldListener = new MVWorldListener(this);
        this.serverFolder = new File(System.getProperty("user.dir"));
    }
    
    public static String getPlayerTeleporter(final String playerName) {
        if (MultiverseCore.teleportQueue.containsKey(playerName)) {
            final String teleportee = MultiverseCore.teleportQueue.get(playerName);
            MultiverseCore.teleportQueue.remove(playerName);
            return teleportee;
        }
        return null;
    }
    
    public static void addPlayerToTeleportQueue(final String teleporter, final String teleportee) {
        Logging.finest("Adding mapping '%s' => '%s' to teleport queue", teleporter, teleportee);
        MultiverseCore.teleportQueue.put(teleportee, teleporter);
    }
    
    public String toString() {
        return "The Multiverse-Core Plugin";
    }
    
    @Deprecated
    public String dumpVersionInfo(final String buffer) {
        return buffer;
    }
    
    public MultiverseCore getCore() {
        return this;
    }
    
    public void setCore(final MultiverseCore core) {
    }
    
    public int getProtocolVersion() {
        return 20;
    }
    
    public void onLoad() {
        SerializationConfig.registerAll(MultiverseCoreConfiguration.class);
        SerializationConfig.registerAll(WorldProperties.class);
        this.getDataFolder().mkdirs();
        Logging.init((Plugin)this);
        SerializationConfig.initLogging(Logging.getLogger());
        this.blockSafety = new SimpleBlockSafety(this);
        this.locationManipulation = new SimpleLocationManipulation();
        this.safeTTeleporter = new SimpleSafeTTeleporter(this);
        this.unsafeCallWrapper = new UnsafeCallWrapper(this);
    }
    
    @Deprecated
    public VaultHandler getVaultHandler() {
        return this.getEconomist().getVaultHandler();
    }
    
    public MVEconomist getEconomist() {
        return this.economist;
    }
    
    public void onEnable() {
        this.getServer().getPluginManager().registerEvents((Listener)new MVWorldInitListener(this), (Plugin)this);
        this.messaging = new MVMessaging();
        this.economist = new MVEconomist((Plugin)this);
        this.worldManager.getDefaultWorldGenerators();
        this.registerEvents();
        this.ph = new MVPermissions(this);
        this.commandHandler = new CommandHandler((Plugin)this, this.ph);
        this.registerCommands();
        this.initializeDestinationFactory();
        this.playerSessions = new HashMap<String, MVPlayerSession>();
        this.loadConfigs();
        if (this.multiverseConfig != null) {
            Logging.setDebugLevel(this.getMVConfig().getGlobalDebug());
            Logging.setShowingConfig(!this.getMVConfig().getSilentStart());
            this.worldManager.loadDefaultWorlds();
            this.worldManager.loadWorlds(true);
        }
        else {
            this.log(Level.SEVERE, "Your configs were not loaded. Very little will function in Multiverse.");
        }
        System.out.println(this.multiverseConfig == null);
        this.anchorManager.loadAnchors();
        this.worldManager.setFirstSpawnWorld(this.getMVConfig().getFirstSpawnWorld());
        try {
            this.getMVConfig().setFirstSpawnWorld(this.worldManager.getFirstSpawnWorld().getName());
        }
        catch (final NullPointerException ex) {}
        this.saveMVConfig();
        try {
            Class.forName("org.bukkit.event.player.AsyncPlayerChatEvent");
        }
        catch (final ClassNotFoundException e) {
            this.getMVConfig().setUseAsyncChat(false);
        }
        if (this.getMVConfig().getUseAsyncChat()) {
            this.chatListener = new MVAsyncPlayerChatListener(this, this.playerListener);
        }
        else {
            this.chatListener = new MVPlayerChatListener(this, this.playerListener);
        }
        this.getServer().getPluginManager().registerEvents((Listener)this.chatListener, (Plugin)this);
        this.initializeBuscript();
        this.setupMetrics();
        Logging.config("Version %s (API v%s) Enabled - By %s", this.getDescription().getVersion(), 20, this.getAuthors());
    }
    
    private void initializeBuscript() {
        this.buscript = new Buscript((Plugin)this);
        this.buscript.getGlobalScope().put("multiverse", this.buscript.getGlobalScope(), this);
    }
    
    private void setupMetrics() {
        try {
            final Metrics m = new Metrics((Plugin)this);
            final Metrics.Graph envGraph = m.createGraph("Worlds by environment");
            World.Environment[] values;
            for (int length = (values = World.Environment.values()).length, i = 0; i < length; ++i) {
                final World.Environment env = values[i];
                envGraph.addPlotter(new EnvironmentPlotter(this, env));
            }
            final Metrics.Graph loadedWorldsGraph = m.createGraph("Worlds by environment");
            loadedWorldsGraph.addPlotter(new Metrics.Plotter("Loaded worlds") {
                @Override
                public int getValue() {
                    return MultiverseCore.this.getMVWorldManager().getMVWorlds().size();
                }
            });
            loadedWorldsGraph.addPlotter(new Metrics.Plotter("Total number of worlds") {
                @Override
                public int getValue() {
                    return MultiverseCore.this.getMVWorldManager().getMVWorlds().size() + MultiverseCore.this.getMVWorldManager().getUnloadedWorlds().size();
                }
            });
            final Set<String> gens = new HashSet<String>();
            for (final MultiverseWorld w : this.getMVWorldManager().getMVWorlds()) {
                gens.add(w.getGenerator());
            }
            gens.remove(null);
            gens.remove("null");
            final Metrics.Graph genGraph = m.createGraph("Custom Generators");
            for (final String gen : gens) {
                genGraph.addPlotter(new GeneratorPlotter(this, gen));
            }
            m.start();
            this.log(Level.FINE, "Metrics have run!");
        }
        catch (final Exception e) {
            this.log(Level.WARNING, "There was an issue while enabling metrics: " + e.getMessage());
        }
    }
    
    private void initializeDestinationFactory() {
        (this.destFactory = new DestinationFactory(this)).registerDestinationType(WorldDestination.class, "");
        this.destFactory.registerDestinationType(WorldDestination.class, "w");
        this.destFactory.registerDestinationType(ExactDestination.class, "e");
        this.destFactory.registerDestinationType(PlayerDestination.class, "pl");
        this.destFactory.registerDestinationType(CannonDestination.class, "ca");
        this.destFactory.registerDestinationType(BedDestination.class, "b");
        this.destFactory.registerDestinationType(AnchorDestination.class, "a");
    }
    
    private void registerEvents() {
        final PluginManager pm = this.getServer().getPluginManager();
        pm.registerEvents((Listener)this.playerListener, (Plugin)this);
        pm.registerEvents((Listener)this.entityListener, (Plugin)this);
        pm.registerEvents((Listener)this.weatherListener, (Plugin)this);
        pm.registerEvents((Listener)this.portalListener, (Plugin)this);
        pm.registerEvents((Listener)this.worldListener, (Plugin)this);
        pm.registerEvents((Listener)new MVMapListener(this), (Plugin)this);
    }
    
    public void loadConfigs() {
        this.multiverseConfig = (FileConfiguration)YamlConfiguration.loadConfiguration(new File(this.getDataFolder(), "config.yml"));
        final InputStream resourceURL = this.getClass().getResourceAsStream("/defaults/config.yml");
        try {
            final Configuration coreDefaults = (Configuration)YamlConfiguration.loadConfiguration((Reader)new BufferedReader(new InputStreamReader(resourceURL, "UTF-8")));
            this.multiverseConfig.setDefaults(coreDefaults);
        }
        catch (final UnsupportedEncodingException e) {
            Logging.severe("Couldn't load default config with UTF-8 encoding. Details follow:", new Object[0]);
            e.printStackTrace();
            Logging.severe("Default configs NOT loaded.", new Object[0]);
        }
        this.multiverseConfig.options().copyDefaults(false);
        this.multiverseConfig.options().copyHeader(true);
        MultiverseCoreConfiguration wantedConfig = null;
        Label_0200: {
            try {
                wantedConfig = (MultiverseCoreConfiguration)this.multiverseConfig.get("multiverse-configuration");
            }
            catch (final Exception ex) {
                break Label_0200;
            }
            finally {
                this.config = ((wantedConfig == null) ? new MultiverseCoreConfiguration() : wantedConfig);
            }
            this.config = ((wantedConfig == null) ? new MultiverseCoreConfiguration() : wantedConfig);
        }
        this.migrateWorldConfig();
        this.worldManager.loadWorldConfig(new File(this.getDataFolder(), "worlds.yml"));
        this.messaging.setCooldown(this.getMVConfig().getMessageCooldown());
        this.multiverseConfig.set("enforcegamemodes", (Object)null);
        this.multiverseConfig.set("bedrespawn", (Object)null);
        this.multiverseConfig.set("opfallback", (Object)null);
        this.migrate22Values();
        this.saveMVConfigs();
    }
    
    private void migrate22Values() {
        if (this.multiverseConfig.isSet("worldnameprefix")) {
            Logging.config("Migrating 'worldnameprefix'...", new Object[0]);
            this.getMVConfig().setPrefixChat(this.multiverseConfig.getBoolean("worldnameprefix"));
            this.multiverseConfig.set("worldnameprefix", (Object)null);
        }
        if (this.multiverseConfig.isSet("firstspawnworld")) {
            Logging.config("Migrating 'firstspawnworld'...", new Object[0]);
            this.getMVConfig().setFirstSpawnWorld(this.multiverseConfig.getString("firstspawnworld"));
            this.multiverseConfig.set("firstspawnworld", (Object)null);
        }
        if (this.multiverseConfig.isSet("enforceaccess")) {
            Logging.config("Migrating 'enforceaccess'...", new Object[0]);
            this.getMVConfig().setEnforceAccess(this.multiverseConfig.getBoolean("enforceaccess"));
            this.multiverseConfig.set("enforceaccess", (Object)null);
        }
        if (this.multiverseConfig.isSet("displaypermerrors")) {
            Logging.config("Migrating 'displaypermerrors'...", new Object[0]);
            this.getMVConfig().setDisplayPermErrors(this.multiverseConfig.getBoolean("displaypermerrors"));
            this.multiverseConfig.set("displaypermerrors", (Object)null);
        }
        if (this.multiverseConfig.isSet("teleportintercept")) {
            Logging.config("Migrating 'teleportintercept'...", new Object[0]);
            this.getMVConfig().setTeleportIntercept(this.multiverseConfig.getBoolean("teleportintercept"));
            this.multiverseConfig.set("teleportintercept", (Object)null);
        }
        if (this.multiverseConfig.isSet("firstspawnoverride")) {
            Logging.config("Migrating 'firstspawnoverride'...", new Object[0]);
            this.getMVConfig().setFirstSpawnOverride(this.multiverseConfig.getBoolean("firstspawnoverride"));
            this.multiverseConfig.set("firstspawnoverride", (Object)null);
        }
        if (this.multiverseConfig.isSet("messagecooldown")) {
            Logging.config("Migrating 'messagecooldown'...", new Object[0]);
            this.getMVConfig().setMessageCooldown(this.multiverseConfig.getInt("messagecooldown"));
            this.multiverseConfig.set("messagecooldown", (Object)null);
        }
        if (this.multiverseConfig.isSet("debug")) {
            Logging.config("Migrating 'debug'...", new Object[0]);
            this.getMVConfig().setGlobalDebug(this.multiverseConfig.getInt("debug"));
            this.multiverseConfig.set("debug", (Object)null);
        }
        if (this.multiverseConfig.isSet("version")) {
            Logging.config("Migrating 'version'...", new Object[0]);
            this.multiverseConfig.set("version", (Object)null);
        }
    }
    
    private void migrateWorldConfig() {
        final FileConfiguration wconf = (FileConfiguration)new YamlConfiguration();
        wconf.options().pathSeparator('\uf8ff');
        final File worldsFile = new File(this.getDataFolder(), "worlds.yml");
        try {
            wconf.load(worldsFile);
        }
        catch (final IOException e) {
            this.log(Level.WARNING, "Cannot load worlds.yml");
        }
        catch (final InvalidConfigurationException e2) {
            this.log(Level.WARNING, "Your worlds.yml is invalid!");
        }
        if (!wconf.isConfigurationSection("worlds")) {
            this.log(Level.FINE, "No worlds to migrate!");
            return;
        }
        final Map<String, Object> values = wconf.getConfigurationSection("worlds").getValues(false);
        boolean wasChanged = false;
        final Map<String, Object> newValues = new LinkedHashMap<String, Object>(values.size());
        for (final Map.Entry<String, Object> entry : values.entrySet()) {
            if (entry.getValue() instanceof WorldProperties) {
                newValues.put(entry.getKey(), entry.getValue());
            }
            else if (entry.getValue() instanceof ConfigurationSection) {
                this.log(Level.FINE, "Migrating: " + entry.getKey());
                final WorldProperties world = new WorldProperties(Collections.EMPTY_MAP);
                final ConfigurationSection section = entry.getValue();
                if (section.isConfigurationSection("animals")) {
                    final ConfigurationSection animalSection = section.getConfigurationSection("animals");
                    if (animalSection.contains("spawn")) {
                        if (animalSection.isBoolean("spawn")) {
                            world.setAllowAnimalSpawn(animalSection.getBoolean("spawn"));
                        }
                        else {
                            world.setAllowAnimalSpawn(Boolean.parseBoolean(animalSection.getString("spawn")));
                        }
                    }
                    if (animalSection.isList("exceptions")) {
                        world.getAnimalList().clear();
                        world.getAnimalList().addAll(animalSection.getStringList("exceptions"));
                    }
                }
                if (section.isConfigurationSection("monsters")) {
                    final ConfigurationSection monsterSection = section.getConfigurationSection("monsters");
                    if (monsterSection.contains("spawn")) {
                        if (monsterSection.isBoolean("spawn")) {
                            world.setAllowMonsterSpawn(monsterSection.getBoolean("spawn"));
                        }
                        else {
                            world.setAllowMonsterSpawn(Boolean.parseBoolean(monsterSection.getString("spawn")));
                        }
                    }
                    if (monsterSection.isList("exceptions")) {
                        world.getMonsterList().clear();
                        world.getMonsterList().addAll(monsterSection.getStringList("exceptions"));
                    }
                }
                if (section.isConfigurationSection("entryfee")) {
                    final ConfigurationSection feeSection = section.getConfigurationSection("entryfee");
                    if (feeSection.isInt("currency")) {
                        world.setCurrency(feeSection.getInt("currency"));
                    }
                    if (feeSection.isDouble("amount")) {
                        world.setPrice(feeSection.getDouble("amount"));
                    }
                    else if (feeSection.isInt("amount")) {
                        world.setPrice(feeSection.getInt("amount"));
                    }
                }
                if (section.isBoolean("pvp")) {
                    world.setPVPMode(section.getBoolean("pvp"));
                }
                if (section.isConfigurationSection("alias")) {
                    final ConfigurationSection aliasSection = section.getConfigurationSection("alias");
                    if (aliasSection.isString("color")) {
                        world.setColor(aliasSection.getString("color"));
                    }
                    if (aliasSection.isString("name")) {
                        world.setAlias(aliasSection.getString("name"));
                    }
                }
                if (section.isList("worldblacklist")) {
                    world.getWorldBlacklist().clear();
                    world.getWorldBlacklist().addAll(section.getStringList("worldblacklist"));
                }
                if (section.isDouble("scale")) {
                    world.setScaling(section.getDouble("scale"));
                }
                if (section.isString("gamemode")) {
                    final GameMode gameMode = GameMode.valueOf(section.getString("gamemode").toUpperCase());
                    if (gameMode != null) {
                        world.setGameMode(gameMode);
                    }
                }
                if (section.isBoolean("hunger")) {
                    world.setHunger(section.getBoolean("hunger"));
                }
                if (section.isBoolean("hidden")) {
                    world.setHidden(section.getBoolean("hidden"));
                }
                if (section.isBoolean("autoheal")) {
                    world.setAutoHeal(section.getBoolean("autoheal"));
                }
                if (section.isString("portalform")) {
                    try {
                        world.setProperty("portalform", section.getString("portalform"), true);
                    }
                    catch (final NoSuchPropertyException e3) {
                        throw new RuntimeException("Who forgot to update the migrator?", e3);
                    }
                }
                if (section.isString("environment")) {
                    try {
                        world.setProperty("environment", section.getString("environment"), true);
                    }
                    catch (final NoSuchPropertyException e3) {
                        throw new RuntimeException("Who forgot to update the migrator?", e3);
                    }
                }
                if (section.isString("generator")) {
                    world.setGenerator(section.getString("generator"));
                }
                if (section.isLong("seed")) {
                    world.setSeed(section.getLong("seed"));
                }
                if (section.isBoolean("allowweather")) {
                    world.setEnableWeather(section.getBoolean("allowweather"));
                }
                if (section.isBoolean("adjustspawn")) {
                    world.setAdjustSpawn(section.getBoolean("adjustspawn"));
                }
                if (section.isBoolean("autoload")) {
                    world.setAutoLoad(section.getBoolean("autoload"));
                }
                if (section.isBoolean("bedrespawn")) {
                    world.setBedRespawn(section.getBoolean("bedrespawn"));
                }
                if (section.isConfigurationSection("spawn")) {
                    final ConfigurationSection spawnSect = section.getConfigurationSection("spawn");
                    final Location spawnLoc = new MVWorld.NullLocation();
                    if (spawnSect.isDouble("yaw")) {
                        spawnLoc.setYaw((float)spawnSect.getDouble("yaw"));
                    }
                    if (spawnSect.isDouble("pitch")) {
                        spawnLoc.setPitch((float)spawnSect.getDouble("pitch"));
                    }
                    if (spawnSect.isDouble("x")) {
                        spawnLoc.setX(spawnSect.getDouble("x"));
                    }
                    if (spawnSect.isDouble("y")) {
                        spawnLoc.setY(spawnSect.getDouble("y"));
                    }
                    if (spawnSect.isDouble("z")) {
                        spawnLoc.setZ(spawnSect.getDouble("z"));
                    }
                    world.setSpawnLocation(spawnLoc);
                }
                if (section.isString("difficulty")) {
                    Difficulty difficulty;
                    try {
                        difficulty = Difficulty.valueOf(section.getString("difficulty").toUpperCase());
                    }
                    catch (final IllegalArgumentException e4) {
                        this.log(Level.WARNING, "Could not parse difficulty: " + section.getString("difficulty"));
                        this.log(Level.WARNING, "Setting world " + entry.getKey() + " difficulty to NORMAL");
                        difficulty = Difficulty.NORMAL;
                    }
                    if (difficulty != null) {
                        world.setDifficulty(difficulty);
                    }
                }
                if (section.isBoolean("keepspawninmemory")) {
                    world.setKeepSpawnInMemory(section.getBoolean("keepspawninmemory"));
                }
                newValues.put(entry.getKey(), world);
                wasChanged = true;
            }
            else {
                this.log(Level.WARNING, "Removing unknown entry in the config: " + entry);
                wasChanged = true;
            }
        }
        if (wasChanged) {
            wconf.set("worlds", (Object)null);
            final ConfigurationSection rootSection = wconf.createSection("worlds");
            for (final Map.Entry<String, Object> entry2 : newValues.entrySet()) {
                rootSection.set((String)entry2.getKey(), entry2.getValue());
            }
            try {
                wconf.save(new File(this.getDataFolder(), "worlds.yml"));
            }
            catch (final IOException e5) {
                e5.printStackTrace();
            }
        }
    }
    
    public MultiverseMessaging getMessaging() {
        return this.messaging;
    }
    
    private void registerCommands() {
        this.commandHandler.registerCommand(new HelpCommand(this));
        this.commandHandler.registerCommand(new VersionCommand(this));
        this.commandHandler.registerCommand(new ListCommand(this));
        this.commandHandler.registerCommand(new InfoCommand(this));
        this.commandHandler.registerCommand(new CreateCommand(this));
        this.commandHandler.registerCommand(new CloneCommand(this));
        this.commandHandler.registerCommand(new ImportCommand(this));
        this.commandHandler.registerCommand(new ReloadCommand(this));
        this.commandHandler.registerCommand(new SetSpawnCommand(this));
        this.commandHandler.registerCommand(new CoordCommand(this));
        this.commandHandler.registerCommand(new TeleportCommand(this));
        this.commandHandler.registerCommand(new WhoCommand(this));
        this.commandHandler.registerCommand(new SpawnCommand(this));
        this.commandHandler.registerCommand(new UnloadCommand(this));
        this.commandHandler.registerCommand(new LoadCommand(this));
        this.commandHandler.registerCommand(new RemoveCommand(this));
        this.commandHandler.registerCommand(new DeleteCommand(this));
        this.commandHandler.registerCommand(new RegenCommand(this));
        this.commandHandler.registerCommand(new ConfirmCommand(this));
        this.commandHandler.registerCommand(new ModifyCommand(this));
        this.commandHandler.registerCommand(new PurgeCommand(this));
        this.commandHandler.registerCommand(new ModifyAddCommand(this));
        this.commandHandler.registerCommand(new ModifySetCommand(this));
        this.commandHandler.registerCommand(new ModifyRemoveCommand(this));
        this.commandHandler.registerCommand(new ModifyClearCommand(this));
        this.commandHandler.registerCommand(new ConfigCommand(this));
        this.commandHandler.registerCommand(new AnchorCommand(this));
        this.commandHandler.registerCommand(new EnvironmentCommand(this));
        this.commandHandler.registerCommand(new DebugCommand(this));
        this.commandHandler.registerCommand(new SilentCommand(this));
        this.commandHandler.registerCommand(new GeneratorCommand(this));
        this.commandHandler.registerCommand(new CheckCommand(this));
        this.commandHandler.registerCommand(new ScriptCommand(this));
        this.commandHandler.registerCommand(new GameruleCommand(this));
        this.commandHandler.registerCommand(new GamerulesCommand(this));
    }
    
    public void onDisable() {
        this.saveMVConfigs();
        Logging.shutdown();
    }
    
    public MVPlayerSession getPlayerSession(final Player player) {
        if (this.playerSessions.containsKey(player.getName())) {
            return this.playerSessions.get(player.getName());
        }
        this.playerSessions.put(player.getName(), new MVPlayerSession(player, this.getMVConfig()));
        return this.playerSessions.get(player.getName());
    }
    
    @Deprecated
    public com.onarandombox.MultiverseCore.utils.SafeTTeleporter getTeleporter() {
        return new com.onarandombox.MultiverseCore.utils.SafeTTeleporter(this);
    }
    
    public MVPermissions getMVPerms() {
        return this.ph;
    }
    
    public boolean onCommand(final CommandSender sender, final org.bukkit.command.Command command, final String commandLabel, final String[] args) {
        if (!this.isEnabled()) {
            sender.sendMessage("This plugin is Disabled!");
            return true;
        }
        final ArrayList<String> allArgs = new ArrayList<String>(Arrays.asList(args));
        allArgs.add(0, command.getName());
        try {
            return this.commandHandler.locateAndRunCommand(sender, allArgs, this.getMVConfig().getDisplayPermErrors());
        }
        catch (final Exception e) {
            e.printStackTrace();
            sender.sendMessage(ChatColor.RED + "An internal error occurred when attempting to perform this command.");
            if (sender.isOp()) {
                sender.sendMessage(ChatColor.RED + "Details were printed to the server console and logs, please add that to your bug report.");
            }
            else {
                sender.sendMessage(ChatColor.RED + "Try again and contact the server owner or an admin if this problem persists.");
            }
            return true;
        }
    }
    
    public void log(final Level level, final String msg) {
        Logging.log(level, msg, new Object[0]);
    }
    
    @Deprecated
    public static void staticLog(final Level level, final String msg) {
        Logging.log(level, msg, new Object[0]);
    }
    
    @Deprecated
    public static void staticDebugLog(final Level level, final String msg) {
        Logging.log(level, msg, new Object[0]);
    }
    
    public String getAuthors() {
        String authors = "";
        final List<String> auths = this.getDescription().getAuthors();
        if (auths.size() == 0) {
            return "";
        }
        if (auths.size() == 1) {
            return auths.get(0);
        }
        for (int i = 0; i < auths.size(); ++i) {
            if (i == this.getDescription().getAuthors().size() - 1) {
                authors = String.valueOf(authors) + " and " + this.getDescription().getAuthors().get(i);
            }
            else {
                authors = String.valueOf(authors) + ", " + this.getDescription().getAuthors().get(i);
            }
        }
        return authors.substring(2);
    }
    
    public CommandHandler getCommandHandler() {
        return this.commandHandler;
    }
    
    public String getTag() {
        return "[Multiverse-Core]";
    }
    
    public void showNotMVWorldMessage(final CommandSender sender, final String worldName) {
        sender.sendMessage("Multiverse doesn't know about " + ChatColor.DARK_AQUA + worldName + ChatColor.WHITE + " yet.");
        sender.sendMessage("Type " + ChatColor.DARK_AQUA + "/mv import ?" + ChatColor.WHITE + " for help!");
    }
    
    public void removePlayerSession(final Player player) {
        if (this.playerSessions.containsKey(player.getName())) {
            this.playerSessions.remove(player.getName());
        }
    }
    
    public int getPluginCount() {
        return this.pluginCount;
    }
    
    public void incrementPluginCount() {
        ++this.pluginCount;
    }
    
    public void decrementPluginCount() {
        --this.pluginCount;
    }
    
    public DestinationFactory getDestFactory() {
        return this.destFactory;
    }
    
    public void teleportPlayer(final CommandSender teleporter, final Player p, final Location l) {
        this.getSafeTTeleporter().safelyTeleport(teleporter, (Entity)p, l, false);
    }
    
    public File getServerFolder() {
        return this.serverFolder;
    }
    
    public void setServerFolder(final File newServerFolder) {
        if (!newServerFolder.isDirectory()) {
            throw new IllegalArgumentException("That's not a folder!");
        }
        this.serverFolder = newServerFolder;
    }
    
    public MVWorldManager getMVWorldManager() {
        return this.worldManager;
    }
    
    public MVPlayerListener getPlayerListener() {
        return this.playerListener;
    }
    
    public MVChatListener getChatListener() {
        return this.chatListener;
    }
    
    public MVEntityListener getEntityListener() {
        return this.entityListener;
    }
    
    public MVWeatherListener getWeatherListener() {
        return this.weatherListener;
    }
    
    public boolean saveMVConfig() {
        if (this.multiverseConfig == null) {
            this.log(Level.SEVERE, "Could not save Multiverse config.yml config.");
            return false;
        }
        try {
            this.multiverseConfig.set("multiverse-configuration", (Object)this.getMVConfig());
            this.multiverseConfig.save(new File(this.getDataFolder(), "config.yml"));
            return true;
        }
        catch (final IOException e) {
            this.log(Level.SEVERE, "Could not save Multiverse config.yml config. Please check your file permissions.");
            return false;
        }
    }
    
    public boolean saveWorldConfig() {
        return this.worldManager.saveWorldsConfig();
    }
    
    public boolean saveMVConfigs() {
        return this.saveMVConfig() && this.saveWorldConfig();
    }
    
    public Boolean deleteWorld(final String name) {
        return this.worldManager.deleteWorld(name);
    }
    
    public Boolean cloneWorld(final String oldName, final String newName, final String generator) {
        return this.worldManager.cloneWorld(oldName, newName, generator);
    }
    
    @Deprecated
    public Boolean regenWorld(final String name, final Boolean useNewSeed, final Boolean randomSeed, final String seed) {
        return this.worldManager.regenWorld(name, useNewSeed, randomSeed, seed);
    }
    
    public AnchorManager getAnchorManager() {
        return this.anchorManager;
    }
    
    public BlockSafety getBlockSafety() {
        return this.blockSafety;
    }
    
    public void setBlockSafety(final BlockSafety bs) {
        if (bs == null) {
            throw new NullPointerException("block safety may not be null.");
        }
        this.blockSafety = bs;
    }
    
    public LocationManipulation getLocationManipulation() {
        return this.locationManipulation;
    }
    
    public void setLocationManipulation(final LocationManipulation locationManipulation) {
        this.locationManipulation = locationManipulation;
    }
    
    public SafeTTeleporter getSafeTTeleporter() {
        return this.safeTTeleporter;
    }
    
    public void setSafeTTeleporter(final SafeTTeleporter safeTTeleporter) {
        this.safeTTeleporter = safeTTeleporter;
    }
    
    public MultiverseCoreConfig getMVConfig() {
        return this.config;
    }
    
    @Deprecated
    public static MultiverseCoreConfiguration getStaticConfig() {
        return MultiverseCoreConfiguration.getInstance();
    }
    
    public Buscript getScriptAPI() {
        return this.buscript;
    }
    
    public UnsafeCallWrapper getUnsafeCallWrapper() {
        return this.unsafeCallWrapper;
    }
    
    private static final class EnvironmentPlotter extends Metrics.Plotter
    {
        private MultiverseCore core;
        private final World.Environment env;
        
        public EnvironmentPlotter(final MultiverseCore core, final World.Environment env) {
            super(envToString(env));
            this.core = core;
            this.env = env;
        }
        
        private static String envToString(final World.Environment env) {
            return env.name().toUpperCase().charAt(0) + env.name().toLowerCase().substring(1);
        }
        
        @Override
        public int getValue() {
            int count = 0;
            for (final MultiverseWorld w : this.core.getMVWorldManager().getMVWorlds()) {
                if (w.getEnvironment() == this.env) {
                    ++count;
                }
            }
            this.core.log(Level.FINE, String.format("Tracking %d worlds of type %s", count, this.env));
            return count;
        }
    }
    
    private static final class GeneratorPlotter extends Metrics.Plotter
    {
        private MultiverseCore core;
        private final String gen;
        
        public GeneratorPlotter(final MultiverseCore core, final String gen) {
            super(gen);
            this.core = core;
            this.gen = gen;
        }
        
        @Override
        public int getValue() {
            int count = 0;
            for (final MultiverseWorld w : this.core.getMVWorldManager().getMVWorlds()) {
                if (this.gen.equals(w.getGenerator())) {
                    ++count;
                }
            }
            this.core.log(Level.FINE, String.format("Tracking %d worlds of type %s", count, this.gen));
            return count;
        }
    }
}
