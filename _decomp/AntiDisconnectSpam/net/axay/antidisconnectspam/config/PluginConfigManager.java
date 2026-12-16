// 
// Decompiled by Procyon v0.6.0
// 

package net.axay.antidisconnectspam.config;

import org.bukkit.Bukkit;
import org.bukkit.entity.HumanEntity;
import net.axay.antidisconnectspam.functionality.SettingsGUI;

public class PluginConfigManager
{
    public static final String pluginPath = "plugins/AntiDisconnectSpam/";
    public static final String mainConfigPath = "plugins/AntiDisconnectSpam/config.json";
    private MainConfig mainConfig;
    private SettingsGUI mainSettingsGUI;
    
    public PluginConfigManager() {
        this.loadAllConfigsAndSettingsInv();
    }
    
    public void loadAllConfigsAndSettingsInv() {
        this.closeAllSettingsInv();
        this.loadAllConfigs();
        this.mainSettingsGUI = new SettingsGUI("§cANTIDISCONNECTSPAM SETTINGS", 9);
        this.mainConfig.applyToSettingsGUI(this.mainSettingsGUI);
    }
    
    public void closeAllSettingsInv() {
        if (this.mainSettingsGUI != null) {
            for (final HumanEntity humanEntity : this.mainSettingsGUI.getSettingsInv().getViewers().toArray(new HumanEntity[0])) {
                humanEntity.closeInventory();
                humanEntity.sendMessage("§3The settings inventory you were in has been closed due to a reload or config reload!");
            }
        }
    }
    
    public void loadAllConfigs() {
        this.mainConfig = (MainConfig)ConfigManager.getConfig("plugins/AntiDisconnectSpam/config.json", MainConfig.class);
        if (this.mainConfig == null) {
            Bukkit.getLogger().info("Config could not be loaded! Creating a new one...");
            ConfigManager.createNewConfig("plugins/AntiDisconnectSpam/config.json", this.mainConfig = new MainConfig());
            Bukkit.getLogger().info("Created new config!");
        }
        else {
            Bukkit.getLogger().info("Config plugins/AntiDisconnectSpam/config.json loaded!");
        }
    }
    
    public void saveAllConfigs() {
        ConfigManager.saveConfig("plugins/AntiDisconnectSpam/config.json", this.mainConfig);
    }
    
    public MainConfig getMainConfig() {
        return this.mainConfig;
    }
    
    public SettingsGUI getMainSettingsGUI() {
        return this.mainSettingsGUI;
    }
}
