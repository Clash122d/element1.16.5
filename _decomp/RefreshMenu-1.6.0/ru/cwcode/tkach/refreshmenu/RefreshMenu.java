// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu;

import ru.cwcode.tkach.refreshmenu.protocol.PacketListener;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import ru.cwcode.tkach.refreshmenu.refresh.MenuRefreshManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class RefreshMenu extends JavaPlugin
{
    public static JavaPlugin plugin;
    private static MenuRefreshManager menuRefreshManager;
    
    public static MenuManager getManager(final JavaPlugin plugin) {
        return new MenuManager(plugin);
    }
    
    public void onEnable() {
        RefreshMenu.plugin = this;
        RefreshMenu.menuRefreshManager = new MenuRefreshManager(this);
        Bukkit.getPluginManager().registerEvents((Listener)new MenuListener(), (Plugin)this);
        new PacketListener();
    }
    
    public static MenuRefreshManager getMenuRefreshManager() {
        return RefreshMenu.menuRefreshManager;
    }
}
