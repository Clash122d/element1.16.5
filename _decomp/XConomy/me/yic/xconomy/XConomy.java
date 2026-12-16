// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy;

import me.yic.xconomy.depend.economy.VaultHook;
import org.bukkit.command.Command;
import me.yic.xconomy.utils.EconomyCommand;
import me.yic.xconomy.info.UpdateConfig;
import me.yic.xconomy.info.DataBaseConfig;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import me.yic.xconomy.info.DefaultConfig;
import me.yic.xconomy.adapter.comp.CConfig;
import java.io.File;
import me.yic.xconomy.lang.MessagesManager;
import java.lang.reflect.Field;
import me.yic.xconomy.task.Baltop;
import org.bukkit.command.CommandMap;
import org.bukkit.command.TabCompleter;
import me.yic.xconomy.listeners.TabList;
import org.bukkit.command.CommandExecutor;
import me.yic.xc_libs.bstats.charts.CustomChart;
import me.yic.xc_libs.bstats.charts.SimplePie;
import org.bukkit.event.Listener;
import me.yic.xconomy.listeners.ConnectionListeners;
import java.util.Collections;
import org.bukkit.plugin.Plugin;
import me.yic.xconomy.task.Updater;
import me.yic.xconomy.data.DataLink;
import me.yic.xconomy.depend.NonPlayerPlugin;
import me.yic.xconomy.depend.LoadEconomy;
import me.yic.xconomy.info.MCVersion;
import org.bukkit.Bukkit;
import me.yic.xconomy.data.ImportData;
import me.yic.xconomy.depend.Placeholder;
import me.yic.xc_libs.bstats.bukkit.Metrics;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.plugin.java.JavaPlugin;

public class XConomy extends JavaPlugin
{
    public static final String version = "Bukkit";
    public static String PVersion;
    private static XConomy instance;
    public static String syncversion;
    private BukkitTask refresherTask;
    Metrics metrics;
    private Placeholder papiExpansion;
    private ImportData itd;
    
    public XConomy() {
        this.refresherTask = null;
        this.metrics = null;
        this.papiExpansion = null;
        this.itd = null;
    }
    
    public void onEnable() {
        XConomy.instance = this;
        XConomy.PVersion = getInstance().getDescription().getVersion();
        this.load();
        XConomyLoad.LoadConfig();
        if (XConomyLoad.Config.ISOLDCONFIG) {
            this.getLogger().warning("==================================================");
            this.getLogger().warning("Please regenerate all configuration files");
            this.getLogger().warning("==================================================");
            this.logger("XConomy\u5df2\u6210\u529f\u5378\u8f7d", 0, null);
            return;
        }
        if (XConomyLoad.Config.IMPORTMODE) {
            (this.itd = new ImportData(this)).onEnable();
            return;
        }
        MCVersion.MCVersion = Bukkit.getBukkitVersion().toLowerCase();
        MCVersion.chatcolorcheck();
        if (!LoadEconomy.load()) {
            this.getLogger().warning("No supported dependent plugins were found");
            this.getLogger().warning("[ Vault ][ Enterprise ]");
            this.logger("XConomy\u5df2\u6210\u529f\u5378\u8f7d", 0, null);
            return;
        }
        AdapterManager.foundvaultOfflinePermManager = this.checkVaultOfflinePermManager();
        if (Bukkit.getPluginManager().getPlugin("DatabaseDrivers") != null) {
            this.logger("\u53d1\u73b0 DatabaseDrivers", 0, null);
            XConomyLoad.DConfig.DDrivers = true;
        }
        NonPlayerPlugin.load();
        if (!DataLink.create()) {
            this.logger("XConomy\u5df2\u6210\u529f\u5378\u8f7d", 0, null);
            return;
        }
        if (XConomyLoad.Config.CHECK_UPDATE) {
            new Updater().runTaskAsynchronously((Plugin)this);
        }
        if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            this.logger("\u53d1\u73b0 PlaceholderAPI", 0, null);
            if (checkVaultPE()) {
                this.logger(null, 0, String.join("", Collections.nCopies(70, "=")));
                this.logger("vault-baltop-tips-a", 0, null);
                this.logger("vault-baltop-tips-b", 0, null);
                this.logger(null, 0, String.join("", Collections.nCopies(70, "=")));
                AdapterManager.foundvaultpe = true;
            }
            this.setupPlaceHolderAPI();
        }
        this.getServer().getPluginManager().registerEvents((Listener)new ConnectionListeners(), (Plugin)this);
        (this.metrics = new Metrics(this, 6588)).addCustomChart(new SimplePie("uuid-mode", () -> XConomyLoad.Config.UUIDMODE.toString().substring(11)));
        Bukkit.getPluginCommand("money").setExecutor((CommandExecutor)new Commands());
        Bukkit.getPluginCommand("balance").setExecutor((CommandExecutor)new Commands());
        Bukkit.getPluginCommand("balancetop").setExecutor((CommandExecutor)new Commands());
        Bukkit.getPluginCommand("pay").setExecutor((CommandExecutor)new Commands());
        Bukkit.getPluginCommand("xconomy").setExecutor((CommandExecutor)new Commands());
        Bukkit.getPluginCommand("paytoggle").setExecutor((CommandExecutor)new Commands());
        Bukkit.getPluginCommand("paypermission").setExecutor((CommandExecutor)new Commands());
        this.getCommand("money").setTabCompleter((TabCompleter)new TabList());
        this.getCommand("balance").setTabCompleter((TabCompleter)new TabList());
        this.getCommand("balancetop").setTabCompleter((TabCompleter)new TabList());
        this.getCommand("pay").setTabCompleter((TabCompleter)new TabList());
        this.getCommand("xconomy").setTabCompleter((TabCompleter)new TabList());
        this.getCommand("paytoggle").setTabCompleter((TabCompleter)new TabList());
        this.getCommand("paypermission").setTabCompleter((TabCompleter)new TabList());
        this.getCommand("paypermission").setPermission("xconomy.admin.permission");
        if (XConomyLoad.Config.ECO_COMMAND) {
            try {
                final Field bukkitCommandMap = Bukkit.getServer().getClass().getDeclaredField("commandMap");
                bukkitCommandMap.setAccessible(true);
                final CommandMap commandMap = (CommandMap)bukkitCommandMap.get(Bukkit.getServer());
                this.coveress(commandMap);
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        XConomyLoad.Initial();
        final int time = XConomyLoad.Config.REFRESH_TIME;
        this.refresherTask = new Baltop().runTaskTimerAsynchronously((Plugin)this, time * 20L, time * 20L);
        this.logger(null, 0, "===== YiC =====");
    }
    
    public void onDisable() {
        if (XConomyLoad.Config.IMPORTMODE) {
            this.itd.onDisable();
            return;
        }
        LoadEconomy.unload();
        if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null && this.papiExpansion != null) {
            try {
                this.papiExpansion.unregister();
            }
            catch (final NoSuchMethodError noSuchMethodError) {}
        }
        if (this.refresherTask != null) {
            this.refresherTask.cancel();
        }
        XConomyLoad.Unload();
        this.logger("XConomy\u5df2\u6210\u529f\u5378\u8f7d", 0, null);
    }
    
    public static XConomy getInstance() {
        return XConomy.instance;
    }
    
    private void setupPlaceHolderAPI() {
        this.papiExpansion = new Placeholder(this);
        if (this.papiExpansion.register()) {
            this.getLogger().info("PlaceholderAPI successfully hooked");
        }
        else {
            this.getLogger().warning("PlaceholderAPI unsuccessfully hooked");
        }
    }
    
    public void logger(final String tag, final int type, final String message) {
        String mess = message;
        if (tag != null) {
            if (message == null) {
                mess = MessagesManager.systemMessage(tag);
            }
            else if (message.startsWith("<#>")) {
                mess = message.substring(3) + MessagesManager.systemMessage(tag);
            }
            else {
                mess = MessagesManager.systemMessage(tag) + message;
            }
        }
        if (type == 1) {
            this.getLogger().warning(mess);
        }
        else {
            this.getLogger().info(mess);
        }
    }
    
    private void load() {
        this.saveDefaultConfig();
        this.update_config();
        this.reloadConfig();
        final File config = new File(this.getDataFolder(), "config.yml");
        DefaultConfig.config = new CConfig(config);
        final File file = new File(getInstance().getDataFolder(), "database.yml");
        if (!file.exists()) {
            getInstance().saveResource("database.yml", false);
        }
        DataBaseConfig.config = new CConfig((FileConfiguration)YamlConfiguration.loadConfiguration(file));
    }
    
    private static boolean checkVaultPE() {
        final File peFolder = new File(Bukkit.getPluginManager().getPlugin("PlaceholderAPI").getDataFolder(), "config.yml");
        if (!peFolder.exists()) {
            return false;
        }
        final FileConfiguration peConfig = (FileConfiguration)YamlConfiguration.loadConfiguration(peFolder);
        return peConfig.contains("expansions.vault.baltop.enabled") && peConfig.getBoolean("expansions.vault.baltop.enabled");
    }
    
    private void update_config() {
        final File config = new File(this.getDataFolder(), "config.yml");
        final boolean update = UpdateConfig.update(this.getConfig(), config);
        if (update) {
            this.saveConfig();
        }
    }
    
    public File getPDataFolder() {
        return new File(getInstance().getDataFolder(), "playerdata");
    }
    
    private void coveress(final CommandMap commandMap) {
        final Command commanda = new EconomyCommand("economy");
        commandMap.register("economy", commanda);
        final Command commandb = new EconomyCommand("eco");
        commandMap.register("eco", commandb);
        final Command commandc = new EconomyCommand("ebalancetop");
        commandMap.register("ebalancetop", commandc);
        final Command commandd = new EconomyCommand("ebaltop");
        commandMap.register("ebaltop", commandd);
        final Command commande = new EconomyCommand("eeconomy");
        commandMap.register("eeconomy", commande);
    }
    
    private boolean checkVaultOfflinePermManager() {
        if (LoadEconomy.vault && VaultHook.vaultPerm != null) {
            final String name = VaultHook.vaultPerm.getName();
            switch (name) {
                case "LuckPerms": {
                    return true;
                }
            }
        }
        return false;
    }
    
    static {
        XConomy.syncversion = "2.22";
    }
}
