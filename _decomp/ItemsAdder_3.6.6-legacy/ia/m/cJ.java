// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import org.bukkit.event.entity.CreatureSpawnEvent$SpawnReason;
import java.util.List;
import io.lumine.mythic.bukkit.events.MythicMobSpawnEvent;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public class cj implements U
{
    ci oy;
    
    public cj(final Plugin plugin, final ci oy) {
        this.oy = oy;
        sf.a((Listener)this, plugin);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    private void a(final MythicMobSpawnEvent mythicMobSpawnEvent) {
        final List list = this.oy.eN().get(mythicMobSpawnEvent.getEntity().getType());
        if (list == null) {
            return;
        }
        for (final de de : list) {
            if (de.bJ() && mythicMobSpawnEvent.getMobType().getInternalName().equals(de.bE())) {
                de.i(mythicMobSpawnEvent.getEntity());
                return;
            }
            if (de.a(mythicMobSpawnEvent.getEntity(), CreatureSpawnEvent$SpawnReason.CUSTOM)) {
                de.i(mythicMobSpawnEvent.getEntity());
            }
        }
    }
}
