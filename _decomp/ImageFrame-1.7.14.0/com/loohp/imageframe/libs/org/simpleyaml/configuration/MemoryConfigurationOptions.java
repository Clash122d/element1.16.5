// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration;

public class MemoryConfigurationOptions extends ConfigurationOptions
{
    protected MemoryConfigurationOptions(final MemoryConfiguration configuration) {
        super(configuration);
    }
    
    @Override
    public MemoryConfiguration configuration() {
        return (MemoryConfiguration)super.configuration();
    }
    
    @Override
    public MemoryConfigurationOptions pathSeparator(final char value) {
        super.pathSeparator(value);
        return this;
    }
    
    @Override
    public MemoryConfigurationOptions copyDefaults(final boolean value) {
        super.copyDefaults(value);
        return this;
    }
}
