// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementarenaregen.managers;

import lombok.Generated;
import org.bukkit.configuration.ConfigurationSection;
import java.util.Iterator;
import java.util.List;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.ChatColor;
import java.io.File;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.bukkit.Material;
import java.util.Set;

public class ConfigManager
{
    private int blockPerTick;
    private int time;
    private int playerSuffocationMaxDamageCount;
    private int playerSuffocationMaxTime;
    private Set<Material> removeItems;
    private Map<String, String> messages;
    
    public ConfigManager() {
        this.blockPerTick = 100;
        this.time = 30;
        this.playerSuffocationMaxDamageCount = 4;
        this.playerSuffocationMaxTime = 3000;
        this.removeItems = new HashSet<Material>();
        this.messages = new HashMap<String, String>();
    }
    
    public void load(final JavaPlugin plugin) {
        final File configFile = new File(String.valueOf(plugin.getDataFolder()) + File.separator + "config.yml");
        if (!configFile.exists()) {
            plugin.getLogger().info("Configuration not found, creating a new one...");
            plugin.saveDefaultConfig();
        }
        plugin.reloadConfig();
        final FileConfiguration configuration = plugin.getConfig();
        this.blockPerTick = configuration.getInt("settings.blocksPerTick");
        this.time = configuration.getInt("settings.time");
        this.playerSuffocationMaxDamageCount = configuration.getInt("settings.playerSuffocationMaxDamageCount");
        this.playerSuffocationMaxTime = configuration.getInt("settings.playerSuffocationMaxTime");
        final List<String> removeItems = configuration.getStringList("settings.removeItems");
        final Set<Material> removeMaterials = new HashSet<Material>();
        for (String item : removeItems) {
            Material material;
            try {
                material = Material.valueOf(item.toUpperCase());
            }
            catch (final Exception e) {
                plugin.getLogger().warning("Could not parse '" + item + "' material type");
                continue;
            }
            removeMaterials.add(material);
        }
        this.removeItems = removeMaterials;
        final HashMap<String, String> tmp = new HashMap<String, String>();
        final ConfigurationSection messagesSection = configuration.getConfigurationSection("messages");
        if (messagesSection != null) {
            for (final String key : messagesSection.getKeys(false)) {
                final String message = messagesSection.getString(key);
                final String coloredMessage = ChatColor.translateAlternateColorCodes('&', message);
                tmp.put(key, coloredMessage);
            }
        }
        this.messages = tmp;
    }
    
    public String getMessage(final String key) {
        final String message = this.messages.get(key);
        if (message == null) {
            return "<invalid message translate key '" + key + "'>";
        }
        return message;
    }
    
    @Generated
    public int getBlockPerTick() {
        return this.blockPerTick;
    }
    
    @Generated
    public int getTime() {
        return this.time;
    }
    
    @Generated
    public int getPlayerSuffocationMaxDamageCount() {
        return this.playerSuffocationMaxDamageCount;
    }
    
    @Generated
    public int getPlayerSuffocationMaxTime() {
        return this.playerSuffocationMaxTime;
    }
    
    @Generated
    public Set<Material> getRemoveItems() {
        return this.removeItems;
    }
    
    @Generated
    public Map<String, String> getMessages() {
        return this.messages;
    }
}
