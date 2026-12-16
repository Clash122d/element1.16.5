// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.base;

import ru.cwcode.tkach.config.base.manager.ConfigManager;

public abstract class Config<C extends Config<C>>
{
    protected transient boolean saveAllEnabled;
    protected transient ConfigManager<C> manager;
    transient String name;
    
    public Config() {
        this.saveAllEnabled = true;
        this.manager = null;
    }
    
    public void setManager(final ConfigManager<C> manager) {
        this.manager = manager;
    }
    
    public boolean saveAllEnabled() {
        return this.saveAllEnabled;
    }
    
    public void setSaveAllEnabled(final boolean isEnabled) {
        this.saveAllEnabled = isEnabled;
    }
    
    public void onLoad() {
    }
    
    public void onUnload() {
    }
    
    public void save() {
        this.manager.save(this);
    }
    
    public void save(final boolean async) {
        if (!async) {
            this.save();
            return;
        }
        this.manager.platform().runAsync(() -> this.manager.save(this));
    }
    
    public String name() {
        return this.name;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    @Override
    public String toString() {
        return this.manager.toString(this);
    }
}
