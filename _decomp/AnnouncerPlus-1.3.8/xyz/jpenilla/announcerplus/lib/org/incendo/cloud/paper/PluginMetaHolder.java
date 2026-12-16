// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.paper;

import org.apiguardian.api.API;
import java.util.Objects;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import io.papermc.paper.plugin.configuration.PluginMeta;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.PluginHolder;

public interface PluginMetaHolder extends PluginHolder
{
    PluginMeta owningPluginMeta();
    
    default Plugin owningPlugin() {
        return Objects.requireNonNull(Bukkit.getPluginManager().getPlugin(this.owningPluginMeta().getName()), () -> this.owningPluginMeta().getName() + " Plugin instance");
    }
    
    @API(status = API.Status.INTERNAL)
    default PluginMetaHolder fromPluginHolder(final PluginHolder pluginHolder) {
        return new PluginMetaHolder() {
            @Override
            public PluginMeta owningPluginMeta() {
                return pluginHolder.owningPlugin().getPluginMeta();
            }
            
            @Override
            public Plugin owningPlugin() {
                return pluginHolder.owningPlugin();
            }
        };
    }
}
