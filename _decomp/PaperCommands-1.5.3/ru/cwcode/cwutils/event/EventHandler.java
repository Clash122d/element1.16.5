// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.event;

import org.bukkit.event.EventException;
import org.bukkit.event.HandlerList;
import org.bukkit.Bukkit;
import org.bukkit.event.EventPriority;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.event.Event;

public class EventHandler<E extends Event> implements Listener
{
    private boolean isUnregister;
    
    public EventHandler(final Class<E> eventClass, final TemporaryEvent<E> event, @NotNull final Plugin plugin) {
        this(eventClass, EventPriority.NORMAL, plugin, event);
    }
    
    public EventHandler(final Class<E> eventClass, final EventPriority priority, @NotNull final Plugin plugin, final TemporaryEvent<E> event) {
        this.isUnregister = false;
        Bukkit.getServer().getPluginManager().registerEvent((Class)eventClass, (Listener)this, priority, (ignored, ev) -> {
            try {
                event.use(ev);
            }
            catch (final ClassCastException ex) {}
        }, plugin);
    }
    
    public EventHandler(final Class<E> eventClass, @NotNull final Plugin plugin, final TemporaryEventAutoUnregister<E> event) {
        this(eventClass, EventPriority.NORMAL, plugin, event);
    }
    
    public EventHandler(final Class<E> eventClass, final EventPriority priority, @NotNull final Plugin plugin, final TemporaryEventAutoUnregister<E> event) {
        this.isUnregister = false;
        Bukkit.getServer().getPluginManager().registerEvent((Class)eventClass, (Listener)this, priority, (ignored, ev) -> {
            try {
                if (this.isUnregister) {
                    return;
                }
                this.unregister(event.use(ev));
            }
            catch (final ClassCastException ex) {}
        }, plugin);
    }
    
    public void unregister(final boolean bool) {
        if (bool) {
            this.unregister();
        }
    }
    
    public void unregister() {
        HandlerList.unregisterAll((Listener)this);
        this.isUnregister = true;
    }
    
    public boolean isUnregister() {
        return this.isUnregister;
    }
    
    public interface TemporaryEvent<E extends Event>
    {
        void use(final E p0);
    }
    
    public interface TemporaryEventAutoUnregister<E extends Event>
    {
        boolean use(final E p0);
    }
}
