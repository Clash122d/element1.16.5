// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.listeners;

import lombok.Generated;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public abstract class AbstractListener<T extends JavaPlugin> implements Listener
{
    private final T plugin;
    
    public AbstractListener(final T plugin) {
        this.plugin = plugin;
    }
    
    public void registerEvents() {
        final PluginManager pluginManager = this.plugin.getServer().getPluginManager();
        pluginManager.registerEvents((Listener)this, (Plugin)this.plugin);
    }
    
    @Generated
    public T getPlugin() {
        return this.plugin;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof AbstractListener)) {
            return false;
        }
        final AbstractListener<?> other = (AbstractListener<?>)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$plugin = this.getPlugin();
        final Object other$plugin = other.getPlugin();
        if (this$plugin == null) {
            if (other$plugin == null) {
                return true;
            }
        }
        else if (this$plugin.equals(other$plugin)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof AbstractListener;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $plugin = this.getPlugin();
        result = result * 59 + (($plugin == null) ? 43 : $plugin.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "AbstractListener(plugin=" + String.valueOf(this.getPlugin());
    }
}
