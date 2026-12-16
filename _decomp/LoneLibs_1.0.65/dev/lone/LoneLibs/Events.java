// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.LoneLibs;

import org.bukkit.Bukkit;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.block.BlockMultiPlaceEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import java.util.Iterator;
import org.bukkit.plugin.RegisteredListener;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;

public class Events
{
    static final String ORG_BUKKIT = "org.bukkit";
    static PluginManager PLUGIN_MANAGER;
    
    public static void registerOnce(final Plugin plugin, final Listener listener) {
        for (final RegisteredListener registeredListener : HandlerList.getRegisteredListeners(plugin)) {
            if (listener.getClass().isInstance(registeredListener.getListener())) {
                return;
            }
        }
        Events.PLUGIN_MANAGER.registerEvents(listener, plugin);
    }
    
    public static void register(final Plugin plugin, final Listener listener) {
        Events.PLUGIN_MANAGER.registerEvents(listener, plugin);
    }
    
    public static void unregister(final Listener listener) {
        if (listener == null) {
            return;
        }
        HandlerList.unregisterAll(listener);
    }
    
    public static boolean call(final Event e) {
        Events.PLUGIN_MANAGER.callEvent(e);
        return !(e instanceof Cancellable) || !((Cancellable)e).isCancelled();
    }
    
    public static <T extends BlockBreakEvent> boolean isFake(final T e) {
        return e.getClass() != BlockBreakEvent.class;
    }
    
    public static <T extends BlockPlaceEvent> boolean isFake(final T e) {
        final Class<? extends BlockPlaceEvent> clazz = e.getClass();
        return clazz != BlockPlaceEvent.class && clazz != BlockMultiPlaceEvent.class;
    }
    
    public static <T extends EntityDamageByEntityEvent> boolean isFake(final T e) {
        return e.getClass() != EntityDamageByEntityEvent.class;
    }
    
    public static <T extends FoodLevelChangeEvent> boolean isFake(final T e) {
        return e.getClass() != FoodLevelChangeEvent.class;
    }
    
    @Deprecated
    static <T extends Event> boolean isFake(final T e) {
        return !e.getClass().getPackage().getName().startsWith("org.bukkit");
    }
    
    static {
        Events.PLUGIN_MANAGER = Bukkit.getPluginManager();
    }
}
