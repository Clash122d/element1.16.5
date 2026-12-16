// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api;

import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.plugin.Plugin;

public class PluginTemplatePagesImpl implements PluginTemplatePages
{
    private final Plugin menuPlugin;
    private final Plugin plugin;
    private final Map<String, TemplatePageImpl> pages;
    
    public PluginTemplatePagesImpl(final Plugin menuPlugin, final Plugin plugin) {
        this.pages = new HashMap<String, TemplatePageImpl>();
        this.menuPlugin = menuPlugin;
        this.plugin = plugin;
    }
    
    public TemplatePageImpl getTemplatePage(final String name) {
        return this.pages.get(name);
    }
    
    @Override
    public Plugin getPlugin() {
        return this.plugin;
    }
    
    @Override
    public TemplatePage createTemplatePage(final PluginPage pluginPage) {
        Preconditions.checkArgument(pluginPage != null, (Object)"pluginPage is null!");
        final String name = pluginPage.getPage();
        final TemplatePageImpl newPage = new TemplatePageImpl(this.menuPlugin, name, this);
        this.pages.put(name, newPage);
        return newPage;
    }
}
