// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtpcooldown;

import lombok.Generated;
import java.util.Iterator;
import ru.elementcraft.elementtpcooldown.utils.ColorUtils;
import java.io.IOException;
import org.bukkit.command.CommandExecutor;
import ru.elementcraft.elementtpcooldown.commands.CancelCommand;
import ru.elementcraft.elementtpcooldown.listeners.PlayerListener;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.configuration.file.FileConfiguration;
import java.io.File;
import ru.elementcraft.elementtpcooldown.model.CooldownLogic;
import org.bukkit.plugin.java.JavaPlugin;

public class ElementTPCooldown extends JavaPlugin
{
    private static ElementTPCooldown instance;
    private CooldownLogic cooldownLogic;
    private String someConfigValue;
    private File configFile;
    private FileConfiguration customConfig;
    
    public void onEnable() {
        this.saveDefaultConfig();
        (ElementTPCooldown.instance = this).createConfig();
        this.translateConfigColors(this.getConfig());
        this.cooldownLogic = new CooldownLogic(this);
        this.getServer().getPluginManager().registerEvents((Listener)this.cooldownLogic, (Plugin)this);
        this.getServer().getPluginManager().registerEvents((Listener)new PlayerListener(this.cooldownLogic, this), (Plugin)this);
        final CancelCommand cancelCommand = new CancelCommand(this, this.cooldownLogic);
        this.getCommand("tpcooldown_cancel").setExecutor((CommandExecutor)cancelCommand);
        this.getCommand("tpcooldowns").setExecutor((CommandExecutor)cancelCommand);
    }
    
    public void loadConfigData() {
        this.someConfigValue = this.getConfig().getString("some-config-key", "default-value");
    }
    
    public void reloadConfigData() {
        this.reloadConfig();
        this.loadConfigData();
    }
    
    public void saveCustomConfig() {
        if (this.customConfig == null || this.configFile == null) {
            return;
        }
        try {
            this.customConfig.save(this.configFile);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public void reloadPlugin() {
        this.saveCustomConfig();
        this.reloadConfigData();
        this.translateConfigColors(this.getConfig());
        this.getServer().getPluginManager().disablePlugin((Plugin)this);
        this.getServer().getPluginManager().enablePlugin((Plugin)this);
    }
    
    private void createConfig() {
        final File configFile = new File(this.getDataFolder(), "config.yml");
        if (!configFile.exists()) {
            this.getConfig().options().copyDefaults(true);
            this.saveDefaultConfig();
        }
    }
    
    public void translateConfigColors(final FileConfiguration config) {
        for (final String key : config.getKeys(true)) {
            if (config.isString(key)) {
                final String message = config.getString(key);
                if (message == null) {
                    continue;
                }
                config.set(key, (Object)ColorUtils.translateHexColorCodes(message));
            }
        }
    }
    
    @Generated
    public CooldownLogic getCooldownLogic() {
        return this.cooldownLogic;
    }
    
    @Generated
    public String getSomeConfigValue() {
        return this.someConfigValue;
    }
    
    @Generated
    public File getConfigFile() {
        return this.configFile;
    }
    
    @Generated
    public FileConfiguration getCustomConfig() {
        return this.customConfig;
    }
    
    @Generated
    public static ElementTPCooldown getInstance() {
        return ElementTPCooldown.instance;
    }
}
