// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtestdonate.menu;

import ru.elementcraft.elementtestdonate.ElementTestDonate;
import org.bukkit.plugin.Plugin;
import lombok.Generated;
import org.bukkit.plugin.java.JavaPlugin;
import ru.boomearo.menuinv.api.PluginPage;

public enum TestDonateMenuPage implements PluginPage
{
    MAIN((JavaPlugin)ElementTestDonate.getInstance(), "main"), 
    TIME_CHOOSE((JavaPlugin)ElementTestDonate.getInstance(), "time_choose"), 
    GROUP_LIST((JavaPlugin)ElementTestDonate.getInstance(), "group_list");
    
    private final JavaPlugin plugin;
    private final String page;
    
    public JavaPlugin getPlugin() {
        return this.plugin;
    }
    
    public String getPage() {
        return this.page;
    }
    
    @Generated
    private TestDonateMenuPage(final JavaPlugin plugin, final String page) {
        this.plugin = plugin;
        this.page = page;
    }
    
    @Generated
    @Override
    public String toString() {
        return "TestDonateMenuPage." + this.name() + "(plugin=" + String.valueOf(this.getPlugin()) + ", page=" + this.getPage();
    }
}
