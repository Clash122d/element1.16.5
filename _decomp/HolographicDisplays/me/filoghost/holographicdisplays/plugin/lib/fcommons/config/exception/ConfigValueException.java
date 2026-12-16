// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception;

import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigPath;

public abstract class ConfigValueException extends ConfigException
{
    private final ConfigPath configPath;
    
    public ConfigValueException(final ConfigPath configPath, final String message) {
        super(message);
        this.configPath = configPath;
    }
    
    @Nullable
    public ConfigPath getConfigPath() {
        return this.configPath;
    }
}
