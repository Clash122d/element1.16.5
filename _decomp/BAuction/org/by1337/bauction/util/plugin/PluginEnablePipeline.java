// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.util.plugin;

import org.bukkit.Bukkit;
import java.util.Iterator;
import java.util.logging.Level;
import org.by1337.bauction.Main;
import java.util.HashSet;
import java.util.ArrayList;
import org.bukkit.plugin.Plugin;
import java.util.Set;
import java.util.function.Predicate;
import org.by1337.blib.util.Pair;
import java.util.List;

public class PluginEnablePipeline
{
    private final List<Pair<String, ThrowableRunnable>> enableHandlers;
    private final List<Pair<Predicate<PluginEnablePipeline>, Pair<String, ThrowableRunnable>>> disableHandlers;
    private final Set<String> enabled;
    private final Plugin plugin;
    
    public PluginEnablePipeline(final Plugin plugin) {
        this.enableHandlers = new ArrayList<Pair<String, ThrowableRunnable>>();
        this.disableHandlers = new ArrayList<Pair<Predicate<PluginEnablePipeline>, Pair<String, ThrowableRunnable>>>();
        this.enabled = new HashSet<String>();
        this.plugin = plugin;
    }
    
    public void reload() {
        this.onDisable();
        this.onEnable();
    }
    
    public void onDisable() {
        for (Pair<Predicate<PluginEnablePipeline>, Pair<String, ThrowableRunnable>> pair : this.disableHandlers) {
            try {
                if (pair.getLeft() != null && !((Predicate)pair.getLeft()).test(this)) {
                    continue;
                }
                Main.debug("disable %s", ((Pair)pair.getRight()).getLeft());
                ((ThrowableRunnable)((Pair)pair.getRight()).getRight()).run();
            }
            catch (final Throwable e) {
                this.plugin.getLogger().log(Level.SEVERE, "An error occurred during shutdown in the handler: " + (String)((Pair)pair.getRight()).getLeft(), e);
            }
        }
        this.enabled.clear();
    }
    
    public void onEnable() {
        for (Pair<String, ThrowableRunnable> pair : this.enableHandlers) {
            try {
                Main.debug("enable %s", pair.getLeft());
                ((ThrowableRunnable)pair.getRight()).run();
                this.enabled.add((String)pair.getLeft());
            }
            catch (final Throwable e) {
                this.plugin.getLogger().log(Level.SEVERE, "An error occurred while enabling on the handler: " + (String)pair.getLeft(), e);
                Bukkit.getPluginManager().disablePlugin(this.plugin);
            }
        }
    }
    
    public PluginEnablePipeline disable(final String name, final Predicate<PluginEnablePipeline> filter, final ThrowableRunnable run) {
        this.disableHandlers.add((Pair<Predicate<PluginEnablePipeline>, Pair<String, ThrowableRunnable>>)Pair.of((Object)filter, (Object)Pair.of((Object)name, (Object)run)));
        return this;
    }
    
    public PluginEnablePipeline disable(final String name, final ThrowableRunnable run) {
        this.disableHandlers.add((Pair<Predicate<PluginEnablePipeline>, Pair<String, ThrowableRunnable>>)Pair.of((Object)null, (Object)Pair.of((Object)name, (Object)run)));
        return this;
    }
    
    public PluginEnablePipeline enable(final String name, final ThrowableRunnable run) {
        this.enableHandlers.add((Pair<String, ThrowableRunnable>)Pair.of((Object)name, (Object)run));
        return this;
    }
    
    public boolean isEnabled(final String... handlers) {
        for (final String handler : handlers) {
            if (!this.enabled.contains(handler)) {
                return false;
            }
        }
        return true;
    }
    
    public interface ThrowableRunnable
    {
        void run() throws Throwable;
    }
}
