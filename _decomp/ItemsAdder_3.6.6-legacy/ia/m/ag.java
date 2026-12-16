// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.world.ChunkEvent;
import org.bukkit.event.world.EntitiesLoadEvent;
import org.bukkit.event.Listener;

public class aG implements Listener
{
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    private void a(final EntitiesLoadEvent entitiesLoadEvent) {
        aF.a((ChunkEvent)entitiesLoadEvent, false);
    }
}
