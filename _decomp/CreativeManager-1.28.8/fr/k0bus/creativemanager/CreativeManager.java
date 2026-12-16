// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager;

import fr.k0bus.creativemanager_libs.k0buscore.utils.StringUtils;
import org.bukkit.Bukkit;
import org.bukkit.permissions.Permission;
import org.bukkit.entity.EntityType;
import org.bukkit.command.PluginCommand;
import org.bukkit.command.TabCompleter;
import fr.k0bus.creativemanager.commands.cm.CreativeManagerCommandTab;
import fr.k0bus.creativemanager.commands.SubCommands;
import org.bukkit.command.CommandExecutor;
import fr.k0bus.creativemanager.commands.cm.CreativeManagerCommands;
import fr.k0bus.creativemanager.event.plugin.ChestShop;
import fr.k0bus.creativemanager.event.plugin.SlimeFun;
import fr.k0bus.creativemanager.event.PlayerPickup;
import fr.k0bus.creativemanager.event.PlayerHitEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import fr.k0bus.creativemanager.event.InventoryMove;
import org.bukkit.inventory.meta.ItemMeta;
import fr.k0bus.creativemanager.event.CreativeCopy;
import fr.k0bus.creativemanager.event.PlayerDeath;
import fr.k0bus.creativemanager.event.ExplodeEvent;
import fr.k0bus.creativemanager.event.PlayerPreCommand;
import fr.k0bus.creativemanager.event.InventoryOpen;
import fr.k0bus.creativemanager.event.ProjectileThrow;
import fr.k0bus.creativemanager.event.MonsterSpawnEvent;
import fr.k0bus.creativemanager.event.PistonEvent;
import fr.k0bus.creativemanager.event.PlayerLogin;
import fr.k0bus.creativemanager.event.PlayerQuit;
import fr.k0bus.creativemanager.event.PlayerGamemodeChange;
import fr.k0bus.creativemanager.event.PlayerDrop;
import fr.k0bus.creativemanager.event.PlayerInteractAtEntity;
import fr.k0bus.creativemanager.event.PlayerInteractEntity;
import fr.k0bus.creativemanager.event.PlayerInteract;
import fr.k0bus.creativemanager.event.PlayerBreak;
import org.bukkit.event.Listener;
import fr.k0bus.creativemanager.event.PlayerBuild;
import org.bukkit.plugin.PluginManager;
import fr.k0bus.creativemanager_libs.k0buscore.config.Configuration;
import org.bukkit.plugin.Plugin;
import fr.k0bus.creativemanager.task.SaveTask;
import org.bukkit.plugin.java.JavaPlugin;
import fr.k0bus.creativemanager_libs.bstats.bukkit.Metrics;
import net.md_5.bungee.api.ChatColor;
import me.ryanhamshire.GriefPrevention.GriefPrevention;
import me.angeschossen.lands.api.integration.LandsIntegration;
import fr.k0bus.creativemanager.log.DataManager;
import fr.k0bus.creativemanager_libs.k0buscore.config.Lang;
import fr.k0bus.creativemanager.settings.Settings;
import fr.k0bus.creativemanager_libs.k0buscore.K0busCore;

public class CreativeManager extends K0busCore
{
    public static String TAG;
    private final String invTag;
    private static Settings settings;
    private static Lang lang;
    private DataManager dataManager;
    private int saveTask;
    private LandsIntegration landsIntegration;
    private GriefPrevention griefPrevention;
    
    public CreativeManager() {
        this.invTag = ChatColor.BOLD + "" + ChatColor.DARK_RED + "CM " + ChatColor.RESET + "> ";
    }
    
    @Override
    public void onEnable() {
        super.onEnable();
        K0busCore.getLog().log("&9=============================================================");
        this.checkUpdate(75097);
        new Metrics(this, 11481);
        K0busCore.getLog().log("&9=============================================================");
        K0busCore.getLog().log("&2Created by K0bus for AkuraGaming");
        K0busCore.getLog().log("&9=============================================================");
        K0busCore.getLog().log("&2Check config file for update");
        this.updateConfig();
        K0busCore.getLog().log("&2Loading config file");
        this.loadConfigManager();
        this.registerEvent(this.getServer().getPluginManager());
        K0busCore.getLog().log("&2Listener registered");
        this.registerCommand();
        K0busCore.getLog().log("&2Commands registered");
        this.registerPermissions();
        this.loadLog();
        this.saveTask = SaveTask.run(this);
        if (getSettings().getBoolean("stop-inventory-save")) {
            K0busCore.getLog().log("&cWarning : &4'stop-inventory-save' set on 'true' then all features about inventory as been disabled !");
        }
        K0busCore.getLog().log("&9=============================================================");
    }
    
    public void registerProtectionsAPI() {
        if (this.getServer().getPluginManager().isPluginEnabled("Lands")) {
            this.landsIntegration = new LandsIntegration((Plugin)this);
        }
        if (this.getServer().getPluginManager().isPluginEnabled("GriefPrevention")) {
            this.griefPrevention = GriefPrevention.instance;
        }
    }
    
    public void loadConfigManager() {
        CreativeManager.settings = new Settings(this);
        K0busCore.getLog().log("&2Configuration loaded");
        CreativeManager.lang = new Lang(CreativeManager.settings.getLang(), this);
        K0busCore.getLog().log("&2Language loaded &7[" + CreativeManager.settings.getLang() + "]");
        CreativeManager.TAG = CreativeManager.settings.getTag();
        CreativeManager.antiSpamTick = CreativeManager.settings.getInt("antispam-tick");
    }
    
    public void updateConfig() {
        Configuration.updateConfig("lang/en_EN.yml", this);
        Configuration.updateConfig("lang/es_ES.yml", this);
        Configuration.updateConfig("lang/fr_FR.yml", this);
        Configuration.updateConfig("lang/it_IT.yml", this);
        Configuration.updateConfig("lang/ru_RU.yml", this);
        Configuration.updateConfig("config.yml", this);
    }
    
    private void registerEvent(final PluginManager pm) {
        pm.registerEvents((Listener)new PlayerBuild(this), (Plugin)this);
        pm.registerEvents((Listener)new PlayerBreak(this), (Plugin)this);
        pm.registerEvents((Listener)new PlayerInteract(), (Plugin)this);
        pm.registerEvents((Listener)new PlayerInteractEntity(), (Plugin)this);
        pm.registerEvents((Listener)new PlayerInteractAtEntity(), (Plugin)this);
        pm.registerEvents((Listener)new PlayerDrop(), (Plugin)this);
        pm.registerEvents((Listener)new PlayerGamemodeChange(this), (Plugin)this);
        pm.registerEvents((Listener)new PlayerQuit(this), (Plugin)this);
        pm.registerEvents((Listener)new PlayerLogin(this), (Plugin)this);
        pm.registerEvents((Listener)new PistonEvent(this), (Plugin)this);
        pm.registerEvents((Listener)new MonsterSpawnEvent(this), (Plugin)this);
        pm.registerEvents((Listener)new ProjectileThrow(), (Plugin)this);
        pm.registerEvents((Listener)new InventoryOpen(), (Plugin)this);
        pm.registerEvents((Listener)new PlayerPreCommand(this), (Plugin)this);
        pm.registerEvents((Listener)new ExplodeEvent(this), (Plugin)this);
        pm.registerEvents((Listener)new PlayerDeath(), (Plugin)this);
        pm.registerEvents((Listener)new CreativeCopy(this), (Plugin)this);
        try {
            ItemMeta.class.getMethod("getPersistentDataContainer", (Class<?>[])null);
            pm.registerEvents((Listener)new InventoryMove(), (Plugin)this);
        }
        catch (final NoSuchMethodException | SecurityException e) {
            K0busCore.getLog().log("NBT Protection disabled on your Minecraft version");
            pm.registerEvents((Listener)new InventoryMove(false), (Plugin)this);
        }
        try {
            ProjectileHitEvent.class.getMethod("getHitEntity", (Class<?>[])null);
            pm.registerEvents((Listener)new PlayerHitEvent(true), (Plugin)this);
        }
        catch (final NoSuchMethodException | SecurityException e) {
            K0busCore.getLog().log("PvP / PvE Protection can't protect from projectile on this Spigot version !");
            pm.registerEvents((Listener)new PlayerHitEvent(false), (Plugin)this);
        }
        try {
            Class.forName("org.bukkit.event.entity.EntityPickupItemEvent");
            pm.registerEvents((Listener)new PlayerPickup(), (Plugin)this);
        }
        catch (final ClassNotFoundException e2) {
            K0busCore.getLog().log("Player pickup protection not enabled on this Spigot version !");
        }
        if (this.getServer().getPluginManager().isPluginEnabled("Slimefun")) {
            pm.registerEvents((Listener)new SlimeFun(this), (Plugin)this);
        }
        if (this.getServer().getPluginManager().isPluginEnabled("ChestShop")) {
            pm.registerEvents((Listener)new ChestShop(this), (Plugin)this);
        }
    }
    
    private void registerCommand() {
        final PluginCommand mainCommand = this.getCommand("cm");
        if (mainCommand != null) {
            mainCommand.setExecutor((CommandExecutor)new CreativeManagerCommands(this));
            mainCommand.setTabCompleter((TabCompleter)new CreativeManagerCommandTab((SubCommands)mainCommand.getExecutor()));
        }
    }
    
    private void registerPermissions() {
        final PluginManager pm = this.getServer().getPluginManager();
        int n = 0;
        for (final EntityType entityType : EntityType.values()) {
            final Permission perm = new Permission("creativemanager.bypass.entity." + entityType.name());
            if (!pm.getPermissions().contains(perm)) {
                pm.addPermission(perm);
                ++n;
            }
        }
        pm.addPermission(new Permission("creativemanager.bypass.deathdrop"));
        K0busCore.getLog().log("&2Entities permissions registered ! &7[" + n + "]");
    }
    
    private void loadLog() {
        this.dataManager = new DataManager("data", this);
        K0busCore.getLog().log("&2Log loaded from database ! &7[" + this.dataManager.getBlockLogHashMap().size() + "]");
    }
    
    public static Settings getSettings() {
        return CreativeManager.settings;
    }
    
    public static Lang getLang() {
        return CreativeManager.lang;
    }
    
    public String getInvTag() {
        return this.invTag;
    }
    
    public DataManager getDataManager() {
        return this.dataManager;
    }
    
    public LandsIntegration getLandsIntegration() {
        return this.landsIntegration;
    }
    
    public GriefPrevention getGriefPrevention() {
        return this.griefPrevention;
    }
    
    @Override
    public void onDisable() {
        if (Bukkit.getScheduler().isCurrentlyRunning(this.saveTask) || Bukkit.getScheduler().isQueued(this.saveTask)) {
            Bukkit.getScheduler().cancelTask(this.saveTask);
        }
        if (this.dataManager != null) {
            this.dataManager.saveSync();
        }
    }
    
    static {
        CreativeManager.TAG = StringUtils.translateColor("&r[&cCreativeManager&r] ");
    }
}
