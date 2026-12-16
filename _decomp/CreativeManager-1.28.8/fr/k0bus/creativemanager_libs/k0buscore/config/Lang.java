// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.k0buscore.config;

import java.util.Map;
import java.util.HashMap;
import fr.k0bus.creativemanager_libs.k0buscore.utils.StringUtils;
import org.bukkit.configuration.ConfigurationSection;
import java.util.Iterator;
import java.io.InputStream;
import org.bukkit.configuration.file.FileConfiguration;
import java.io.Reader;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.InputStreamReader;
import org.bukkit.plugin.java.JavaPlugin;

public class Lang extends Configuration
{
    public Lang(final String lang, final JavaPlugin instance) {
        super(lang + ".yml", instance, "lang");
        FileConfiguration defaultConfig = null;
        InputStream is = this.plugin.getResource("lang/" + lang + ".yml");
        if (is != null) {
            defaultConfig = (FileConfiguration)YamlConfiguration.loadConfiguration((Reader)new InputStreamReader(is));
        }
        else {
            is = this.plugin.getResource("lang/en_US.yml");
            if (is != null) {
                defaultConfig = (FileConfiguration)YamlConfiguration.loadConfiguration((Reader)new InputStreamReader(is));
            }
        }
        if (defaultConfig != null) {
            for (final String key : defaultConfig.getKeys(false)) {
                if (defaultConfig.isConfigurationSection(key)) {
                    this.checkSection(defaultConfig.getConfigurationSection(key));
                }
                if (!this.configuration.contains(defaultConfig.getCurrentPath() + "." + key)) {
                    this.configuration.set(defaultConfig.getCurrentPath() + "." + key, defaultConfig.get(key));
                }
            }
        }
    }
    
    public void checkSection(final ConfigurationSection section) {
        if (section == null) {
            return;
        }
        for (final String key : section.getKeys(false)) {
            if (section.isConfigurationSection(key)) {
                this.checkSection(section.getConfigurationSection(key));
            }
            if (!this.configuration.contains(section.getCurrentPath() + "." + key)) {
                this.configuration.set(section.getCurrentPath() + "." + key, section.get(key));
            }
        }
    }
    
    @Override
    public String getString(final String path) {
        return StringUtils.translateColor(this.configuration.getString(path));
    }
    
    public String getString(final String path, final HashMap<String, String> replaceMap) {
        String s = this.configuration.getString(path);
        if (s == null) {
            return "";
        }
        for (final Map.Entry<String, String> entry : replaceMap.entrySet()) {
            s = s.replace(entry.getKey(), entry.getValue());
        }
        return StringUtils.translateColor(s);
    }
}
