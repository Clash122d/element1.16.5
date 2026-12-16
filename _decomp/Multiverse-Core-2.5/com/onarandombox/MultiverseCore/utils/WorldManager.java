// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.utils;

import org.bukkit.Location;
import java.util.Random;
import java.util.ArrayList;
import org.bukkit.configuration.ConfigurationSection;
import java.util.Stack;
import java.io.IOException;
import org.bukkit.permissions.PermissionDefault;
import org.bukkit.permissions.Permission;
import java.util.Collection;
import com.onarandombox.MultiverseCore.api.SafeTTeleporter;
import java.util.List;
import org.bukkit.entity.Entity;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import com.onarandombox.MultiverseCore.event.MVWorldDeleteEvent;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import java.util.concurrent.Callable;
import org.bukkit.generator.ChunkGenerator;
import org.bukkit.WorldCreator;
import org.bukkit.WorldType;
import org.bukkit.World;
import com.onarandombox.MultiverseCore.MVWorld;
import com.dumptruckman.minecraft.util.Logging;
import java.util.Iterator;
import java.util.Set;
import java.util.logging.Level;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import java.io.FilenameFilter;
import java.util.concurrent.ConcurrentHashMap;
import java.util.HashMap;
import org.bukkit.configuration.file.FileConfiguration;
import com.onarandombox.MultiverseCore.WorldProperties;
import com.onarandombox.MultiverseCore.api.MultiverseWorld;
import java.util.Map;
import com.onarandombox.MultiverseCore.api.WorldPurger;
import com.onarandombox.MultiverseCore.MultiverseCore;
import com.onarandombox.MultiverseCore.api.MVWorldManager;

public class WorldManager implements MVWorldManager
{
    private final MultiverseCore plugin;
    private final WorldPurger worldPurger;
    private final Map<String, MultiverseWorld> worlds;
    private Map<String, WorldProperties> worldsFromTheConfig;
    private FileConfiguration configWorlds;
    private Map<String, String> defaultGens;
    private String firstSpawn;
    private static final char SEPARATOR = '\uf8ff';
    
    public WorldManager(final MultiverseCore core) {
        this.configWorlds = null;
        this.plugin = core;
        this.worldsFromTheConfig = new HashMap<String, WorldProperties>();
        this.worlds = new ConcurrentHashMap<String, MultiverseWorld>();
        this.worldPurger = new SimpleWorldPurger(this.plugin);
    }
    
    @Override
    public void getDefaultWorldGenerators() {
        this.defaultGens = new HashMap<String, String>();
        final File[] files = this.plugin.getServerFolder().listFiles(new FilenameFilter() {
            @Override
            public boolean accept(final File file, final String s) {
                return s.equalsIgnoreCase("bukkit.yml");
            }
        });
        if (files != null && files.length == 1) {
            final FileConfiguration bukkitConfig = (FileConfiguration)YamlConfiguration.loadConfiguration(files[0]);
            if (bukkitConfig.isConfigurationSection("worlds")) {
                final Set<String> keys = bukkitConfig.getConfigurationSection("worlds").getKeys(false);
                for (final String key : keys) {
                    this.defaultGens.put(key, bukkitConfig.getString("worlds." + key + ".generator", ""));
                }
            }
        }
        else {
            this.plugin.log(Level.WARNING, "Could not read 'bukkit.yml'. Any Default worldgenerators will not be loaded!");
        }
    }
    
    @Deprecated
    @Override
    public boolean cloneWorld(final String oldName, final String newName, final String generator) {
        return this.cloneWorld(oldName, newName);
    }
    
    @Override
    public boolean cloneWorld(String oldName, final String newName) {
        if (!this.worldsFromTheConfig.containsKey(oldName)) {
            for (final Map.Entry<String, WorldProperties> entry : this.worldsFromTheConfig.entrySet()) {
                if (oldName.equals(entry.getValue().getAlias())) {
                    oldName = entry.getKey();
                    break;
                }
            }
            if (!this.worldsFromTheConfig.containsKey(oldName)) {
                Logging.warning("Old world '%s' does not exist", oldName);
                return false;
            }
        }
        if (this.isMVWorld(newName)) {
            Logging.warning("New world '%s' already exists", newName);
            return false;
        }
        final File oldWorldFile = new File(this.plugin.getServer().getWorldContainer(), oldName);
        final File newWorldFile = new File(this.plugin.getServer().getWorldContainer(), newName);
        if (newWorldFile.exists()) {
            Logging.warning("File for new world '%s' already exists", newName);
            return false;
        }
        boolean wasJustLoaded = false;
        boolean wasLoadSpawn = false;
        if (this.plugin.getServer().getWorld(oldName) == null) {
            wasJustLoaded = true;
            final WorldProperties props = this.worldsFromTheConfig.get(oldName);
            wasLoadSpawn = props.isKeepingSpawnInMemory();
            if (wasLoadSpawn) {
                props.setKeepSpawnInMemory(false);
            }
            if (!this.loadWorld(oldName)) {
                return false;
            }
            this.plugin.getServer().getWorld(oldName).setAutoSave(false);
        }
        MVWorld oldWorld = (MVWorld)this.getMVWorld(oldName);
        final World.Environment environment = oldWorld.getEnvironment();
        final String seedString = new StringBuilder(String.valueOf(oldWorld.getSeed())).toString();
        final WorldType worldType = oldWorld.getWorldType();
        final Boolean generateStructures = oldWorld.getCBWorld().canGenerateStructures();
        final String generator = oldWorld.getGenerator();
        final boolean useSpawnAdjust = oldWorld.getAdjustSpawn();
        if (wasJustLoaded) {
            this.unloadWorld(oldName, true);
            oldWorld = null;
            if (wasLoadSpawn) {
                this.worldsFromTheConfig.get(oldName).setKeepSpawnInMemory(true);
            }
        }
        boolean wasAutoSave = false;
        if (oldWorld != null && oldWorld.getCBWorld().isAutoSave()) {
            wasAutoSave = true;
            Logging.config("Saving world '%s'", oldName);
            oldWorld.getCBWorld().setAutoSave(false);
            oldWorld.getCBWorld().save();
        }
        Logging.config("Copying files for world '%s'", oldName);
        if (!FileUtils.copyFolder(oldWorldFile, newWorldFile, Logging.getLogger())) {
            Logging.warning("Failed to copy files for world '%s', see the log info", newName);
            return false;
        }
        if (oldWorld != null && wasAutoSave) {
            oldWorld.getCBWorld().setAutoSave(true);
        }
        final File uidFile = new File(newWorldFile, "uid.dat");
        if (uidFile.exists() && !uidFile.delete()) {
            Logging.warning("Failed to delete unique ID file for world '%s'", newName);
            return false;
        }
        if (newWorldFile.exists()) {
            Logging.fine("Succeeded at copying files", new Object[0]);
            if (this.addWorld(newName, environment, seedString, worldType, generateStructures, generator, useSpawnAdjust)) {
                Logging.fine("Succeeded at importing world", new Object[0]);
                final MVWorld newWorld = (MVWorld)this.getMVWorld(newName);
                newWorld.copyValues(this.worldsFromTheConfig.get(oldName));
                newWorld.setAlias(null);
                return true;
            }
        }
        Logging.warning("Failed to copy files for world '%s', see the log info", newName);
        return false;
    }
    
    @Override
    public boolean addWorld(final String name, final World.Environment env, final String seedString, final WorldType type, final Boolean generateStructures, final String generator) {
        return this.addWorld(name, env, seedString, type, generateStructures, generator, true);
    }
    
    @Override
    public boolean addWorld(final String name, final World.Environment env, final String seedString, final WorldType type, final Boolean generateStructures, final String generator, final boolean useSpawnAdjust) {
        if (name.equalsIgnoreCase("plugins") || name.equalsIgnoreCase("logs")) {
            return false;
        }
        Long seed = null;
        final WorldCreator c = new WorldCreator(name);
        if (seedString != null && seedString.length() > 0) {
            try {
                seed = Long.parseLong(seedString);
            }
            catch (final NumberFormatException numberformatexception) {
                seed = (long)seedString.hashCode();
            }
            c.seed((long)seed);
        }
        if (generator != null && generator.length() != 0) {
            c.generator(generator);
        }
        c.environment(env);
        if (type != null) {
            c.type(type);
        }
        if (generateStructures != null) {
            c.generateStructures((boolean)generateStructures);
        }
        if (!this.worldsFromTheConfig.containsKey(name)) {
            final WorldProperties props = new WorldProperties(useSpawnAdjust, env);
            this.worldsFromTheConfig.put(name, props);
        }
        final StringBuilder builder = new StringBuilder();
        builder.append("Loading World & Settings - '").append(name).append("'");
        builder.append(" - Env: ").append(env);
        builder.append(" - Type: ").append(type);
        if (seed != null) {
            builder.append(" & seed: ").append(seed);
        }
        if (generator != null) {
            builder.append(" & generator: ").append(generator);
        }
        Logging.info(builder.toString(), new Object[0]);
        if (!this.doLoad(c, true)) {
            this.plugin.log(Level.SEVERE, "Failed to Create/Load the world '" + name + "'");
            return false;
        }
        this.worlds.get(name).setGenerator(generator);
        this.saveWorldsConfig();
        return true;
    }
    
    @Override
    public ChunkGenerator getChunkGenerator(final String generator, final String generatorID, final String worldName) {
        if (generator == null) {
            return null;
        }
        final Plugin myPlugin = this.plugin.getServer().getPluginManager().getPlugin(generator);
        if (myPlugin == null) {
            return null;
        }
        return this.plugin.getUnsafeCallWrapper().wrap((Callable<ChunkGenerator>)new Callable<ChunkGenerator>() {
            @Override
            public ChunkGenerator call() throws Exception {
                return myPlugin.getDefaultWorldGenerator(worldName, generatorID);
            }
        }, myPlugin.getName(), "Failed to get the default chunk generator: %s", new Object[0]);
    }
    
    @Override
    public boolean removeWorldFromConfig(final String name) {
        if (!this.unloadWorld(name)) {
            return false;
        }
        if (this.worldsFromTheConfig.containsKey(name)) {
            this.worldsFromTheConfig.remove(name);
            Logging.info("World '%s' was removed from config.yml", name);
            this.saveWorldsConfig();
            return true;
        }
        Logging.info("World '%s' was already removed from config.yml", name);
        return false;
    }
    
    @Override
    public void setFirstSpawnWorld(final String world) {
        if (world == null && this.plugin.getServer().getWorlds().size() > 0) {
            this.firstSpawn = this.plugin.getServer().getWorlds().get(0).getName();
        }
        else {
            this.firstSpawn = world;
        }
    }
    
    @Override
    public MultiverseWorld getFirstSpawnWorld() {
        final MultiverseWorld world = this.getMVWorld(this.firstSpawn);
        if (world == null) {
            this.plugin.log(Level.WARNING, "The world specified as the spawn world (" + this.firstSpawn + ") did not exist!!");
            try {
                return this.getMVWorld(this.plugin.getServer().getWorlds().get(0));
            }
            catch (final IndexOutOfBoundsException e) {
                return null;
            }
        }
        return world;
    }
    
    @Override
    public boolean unloadWorld(final String name) {
        return this.unloadWorld(name, true);
    }
    
    @Override
    public boolean unloadWorld(final String name, final boolean unloadBukkit) {
        if (this.worlds.containsKey(name)) {
            this.worldsFromTheConfig.get(name).cacheVirtualProperties();
            if (unloadBukkit && this.unloadWorldFromBukkit(name, true)) {
                this.worlds.remove(name);
                Logging.info("World '%s' was unloaded from memory.", name);
                return true;
            }
            if (!unloadBukkit) {
                this.worlds.remove(name);
                Logging.info("World '%s' was unloaded from memory.", name);
                return true;
            }
            Logging.warning("World '%s' could not be unloaded. Is it a default world?", name);
        }
        else if (this.plugin.getServer().getWorld(name) != null) {
            Logging.warning("Hmm Multiverse does not know about this world but it's loaded in memory.", new Object[0]);
            Logging.warning("To let Multiverse know about it, use:", new Object[0]);
            Logging.warning("/mv import %s %s", name, this.plugin.getServer().getWorld(name).getEnvironment().toString());
        }
        else {
            if (this.worldsFromTheConfig.containsKey(name)) {
                return true;
            }
            Logging.info("Multiverse does not know about '%s' and it's not loaded by Bukkit.", name);
        }
        return false;
    }
    
    @Override
    public boolean loadWorld(final String name) {
        return this.worlds.containsKey(name) || (this.worldsFromTheConfig.containsKey(name) && this.doLoad(name));
    }
    
    private void brokenWorld(final String name) {
        this.plugin.log(Level.SEVERE, "The world '" + name + "' could NOT be loaded because it contains errors and is probably corrupt!");
        this.plugin.log(Level.SEVERE, "Try using Minecraft Region Fixer to repair your world! '" + name + "'");
        this.plugin.log(Level.SEVERE, "https://github.com/Fenixin/Minecraft-Region-Fixer");
    }
    
    private void nullWorld(final String name) {
        this.plugin.log(Level.SEVERE, "The world '" + name + "' could NOT be loaded because the server didn't like it!");
        this.plugin.log(Level.SEVERE, "We don't really know why this is. Contact the developer of your server software!");
        this.plugin.log(Level.SEVERE, "Server version info: " + Bukkit.getServer().getVersion());
    }
    
    private boolean doLoad(final String name) {
        return this.doLoad(name, false, null);
    }
    
    private boolean doLoad(final String name, final boolean ignoreExists, final WorldType type) {
        if (!this.worldsFromTheConfig.containsKey(name)) {
            throw new IllegalArgumentException("That world doesn't exist!");
        }
        final WorldProperties world = this.worldsFromTheConfig.get(name);
        final WorldCreator creator = WorldCreator.name(name);
        creator.environment(world.getEnvironment()).seed(world.getSeed());
        if (type != null) {
            creator.type(type);
        }
        boolean generatorSuccess = true;
        if (world.getGenerator() != null && !world.getGenerator().equals("null")) {
            generatorSuccess = (this.plugin.getUnsafeCallWrapper().wrap((Callable<Object>)new Callable<Object>() {
                @Override
                public Object call() throws Exception {
                    creator.generator(world.getGenerator());
                    return new Object();
                }
            }, "the generator plugin", "Failed to set the generator for world '%s' to '%s': %s", name, world.getGenerator()) != null);
        }
        return generatorSuccess && this.doLoad(creator, ignoreExists);
    }
    
    private boolean doLoad(final WorldCreator creator, final boolean ignoreExists) {
        final String worldName = creator.name();
        if (!this.worldsFromTheConfig.containsKey(worldName)) {
            throw new IllegalArgumentException("That world doesn't exist!");
        }
        if (this.worlds.containsKey(worldName)) {
            throw new IllegalArgumentException("That world is already loaded!");
        }
        if (!ignoreExists && !new File(this.plugin.getServer().getWorldContainer(), worldName).exists() && !new File(this.plugin.getServer().getWorldContainer().getParent(), worldName).exists()) {
            this.plugin.log(Level.WARNING, "WorldManager: Can't load this world because the folder was deleted/moved: " + worldName);
            this.plugin.log(Level.WARNING, "Use '/mv remove' to remove it from the config!");
            return false;
        }
        final WorldProperties mvworld = this.worldsFromTheConfig.get(worldName);
        World cbworld;
        try {
            cbworld = creator.createWorld();
        }
        catch (final Exception e) {
            e.printStackTrace();
            this.brokenWorld(worldName);
            return false;
        }
        if (cbworld == null) {
            this.nullWorld(worldName);
            return false;
        }
        final MVWorld world = new MVWorld(this.plugin, cbworld, mvworld);
        this.worldPurger.purgeWorld(world);
        this.worlds.put(worldName, world);
        return true;
    }
    
    @Override
    public boolean deleteWorld(final String name, final boolean removeFromConfig, final boolean deleteWorldFolder) {
        final World world = this.plugin.getServer().getWorld(name);
        if (world == null) {
            return false;
        }
        final MVWorldDeleteEvent mvwde = new MVWorldDeleteEvent(this.getMVWorld(name), removeFromConfig);
        this.plugin.getServer().getPluginManager().callEvent((Event)mvwde);
        if (mvwde.isCancelled()) {
            this.plugin.log(Level.FINE, "Tried to delete a world, but the event was cancelled!");
            return false;
        }
        if (removeFromConfig) {
            if (!this.removeWorldFromConfig(name)) {
                return false;
            }
        }
        else if (!this.unloadWorld(name)) {
            return false;
        }
        try {
            final File worldFile = world.getWorldFolder();
            this.plugin.log(Level.FINER, "deleteWorld(): worldFile: " + worldFile.getAbsolutePath());
            Label_0182: {
                if (deleteWorldFolder) {
                    if (!FileUtils.deleteFolder(worldFile)) {
                        break Label_0182;
                    }
                }
                else if (!FileUtils.deleteFolderContents(worldFile)) {
                    break Label_0182;
                }
                Logging.info("World '%s' was DELETED.", name);
                return true;
            }
            Logging.severe("World '%s' was NOT deleted.", name);
            Logging.severe("Are you sure the folder %s exists?", name);
            Logging.severe("Please check your file permissions on '%s'", name);
            return false;
        }
        catch (final Throwable e) {
            Logging.severe("Hrm, something didn't go as planned. Here's an exception for ya.", new Object[0]);
            Logging.severe("You can go politely explain your situation in #multiverse on esper.net", new Object[0]);
            Logging.severe("But from here, it looks like your folder is oddly named.", new Object[0]);
            Logging.severe("This world has been removed from Multiverse-Core so your best bet is to go delete the folder by hand. Sorry.", new Object[0]);
            Logging.severe(e.getMessage(), new Object[0]);
            return false;
        }
    }
    
    @Override
    public boolean deleteWorld(final String name, final boolean removeFromConfig) {
        return this.deleteWorld(name, removeFromConfig, true);
    }
    
    @Override
    public boolean deleteWorld(final String name) {
        return this.deleteWorld(name, true);
    }
    
    private boolean unloadWorldFromBukkit(final String name, final boolean safely) {
        this.removePlayersFromWorld(name);
        return this.plugin.getServer().unloadWorld(name, safely);
    }
    
    @Override
    public void removePlayersFromWorld(final String name) {
        final World w = this.plugin.getServer().getWorld(name);
        if (w != null) {
            final World safeWorld = this.plugin.getServer().getWorlds().get(0);
            final List<Player> ps = w.getPlayers();
            final SafeTTeleporter teleporter = this.plugin.getSafeTTeleporter();
            for (final Player p : ps) {
                teleporter.safelyTeleport(null, (Entity)p, safeWorld.getSpawnLocation(), true);
            }
        }
    }
    
    @Override
    public Collection<MultiverseWorld> getMVWorlds() {
        return this.worlds.values();
    }
    
    @Override
    public MultiverseWorld getMVWorld(final String name) {
        if (name == null) {
            return null;
        }
        final MultiverseWorld world = this.worlds.get(name);
        if (world != null) {
            return world;
        }
        return this.getMVWorldByAlias(name);
    }
    
    @Override
    public MultiverseWorld getMVWorld(final World world) {
        if (world != null) {
            return this.getMVWorld(world.getName());
        }
        return null;
    }
    
    private MultiverseWorld getMVWorldByAlias(final String alias) {
        for (final MultiverseWorld w : this.worlds.values()) {
            if (w.getAlias().equalsIgnoreCase(alias)) {
                return w;
            }
        }
        return null;
    }
    
    @Override
    public boolean isMVWorld(final String name) {
        return this.worlds.containsKey(name) || this.isMVWorldAlias(name);
    }
    
    @Override
    public boolean isMVWorld(final World world) {
        return world != null && this.isMVWorld(world.getName());
    }
    
    private boolean isMVWorldAlias(final String alias) {
        for (final MultiverseWorld w : this.worlds.values()) {
            if (w.getAlias().equalsIgnoreCase(alias)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void loadDefaultWorlds() {
        this.ensureConfigIsPrepared();
        final List<World> myWorlds = this.plugin.getServer().getWorlds();
        for (final World w : myWorlds) {
            final String name = w.getName();
            if (!this.worldsFromTheConfig.containsKey(name)) {
                String generator = null;
                if (this.defaultGens.containsKey(name)) {
                    generator = this.defaultGens.get(name);
                }
                this.addWorld(name, w.getEnvironment(), String.valueOf(w.getSeed()), w.getWorldType(), w.canGenerateStructures(), generator);
            }
        }
    }
    
    private void ensureConfigIsPrepared() {
        this.configWorlds.options().pathSeparator('\uf8ff');
        if (this.configWorlds.getConfigurationSection("worlds") == null) {
            this.configWorlds.createSection("worlds");
        }
    }
    
    @Override
    public void loadWorlds(final boolean forceLoad) {
        int count = 0;
        this.ensureConfigIsPrepared();
        this.ensureSecondNamespaceIsPrepared();
        if (forceLoad) {
            final Permission allAccess = this.plugin.getServer().getPluginManager().getPermission("multiverse.access.*");
            final Permission allExempt = this.plugin.getServer().getPluginManager().getPermission("multiverse.exempt.*");
            for (final MultiverseWorld w : this.worlds.values()) {
                if (allAccess != null) {
                    allAccess.getChildren().remove(w.getAccessPermission().getName());
                }
                if (allExempt != null) {
                    allExempt.getChildren().remove(w.getAccessPermission().getName());
                }
                this.plugin.getServer().getPluginManager().removePermission(w.getAccessPermission().getName());
                this.plugin.getServer().getPluginManager().removePermission(w.getExemptPermission().getName());
                this.plugin.getServer().getPluginManager().removePermission("mv.bypass.gamemode." + w.getName());
            }
            this.plugin.getServer().getPluginManager().recalculatePermissionDefaults(allAccess);
            this.plugin.getServer().getPluginManager().recalculatePermissionDefaults(allExempt);
            this.worlds.clear();
        }
        for (final Map.Entry<String, WorldProperties> entry : this.worldsFromTheConfig.entrySet()) {
            if (this.worlds.containsKey(entry.getKey())) {
                continue;
            }
            if (!entry.getValue().getAutoLoad()) {
                continue;
            }
            if (!this.doLoad(entry.getKey())) {
                continue;
            }
            ++count;
        }
        Logging.config("%s - World(s) loaded.", count);
        this.saveWorldsConfig();
    }
    
    private void ensureSecondNamespaceIsPrepared() {
        Permission special = this.plugin.getServer().getPluginManager().getPermission("mv.bypass.gamemode.*");
        if (special == null) {
            special = new Permission("mv.bypass.gamemode.*", PermissionDefault.FALSE);
            this.plugin.getServer().getPluginManager().addPermission(special);
        }
    }
    
    @Deprecated
    @Override
    public PurgeWorlds getWorldPurger() {
        return new PurgeWorlds(this.plugin);
    }
    
    @Override
    public WorldPurger getTheWorldPurger() {
        return this.worldPurger;
    }
    
    @Override
    public boolean isKeepingSpawnInMemory(final World world) {
        final WorldProperties properties = this.worldsFromTheConfig.get(world.getName());
        return properties == null || properties.isKeepingSpawnInMemory();
    }
    
    @Override
    public FileConfiguration loadWorldConfig(final File file) {
        this.configWorlds = (FileConfiguration)YamlConfiguration.loadConfiguration(file);
        this.ensureConfigIsPrepared();
        try {
            this.configWorlds.save(new File(this.plugin.getDataFolder(), "worlds.yml"));
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        final Stack<String> worldKeys = new Stack<String>();
        worldKeys.addAll((Collection<?>)this.configWorlds.getConfigurationSection("worlds").getKeys(false));
        final Map<String, WorldProperties> newWorldsFromTheConfig = new HashMap<String, WorldProperties>();
        while (!worldKeys.isEmpty()) {
            final String key = worldKeys.pop();
            final String path = "worlds\uf8ff" + key;
            final Object obj = this.configWorlds.get(path);
            if (obj != null && obj instanceof WorldProperties) {
                final String worldName = key.replaceAll(String.valueOf('\uf8ff'), ".");
                final WorldProperties props = (WorldProperties)obj;
                if (this.worldsFromTheConfig.containsKey(worldName)) {
                    final MVWorld mvWorld = this.worlds.get(worldName);
                    if (mvWorld != null) {
                        mvWorld.copyValues((WorldProperties)obj);
                    }
                }
                newWorldsFromTheConfig.put(worldName, props);
            }
            else {
                if (!this.configWorlds.isConfigurationSection(path)) {
                    continue;
                }
                final ConfigurationSection section = this.configWorlds.getConfigurationSection(path);
                final Set<String> subkeys = section.getKeys(false);
                for (final String subkey : subkeys) {
                    worldKeys.push(String.valueOf(key) + '\uf8ff' + subkey);
                }
            }
        }
        this.worldsFromTheConfig = newWorldsFromTheConfig;
        this.worlds.keySet().retainAll(this.worldsFromTheConfig.keySet());
        return this.configWorlds;
    }
    
    @Override
    public boolean saveWorldsConfig() {
        try {
            this.configWorlds.options().pathSeparator('\uf8ff');
            this.configWorlds.set("worlds", (Object)null);
            for (final Map.Entry<String, WorldProperties> entry : this.worldsFromTheConfig.entrySet()) {
                this.configWorlds.set("worlds\uf8ff" + entry.getKey(), (Object)entry.getValue());
            }
            this.configWorlds.save(new File(this.plugin.getDataFolder(), "worlds.yml"));
            return true;
        }
        catch (final IOException e) {
            this.plugin.log(Level.SEVERE, "Could not save worlds.yml. Please check your settings.");
            return false;
        }
    }
    
    @Override
    public MultiverseWorld getSpawnWorld() {
        return this.getMVWorld(this.plugin.getServer().getWorlds().get(0));
    }
    
    @Override
    public List<String> getUnloadedWorlds() {
        final List<String> allNames = new ArrayList<String>(this.worldsFromTheConfig.keySet());
        allNames.removeAll(this.worlds.keySet());
        return allNames;
    }
    
    @Override
    public boolean regenWorld(final String name, final boolean useNewSeed, final boolean randomSeed, final String seed) {
        final MultiverseWorld world = this.getMVWorld(name);
        if (world == null) {
            return false;
        }
        final List<Player> ps = world.getCBWorld().getPlayers();
        if (useNewSeed) {
            long theSeed;
            if (randomSeed) {
                theSeed = new Random().nextLong();
            }
            else {
                try {
                    theSeed = Long.parseLong(seed);
                }
                catch (final NumberFormatException e) {
                    theSeed = seed.hashCode();
                }
            }
            world.setSeed(theSeed);
        }
        final WorldType type = world.getWorldType();
        if (this.deleteWorld(name, false, false)) {
            this.doLoad(name, true, type);
            final SafeTTeleporter teleporter = this.plugin.getSafeTTeleporter();
            final Location newSpawn = world.getSpawnLocation();
            for (final Player p : ps) {
                teleporter.safelyTeleport(null, (Entity)p, newSpawn, true);
            }
            return true;
        }
        return false;
    }
    
    public FileConfiguration getConfigWorlds() {
        return this.configWorlds;
    }
    
    @Override
    public boolean hasUnloadedWorld(final String name, final boolean includeLoaded) {
        if (this.getMVWorld(name) != null) {
            return includeLoaded;
        }
        for (final Map.Entry<String, WorldProperties> entry : this.worldsFromTheConfig.entrySet()) {
            if (name.equals(entry.getKey()) || name.equals(entry.getValue().getAlias())) {
                return true;
            }
        }
        return false;
    }
}
