// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv;

import ru.boomearo.menuinv.example.ExampleMenuManager;
import org.bukkit.plugin.Plugin;
import ru.boomearo.menuinv.api.Menu;
import org.bukkit.plugin.java.JavaPlugin;

public final class MenuInv extends JavaPlugin
{
    private static MenuInv instance;
    
    public void onEnable() {
        Menu.initMenu((Plugin)(MenuInv.instance = this));
        ExampleMenuManager.setup((Plugin)this);
        this.getLogger().info("Plugin successfully enabled.");
    }
    
    public void onDisable() {
        Menu.unloadMenu((Plugin)this);
        this.getLogger().info("Plugin successfully disabled.");
    }
    
    public static MenuInv getInstance() {
        return MenuInv.instance;
    }
    
    static {
        MenuInv.instance = null;
    }
}
