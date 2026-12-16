// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.placeholder.registry;

import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.core.placeholder.PlaceholderException;
import me.filoghost.holographicdisplays.core.placeholder.StandardPlaceholder;
import org.bukkit.plugin.Plugin;
import me.filoghost.holographicdisplays.core.placeholder.PlaceholderIdentifier;
import me.filoghost.holographicdisplays.core.placeholder.PluginName;

public abstract class PlaceholderExpansion
{
    private final PluginName pluginName;
    private final PlaceholderIdentifier identifier;
    
    public PlaceholderExpansion(final Plugin plugin, final String identifier) {
        this.pluginName = new PluginName(plugin);
        this.identifier = new PlaceholderIdentifier(identifier);
    }
    
    public PluginName getPluginName() {
        return this.pluginName;
    }
    
    public PlaceholderIdentifier getIdentifier() {
        return this.identifier;
    }
    
    public abstract boolean isIndividual();
    
    @Nullable
    public abstract StandardPlaceholder createPlaceholder(final String p0) throws PlaceholderException;
}
