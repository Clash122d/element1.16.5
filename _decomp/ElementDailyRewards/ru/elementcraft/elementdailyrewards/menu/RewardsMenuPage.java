// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdailyrewards.menu;

import ru.elementcraft.elementdailyrewards.ElementDailyRewards;
import org.bukkit.plugin.Plugin;
import lombok.Generated;
import org.bukkit.plugin.java.JavaPlugin;
import ru.boomearo.menuinv.api.PluginPage;

public enum RewardsMenuPage implements PluginPage
{
    MAIN((JavaPlugin)ElementDailyRewards.getInstance(), "main");
    
    private final JavaPlugin plugin;
    private final String page;
    
    public JavaPlugin getPlugin() {
        return this.plugin;
    }
    
    public String getPage() {
        return this.page;
    }
    
    @Generated
    private RewardsMenuPage(final JavaPlugin plugin, final String page) {
        this.plugin = plugin;
        this.page = page;
    }
    
    @Generated
    @Override
    public String toString() {
        return "RewardsMenuPage." + this.name() + "(plugin=" + String.valueOf(this.getPlugin()) + ", page=" + this.getPage();
    }
}
