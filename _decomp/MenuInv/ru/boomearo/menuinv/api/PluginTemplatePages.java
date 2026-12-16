// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api;

import org.bukkit.plugin.Plugin;

public interface PluginTemplatePages
{
    Plugin getPlugin();
    
    TemplatePage createTemplatePage(final PluginPage p0);
}
