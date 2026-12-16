// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import java.util.jar.JarFile;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class AbilityLoadEvent<T> extends Event
{
    private static final HandlerList handlers;
    private final Plugin plugin;
    private final T loadable;
    private final JarFile jarFile;
    
    public AbilityLoadEvent(final Plugin plugin, final T loadable, final JarFile jarFile) {
        this.plugin = plugin;
        this.loadable = loadable;
        this.jarFile = jarFile;
    }
    
    public static HandlerList getHandlerList() {
        return AbilityLoadEvent.handlers;
    }
    
    public HandlerList getHandlers() {
        return AbilityLoadEvent.handlers;
    }
    
    public JarFile getJarFile() {
        return this.jarFile;
    }
    
    public T getLoadable() {
        return this.loadable;
    }
    
    public Plugin getPlugin() {
        return this.plugin;
    }
    
    static {
        handlers = new HandlerList();
    }
}
