// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.configuration.file;

import com.fastasyncworldedit.core.configuration.Configuration;
import com.fastasyncworldedit.core.configuration.ConfigurationOptions;
import com.fastasyncworldedit.core.configuration.MemoryConfiguration;
import com.fastasyncworldedit.core.configuration.MemoryConfigurationOptions;

public class FileConfigurationOptions extends MemoryConfigurationOptions
{
    private String header;
    private boolean copyHeader;
    
    protected FileConfigurationOptions(final MemoryConfiguration configuration) {
        super(configuration);
        this.header = null;
        this.copyHeader = true;
    }
    
    @Override
    public FileConfiguration configuration() {
        return (FileConfiguration)super.configuration();
    }
    
    @Override
    public FileConfigurationOptions copyDefaults(final boolean value) {
        super.copyDefaults(value);
        return this;
    }
    
    @Override
    public FileConfigurationOptions pathSeparator(final char value) {
        super.pathSeparator(value);
        return this;
    }
    
    public String header() {
        return this.header;
    }
    
    public FileConfigurationOptions header(final String value) {
        this.header = value;
        return this;
    }
    
    public boolean copyHeader() {
        return this.copyHeader;
    }
    
    public FileConfigurationOptions copyHeader(final boolean value) {
        this.copyHeader = value;
        return this;
    }
}
