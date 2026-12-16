// 
// Decompiled by Procyon v0.6.0
// 

package com.feildmaster.lib.configuration;

import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.configuration.file.YamlConfigurationOptions;

public class EnhancedConfigurationOptions extends YamlConfigurationOptions
{
    public EnhancedConfigurationOptions(final EnhancedConfiguration configuration) {
        super((YamlConfiguration)configuration);
    }
    
    public EnhancedConfiguration configuration() {
        return (EnhancedConfiguration)super.configuration();
    }
    
    public EnhancedConfigurationOptions copyDefaults(final boolean value) {
        super.copyDefaults(value);
        return this;
    }
    
    public EnhancedConfigurationOptions header(final String value) {
        super.header(value);
        return this;
    }
    
    public EnhancedConfigurationOptions header(final String... lines) {
        final StringBuilder string = new StringBuilder();
        for (final String s : lines) {
            if (s != null) {
                if (string.length() > 0) {
                    string.append("\n");
                }
                string.append(s);
            }
        }
        this.header((string.length() == 0) ? null : string.toString());
        return this;
    }
    
    public EnhancedConfigurationOptions copyHeader(final boolean value) {
        super.copyHeader(value);
        return this;
    }
    
    public EnhancedConfigurationOptions pathSeparator(final char value) {
        super.pathSeparator(value);
        return this;
    }
    
    public EnhancedConfigurationOptions indent(final int value) {
        super.indent(value);
        return this;
    }
}
