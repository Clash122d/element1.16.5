// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.patch;

import lombok.Generated;
import org.bukkit.configuration.ConfigurationSection;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.configuration.file.FileConfiguration;

public final class PatchConfig
{
    private static final FileConfiguration config;
    
    private static FileConfiguration initConfig() {
        try {
            final File configFile = new File(ProjectKorra.plugin.getDataFolder(), "patches.yml");
            if (!configFile.exists()) {
                ProjectKorra.plugin.saveResource("patches.yml", false);
            }
            final FileConfiguration config = (FileConfiguration)new YamlConfiguration();
            config.load(configFile);
            return config;
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    public static MaterialSet extractMaterialTypes(final String path) {
        return ConfigManager.extractMaterialTypes(path, (ConfigurationSection)PatchConfig.config);
    }
    
    @Generated
    private PatchConfig() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    @Generated
    public static FileConfiguration getConfig() {
        return PatchConfig.config;
    }
    
    static {
        config = initConfig();
    }
}
