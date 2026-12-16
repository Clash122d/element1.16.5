// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.config;

import lombok.Generated;
import org.bukkit.configuration.ConfigurationSection;

public class ConfigException extends RuntimeException
{
    public ConfigException(final String message) {
        super(message);
    }
    
    public ConfigException(final ConfigurationSection section) {
        super(section.getCurrentPath());
    }
    
    @Generated
    @Override
    public String toString() {
        return "ConfigException()";
    }
}
