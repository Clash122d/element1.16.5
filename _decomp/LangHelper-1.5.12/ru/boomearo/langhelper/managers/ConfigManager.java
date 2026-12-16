// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.langhelper.managers;

import lombok.Generated;
import org.bukkit.configuration.ConfigurationSection;
import java.util.Iterator;
import java.util.List;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.ChatColor;
import java.util.HashMap;
import java.util.Collections;
import java.util.Locale;
import java.util.HashSet;
import java.io.File;
import java.util.Map;
import ru.boomearo.langhelper.versions.LangType;
import java.util.Set;
import org.bukkit.plugin.Plugin;

public class ConfigManager
{
    private final Plugin plugin;
    private Set<LangType> enabledLanguages;
    private Map<String, String> messages;
    
    public void load() {
        final File configFile = new File(String.valueOf(this.plugin.getDataFolder()) + File.separator + "config.yml");
        if (!configFile.exists()) {
            this.plugin.getLogger().info("Config is not found, creating a new one...");
            this.plugin.saveDefaultConfig();
        }
        this.plugin.reloadConfig();
        final FileConfiguration configuration = this.plugin.getConfig();
        final Set<LangType> tmpEnabledLanguages = new HashSet<LangType>();
        final List<String> configLanguages = configuration.getStringList("enabledLanguages");
        if (configLanguages != null) {
            for (String t : configLanguages) {
                LangType parsedType = null;
                try {
                    parsedType = LangType.valueOf(t.toUpperCase(Locale.ROOT));
                }
                catch (final Exception ex) {}
                if (parsedType == null) {
                    continue;
                }
                this.plugin.getLogger().info("Using language: " + parsedType.name());
                tmpEnabledLanguages.add(parsedType);
            }
        }
        this.enabledLanguages = Collections.unmodifiableSet((Set<? extends LangType>)tmpEnabledLanguages);
        final Map<String, String> tmp = new HashMap<String, String>();
        final ConfigurationSection messagesSection = configuration.getConfigurationSection("messages");
        if (messagesSection != null) {
            for (final String key : messagesSection.getKeys(false)) {
                final String message = messagesSection.getString(key);
                if (message == null) {
                    continue;
                }
                tmp.put(key, ChatColor.translateAlternateColorCodes('&', message));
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
    public ConfigManager(final Plugin plugin) {
        this.enabledLanguages = new HashSet<LangType>();
        this.messages = new HashMap<String, String>();
        this.plugin = plugin;
    }
    
    @Generated
    public Plugin getPlugin() {
        return this.plugin;
    }
    
    @Generated
    public Set<LangType> getEnabledLanguages() {
        return this.enabledLanguages;
    }
    
    @Generated
    public Map<String, String> getMessages() {
        return this.messages;
    }
}
