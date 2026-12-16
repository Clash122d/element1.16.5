// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.hooks;

import me.jasperjh.animatedscoreboard.AnimatedScoreboard;

public abstract class PluginHook
{
    protected final AnimatedScoreboard plugin;
    
    public abstract String getName();
    
    public abstract boolean canEnable();
    
    public abstract void enable();
    
    public void reload() {
    }
    
    public PluginHook(final AnimatedScoreboard plugin) {
        this.plugin = plugin;
    }
}
