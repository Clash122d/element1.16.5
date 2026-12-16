// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.collections.expired;

import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.time.Duration;
import org.bukkit.plugin.java.JavaPlugin;

public class PaperRunnableExpiredSet<Element> extends RunnableExpiredSet<Element>
{
    private final JavaPlugin plugin;
    private final boolean isAsync;
    
    public PaperRunnableExpiredSet(final JavaPlugin plugin, final boolean isAsync) {
        this.plugin = plugin;
        this.isAsync = isAsync;
    }
    
    public PaperRunnableExpiredSet(final JavaPlugin plugin) {
        this(plugin, false);
    }
    
    @Override
    protected void register(final Element element, final Runnable runnable, final Duration duration) {
        final long delay = duration.toMillis() / 50L;
        if (this.isAsync) {
            Bukkit.getScheduler().runTaskLaterAsynchronously((Plugin)this.plugin, this.getAction(element, runnable), delay);
        }
        else {
            Bukkit.getScheduler().runTaskLater((Plugin)this.plugin, this.getAction(element, runnable), delay);
        }
    }
}
