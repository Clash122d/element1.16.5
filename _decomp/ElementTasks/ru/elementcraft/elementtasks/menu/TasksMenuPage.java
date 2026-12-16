// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtasks.menu;

import ru.elementcraft.elementtasks.ElementTasks;
import org.bukkit.plugin.Plugin;
import lombok.Generated;
import org.bukkit.plugin.java.JavaPlugin;
import ru.boomearo.menuinv.api.PluginPage;

public enum TasksMenuPage implements PluginPage
{
    MAIN((JavaPlugin)ElementTasks.getInstance(), "main");
    
    private final JavaPlugin plugin;
    private final String page;
    
    @Generated
    private TasksMenuPage(final JavaPlugin plugin, final String page) {
        this.plugin = plugin;
        this.page = page;
    }
    
    @Generated
    public JavaPlugin getPlugin() {
        return this.plugin;
    }
    
    @Generated
    public String getPage() {
        return this.page;
    }
    
    @Generated
    @Override
    public String toString() {
        return "TasksMenuPage." + this.name() + "(plugin=" + String.valueOf(this.getPlugin()) + ", page=" + this.getPage();
    }
}
