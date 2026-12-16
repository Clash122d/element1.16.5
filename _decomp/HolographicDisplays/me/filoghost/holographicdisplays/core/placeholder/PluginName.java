// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.placeholder;

import org.bukkit.plugin.Plugin;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.collection.CaseInsensitiveString;

public class PluginName
{
    private final CaseInsensitiveString pluginName;
    
    public PluginName(final Plugin plugin) {
        this(plugin.getName());
    }
    
    public PluginName(final String pluginName) {
        this.pluginName = new CaseInsensitiveString(pluginName);
    }
    
    @Override
    public final boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PluginName)) {
            return false;
        }
        final PluginName other = (PluginName)obj;
        return this.pluginName.equals(other.pluginName);
    }
    
    @Override
    public final int hashCode() {
        return this.pluginName.hashCode();
    }
    
    @Override
    public String toString() {
        return this.pluginName.toString();
    }
}
