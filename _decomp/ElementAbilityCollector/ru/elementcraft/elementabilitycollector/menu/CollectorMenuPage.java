// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementabilitycollector.menu;

import ru.elementcraft.elementabilitycollector.ElementAbilityCollector;
import org.bukkit.plugin.Plugin;
import lombok.Generated;
import org.bukkit.plugin.java.JavaPlugin;
import ru.boomearo.menuinv.api.PluginPage;

public enum CollectorMenuPage implements PluginPage
{
    MAIN((JavaPlugin)ElementAbilityCollector.getInstance(), "main"), 
    EDIT((JavaPlugin)ElementAbilityCollector.getInstance(), "edit");
    
    private final JavaPlugin plugin;
    private final String page;
    
    public JavaPlugin getPlugin() {
        return this.plugin;
    }
    
    public String getPage() {
        return this.page;
    }
    
    @Generated
    private CollectorMenuPage(final JavaPlugin plugin, final String page) {
        this.plugin = plugin;
        this.page = page;
    }
    
    @Generated
    @Override
    public String toString() {
        return "CollectorMenuPage." + this.name() + "(plugin=" + String.valueOf(this.getPlugin()) + ", page=" + this.getPage();
    }
}
