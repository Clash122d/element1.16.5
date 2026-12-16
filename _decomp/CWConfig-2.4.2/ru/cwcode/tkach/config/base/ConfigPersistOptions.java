// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.base;

public class ConfigPersistOptions
{
    public static final ConfigPersistOptions DEFAULT;
    boolean async;
    boolean silent;
    
    public ConfigPersistOptions() {
        this.async = false;
        this.silent = false;
    }
    
    public ConfigPersistOptions setAsync() {
        this.async = true;
        return this;
    }
    
    public ConfigPersistOptions setSilent() {
        this.silent = true;
        return this;
    }
    
    public ConfigPersistOptions async(final boolean isAsync) {
        this.async = isAsync;
        return this;
    }
    
    public ConfigPersistOptions silent(final boolean isSilent) {
        this.silent = isSilent;
        return this;
    }
    
    public boolean isAsync() {
        return this.async;
    }
    
    public boolean isSilent() {
        return this.silent;
    }
    
    static {
        DEFAULT = new ConfigPersistOptions();
    }
}
