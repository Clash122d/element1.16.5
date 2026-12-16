// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementgift.menu;

import lombok.Generated;
import ru.elementcraft.elementgift.ElementGift;
import org.bukkit.plugin.Plugin;
import ru.boomearo.menuinv.api.PluginPage;

public class NamedMenuPage implements PluginPage
{
    private final String page;
    
    public Plugin getPlugin() {
        return (Plugin)ElementGift.getInstance();
    }
    
    @Generated
    public NamedMenuPage(final String page) {
        this.page = page;
    }
    
    @Generated
    public String getPage() {
        return this.page;
    }
}
