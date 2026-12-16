// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro;

import java.net.URLConnection;
import java.io.IOException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import me.jet315.antiafkpro.manager.AFKPlayer;
import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;
import me.jet315.antiafkpro.listeners.DamageListener;
import me.jet315.antiafkpro.listeners.AFKCommandListener;
import me.jet315.antiafkpro.listeners.ChatListener;
import me.jet315.antiafkpro.listeners.InventoryListeners;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import me.jet315.antiafkpro.listeners.LeaveJoinListeners;
import me.jet315.antiafkpro.web.Metrics;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import me.jet315.antiafkpro.gui.GUIController;
import me.jet315.antiafkpro.manager.ActionController;
import me.jet315.antiafkpro.tasks.AFKAsyncTask;
import me.jet315.antiafkpro.manager.PlayerController;
import me.jet315.antiafkpro.commands.CommandHandler;
import me.jet315.antiafkpro.database.DataController;
import me.jet315.antiafkpro.properties.Messages;
import me.jet315.antiafkpro.properties.GUIProperties;
import me.jet315.antiafkpro.properties.Properties;
import org.bukkit.plugin.java.JavaPlugin;

public class JetsAntiAFKPro extends JavaPlugin
{
    private static JetsAntiAFKPro instance;
    private Properties properties;
    private GUIProperties guiProperties;
    private Messages messages;
    private DataController dataController;
    private CommandHandler commandHandler;
    private PlayerController playerController;
    private AFKAsyncTask afkAsyncTask;
    private ActionController actionController;
    private GUIController guiController;
    private AntiAFKProAPI antiAFKProAPI;
    
    public static JetsAntiAFKPro getInstance() {
        return JetsAntiAFKPro.instance;
    }
    
    public void onEnable() {
        loadConfig0();
        final long currentTimeMillis = System.currentTimeMillis();
        Bukkit.getLogger().log(Level.INFO, "\n[JetsAntiAFKPro] Initializing Plugin v" + this.getDescription().getVersion());
        JetsAntiAFKPro.instance = this;
        new Metrics(this);
        this.actionController = new ActionController();
        this.playerController = new PlayerController();
        (this.properties = new Properties("config.yml", this)).enable();
        (this.guiProperties = new GUIProperties("timeplayedgui.yml", this)).enable();
        (this.dataController = new DataController(this, this.properties, this.playerController)).enable();
        (this.messages = new Messages("messages.yml", this)).enable();
        if (this.properties.getAutoSaveInterval() >= 1) {
            this.autoSaveInterval();
        }
        this.guiController = new GUIController(JetsAntiAFKPro.instance, this.guiProperties, this.playerController);
        (this.afkAsyncTask = new AFKAsyncTask(this, this.playerController, this.actionController, this.guiController, this.properties, this.messages)).enable();
        this.getServer().getPluginManager().registerEvents((Listener)new LeaveJoinListeners(this, this.dataController), (Plugin)this);
        this.getServer().getPluginManager().registerEvents((Listener)new InventoryListeners(this, this.guiController, this.guiProperties, this.playerController), (Plugin)this);
        if (this.properties.isShouldSpeakingResetAFKTime()) {
            this.getServer().getPluginManager().registerEvents((Listener)new ChatListener(this.playerController), (Plugin)this);
        }
        if (this.properties.isEnableAFKCommand() || (this.properties.getTargetPlayerAFKMessages() != null && this.properties.getTargetPlayerAFKMessages().size() > 0)) {
            this.getServer().getPluginManager().registerEvents((Listener)new AFKCommandListener(this, this.properties, this.messages, this.playerController), (Plugin)this);
        }
        if (this.properties.isEnableAFKGodMod()) {
            this.getServer().getPluginManager().registerEvents((Listener)new DamageListener(this.playerController, this.properties), (Plugin)this);
        }
        this.loadOnlinePlayers();
        this.commandHandler = new CommandHandler(this, this.properties, this.messages, this.guiController, this.playerController, this.dataController);
        this.getCommand("playtime").setExecutor((CommandExecutor)this.commandHandler);
        this.getCommand("playtime").setTabCompleter((TabCompleter)this.commandHandler);
        this.commandHandler.enable();
        this.antiAFKProAPI = new AntiAFKProAPI(this.playerController, this.dataController);
        Bukkit.getLogger().log(Level.INFO, "[JetsAntiAFKPro] Initializing Complete in " + String.valueOf(System.currentTimeMillis() - currentTimeMillis) + " Ms\n");
    }
    
    public void onDisable() {
        final Iterator iterator = Bukkit.getOnlinePlayers().iterator();
        while (iterator.hasNext()) {
            this.dataController.removeAFKPlayer((Player)iterator.next(), false);
        }
    }
    
    public void reloadConfiguration() {
        final boolean shouldSpeakingResetAFKTime = this.properties.isShouldSpeakingResetAFKTime();
        final int autoSaveInterval = this.properties.getAutoSaveInterval();
        final boolean enableAFKGodMod = this.properties.isEnableAFKGodMod();
        this.messages.disable();
        this.guiProperties.disable();
        this.properties.disable();
        this.actionController.disable();
        this.actionController.enable();
        this.properties.enable();
        this.guiProperties.enable();
        this.messages.enable();
        if (!shouldSpeakingResetAFKTime && this.properties.isShouldSpeakingResetAFKTime()) {
            this.getServer().getPluginManager().registerEvents((Listener)new ChatListener(this.playerController), (Plugin)this);
        }
        if (!enableAFKGodMod && this.properties.isEnableAFKGodMod()) {
            this.getServer().getPluginManager().registerEvents((Listener)new DamageListener(this.playerController, this.properties), (Plugin)this);
        }
        if (autoSaveInterval <= -1 && this.properties.getAutoSaveInterval() >= 0) {
            this.autoSaveInterval();
        }
    }
    
    private void autoSaveInterval() {
        int autoSaveInterval = this.properties.getAutoSaveInterval();
        if (autoSaveInterval <= -1) {
            return;
        }
        if (autoSaveInterval < 60) {
            autoSaveInterval = 60;
        }
        Bukkit.getScheduler().runTaskTimerAsynchronously((Plugin)this, (Runnable)new Runnable() {
            @Override
            public void run() {
                if (!JetsAntiAFKPro.this.properties.isStorePlayerTime()) {
                    return;
                }
                for (final Player player : Bukkit.getOnlinePlayers()) {
                    final AFKPlayer afkPlayer = JetsAntiAFKPro.this.playerController.getAFKPlayer(player);
                    if (afkPlayer == null) {
                        continue;
                    }
                    if (afkPlayer.getSecondsPlayed() <= -1) {
                        continue;
                    }
                    JetsAntiAFKPro.this.dataController.getDatabase().queryVoid("REPLACE INTO player_afk_data (uuid,playtime) VALUES('" + player.getUniqueId().toString() + "','" + afkPlayer.getSecondsPlayed() + "');");
                }
            }
        }, (long)(autoSaveInterval * 20), (long)(autoSaveInterval * 20));
    }
    
    private void loadOnlinePlayers() {
        final Iterator iterator = Bukkit.getOnlinePlayers().iterator();
        while (iterator.hasNext()) {
            this.dataController.asyncAddAFKPlayer((Player)iterator.next());
        }
    }
    
    public AntiAFKProAPI getAntiAFKProAPI() {
        return this.antiAFKProAPI;
    }
    
    public ActionController getActionController() {
        return this.actionController;
    }
    
    public Properties getProperties() {
        return this.properties;
    }
    
    public Messages getMessages() {
        return this.messages;
    }
}
