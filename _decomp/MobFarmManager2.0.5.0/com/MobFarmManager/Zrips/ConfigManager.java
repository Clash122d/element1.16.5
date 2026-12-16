// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips;

import org.bukkit.configuration.ConfigurationSection;
import java.util.Map;
import org.bukkit.World;
import com.MobFarmManager.Zrips.Util.EntityTypeContainer;
import com.MobFarmManager.Zrips.Util.Util;
import net.Zrips.CMILib.Entities.CMIEntityType;
import org.bukkit.entity.EntityType;
import java.util.TreeMap;
import java.util.HashSet;
import com.MobFarmManager.Zrips.Util.EntityGroupTypeContainer;
import org.bukkit.Bukkit;
import org.bukkit.event.entity.CreatureSpawnEvent;
import net.Zrips.CMILib.Version.Version;
import net.Zrips.CMILib.Messages.CMIMessages;
import net.Zrips.CMILib.Items.CMIMaterial;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.lang.reflect.InvocationTargetException;
import com.MobFarmManager.Zrips.commands.Cmd;
import java.lang.annotation.Annotation;
import com.MobFarmManager.Zrips.commands.CAnnotation;
import com.MobFarmManager.Zrips.Locale.MFMLC;
import java.util.Collection;
import java.util.Arrays;
import net.Zrips.CMILib.FileHandler.ConfigReader;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Material;
import java.util.HashMap;

public class ConfigManager
{
    private boolean CheckOnEntitySpawn;
    private boolean EntitySpawnPreventMobBuild;
    private boolean PreventIronGolemSpawn;
    private boolean GroupChunks;
    private boolean IgnoreFullArmorStands;
    private boolean IgnoreEntityWithPickedItem;
    private boolean IgnoreFullItemFrames;
    private boolean IgnoreTamedAnimals;
    private boolean IgnoreNamedAnimals;
    private boolean IgnoreWithSadle;
    private boolean IgnoreBabyAnimals;
    private boolean AutoCleanUse;
    public static boolean RemoveExisting;
    public static boolean AutoCleanInform;
    private boolean AutoCleanGroupChunks;
    private boolean BlockTypesLimit;
    private boolean BlockTypesCheckPistonMove;
    private HashMap<Material, Integer> blockLimit;
    private int AutoCleanInterval;
    private int AutoCleanMaxRemoved;
    private int CommandsCleanMaxRemoved;
    private boolean CommandsCleanGroupChunks;
    private boolean ExcludeDisabledFromList;
    private int CommandsCleanGroupChunksRadius;
    private int AutoCleanChunkRadius;
    private int AutoCleanExpandRange;
    private int GroupChunksRadius;
    private List<String> IgnoredWorlds;
    private String lang;
    private Boolean HopperControlEnabled;
    private Integer HopperControlDefault;
    private Boolean WolfControlEnabled;
    private Integer WolfControlMax;
    private Integer HopperControlSlowestRate;
    private Integer HopperControlAdjustEvery;
    private boolean LogEnabled;
    private int LogFrom;
    private MFM plugin;
    public HashMap<String, List<Object>> variables;
    
    static {
        ConfigManager.RemoveExisting = true;
    }
    
    public ConfigManager(final MFM plugin) {
        this.blockLimit = new HashMap<Material, Integer>();
        this.IgnoredWorlds = new ArrayList<String>();
        this.lang = "EN";
        this.HopperControlEnabled = false;
        this.HopperControlDefault = 8;
        this.WolfControlEnabled = false;
        this.WolfControlMax = 8;
        this.HopperControlSlowestRate = 40;
        this.HopperControlAdjustEvery = 30;
        this.LogEnabled = false;
        this.LogFrom = 5;
        this.variables = new HashMap<String, List<Object>>();
        this.plugin = plugin;
    }
    
    public String getLanguage() {
        return this.lang;
    }
    
    public boolean isAutoCleanUse() {
        return this.AutoCleanUse;
    }
    
    public boolean isAutoCleanGroupChunks() {
        return this.AutoCleanGroupChunks;
    }
    
    public int getAutoCleanInterval() {
        return this.AutoCleanInterval;
    }
    
    public int getAutoCleanChunkRadius() {
        return this.AutoCleanChunkRadius;
    }
    
    public int getGroupChunksRadius() {
        return this.GroupChunksRadius;
    }
    
    public boolean isCheckOnEntitySpawn() {
        return this.CheckOnEntitySpawn;
    }
    
    public boolean isGroupChunks() {
        return this.GroupChunks;
    }
    
    public boolean isIgnoreFullArmorStands() {
        return this.IgnoreFullArmorStands;
    }
    
    public boolean isIgnoreFullItemFrames() {
        return this.IgnoreFullItemFrames;
    }
    
    public boolean isIgnoreTamedAnimals() {
        return this.IgnoreTamedAnimals;
    }
    
    public boolean isIgnoreNamedAnimals() {
        return this.IgnoreNamedAnimals;
    }
    
    public boolean isIgnoreWithSadle() {
        return this.IgnoreWithSadle;
    }
    
    public boolean isIgnoreBabyAnimals() {
        return this.IgnoreBabyAnimals;
    }
    
    public List<String> getIgnoredWorlds() {
        return this.IgnoredWorlds;
    }
    
    public void LoadLang(final String str) {
        final File file = new File(this.plugin.getDataFolder(), "Locale" + File.separator + "Locale_" + str + ".yml");
        ConfigReader configReader = null;
        try {
            configReader = new ConfigReader(file);
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
        if (configReader == null) {
            return;
        }
        final ArrayList list = new ArrayList(Arrays.asList("Full color code support and some variables", "Keep in mind that variables wont work for some lines, when it will for anothers :)", "Just keep them where there are now and everything will be ok :)", "If you want to disable output line, set it to \"\""));
        configReader.getC().options().copyDefaults(true);
        configReader.addHeaderComments((List)list);
        MFMLC[] values;
        for (int length = (values = MFMLC.values()).length, i = 0; i < length; ++i) {
            final MFMLC mfmlc = values[i];
            configReader.get(mfmlc.name().replace("_", "."), mfmlc.getText());
        }
        configReader.get("command.help.output.CommandColor", "&2");
        configReader.get("command.help.output.VariableColor", "&6");
        configReader.get("command.help.output.usage", "&eUsage: &6%usage%");
        configReader.get("command.help.output.title", "&e-------&e ======= &6MFM &e======= &e-------");
        configReader.get("command.help.output.page", "&e-----&e ====== Page &6[1] &eof &6[2] &e====== &e-----");
        configReader.get("command.nocmd.help.info", "&eShows all available commands");
        configReader.get("command.nocmd.help.args", "");
        for (final Class clazz : this.plugin.getCommandManager().getCommandClasses()) {
            final String simpleName = clazz.getSimpleName();
            Method[] methods;
            for (int length2 = (methods = clazz.getMethods()).length, j = 0; j < length2; ++j) {
                final Method method = methods[j];
                if (method.isAnnotationPresent(CAnnotation.class)) {
                    final CAnnotation cAnnotation = method.getAnnotation(CAnnotation.class);
                    final String info = cAnnotation.info();
                    if (info != null) {
                        configReader.get("command." + simpleName + ".help.info", info);
                    }
                    final String args = cAnnotation.args();
                    if (args != null) {
                        configReader.get("command." + simpleName + ".help.args", args);
                    }
                    final String[] tab = cAnnotation.tab();
                    if (tab.length > 0) {
                        this.variables.put(simpleName, (List<Object>)Arrays.asList(tab));
                    }
                    final List<String> list2 = Arrays.asList(cAnnotation.explanation());
                    if (list2 != null && !list2.isEmpty()) {
                        configReader.get("command." + simpleName + ".help.explanation", (List)list2);
                    }
                    try {
                        final Cmd cmd = (Cmd)clazz.getConstructor((Class[])new Class[0]).newInstance(new Object[0]);
                        configReader.setP(simpleName);
                        cmd.getExtra(configReader);
                        configReader.resetP();
                    }
                    catch (final InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException ex2) {
                        ((Throwable)ex2).printStackTrace();
                    }
                }
            }
        }
        configReader.save();
    }
    
    public void load() {
        final File file = new File(this.plugin.getDataFolder(), "config.yml");
        ConfigReader configReader = null;
        try {
            configReader = new ConfigReader(file);
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
        if (configReader == null) {
            return;
        }
        configReader.addComment("Language", new String[] { "Language file you want to use" });
        this.LoadLang(this.lang = configReader.get("Language", "EN"));
        configReader.addComment("Log.Enabled", new String[] { " ", "When enabled we will log entity removals into log files for future reference" });
        this.LogEnabled = configReader.get("Log.Enabled", Boolean.valueOf(false));
        configReader.addComment("Log.From", new String[] { "Amount of entities need to be removed for log entry to be created", "Helps out to void recording small amounts of regular cleanings" });
        this.LogFrom = configReader.get("Log.From", 5);
        configReader.addComment("HopperControl.Enabled", new String[] { " ", "Enables or disable hopper item transfer rate", "Only for 1.8.x and above servers", "By enabling this any contraptions based on regular hopper ticking will break and hopper transfer rate will be adjust dinamicaly", "In case hopper is being used intensively, its transfer interval will get increased until max limit to lower load on server", "It will get reseted if hopper is not used for particular time frame" });
        this.HopperControlEnabled = configReader.get("HopperControl.Enabled", Boolean.valueOf(false));
        configReader.addComment("HopperControl.Default", new String[] { "Defines default item transfer rate in ticks (20 ticks 1 second). 8 is default vanilla behavior" });
        this.HopperControlDefault = configReader.get("HopperControl.Default", 8);
        configReader.addComment("HopperControl.SlowestRate", new String[] { "Defines max interval between item transfer. 40 will result in 1 item every 2 seconds." });
        this.HopperControlSlowestRate = configReader.get("HopperControl.SlowestRate", 40);
        configReader.addComment("HopperControl.AdjustEvery", new String[] { "Defines how often to adjust hopper transfer rate in actual transfer. So 30 will mean that after hopper transfers 30 items, its rate will get adjusted" });
        this.HopperControlAdjustEvery = configReader.get("HopperControl.AdjustEvery", 30);
        configReader.addComment("WolfControl.Enabled", new String[] { " ", "Checks tamed wolfs in defined chunk range and if its above allowed limit then makes them sit down", "This is limit per player so value of 2-3 is more than enough" });
        this.WolfControlEnabled = configReader.get("WolfControl.Enabled", Boolean.valueOf(false));
        configReader.addComment("WolfControl.Max", new String[] { "Defines max allowed wolfs per player which can follow him", "This will be checked on general entity amount check defined belove" });
        this.WolfControlMax = configReader.get("WolfControl.Max", 3);
        configReader.addComment("EntitySpawn.Check", new String[] { " ", "Checks Chunk when entity spawns" });
        this.CheckOnEntitySpawn = configReader.get("EntitySpawn.Check", Boolean.valueOf(true));
        configReader.addComment("EntitySpawn.PreventMobBuild", new String[] { "When set to true players without permissions: mfm.build.wither mfm.build.irongolem mfm.build.snowman will be prevented from building appropriate monsters" });
        this.EntitySpawnPreventMobBuild = configReader.get("EntitySpawn.PreventMobBuild", Boolean.valueOf(false));
        configReader.addComment("EntitySpawn.PreventIronGolemSpawn", new String[] { "When set to true iron golems in villages will not spawn throw natural means" });
        this.PreventIronGolemSpawn = configReader.get("EntitySpawn.PreventIronGolemSpawn", Boolean.valueOf(false));
        configReader.addComment("EntitySpawn.GroupChunks", new String[] { "If this set to true, chunks will be grouped up and counted as one" });
        this.GroupChunks = configReader.get("EntitySpawn.GroupChunks", Boolean.valueOf(true));
        configReader.addComment("EntitySpawn.GroupChunks", new String[] { "Range in chunks from origin. In example with range 2 all 9 (3x3) chunks will be counted as one and limits will be used as for one chunk", "Values are limited to 1, 2 and 3, there is no need to have anything higher than this", "At range of 3 chunks we will group 5x5 area which would amount to 25 chunks, use this option only if you want to have really strict limitations", "In 99% of times 2 chunk range will do the trick" });
        this.GroupChunksRadius = configReader.get("EntitySpawn.GroupChunksRadius", 2);
        --this.GroupChunksRadius;
        this.GroupChunksRadius = ((this.GroupChunksRadius > 3) ? 3 : ((this.GroupChunksRadius < 0) ? 0 : this.GroupChunksRadius));
        configReader.addComment("RemoveExisting", new String[] { " ", "When set to true entities which are above allowed limit will get removed", "Disabling this will prevent entities from disappearing in front of your eyes, but this can allow player from stacking dozens or even hundreds of mobs in one chunk throw multiple methods", "Disable at your own risk" });
        ConfigManager.RemoveExisting = configReader.get("RemoveExisting", Boolean.valueOf(true));
        configReader.addComment("AutoClean.Use", new String[] { " ", "Checks chunks around players for over populated farms" });
        this.AutoCleanUse = configReader.get("AutoClean.Use", Boolean.valueOf(true));
        configReader.addComment("AutoClean.Inform", new String[] { " ", "Informs users with mfm.cleaninform permission node how many entities we cleaned up and which ones in particular" });
        ConfigManager.AutoCleanInform = configReader.get("AutoClean.Inform", Boolean.valueOf(true));
        configReader.addComment("AutoClean.Interval", new String[] { "How often to check chunks in seconds. Minimal value: 30" });
        this.AutoCleanInterval = configReader.get("AutoClean.Interval", 30);
        this.AutoCleanInterval = ((this.AutoCleanInterval < 1) ? 1 : this.AutoCleanInterval);
        this.plugin.getChunkManager().stopScheduler();
        if (this.isAutoCleanUse()) {
            this.plugin.getChunkManager().RunScheduler();
        }
        configReader.addComment("AutoClean.MaxRemoved", new String[] { "Defines max amount of entities which we will remove from a chunk or chunk group when checking it", "Set to 0 if you want to disable limit" });
        this.AutoCleanMaxRemoved = configReader.get("AutoClean.MaxRemoved", 0);
        if (this.AutoCleanMaxRemoved < 1) {
            this.AutoCleanMaxRemoved = 500;
        }
        configReader.addComment("AutoClean.GroupChunks", new String[] { "When set to true and value for ChunkRadius is provided, we will group more then one chunk into check" });
        this.AutoCleanGroupChunks = configReader.get("AutoClean.GroupChunks", Boolean.valueOf(false));
        configReader.addComment("AutoClean.ChunkRadius", new String[] { "Range around player in chunks to check. 2 means that 9 chunks will be checked, 3 - 25 chunks and so on", "Max value is 5 to avoid unnecessary load on server", "1 = 1x1 area = 1 total chunks", "2 = 3x3 area = 9 total chunks", "3 = 5x5 area = 25 total chunks", "4 = 7x7 area = 49 total chunks" });
        this.AutoCleanChunkRadius = configReader.get("AutoClean.ChunkRadius", 2);
        --this.AutoCleanChunkRadius;
        this.AutoCleanChunkRadius = ((this.AutoCleanChunkRadius > 4) ? 4 : ((this.AutoCleanChunkRadius < 0) ? 0 : this.AutoCleanChunkRadius));
        configReader.addComment("AutoClean.ExpandRange", new String[] { "Defines range from 1 to 4 in chunks we will check around player when performing autoclean", "This only applies when you dont have GroupChunks enabled" });
        this.AutoCleanExpandRange = configReader.get("AutoClean.ExpandRange", 3);
        --this.AutoCleanExpandRange;
        this.AutoCleanExpandRange = ((this.AutoCleanExpandRange > 4) ? 4 : ((this.AutoCleanExpandRange < 0) ? 0 : this.AutoCleanExpandRange));
        configReader.addComment("Commands.Clean.MaxRemoved", new String[] { "Defines max amount of entities which we will remove from a chunk or chunk group when cleaning it", "Set to 0 if you want to disable limit" });
        this.CommandsCleanMaxRemoved = configReader.get("Commands.Clean.MaxRemoved", 0);
        if (this.CommandsCleanMaxRemoved < 1) {
            this.CommandsCleanMaxRemoved = 500;
        }
        configReader.addComment("Commands.Clean.GroupChunks", new String[] { "If this set to true, chunks will be grouped up and counted as one. In example with range 2 all 9 (3x3) chunks will be counted as one and limits will be used as for one chunk", "This will give wider range of mob cleaning", "This only applies for clean command. If you want to keep similar or same behavior as other options, like auto clean or spawn listener, set this to the same values as those ones" });
        this.CommandsCleanGroupChunks = configReader.get("Commands.Clean.GroupChunks", Boolean.valueOf(false));
        this.CommandsCleanGroupChunksRadius = configReader.get("Commands.Clean.GroupChunksRadius", 1);
        --this.CommandsCleanGroupChunksRadius;
        if (this.CommandsCleanGroupChunksRadius < 0) {
            this.CommandsCleanGroupChunksRadius = 0;
        }
        this.CommandsCleanGroupChunksRadius = ((this.CommandsCleanGroupChunksRadius > 3) ? 3 : ((this.CommandsCleanGroupChunksRadius < 0) ? 0 : this.CommandsCleanGroupChunksRadius));
        configReader.addComment("IgnoreFullArmorStands", new String[] { " ", "When this set to true, armor stands with items on it will be ignored on chunk cleanup", "Recomended to keep it at true to avoid player item deletion" });
        this.IgnoreFullArmorStands = configReader.get("IgnoreFullArmorStands", Boolean.valueOf(true));
        configReader.addComment("IgnoreEntityWithPickedItem", new String[] { " ", "When this set to true, entities which picked items, will be ignored on chunk cleanup", "Recommended to keep it at true to avoid player item deletion" });
        this.IgnoreEntityWithPickedItem = configReader.get("IgnoreEntityWithPickedItem", Boolean.valueOf(true));
        configReader.addComment("IgnoreFullItemFrames", new String[] { " ", "When this set to true, item frames with items in it will be ignored on chunk cleanup", "Recomended to keep it at true to avoid player item deletion" });
        this.IgnoreFullItemFrames = configReader.get("IgnoreFullItemFrames", Boolean.valueOf(true));
        configReader.addComment("IgnoreTamedAnimals", new String[] { " ", "When this set to true, tamed animals will be ignored", "Recomended to keep it at true to avoid player animals being despawned" });
        this.IgnoreTamedAnimals = configReader.get("IgnoreTamedAnimals", Boolean.valueOf(true));
        configReader.addComment("IgnoreNamedAnimals", new String[] { " ", "When this set to true, animals with custom name will be ignored", "Recomended to keep it at true to avoid special player animals being despawned" });
        this.IgnoreNamedAnimals = configReader.get("IgnoreNamedAnimals", Boolean.valueOf(true));
        configReader.addComment("IgnoreWithSadle", new String[] { " ", "When this set to true, animals with sadle will be ignored", "Recomended to keep it at true to avoid special player animals being despawned" });
        this.IgnoreWithSadle = configReader.get("IgnoreWithSadle", Boolean.valueOf(true));
        configReader.addComment("IgnoreBabyAnimals", new String[] { " ", "When this set to true, baby animals will be ignored" });
        this.IgnoreBabyAnimals = configReader.get("IgnoreBabyAnimals", Boolean.valueOf(true));
        configReader.addComment("IgnoredWorlds", new String[] { " ", "List of worlds to be ignored by plugin" });
        this.IgnoredWorlds = configReader.get("IgnoredWorlds", (List)Arrays.asList("Test"));
        configReader.addComment("ExcludeDisabledFromList", new String[] { " ", "When enabled we will exclude disabled worlds from /mfm list command output" });
        this.ExcludeDisabledFromList = configReader.get("ExcludeDisabledFromList", Boolean.valueOf(false));
        configReader.addComment("BlockTypes.Limit", new String[] { " ", "Limitations to how many particular block we can place in each chunk", "This can be bypassed with mfm.bypasslimit.[btype] permission node", "New materials can be added manually if need be" });
        this.BlockTypesLimit = configReader.get("BlockTypes.Limit", Boolean.valueOf(false));
        this.blockLimit.clear();
        if (configReader.getC().isConfigurationSection("BlockTypes.List")) {
            for (final String str : configReader.getC().getConfigurationSection("BlockTypes.List").getKeys(false)) {
                final CMIMaterial value = CMIMaterial.get(str);
                if (value == null || value.equals((Object)CMIMaterial.NONE) || value.getMaterial() == null) {
                    CMIMessages.consoleMessage("Cant add " + str + " to BlockTypes list");
                }
                else {
                    try {
                        this.blockLimit.put(value.getMaterial(), configReader.get("BlockTypes.List." + value.toString(), 10));
                    }
                    catch (final Exception | Error exception | Error) {
                        CMIMessages.consoleMessage("Cant add " + value.toString() + " to BlockTypes list");
                    }
                }
            }
        }
        else {
            try {
                this.blockLimit.put(CMIMaterial.HOPPER.getMaterial(), configReader.get("BlockTypes.List." + CMIMaterial.HOPPER.getMaterial().toString(), 10));
            }
            catch (final Exception | Error exception | Error2) {
                CMIMessages.consoleMessage("Cant add Hopper to BlockTypes list");
            }
            try {
                this.blockLimit.put(CMIMaterial.PISTON.getMaterial(), configReader.get("BlockTypes.List." + CMIMaterial.PISTON.getMaterial().toString(), 10));
            }
            catch (final Exception | Error exception | Error3) {
                CMIMessages.consoleMessage("Cant add PISTON to BlockTypes list");
            }
            try {
                this.blockLimit.put(CMIMaterial.STICKY_PISTON.getMaterial(), configReader.get("BlockTypes.List." + CMIMaterial.STICKY_PISTON.getMaterial().toString(), 10));
            }
            catch (final Exception | Error exception | Error4) {
                CMIMessages.consoleMessage("Cant add STICKY_PISTON to BlockTypes list");
            }
            try {
                if (Version.isCurrentEqualOrHigher(Version.v1_11_R1)) {
                    this.blockLimit.put(Material.OBSERVER, configReader.get("BlockTypes.List." + Material.OBSERVER.toString(), 10));
                }
            }
            catch (final Exception | Error exception | Error5) {
                ((Throwable)exception | Error5).printStackTrace();
            }
        }
        configReader.addComment("BlockTypes.CheckPistonMove", new String[] { "When enabled we will check piston moved blocks between chunks", "This check can't be bypasses with mfm.bypasslimit.[btype] as we don't have player reference", "Keep in mind that this can be more heavy on server side if you have more blocks set to be checked and players decide to abuse this check itself" });
        this.BlockTypesCheckPistonMove = configReader.get("BlockTypes.CheckPistonMove", Boolean.valueOf(false));
        configReader.addComment("EntityTypes", new String[] { " ", "This list is automaticaly filled with ALL posible entities in game, so some of them can just not work until future update", "If you not sure what is that entity, then keep it at -1 limit, to not limit its spawning" });
        configReader.addComment("SpawnReasons", new String[] { " ", "All posible spawn reassons to check", "Set to false if you dont want to do checks on particular spawn reasson" });
        final CreatureSpawnEvent.SpawnReason[] values = CreatureSpawnEvent.SpawnReason.values();
        this.plugin.getSpawnReasonManager().clearList();
        CreatureSpawnEvent.SpawnReason[] array;
        for (int length = (array = values).length, i = 0; i < length; ++i) {
            final CreatureSpawnEvent.SpawnReason spawnReason = array[i];
            this.plugin.getSpawnReasonManager().addToList(spawnReason.name(), configReader.get("SpawnReasons." + spawnReason.name(), Boolean.valueOf(true)));
        }
        configReader.addComment("EntityGroups", new String[] { " ", "Settup for entity groups", "You can define different groups for different types of animals/monsters/entities", "If entity gets over total amount of group limit, he will not be allowed to spawn" });
        this.plugin.getEntityGroupTypeManager().clearList();
        final ArrayList c = new ArrayList();
        Bukkit.getWorlds().stream().forEach(world -> list4.add(world.getName().toLowerCase()));
        if (!configReader.getC().isConfigurationSection("EntityGroups")) {
            configReader.getC().createSection("EntityGroups");
            final ArrayList list = new ArrayList();
            list.add("Pig");
            list.add("Cow");
            list.add("Horse");
            list.add("Rabbit");
            list.add("Sheep");
            list.add("Chicken");
            configReader.get("EntityGroups.Animals.Use", Boolean.valueOf(true));
            configReader.get("EntityGroups.Animals.Limit", 40);
            configReader.get("EntityGroups.Animals.List", (List)list);
            configReader.get("EntityGroups.Animals.Worlds", (List)new ArrayList(c));
            this.plugin.getEntityGroupTypeManager().addToList(new EntityGroupTypeContainer("Animals", 40, true, list));
            final ArrayList list2 = new ArrayList();
            list2.add("Zombie");
            list2.add("Skeleton");
            list2.add("Slime");
            list2.add("Creeper");
            list2.add("Squid");
            configReader.get("EntityGroups.Monsters.Use", Boolean.valueOf(true));
            configReader.get("EntityGroups.Monsters.Limit", 40);
            configReader.get("EntityGroups.Monsters.List", (List)list2);
            configReader.get("EntityGroups.Monsters.RemoveExisting", Boolean.valueOf(true));
            configReader.get("EntityGroups.Monsters.Worlds", (List)new ArrayList(c));
            this.plugin.getEntityGroupTypeManager().addToList(new EntityGroupTypeContainer("Monsters", 40, true, list2));
        }
        else {
            final ConfigurationSection configurationSection = configReader.getC().getConfigurationSection("EntityGroups");
            for (final String s : configurationSection.getKeys(false)) {
                final ConfigurationSection configurationSection2 = configurationSection.getConfigurationSection(s);
                if (!configurationSection2.isBoolean("Use")) {
                    continue;
                }
                if (!configurationSection2.isInt("Limit")) {
                    continue;
                }
                if (!configurationSection2.isList("List")) {
                    continue;
                }
                final ArrayList<String> list3 = new ArrayList<String>();
                final Iterator iterator3 = configurationSection2.getStringList("List").iterator();
                while (iterator3.hasNext()) {
                    list3.add(((String)iterator3.next()).toUpperCase());
                }
                final EntityGroupTypeContainer entityGroupTypeContainer = new EntityGroupTypeContainer(s, configurationSection2.getInt("Limit"), configurationSection2.getBoolean("Use"), list3);
                if (configReader.getC().isBoolean("EntityGroups." + s + ".RemoveExisting")) {
                    entityGroupTypeContainer.setRemoveExisting(configReader.get("EntityGroups." + s + ".RemoveExisting", Boolean.valueOf(false)));
                }
                configReader.get("EntityGroups." + s + ".Use", Boolean.valueOf(configurationSection2.getBoolean("Use")));
                configReader.get("EntityGroups." + s + ".Limit", configurationSection2.getInt("Limit"));
                configReader.get("EntityGroups." + s + ".List", (List)list3);
                entityGroupTypeContainer.setWorlds(configReader.get("EntityGroups." + s + ".Worlds", (List)new ArrayList(c)));
                this.plugin.getEntityGroupTypeManager().addToList(entityGroupTypeContainer);
            }
        }
        configReader.addComment("EntityTypes", new String[] { " ", "This list is automatically filled with ALL possible entities in game, so some of them can just not work until future update", "If you not sure what is that entity, then keep it at -1 limit, to not limit its spawning" });
        this.plugin.getEntityTypeManager().clearList();
        int n = 1;
        final HashSet set = new HashSet();
        final TreeMap<String, EntityType> treeMap = new TreeMap<String, EntityType>();
        EntityType[] values2;
        for (int length2 = (values2 = EntityType.values()).length, j = 0; j < length2; ++j) {
            final EntityType value2 = values2[j];
            switch (CMIEntityType.getByType(value2)) {
                case AREA_EFFECT_CLOUD:
                case LEASH_HITCH:
                case ENDER_SIGNAL:
                case EVOKER_FANGS:
                case LLAMA_SPIT:
                case BLOCK_DISPLAY:
                case TEXT_DISPLAY:
                case ITEM_DISPLAY:
                case INTERACTION:
                case UNKNOWN: {
                    break;
                }
                default: {
                    treeMap.put(value2.toString(), value2);
                    break;
                }
            }
        }
        for (final EntityType entityType : treeMap.values()) {
            final int defaultLimit = Util.getDefaultLimit(entityType);
            set.add(entityType.name().toLowerCase());
            final EntityTypeContainer entityTypeContainer = new EntityTypeContainer(entityType.name(), configReader.get("EntityTypes." + entityType.name() + ".Use", Boolean.valueOf(true)), configReader.get("EntityTypes." + entityType.name() + ".Limit", defaultLimit));
            if (configReader.getC().isBoolean("EntityTypes." + entityType.name() + ".RemoveExisting")) {
                entityTypeContainer.setRemoveExisting(configReader.get("EntityTypes." + entityType.name() + ".RemoveExisting", Boolean.valueOf(false)));
            }
            if (configReader.getC().isBoolean("EntityTypes." + entityType.name() + ".AutoClean")) {
                entityTypeContainer.setAutoClean(configReader.get("EntityTypes." + entityType.name() + ".AutoClean", Boolean.valueOf(true)));
            }
            if (configReader.getC().isBoolean("EntityTypes." + entityType.name() + ".NaturalSpawn")) {
                entityTypeContainer.setNaturalSpawn(configReader.get("EntityTypes." + entityType.name() + ".NaturalSpawn", Boolean.valueOf(true)));
            }
            if (configReader.getC().isBoolean("EntityTypes." + entityType.name() + ".ManualClean")) {
                entityTypeContainer.setManualClean(configReader.get("EntityTypes." + entityType.name() + ".ManualClean", Boolean.valueOf(true)));
            }
            if (n != 0) {
                configReader.addComment("EntityTypes." + entityType.name() + ".WorldLimit", new String[] { "Defines limits by specific worlds", "If world is not defined then default limit will be used", "If world is provided then we will ignore default limit and will use provided for this specific world" });
                configReader.addComment("EntityTypes." + entityType.name() + ".ManualClean", new String[] { "When enabled entity will be included in clean process while using /mfm clean command", "If not set then defaults to true" });
                configReader.addComment("EntityTypes." + entityType.name() + ".AutoClean", new String[] { "When enabled entity will be included in automatic clean process", "If not set then defaults to true" });
                configReader.addComment("EntityTypes." + entityType.name() + ".NaturalSpawn", new String[] { "When disabled entity will not be allowed to be spawn over natural means", "Defaults to true if not set specifically" });
                configReader.get("EntityTypes." + entityType.name() + ".ManualClean", Boolean.valueOf(true));
                configReader.get("EntityTypes." + entityType.name() + ".AutoClean", Boolean.valueOf(true));
                configReader.get("EntityTypes." + entityType.name() + ".NaturalSpawn", Boolean.valueOf(true));
            }
            if (configReader.getC().isConfigurationSection("EntityTypes." + entityType.name() + ".WorldLimit")) {
                for (final String str2 : configReader.getC().getConfigurationSection("EntityTypes." + entityType.name() + ".WorldLimit").getKeys(false)) {
                    entityTypeContainer.addWorld(str2.toLowerCase(), configReader.get("EntityTypes." + entityType.name() + ".WorldLimit." + str2, -1));
                }
            }
            else if (n != 0) {
                final Iterator iterator6 = Bukkit.getWorlds().iterator();
                while (iterator6.hasNext()) {
                    configReader.get("EntityTypes." + entityType.name() + ".WorldLimit." + ((World)iterator6.next()).getName(), entityTypeContainer.getLimit(null));
                }
            }
            if (n != 0) {
                n = 0;
            }
            this.plugin.getEntityTypeManager().addToList(entityTypeContainer);
        }
        for (final Map.Entry entry : Util.getExtraMobs().entrySet()) {
            set.add(((String)entry.getKey()).toLowerCase());
            final EntityTypeContainer entityTypeContainer2 = new EntityTypeContainer((String)entry.getKey(), configReader.get("EntityTypes." + (String)entry.getKey() + ".Use", Boolean.valueOf(true)), configReader.get("EntityTypes." + (String)entry.getKey() + ".Limit", (Integer)entry.getValue()));
            if (configReader.getC().isBoolean("EntityTypes." + (String)entry.getKey() + ".RemoveExisting")) {
                entityTypeContainer2.setRemoveExisting(configReader.get("EntityTypes." + (String)entry.getKey() + ".RemoveExisting", Boolean.valueOf(false)));
            }
            if (configReader.getC().isBoolean("EntityTypes." + (String)entry.getKey() + ".AutoClean")) {
                entityTypeContainer2.setAutoClean(configReader.get("EntityTypes." + (String)entry.getKey() + ".AutoClean", Boolean.valueOf(true)));
            }
            if (configReader.getC().isBoolean("EntityTypes." + (String)entry.getKey() + ".NaturalSpawn")) {
                entityTypeContainer2.setNaturalSpawn(configReader.get("EntityTypes." + (String)entry.getKey() + ".NaturalSpawn", Boolean.valueOf(true)));
            }
            if (configReader.getC().isBoolean("EntityTypes." + (String)entry.getKey() + ".ManualClean")) {
                entityTypeContainer2.setManualClean(configReader.get("EntityTypes." + (String)entry.getKey() + ".ManualClean", Boolean.valueOf(true)));
            }
            if (configReader.getC().isConfigurationSection("EntityTypes." + (String)entry.getKey() + ".WorldLimit")) {
                for (final String str3 : configReader.getC().getConfigurationSection("EntityTypes." + (String)entry.getKey() + ".WorldLimit").getKeys(false)) {
                    entityTypeContainer2.addWorld(str3.toLowerCase(), configReader.get("EntityTypes." + (String)entry.getKey() + ".WorldLimit." + str3, -1));
                }
            }
            this.plugin.getEntityTypeManager().addToList(entityTypeContainer2);
        }
        for (final String str4 : configReader.getC().getConfigurationSection("EntityTypes").getKeys(false)) {
            if (set.contains(str4.toLowerCase())) {
                continue;
            }
            final EntityTypeContainer entityTypeContainer3 = new EntityTypeContainer(str4.toUpperCase(), configReader.get("EntityTypes." + str4 + ".Use", Boolean.valueOf(true)), configReader.get("EntityTypes." + str4 + ".Limit", -1));
            if (configReader.getC().isBoolean("EntityTypes." + str4 + ".RemoveExisting")) {
                entityTypeContainer3.setRemoveExisting(configReader.get("EntityTypes." + str4 + ".RemoveExisting", Boolean.valueOf(false)));
            }
            if (configReader.getC().isBoolean("EntityTypes." + str4 + ".AutoClean")) {
                entityTypeContainer3.setAutoClean(configReader.get("EntityTypes." + str4 + ".AutoClean", Boolean.valueOf(true)));
            }
            if (configReader.getC().isBoolean("EntityTypes." + str4 + ".NaturalSpawn")) {
                entityTypeContainer3.setNaturalSpawn(configReader.get("EntityTypes." + str4 + ".NaturalSpawn", Boolean.valueOf(true)));
            }
            if (configReader.getC().isBoolean("EntityTypes." + str4 + ".ManualClean")) {
                entityTypeContainer3.setManualClean(configReader.get("EntityTypes." + str4 + ".ManualClean", Boolean.valueOf(true)));
            }
            if (configReader.getC().isConfigurationSection("EntityTypes." + str4 + ".WorldLimit")) {
                for (final String str5 : configReader.getC().getConfigurationSection("EntityTypes." + str4 + ".WorldLimit").getKeys(false)) {
                    entityTypeContainer3.addWorld(str5.toLowerCase(), configReader.get("EntityTypes." + str4 + ".WorldLimit." + str5, -1));
                }
            }
            this.plugin.getEntityTypeManager().addToList(entityTypeContainer3);
        }
        configReader.save();
    }
    
    public void reload() {
        this.load();
        this.LoadLang("EN");
        if (!this.lang.equalsIgnoreCase("EN")) {
            this.LoadLang(this.lang);
        }
        this.plugin.getLM().reload();
    }
    
    public boolean isEntitySpawnPreventMobBuild() {
        return this.EntitySpawnPreventMobBuild;
    }
    
    public Boolean isHopperControlEnabled() {
        return this.HopperControlEnabled;
    }
    
    public void setHopperControlEnabled(final Boolean hopperControlEnabled) {
        this.HopperControlEnabled = hopperControlEnabled;
    }
    
    public Integer getHopperControlDefault() {
        return this.HopperControlDefault;
    }
    
    public void setHopperControlDefault(final Integer hopperControlDefault) {
        this.HopperControlDefault = hopperControlDefault;
    }
    
    public Integer getHopperControlSlowestRate() {
        return this.HopperControlSlowestRate;
    }
    
    public void setHopperControlSlowestRate(final Integer hopperControlSlowestRate) {
        this.HopperControlSlowestRate = hopperControlSlowestRate;
    }
    
    public Integer getHopperControlAdjustEvery() {
        return this.HopperControlAdjustEvery;
    }
    
    public void setHopperControlAdjustEvery(final Integer hopperControlAdjustEvery) {
        this.HopperControlAdjustEvery = hopperControlAdjustEvery;
    }
    
    public Boolean isWolfControlEnabled() {
        return this.WolfControlEnabled;
    }
    
    public Integer getWolfControlMax() {
        return this.WolfControlMax;
    }
    
    public boolean isBlockTypesLimit() {
        return this.BlockTypesLimit;
    }
    
    public HashMap<Material, Integer> getBlockLimit() {
        return this.blockLimit;
    }
    
    public boolean isIgnoreEntityWithPickedItem() {
        return this.IgnoreEntityWithPickedItem;
    }
    
    public int getAutoCleanMaxRemoved() {
        return this.AutoCleanMaxRemoved;
    }
    
    public int getCommandsCleanMaxRemoved() {
        return this.CommandsCleanMaxRemoved;
    }
    
    public int getAutoCleanExpandRange() {
        return this.AutoCleanExpandRange;
    }
    
    public boolean isPreventIronGolemSpawn() {
        return this.PreventIronGolemSpawn;
    }
    
    public boolean isCommandsCleanGroupChunks() {
        return this.CommandsCleanGroupChunks;
    }
    
    public int getCommandsCleanGroupChunksRadius() {
        return this.CommandsCleanGroupChunksRadius;
    }
    
    public int getLogFrom() {
        return this.LogFrom;
    }
    
    public boolean isLogEnabled() {
        return this.LogEnabled;
    }
    
    public boolean isExcludeDisabledFromList() {
        return this.ExcludeDisabledFromList;
    }
    
    public boolean isBlockTypesCheckPistonMove() {
        return this.BlockTypesCheckPistonMove;
    }
}
