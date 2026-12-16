// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.configuration;

import java.util.Iterator;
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
    public void addDefault(final String path, final Object value) {
        if (path == null) {
            throw new NullPointerException("Path may not be null");
        }
        if (this.defaults == null) {
            this.defaults = new MemoryConfiguration();
        }
        this.defaults.set(path, value);
    }
    
    @Override
    public void addDefaults(final Map<String, Object> defaults) {
        if (defaults == null) {
            throw new NullPointerException("Defaults may not be null");
        }
        for (final Map.Entry<String, Object> entry : defaults.entrySet()) {
            this.addDefault(entry.getKey(), entry.getValue());
        }
    }
    
    @Override
    public void addDefaults(final Configuration defaults) {
        if (defaults == null) {
            throw new NullPointerException("Defaults may not be null");
        }
        this.addDefaults(defaults.getValues(true));
    }
    
    @Override
    public void setDefaults(final Configuration defaults) {
        if (defaults == null) {
            throw new NullPointerException("Defaults may not be null");
        }
        this.defaults = defaults;
    }
    
    @Override
    public Configuration getDefaults() {
        return this.defaults;
    }
    
    @Override
    public ConfigurationSection getParent() {
        return null;
    }
    
    @Override
    public MemoryConfigurationOptions options() {
        if (this.options == null) {
            this.options = new MemoryConfigurationOptions(this);
        }
        return this.options;
    }
}
