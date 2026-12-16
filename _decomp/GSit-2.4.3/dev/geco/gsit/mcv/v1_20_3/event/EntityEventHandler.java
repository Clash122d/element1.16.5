// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.mcv.v1_20_3.event;

import org.bukkit.event.Cancellable;
import org.spigotmc.event.entity.EntityDismountEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Entity;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityMountEvent;
import dev.geco.gsit.GSitMain;
import org.bukkit.event.Listener;

public class EntityEventHandler implements Listener
{
    private final GSitMain gSitMain;
    
    public EntityEventHandler(final GSitMain gSitMain) {
        this.gSitMain = gSitMain;
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void entityMountEventLow(final EntityMountEvent event) {
        if (this.gSitMain.getWorldGuardLink() == null) {
            return;
        }
        final Entity entity = event.getEntity();
        if (!(entity instanceof Player)) {
            return;
        }
        final Player player = (Player)entity;
        if (!event.getMount().getScoreboardTags().contains("GSit_sit")) {
            return;
        }
        player.setMetadata("NPC", (MetadataValue)new FixedMetadataValue((Plugin)this.gSitMain, (Object)null));
    }
    
    @EventHandler(priority = EventPriority.HIGH)
    public void entityMountEventHigh(final org.spigotmc.event.entity.EntityMountEvent event) {
        if (this.gSitMain.getWorldGuardLink() == null) {
            return;
        }
        final Entity entity = event.getEntity();
        if (!(entity instanceof Player)) {
            return;
        }
        final Player player = (Player)entity;
        if (!event.getMount().getScoreboardTags().contains("GSit_sit")) {
            return;
        }
        if (!player.hasMetadata("NPC")) {
            return;
        }
        player.removeMetadata("NPC", (Plugin)this.gSitMain);
    }
    
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void entityDismountEvent(final EntityDismountEvent event) {
        this.gSitMain.getEntityEventHandler().handleEntityDismountEvent((Cancellable)event, event.getEntity(), event.getDismounted());
    }
}
