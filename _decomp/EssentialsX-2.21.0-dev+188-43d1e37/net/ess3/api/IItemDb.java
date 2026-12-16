// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.api;

import java.util.Collection;
import java.util.function.Function;
import org.bukkit.inventory.ItemStack;
import java.util.Map;
import org.bukkit.plugin.Plugin;

public interface IItemDb extends com.earth2me.essentials.api.IItemDb
{
    void registerResolver(final Plugin plugin, final String name, final ItemResolver resolver) throws Exception;
    
    void unregisterResolver(final Plugin plugin, final String name) throws Exception;
    
    boolean isResolverPresent(final Plugin plugin, final String name);
    
    Map<PluginKey, ItemResolver> getResolvers();
    
    Map<PluginKey, ItemResolver> getResolvers(final Plugin plugin);
    
    ItemResolver getResolver(final Plugin plugin, final String name);
    
    ItemStack get(final String name, final boolean useResolvers) throws Exception;
    
    @Deprecated
    String serialize(final ItemStack itemStack, final boolean useResolvers);
    
    @FunctionalInterface
    public interface ItemResolver extends Function<String, ItemStack>
    {
        ItemStack apply(final String name);
        
        default Collection<String> getNames() {
            return null;
        }
        
        default String serialize(final ItemStack stack) {
            return null;
        }
    }
}
