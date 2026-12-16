// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.menu;

import me.realized.duels.DuelsPlugin;
import org.bukkit.plugin.Plugin;
import lombok.Generated;
import org.bukkit.plugin.java.JavaPlugin;
import ru.boomearo.menuinv.api.PluginPage;

public enum DuelsMenuPage implements PluginPage
{
    RATING_MAIN((JavaPlugin)DuelsPlugin.getInstance(), "rating_main"), 
    DUEL_MAIN((JavaPlugin)DuelsPlugin.getInstance(), "duel_main"), 
    DUEL_KIT((JavaPlugin)DuelsPlugin.getInstance(), "duel_kit"), 
    DUEL_OPTION((JavaPlugin)DuelsPlugin.getInstance(), "duel_option"), 
    DUEL_ARENA((JavaPlugin)DuelsPlugin.getInstance(), "duel_arena");
    
    private final JavaPlugin plugin;
    private final String page;
    
    public JavaPlugin getPlugin() {
        return this.plugin;
    }
    
    public String getPage() {
        return this.page;
    }
    
    @Generated
    private DuelsMenuPage(final JavaPlugin plugin, final String page) {
        this.plugin = plugin;
        this.page = page;
    }
    
    @Generated
    @Override
    public String toString() {
        return "DuelsMenuPage." + this.name() + "(plugin=" + String.valueOf(this.getPlugin()) + ", page=" + this.getPage();
    }
}
