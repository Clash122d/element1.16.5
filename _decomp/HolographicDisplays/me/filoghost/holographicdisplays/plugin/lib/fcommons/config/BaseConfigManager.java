// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped.MappedConfigLoader;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped.MappedConfig;
import java.nio.file.Path;

public class BaseConfigManager
{
    protected final Path rootDataFolder;
    
    public BaseConfigManager(final Path rootDataFolder) {
        this.rootDataFolder = rootDataFolder;
    }
    
    public Path getRootDataFolder() {
        return this.rootDataFolder;
    }
    
    public ConfigLoader getConfigLoader(final String fileName) {
        return this.getConfigLoader(this.rootDataFolder.resolve(fileName));
    }
    
    public ConfigLoader getConfigLoader(final Path configPath) {
        return new ConfigLoader(this.rootDataFolder, configPath);
    }
    
    public <T extends MappedConfig> MappedConfigLoader<T> getMappedConfigLoader(final String fileName, final Class<T> mappedConfigClass) {
        return this.getMappedConfigLoader(this.rootDataFolder.resolve(fileName), mappedConfigClass);
    }
    
    public <T extends MappedConfig> MappedConfigLoader<T> getMappedConfigLoader(final Path configPath, final Class<T> mappedConfigClass) {
        return new MappedConfigLoader<T>(this.rootDataFolder, configPath, mappedConfigClass);
    }
}
