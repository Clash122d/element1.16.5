// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.items.activeItem;

import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.HashMap;

public class ActiveItemRegistry
{
    static HashMap<JavaPlugin, PluginEntry> activeItems;
    
    public static void register(final ActiveItem activeItem) {
        if (!ActiveItemRegistry.activeItems.containsKey(activeItem.getPlugin())) {
            ActiveItemRegistry.activeItems.put(activeItem.getPlugin(), new PluginEntry(activeItem.getPlugin()));
        }
        ActiveItemRegistry.activeItems.get(activeItem.getPlugin()).addItem(activeItem);
    }
    
    public static void unregister(final JavaPlugin plugin) {
        ActiveItemRegistry.activeItems.remove(plugin);
    }
    
    public static void perform(final JavaPlugin plugin, final ItemActionEvent event) {
        if (ActiveItemRegistry.activeItems.containsKey(plugin)) {
            ActiveItemRegistry.activeItems.get(plugin).handleAction(event);
        }
    }
    
    static {
        ActiveItemRegistry.activeItems = new HashMap<JavaPlugin, PluginEntry>();
    }
    
    private static class PluginEntry
    {
        List<ActiveItem> items;
        ActiveItemListener listener;
        
        public PluginEntry(final JavaPlugin plugin) {
            this.items = new ArrayList<ActiveItem>();
            this.listener = new ActiveItemListener(plugin);
            Bukkit.getPluginManager().registerEvents((Listener)this.listener, (Plugin)plugin);
        }
        
        public void unregister() {
            this.items.clear();
            this.listener = null;
        }
        
        public void addItem(final ActiveItem item) {
            this.items.add(item);
        }
        
        public boolean handlesAction(final ItemAction action) {
            for (final ActiveItem x : this.items) {
                if (x.isBinded(action)) {
                    return true;
                }
            }
            return false;
        }
        
        public void handleAction(final ItemActionEvent event) {
            for (final ActiveItem x : this.items) {
                x.perform(event);
            }
        }
    }
}
