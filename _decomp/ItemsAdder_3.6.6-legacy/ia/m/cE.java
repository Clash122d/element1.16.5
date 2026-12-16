// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Entity;
import java.util.List;
import org.bukkit.event.world.EntitiesLoadEvent;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public class ce implements U
{
    public static boolean om;
    private cf bi;
    
    public void a(final Plugin plugin, final cf bi) {
        this.bi = bi;
        sf.a((Listener)this, plugin);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    private void a(final EntitiesLoadEvent entitiesLoadEvent) {
        this.bi.f(entitiesLoadEvent.getEntities());
    }
    
    static {
        ce.om = true;
        try {
            Class.forName("org.bukkit.event.world.EntitiesLoadEvent");
        }
        catch (final ClassNotFoundException ex) {
            ce.om = false;
        }
    }
}
