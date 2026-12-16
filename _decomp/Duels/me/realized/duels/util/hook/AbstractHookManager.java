// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util.hook;

import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.plugin.java.JavaPlugin;

public abstract class AbstractHookManager<P extends JavaPlugin>
{
    protected final P plugin;
    private final Map<Class<? extends PluginHook<P>>, PluginHook<P>> hooks;
    
    public AbstractHookManager(final P plugin) {
        this.hooks = new HashMap<Class<? extends PluginHook<P>>, PluginHook<P>>();
        this.plugin = plugin;
    }
    
    protected void register(final String name, final Class<? extends PluginHook<P>> clazz) {
        final Plugin target = Bukkit.getPluginManager().getPlugin(name);
        if (target == null || !target.isEnabled()) {
            return;
        }
        try {
            if (this.hooks.putIfAbsent(clazz, (PluginHook<P>)clazz.getConstructor(this.plugin.getClass()).newInstance(this.plugin)) != null) {
                this.plugin.getLogger().warning("Failed to hook into " + name + ": There was already a hook registered with same name");
                return;
            }
            this.plugin.getLogger().info("Successfully hooked into '" + name + "'!");
        }
        catch (final Throwable throwable) {
            if (throwable.getCause() != null) {
                throwable = throwable.getCause();
            }
            this.plugin.getLogger().warning("Failed to hook into " + name + ": " + throwable.getMessage());
        }
    }
    
    public <T extends PluginHook<P>> T getHook(final Class<T> clazz) {
        return (T)((clazz != null) ? ((T)clazz.cast(this.hooks.get(clazz))) : null);
    }
}
