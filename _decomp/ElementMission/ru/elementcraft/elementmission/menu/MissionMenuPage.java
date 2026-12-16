// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmission.menu;

import ru.elementcraft.elementmission.ElementMission;
import org.bukkit.plugin.Plugin;
import lombok.Generated;
import org.bukkit.plugin.java.JavaPlugin;
import ru.boomearo.menuinv.api.PluginPage;

public enum MissionMenuPage implements PluginPage
{
    MAIN((JavaPlugin)ElementMission.getInstance(), "main");
    
    private final JavaPlugin plugin;
    private final String page;
    
    public JavaPlugin getPlugin() {
        return this.plugin;
    }
    
    public String getPage() {
        return this.page;
    }
    
    @Generated
    private MissionMenuPage(final JavaPlugin plugin, final String page) {
        this.plugin = plugin;
        this.page = page;
    }
    
    @Generated
    @Override
    public String toString() {
        return "MissionMenuPage." + this.name() + "(plugin=" + String.valueOf(this.getPlugin()) + ", page=" + this.getPage();
    }
}
