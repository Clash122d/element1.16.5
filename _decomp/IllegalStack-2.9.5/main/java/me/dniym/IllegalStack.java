// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym;

import org.apache.logging.log4j.LogManager;
import java.util.HashSet;
import java.util.ArrayList;
import org.bukkit.World;
import org.bukkit.configuration.InvalidConfigurationException;
import java.io.FileNotFoundException;
import main.java.me.dniym.enums.Msg;
import org.bukkit.configuration.file.YamlConfiguration;
import java.util.Iterator;
import org.bukkit.configuration.file.FileConfiguration;
import java.io.IOException;
import org.bukkit.command.CommandSender;
import java.util.HashMap;
import java.io.File;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.Bukkit;
import org.bukkit.inventory.meta.ItemMeta;
import main.java.me.dniym.listeners.mcMMOListener;
import main.java.me.dniym.listeners.ProtectionListener;
import main.java.me.dniym.listeners.pLisbListener;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;
import main.java.me.dniym.commands.IllegalStackCommand;
import org.jetbrains.annotations.NotNull;
import main.java.me.dniym.listeners.Listener116;
import main.java.me.dniym.listeners.Listener114;
import main.java.me.dniym.listeners.Listener113;
import main.java.me.dniym.timers.sTimer;
import main.java.me.dniym.timers.syncTimer;
import main.java.me.dniym.timers.fTimer;
import org.bukkit.event.Listener;
import main.java.me.dniym.listeners.fListener;
import main.java.me.dniym.enums.Protections;
import main.java.me.dniym.utils.Scheduler;
import org.bukkit.plugin.Plugin;
import org.apache.logging.log4j.Logger;
import org.bukkit.plugin.java.JavaPlugin;

public class IllegalStack extends JavaPlugin
{
    private static final Logger LOGGER;
    private static IllegalStack plugin;
    private static Plugin ProCosmetics;
    private static boolean hasProtocolLib;
    private static boolean hasAttribAPI;
    private static boolean nbtAPI;
    private static boolean SlimeFun;
    private static boolean EpicRename;
    private static boolean ClueScrolls;
    private static boolean Spigot;
    private static boolean blockMetaData;
    private static boolean hasFactionGUI;
    private static boolean SmartInv;
    private static boolean SavageFac;
    private static boolean CMI;
    private static boolean hasMCMMO;
    private static boolean hasTraders;
    private static boolean hasChestedAnimals;
    private static boolean hasContainers;
    private static boolean hasShulkers;
    private static boolean hasAsyncScheduler;
    private static boolean hasElytra;
    private static boolean hasMagicPlugin;
    private static boolean disablePaperShulkerCheck;
    private static boolean hasUnbreakable;
    private static boolean hasStorage;
    private static boolean hasIds;
    private static String version;
    private Scheduler.ScheduledTask ScanTimer;
    private Scheduler.ScheduledTask SignTimer;
    private Scheduler.ScheduledTask syncTimer;
    
    public IllegalStack() {
        this.ScanTimer = null;
        this.SignTimer = null;
        this.syncTimer = null;
    }
    
    public static IllegalStack getPlugin() {
        return IllegalStack.plugin;
    }
    
    public void setPlugin(final IllegalStack plugin) {
        IllegalStack.plugin = plugin;
    }
    
    public static boolean isSpigot() {
        return IllegalStack.Spigot;
    }
    
    public static boolean isCMI() {
        return IllegalStack.CMI;
    }
    
    public static void setCMI(final boolean cMI) {
        IllegalStack.CMI = cMI;
    }
    
    public static void ReloadConfig(final Boolean wasCommand) {
        if (!wasCommand) {
            getPlugin().writeConfig();
        }
        getPlugin().updateConfig();
        getPlugin().loadConfig();
        getPlugin().loadMsgs();
        StartupPlugin();
    }
    
    private static void StartupPlugin() {
        try {
            Class.forName("org.spigotmc.SpigotConfig");
            IllegalStack.Spigot = true;
        }
        catch (final ClassNotFoundException e) {
            IllegalStack.LOGGER.info("Server is NOT spigot, disabling chat components.");
        }
        if (IllegalStack.plugin.getServer().getPluginManager().getPlugin("CMI") != null) {
            IllegalStack.CMI = true;
            if (Protections.BlockCMIShulkerStacking.isEnabled()) {
                IllegalStack.LOGGER.info("CMI was detected on your server, IllegalStack will block the ability to nest shulkers while shift+right clicking a shulker in your inventory!");
            }
            else {
                IllegalStack.LOGGER.info("CMI was detected on your server, however BlockCMIShulkerStacking is set to FALSE in your config, so players can use CMI to put shulkers inside shulkers!   To enable this protection add BlockCMIShulkerStacking: true to your config.yml.");
            }
        }
        if (fListener.getInstance() == null) {
            IllegalStack.plugin.getServer().getPluginManager().registerEvents((Listener)new fListener(IllegalStack.plugin), (Plugin)IllegalStack.plugin);
        }
        if (Protections.RemoveOverstackedItems.isEnabled()) {
            if (IllegalStack.plugin.ScanTimer == null) {
                Scheduler.runTaskTimerAsynchronously((Plugin)IllegalStack.plugin, new fTimer(IllegalStack.plugin), 10L, 10L);
                Scheduler.runTaskTimer((Plugin)IllegalStack.plugin, new syncTimer(IllegalStack.plugin), 10L, 10L);
            }
        }
        else {
            if (IllegalStack.plugin.ScanTimer != null) {
                IllegalStack.plugin.ScanTimer.cancel();
            }
            if (IllegalStack.plugin.syncTimer != null) {
                IllegalStack.plugin.syncTimer.cancel();
            }
        }
        if (Protections.RemoveBooksNotMatchingCharset.isEnabled() && !fListener.getInstance().is113() && !fListener.is18()) {
            if (IllegalStack.plugin.SignTimer == null) {
                Scheduler.runTaskTimerAsynchronously((Plugin)IllegalStack.plugin, new sTimer(), 10L, 10L);
            }
        }
        else if (IllegalStack.plugin.SignTimer != null) {
            IllegalStack.plugin.SignTimer.cancel();
        }
        if (fListener.getInstance().isAtLeast113()) {
            new Listener113(getPlugin());
        }
        if (fListener.getInstance().isAtLeast114()) {
            new Listener114(getPlugin());
            IllegalStack.LOGGER.info("ZombieVillagerTransformChance is set to {} *** Only really matters if the difficulty is set to HARD ***", (Object)Protections.ZombieVillagerTransformChance.getIntValue());
        }
        if (fListener.getInstance().getIs116() || fListener.getInstance().isIs117()) {
            new Listener116(getPlugin());
        }
    }
    
    public static boolean isEpicRename() {
        return IllegalStack.EpicRename;
    }
    
    public static void setEpicRename(final boolean epicRename) {
        IllegalStack.EpicRename = epicRename;
    }
    
    public static boolean isSlimeFun() {
        return IllegalStack.SlimeFun;
    }
    
    public static void setSlimeFun(final boolean slimeFun) {
        IllegalStack.SlimeFun = slimeFun;
    }
    
    public static String getVersion() {
        return IllegalStack.version;
    }
    
    public static boolean isNbtAPI() {
        return IllegalStack.nbtAPI;
    }
    
    public static void setNbtAPI(final boolean nbtAPI) {
        IllegalStack.nbtAPI = nbtAPI;
    }
    
    public static boolean isHasAttribAPI() {
        return IllegalStack.hasAttribAPI;
    }
    
    public static void setHasAttribAPI(final boolean hasAttribAPI) {
        IllegalStack.hasAttribAPI = hasAttribAPI;
    }
    
    public static boolean isClueScrolls() {
        return IllegalStack.ClueScrolls;
    }
    
    public static void setClueScrolls(final boolean clueScrolls) {
        IllegalStack.ClueScrolls = clueScrolls;
    }
    
    public static Plugin getProCosmetics() {
        return IllegalStack.ProCosmetics;
    }
    
    public static void setProCosmetics(final Plugin proCosmetics) {
        IllegalStack.ProCosmetics = proCosmetics;
    }
    
    public static boolean isHasMCMMO() {
        return IllegalStack.hasMCMMO;
    }
    
    public static void setHasMCMMO(final boolean hasMCMMO) {
        IllegalStack.hasMCMMO = hasMCMMO;
    }
    
    public static boolean hasFactionGUI() {
        return IllegalStack.hasFactionGUI;
    }
    
    public static void setHasFactionGUI(final boolean hasFactionGUI) {
        IllegalStack.hasFactionGUI = hasFactionGUI;
    }
    
    public static boolean hasContainers() {
        return IllegalStack.hasContainers;
    }
    
    public static boolean hasChestedAnimals() {
        return IllegalStack.hasChestedAnimals;
    }
    
    public static boolean hasProtocolLib() {
        return IllegalStack.hasProtocolLib;
    }
    
    public static void setHasProtocolLib(final boolean hasProtocolLib) {
        IllegalStack.hasProtocolLib = hasProtocolLib;
    }
    
    public static boolean isHasMagicPlugin() {
        return IllegalStack.hasMagicPlugin;
    }
    
    public static void setHasMagicPlugin(final boolean hasMagicPlugin) {
        IllegalStack.hasMagicPlugin = hasMagicPlugin;
    }
    
    public static boolean isBlockMetaData() {
        return IllegalStack.blockMetaData;
    }
    
    public static void setBlockMetaData(final boolean blockMetaData) {
        IllegalStack.blockMetaData = blockMetaData;
    }
    
    public static boolean hasTraders() {
        return IllegalStack.hasTraders;
    }
    
    @NotNull
    public static String getString(String version) {
        if (version.equalsIgnoreCase("v1_14_R1")) {
            version = getPlugin().getServer().getVersion().split(" ")[2];
            version = version.replace(")", "");
            version = version.replace(".", "_");
            final String[] ver = version.split("_");
            version = "v" + ver[0] + "_" + ver[1] + "_R" + ver[2];
        }
        return version;
    }
    
    public static boolean hasSmartInv() {
        return IllegalStack.SmartInv;
    }
    
    public static void setSmartInv(final boolean smartInv) {
        IllegalStack.SmartInv = smartInv;
    }
    
    public static boolean hasSavageFac() {
        return IllegalStack.SavageFac;
    }
    
    public static void setSavageFac(final boolean savageFac) {
        IllegalStack.SavageFac = savageFac;
    }
    
    public static boolean hasIds() {
        return IllegalStack.hasIds;
    }
    
    public static boolean hasAsyncScheduler() {
        return IllegalStack.hasAsyncScheduler;
    }
    
    public static boolean hasShulkers() {
        return IllegalStack.hasShulkers;
    }
    
    public static boolean hasElytra() {
        return IllegalStack.hasElytra;
    }
    
    public static boolean hasUnbreakable() {
        return IllegalStack.hasUnbreakable;
    }
    
    public static boolean isDisablePaperShulkerCheck() {
        return IllegalStack.disablePaperShulkerCheck;
    }
    
    public static void setDisablePaperShulkerCheck(final boolean disablePaperShulkerCheck) {
        IllegalStack.disablePaperShulkerCheck = disablePaperShulkerCheck;
    }
    
    public static boolean hasStorage() {
        return IllegalStack.hasStorage;
    }
    
    public void onEnable() {
        this.setPlugin(this);
        this.setVersion();
        this.loadConfig();
        this.updateConfig();
        this.loadMsgs();
        final IllegalStackCommand illegalStackCommand = new IllegalStackCommand();
        this.getCommand("istack").setExecutor((CommandExecutor)illegalStackCommand);
        this.getCommand("istack").setTabCompleter((TabCompleter)illegalStackCommand);
        IllegalStack.ProCosmetics = this.getServer().getPluginManager().getPlugin("ProCosmetics");
        if (this.getServer().getPluginManager().getPlugin("EpicRename") != null) {
            IllegalStack.EpicRename = true;
        }
        if (this.getServer().getPluginManager().getPlugin("ClueScrolls") != null) {
            setClueScrolls(true);
        }
        this.setHasChestedAnimals();
        this.setHasContainers();
        this.setHasTraders();
        this.setHasShulkers();
        this.setHasAsyncScheduler();
        this.setHasElytra();
        this.setHasUnbreakable();
        this.setHasStorage();
        try {
            Class.forName("com.github.stefvanschie.inventoryframework.Gui");
            IllegalStack.LOGGER.info("Found a plugin using InventoryFramework, these items will be whitelisted while inside their GUI.");
            setHasFactionGUI(true);
        }
        catch (final ClassNotFoundException ex) {}
        final ItemStack test = new ItemStack(Material.DIAMOND_AXE, 1);
        final ItemMeta im = test.getItemMeta();
        try {
            im.getAttributeModifiers();
            setHasAttribAPI(true);
        }
        catch (final NoSuchMethodError e) {
            setHasAttribAPI(false);
        }
        try {
            Class.forName("net.md_5.bungee.api.chat.ComponentBuilder");
            IllegalStack.LOGGER.info("Chat Components found! Enabling clickable commands in /istack");
            IllegalStack.Spigot = true;
        }
        catch (final ClassNotFoundException e2) {
            IllegalStack.LOGGER.info("Spigot chat components NOT found! disabling chat components.");
        }
        try {
            Class.forName("fr.minuskube.inv.content.InventoryProvider");
            setSavageFac(true);
        }
        catch (final ClassNotFoundException ex2) {}
        try {
            Class.forName("fr.minuskube.inv.SmartInventory");
            setSmartInv(true);
        }
        catch (final ClassNotFoundException ex3) {}
        try {
            Class.forName("org.bukkit.inventory.meta.BlockDataMeta");
            IllegalStack.blockMetaData = true;
        }
        catch (final ClassNotFoundException e2) {
            IllegalStack.LOGGER.info("Spigot chat components NOT found! disabling chat components.");
        }
        if (this.getServer().getPluginManager().getPlugin("CMI") != null) {
            IllegalStack.CMI = true;
            if (Protections.BlockCMIShulkerStacking.isEnabled()) {
                IllegalStack.LOGGER.info("CMI was detected on your server, IllegalStack will block the ability to nest shulkers while shift+right clicking a shulker in your inventory!");
            }
            else {
                IllegalStack.LOGGER.info("CMI was detected on your server, however BlockCMIShulkerStacking is set to FALSE in your config, so players can use CMI to put shulkers inside shulkers!   To enable this protection add BlockCMIShulkerStacking: true to your config.yml.");
            }
        }
        if (this.getServer().getPluginManager().getPlugin("ProtocolLib") != null && Protections.BlockBadItemsFromCreativeTab.isEnabled()) {
            IllegalStack.LOGGER.info("ProtocolLib was detected, creative inventory exploit detection enabled.  NOTE*  This protection ONLY needs to be turned on if you have regular (non op) players with access to /gmc");
            new pLisbListener(this);
        }
        if (this.getServer().getPluginManager().getPlugin("ProtocolLib") == null && Protections.DisableChestsOnMobs.isEnabled()) {
            IllegalStack.LOGGER.warn("ProtocolLib NOT FOUND!!!! and DisableChestsOnMobs protection is turned on.. It may still be possible for players to dupe using horses/donkeys on your server using a hacked client.  It is highly recommended that you install ProtocolLib for optimal protection!");
        }
        else if (Protections.DisableChestsOnMobs.isEnabled()) {
            new pLisbListener(this);
            setHasProtocolLib(true);
        }
        this.getServer().getPluginManager().registerEvents((Listener)new fListener(this), (Plugin)this);
        if (!fListener.is18()) {
            this.getServer().getPluginManager().registerEvents((Listener)new ProtectionListener(this), (Plugin)this);
        }
        if (Protections.RemoveOverstackedItems.isEnabled() || Protections.PreventVibratingBlocks.isEnabled()) {
            this.ScanTimer = Scheduler.runTaskTimerAsynchronously((Plugin)this, new fTimer(this), Protections.ItemScanTimer.getIntValue(), Protections.ItemScanTimer.getIntValue());
            this.syncTimer = Scheduler.runTaskTimer((Plugin)this, new syncTimer(this), 10L, 10L);
        }
        if (Protections.RemoveBooksNotMatchingCharset.isEnabled() && !fListener.getInstance().is113() && !fListener.is18()) {
            this.SignTimer = Scheduler.runTaskTimerAsynchronously((Plugin)this, new sTimer(), 10L, 10L);
        }
        if (fListener.getInstance().isAtLeast113()) {
            new Listener113(this);
        }
        if (fListener.getInstance().isAtLeast114()) {
            new Listener114(this);
            IllegalStack.LOGGER.info("ZombieVillagerTransformChance is set to {} *** Only really matters if the difficulty is set to HARD ***", (Object)Protections.ZombieVillagerTransformChance.getIntValue());
        }
        if (this.getServer().getPluginManager().getPlugin("Magic") != null) {
            setHasMagicPlugin(true);
        }
        if (this.getServer().getPluginManager().getPlugin("mcMMO") != null) {
            this.getServer().getPluginManager().registerEvents((Listener)new mcMMOListener(this), (Plugin)this);
            setHasMCMMO(true);
        }
        setNbtAPI(this.getServer().getPluginManager().getPlugin("NBTAPI") != null);
        if (!isNbtAPI() && Protections.DestroyInvalidShulkers.isEnabled()) {
            IllegalStack.LOGGER.warn("DestroyInvalidShulkers protection is turned on but this protection REQUIRES the use of NBTApi 2.0+ please install this plugin if you wish to use this feature: https://www.spigotmc.org/resources/nbt-api.7939/");
        }
        if (this.getServer().getPluginManager().getPlugin("Slimefun") != null) {
            IllegalStack.SlimeFun = true;
        }
        if (fListener.getInstance().getIs116()) {
            new Listener116(getPlugin());
        }
    }
    
    private void setHasTraders() {
        try {
            Class.forName("import org.bukkit.entity.TraderLlama");
            IllegalStack.hasTraders = true;
        }
        catch (final ClassNotFoundException ex) {}
    }
    
    private void setHasStorage() {
        final Inventory inv = Bukkit.getServer().createInventory((InventoryHolder)null, 9);
        try {
            inv.getStorageContents();
            IllegalStack.hasStorage = true;
        }
        catch (final NoSuchMethodError noSuchMethodError) {}
    }
    
    private void setHasUnbreakable() {
        final ItemStack is = new ItemStack(Material.DIRT);
        final ItemMeta im = is.getItemMeta();
        try {
            im.setUnbreakable(false);
            IllegalStack.hasUnbreakable = true;
        }
        catch (final NoSuchMethodError noSuchMethodError) {}
    }
    
    private void setHasElytra() {
        final Material m = Material.matchMaterial("Elytra");
        if (m != null) {
            IllegalStack.hasElytra = true;
        }
    }
    
    private void setHasIds() {
        final ItemStack is = new ItemStack(Material.BEDROCK);
        try {
            is.getType().getId();
            IllegalStack.hasIds = true;
        }
        catch (final IllegalArgumentException ex) {}
    }
    
    private void setHasShulkers() {
        try {
            Class.forName("org.bukkit.block.ShulkerBox");
            IllegalStack.hasShulkers = true;
        }
        catch (final ClassNotFoundException ex) {}
    }
    
    private void setHasContainers() {
        try {
            Class.forName("org.bukkit.block.Container");
            IllegalStack.hasContainers = true;
        }
        catch (final ClassNotFoundException ex) {}
    }
    
    private void setHasAsyncScheduler() {
        try {
            Class.forName("org.bukkit.Server.getAsyncScheduler");
            IllegalStack.hasAsyncScheduler = true;
        }
        catch (final ClassNotFoundException ex) {}
    }
    
    private void setHasChestedAnimals() {
        try {
            Class.forName("org.bukkit.entity.ChestedHorse");
            IllegalStack.hasChestedAnimals = true;
        }
        catch (final ClassNotFoundException ex) {}
    }
    
    private void updateConfig() {
        final File conf = new File(this.getDataFolder(), "config.yml");
        final FileConfiguration config = this.getConfig();
        final HashMap<String, Object> added = new HashMap<String, Object>();
        for (final Protections p : Protections.values()) {
            if (p.getCommand().isEmpty()) {
                if (p.isRelevantToVersion(getVersion())) {
                    if (config.getString(p.getConfigPath()) == null) {
                        if (p.getConfigValue() instanceof Boolean) {
                            p.setEnabled((boolean)p.getDefaultValue());
                        }
                        added.put(p.getConfigPath(), p.getDefaultValue());
                    }
                    for (final Protections child : p.getChildren()) {
                        if (config.getString(child.getConfigPath()) == null) {
                            if (child.getConfigValue() instanceof Boolean) {
                                child.setEnabled((boolean)child.getDefaultValue());
                            }
                            added.put(child.getConfigPath(), child.getDefaultValue());
                        }
                    }
                }
                else if (config.getString(p.getConfigPath()) != null) {
                    if (p.getVersion().isEmpty()) {
                        final Protections parent = Protections.getParentByChild(p);
                        if (parent == null || !parent.isRelevantToVersion(getVersion())) {
                            added.put(p.getConfigPath(), null);
                        }
                    }
                    else {
                        added.put(p.getConfigPath(), null);
                        for (final Protections child : p.getChildren()) {
                            added.put(child.getConfigPath(), null);
                        }
                    }
                }
            }
        }
        boolean updated = false;
        if (config.getString("UserRequested.Obscure.HackedShulker.RemoveOnChunkLoad") != null) {
            config.set("UserRequested.Obscure.HackedShulker.RemoveOnChunkLoad", (Object)null);
        }
        if (config.getString("Exploits.Enchants.AllowOpBypass") != null) {
            config.set("Exploits.Enchants.AllowOpBypass", (Object)null);
        }
        for (final String key : added.keySet()) {
            if (added.get(key) == null) {
                IllegalStack.LOGGER.info("Found an old configuration value that is no longer used or not relevant to your server version: {} it has been removed from the config.", (Object)key);
                config.set(key, (Object)null);
            }
            else {
                IllegalStack.LOGGER.info("Found a missing configuration value {} it has been added to the config with the default value of: {}", (Object)key, added.get(key));
                config.set(key, added.get(key));
                final Protections p = Protections.findByConfig(key);
                if (p != null && added.get(key) instanceof Boolean) {
                    p.setEnabled(added.get(key));
                }
                if (p == Protections.AlsoPreventHeadInside && Material.matchMaterial("COMPOSTER") != null) {
                    Protections.AlsoPreventHeadInside.addTxtSet("COMPOSTER", null);
                }
            }
            updated = true;
        }
        if (updated) {
            try {
                config.save(conf);
            }
            catch (final IOException e1) {
                IllegalStack.LOGGER.error("Failed to update config!", (Throwable)e1);
            }
        }
    }
    
    private void loadMsgs() {
        final File conf = new File(this.getDataFolder(), "messages.yml");
        final YamlConfiguration fc = new YamlConfiguration();
        try {
            fc.load(conf);
        }
        catch (final FileNotFoundException e) {
            IllegalStack.LOGGER.info("Creating messages.yml");
            for (final Msg m : Msg.values()) {
                if (fc.getString(m.name()) == null) {
                    IllegalStack.LOGGER.info("Adding default message to messages.yml for: {}", (Object)m.name());
                    fc.set(m.name(), (Object)m.getConfigVal());
                }
            }
            try {
                fc.save(conf);
            }
            catch (final IOException e2) {
                e2.printStackTrace();
            }
        }
        catch (final IOException | InvalidConfigurationException e3) {
            e3.printStackTrace();
        }
        if (fc != null) {
            boolean update = false;
            for (final Msg m : Msg.values()) {
                if (fc.getString(m.name()) == null) {
                    IllegalStack.LOGGER.info(" {} Was missing from messages.yml, adding it with the default value {}", (Object)m.name(), (Object)m.getConfigVal());
                    fc.set(m.name(), (Object)m.getConfigVal());
                    update = true;
                }
                m.setValue(fc.getString(m.name()));
            }
            if (update) {
                try {
                    fc.save("plugins/IllegalStack/messages.yml");
                }
                catch (final IOException e4) {
                    e4.printStackTrace();
                }
            }
        }
    }
    
    private void loadConfig() {
        final File conf = new File(this.getDataFolder(), "config.yml");
        try {
            IllegalStack.plugin.getConfig().load(conf);
        }
        catch (final FileNotFoundException e) {
            IllegalStack.LOGGER.error("Configuration File Not Found! /plugins/IllegalStack/config.yml - Creating a new one with default values.");
            final FileConfiguration config = this.getConfig();
            try {
                config.save(conf);
            }
            catch (final IOException e2) {
                IllegalStack.LOGGER.error("failed to save config?", (Throwable)e2);
            }
            this.writeConfig();
        }
        catch (final IOException | InvalidConfigurationException e3) {
            e3.printStackTrace();
        }
        if (this.getConfig().getString("ConfigVersion") == null) {
            final File confOld = new File(this.getDataFolder(), "config.OLD");
            final FileConfiguration config = this.getConfig();
            conf.renameTo(confOld);
            try {
                config.set("Settings", (Object)null);
                config.save(conf);
            }
            catch (final IOException e2) {
                e2.printStackTrace();
            }
            IllegalStack.LOGGER.warn("You are upgrading from an older version, I apologize but we need to regenerate your Config.yml file.  Your old settings have been saved in /plugins/IllegalStack/config.OLD");
            try {
                conf.createNewFile();
                this.writeConfig();
            }
            catch (final IOException e4) {
                e4.printStackTrace();
            }
        }
        Protections.update();
        StringBuilder whitelisted = new StringBuilder();
        for (final String s : Protections.NetherWhiteList.getTxtSet()) {
            whitelisted.append(" ").append(s);
        }
        if (whitelisted.length() > 0) {
            String mode = "allowed";
            if (!Protections.NetherWhiteListMode.isEnabled()) {
                mode = "NOT allowed";
            }
            IllegalStack.LOGGER.info("The following entity's (by name) are {} to travel through nether portals: {}", (Object)mode, (Object)whitelisted);
        }
        whitelisted = new StringBuilder();
        for (final String s : Protections.EndWhiteList.getTxtSet()) {
            whitelisted.append(" ").append(s);
        }
        if (whitelisted.length() > 0) {
            String mode = "allowed";
            if (!Protections.EndWhiteListMode.isEnabled()) {
                mode = "NOT allowed";
            }
            IllegalStack.LOGGER.info("The following entity's (by name) are {} to travel through end portals: {}", (Object)mode, (Object)whitelisted);
        }
        whitelisted = new StringBuilder();
        for (final String s : Protections.NotifyInsteadOfBlockExploits.getTxtSet()) {
            whitelisted.append(" ").append(s);
        }
        if (whitelisted.length() > 0) {
            IllegalStack.LOGGER.warn("WARNING: IllegalStack will NOT block but instead, will notify for the following exploits: {}", (Object)whitelisted);
        }
        whitelisted = new StringBuilder();
        for (final String s : Protections.DisableInWorlds.getTxtSet()) {
            final World w = this.getServer().getWorld(s);
            if (w == null) {
                IllegalStack.LOGGER.warn("IllegalStack was told to ignore all checks in the world {} in the configuration but this does not appear to be a loaded world...  Please double check your config.yml!", (Object)s);
            }
            whitelisted.append(" ").append(s);
        }
        if (whitelisted.length() > 0) {
            IllegalStack.LOGGER.warn("IllegalStack will NOT do any exploit checks in the following worlds: {}", (Object)whitelisted);
        }
        whitelisted = new StringBuilder();
        for (final String s : Protections.RemoveItemTypes.getTxtSet()) {
            Material m = null;
            if (s.equalsIgnoreCase("ENCHANTED_GOLDEN_APPLE")) {
                m = Material.matchMaterial("GOLDEN_APPLE");
                Protections.RemoveItemTypes.setNukeApples(true);
                IllegalStack.LOGGER.info("Now removing enchanted golden apples.");
            }
            else {
                m = Material.matchMaterial(s);
                int id = -1;
                int data = 0;
                if (m != null) {
                    whitelisted.append(s).append(" ");
                }
                else {
                    if (s.contains(":")) {
                        final String[] splStr = s.split(":");
                        try {
                            id = Integer.parseInt(splStr[0]);
                            data = Integer.parseInt(splStr[1]);
                        }
                        catch (final NumberFormatException ex) {}
                    }
                    if (id != -1) {
                        whitelisted.append(s).append(" ");
                    }
                    else {
                        IllegalStack.LOGGER.warn("Unable to find a material matching: {} make sure it is a valid minecraft material type!", (Object)s);
                    }
                }
            }
        }
        if (whitelisted.length() > 0) {
            IllegalStack.LOGGER.info("The following materials will be removed from player inventories when found: {}", (Object)whitelisted);
        }
        whitelisted = new StringBuilder();
        for (final String s : Protections.AllowStack.getTxtSet()) {
            final Material m = Material.matchMaterial(s);
            if (m != null) {
                whitelisted.append(s).append(" ");
            }
            else {
                IllegalStack.LOGGER.warn("Unable to find a material matching: {} make sure it is a valid minecraft material type!", (Object)s);
            }
        }
        if (whitelisted.length() > 0) {
            IllegalStack.LOGGER.info("The following materials are allowed to have stacks larger than the vanilla size: {}", (Object)whitelisted);
        }
        whitelisted = new StringBuilder();
        for (final String s : Protections.BookAuthorWhitelist.getTxtSet()) {
            whitelisted.append(s).append(" ");
        }
        if (whitelisted.length() > 0) {
            IllegalStack.LOGGER.info("The following players may create books that do NOT match the specified charset (change in config!): {}", (Object)whitelisted);
        }
        whitelisted = new StringBuilder();
        for (final String s : Protections.ItemNamesToRemove.getTxtSet()) {
            whitelisted.append(" ").append(s);
        }
        if (whitelisted.length() > 0) {
            IllegalStack.LOGGER.info("Items matching the following names will be removed from players inventories: {}", (Object)whitelisted);
        }
        whitelisted = new StringBuilder();
        for (final String s : Protections.ItemLoresToRemove.getTxtSet()) {
            whitelisted.append(" ").append(s);
        }
        if (whitelisted.length() > 0) {
            IllegalStack.LOGGER.info("Items matching the following lore will be removed from players inventories: {}", (Object)whitelisted);
        }
    }
    
    public void onDisable() {
        if (IllegalStack.hasAsyncScheduler) {
            this.getServer().getAsyncScheduler().cancelTasks((Plugin)this);
        }
        this.writeConfig();
    }
    
    private void writeConfig() {
        final File conf = new File(this.getDataFolder(), "config.yml");
        final FileConfiguration config = this.getConfig();
        final HashMap<Protections, Boolean> relevant = Protections.getRelevantTo(getVersion());
        config.set("ConfigVersion", (Object)"2.0");
        for (final Protections p : relevant.keySet()) {
            if (relevant.get(p)) {
                if (config.getString(p.getConfigPath()) == null) {
                    config.set(p.getConfigPath(), p.getDefaultValue());
                    IllegalStack.LOGGER.warn("Found a missing protection from your configuration: {} it has been added with a default value of: {}", (Object)p.name(), p.getDefaultValue());
                }
                if (p.isList()) {
                    final ArrayList<String> list = new ArrayList<String>();
                    for (final String s : (HashSet)p.getConfigValue()) {
                        list.add(s);
                    }
                    config.set(p.getConfigPath(), (Object)list);
                }
                else {
                    if (p.getConfigValue() instanceof String) {
                        config.set(p.getConfigPath(), p.getConfigValue());
                    }
                    else if (p.getConfigValue() instanceof Integer) {
                        config.set(p.getConfigPath(), p.getConfigValue());
                    }
                    else {
                        config.set(p.getConfigPath(), (Object)p.isEnabled());
                    }
                    if ((p != Protections.DestroyBadSignsonChunkLoad && p != Protections.RemoveExistingGlitchedMinecarts) || !p.isEnabled()) {
                        continue;
                    }
                    p.setEnabled(false);
                    IllegalStack.LOGGER.warn("Automatically disabling " + p.getConfigPath() + " this setting should never be left on indefinitely.");
                    config.set(p.getConfigPath(), (Object)false);
                }
            }
            else {
                if (config.getString(p.getConfigPath()) == null) {
                    continue;
                }
                config.set(p.getConfigPath(), (Object)null);
                IllegalStack.LOGGER.info("Found a protection in the config that was not relevant to your server version: {} ( {} + ) it has been removed.", (Object)p.name(), (Object)p.getVersion());
            }
        }
        try {
            config.save(conf);
        }
        catch (final IOException e1) {
            IllegalStack.LOGGER.error("Failed to save config?", (Throwable)e1);
        }
    }
    
    private void setVersion() {
        String version = this.getServer().getClass().getPackage().getName().replace(".", ",").split(",")[3];
        version = (IllegalStack.version = getString(version));
    }
    
    static {
        LOGGER = LogManager.getLogger("IllegalStack/" + IllegalStack.class.getSimpleName());
        IllegalStack.ProCosmetics = null;
        IllegalStack.hasProtocolLib = false;
        IllegalStack.hasAttribAPI = false;
        IllegalStack.nbtAPI = false;
        IllegalStack.SlimeFun = false;
        IllegalStack.EpicRename = false;
        IllegalStack.ClueScrolls = false;
        IllegalStack.Spigot = false;
        IllegalStack.blockMetaData = false;
        IllegalStack.hasFactionGUI = false;
        IllegalStack.SmartInv = false;
        IllegalStack.SavageFac = false;
        IllegalStack.CMI = false;
        IllegalStack.hasMCMMO = false;
        IllegalStack.hasTraders = false;
        IllegalStack.hasChestedAnimals = false;
        IllegalStack.hasContainers = false;
        IllegalStack.hasShulkers = false;
        IllegalStack.hasAsyncScheduler = false;
        IllegalStack.hasElytra = false;
        IllegalStack.hasMagicPlugin = false;
        IllegalStack.disablePaperShulkerCheck = false;
        IllegalStack.hasUnbreakable = false;
        IllegalStack.hasStorage = false;
        IllegalStack.hasIds = false;
        IllegalStack.version = "";
    }
}
