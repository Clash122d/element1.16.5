// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementquests.menu;

import lombok.Generated;
import ru.elementcraft.elementquests.ElementQuests;
import org.bukkit.plugin.Plugin;
import ru.boomearo.menuinv.api.PluginPage;

public class QuestNamedMenuPage implements PluginPage
{
    private final String page;
    
    public Plugin getPlugin() {
        return (Plugin)ElementQuests.getInstance();
    }
    
    @Generated
    public String getPage() {
        return this.page;
    }
    
    @Generated
    public QuestNamedMenuPage(final String page) {
        this.page = page;
    }
}
