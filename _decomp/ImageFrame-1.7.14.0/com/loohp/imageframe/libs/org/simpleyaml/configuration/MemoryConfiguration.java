// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration;

import java.util.Iterator;
import com.loohp.imageframe.libs.org.simpleyaml.utils.Validate;
import java.util.Map;

public class MemoryConfiguration extends MemorySection implements Configuration
{
    protected Configuration defaults;
    protected MemoryConfigurationOptions options;
    
    public MemoryConfiguration() {
    }
    
    public MemoryConfiguration(final Configuration defaults) {
        this.defaults = defaults;
    }
    
    @Override
    public void addDefaults(final Map<String, Object> defaults) {
        Validate.notNull(defaults, "Defaults may not be null");
        for (final Map.Entry<String, Object> entry : defaults.entrySet()) {
            this.addDefault(entry.getKey(), entry.getValue());
        }
    }
    
    @Override
    public void addDefaults(final Configuration defaults) {
        Validate.notNull(defaults, "Defaults may not be null");
        for (final String key : defaults.getKeys(true)) {
            if (!defaults.isConfigurationSection(key)) {
                this.addDefault(key, defaults.get(key));
            }
        }
    }
    
    @Override
    public Configuration getDefaults() {
        return this.defaults;
    }
    
    @Override
    public void setDefaults(final Configuration defaults) {
        Validate.notNull(defaults, "Defaults may not be null");
        this.defaults = defaults;
    }
    
    @Override
    public MemoryConfigurationOptions options() {
        if (this.options == null) {
            this.options = new MemoryConfigurationOptions(this);
        }
        return this.options;
    }
    
    @Override
    public ConfigurationSection getParent() {
        return null;
    }
    
    @Override
    public void addDefault(final String path, final Object value) {
        Validate.notNull(path, "Path may not be null");
        if (this.defaults == null) {
            this.defaults = new MemoryConfiguration();
        }
        this.defaults.set(path, value);
    }
}
