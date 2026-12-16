// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.scripting;

import org.bukkit.plugin.PluginManager;
import org.bukkit.event.EventException;
import org.bukkit.plugin.EventExecutor;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import com.google.common.collect.Maps;
import org.bukkit.event.Listener;
import java.util.Map;
import org.bukkit.plugin.Plugin;

public class EventRegistrar implements ContextProvider
{
    private final Plugin plugin;
    
    public EventRegistrar(final Plugin plugin) {
        if (plugin == null || !plugin.isEnabled()) {
            throw new IllegalArgumentException("Invalid plugin passed to EventRegistrar. Is it enabled?");
        }
        this.plugin = plugin;
    }
    
    @Override
    public void provide(final Script script) {
        script.setAttribute("events", new Events(this.plugin));
    }
    
    public static class Events
    {
        private final Map<EventHandler, Listener> anonymousListeners;
        private final Plugin plugin;
        
        public Events(final Plugin plugin) {
            this.anonymousListeners = Maps.newHashMap();
            this.plugin = plugin;
        }
        
        public void deregister(final EventHandler handler) {
            if (handler != null) {
                HandlerList.unregisterAll((Listener)this.anonymousListeners.remove(handler));
            }
        }
        
        public void on(final Class<? extends Event> eventClass, final EventHandler handler) {
            this.registerEvent(handler, eventClass);
        }
        
        private void registerEvent(final EventHandler handler, final Class<? extends Event> eventClass) {
            if (!this.plugin.isEnabled()) {
                throw new IllegalStateException("Plugin is no longer valid.");
            }
            final Listener bukkitListener = (Listener)new Listener() {};
            this.anonymousListeners.put(handler, bukkitListener);
            final PluginManager manager = this.plugin.getServer().getPluginManager();
            manager.registerEvent((Class)eventClass, bukkitListener, EventPriority.NORMAL, (EventExecutor)new EventExecutor() {
                public void execute(final Listener bukkitListener, final Event event) throws EventException {
                    try {
                        if (!eventClass.isAssignableFrom(event.getClass())) {
                            return;
                        }
                        handler.handle(event);
                    }
                    catch (final Throwable t) {
                        throw new EventException(t);
                    }
                }
            }, this.plugin);
        }
    }
}
