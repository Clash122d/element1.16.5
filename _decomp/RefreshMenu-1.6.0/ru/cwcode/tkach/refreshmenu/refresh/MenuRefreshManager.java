// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.refresh;

import java.util.Optional;
import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.concurrent.ConcurrentHashMap;

public class MenuRefreshManager
{
    ConcurrentHashMap<Refreshable, Refresh> views;
    
    public MenuRefreshManager(final JavaPlugin plugin) {
        this.views = new ConcurrentHashMap<Refreshable, Refresh>();
        Bukkit.getScheduler().runTaskTimerAsynchronously((Plugin)plugin, this::tick, 1L, 1L);
    }
    
    public void tryRegister(final View view) {
        if (view instanceof final Refreshable refreshable) {
            this.extractRefreshableAnnotation(view).ifPresent(refresh -> this.views.put(refreshable, refresh));
        }
    }
    
    public void tryUnregister(final View view) {
        if (view instanceof Refreshable) {
            this.views.remove(view);
        }
    }
    
    public Optional<Refresh> extractRefreshableAnnotation(final View view) {
        final Refresh refresh;
        if ((refresh = view.getClass().getAnnotation(Refresh.class)) != null) {
            return Optional.of(refresh);
        }
        return Optional.empty();
    }
    
    private void tick() {
        this.views.forEach((view, refresh) -> {
            try {
                if (Bukkit.getCurrentTick() % refresh.delay() == 0L) {
                    view.refresh();
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        });
    }
}
