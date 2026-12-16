// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.example;

import org.bukkit.plugin.Plugin;
import ru.boomearo.menuinv.MenuInv;
import ru.boomearo.menuinv.api.PluginPage;

public enum ExampleMenuPage implements PluginPage
{
    MAIN(MenuInv.getInstance(), "main"), 
    OTHER(MenuInv.getInstance(), "other");
    
    private final MenuInv plugin;
    private final String page;
    
    private ExampleMenuPage(final MenuInv plugin, final String page) {
        this.plugin = plugin;
        this.page = page;
    }
    
    public MenuInv getPlugin() {
        return this.plugin;
    }
    
    @Override
    public String getPage() {
        return this.page;
    }
}
