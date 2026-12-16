// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.waypoint;

import net.citizensnpcs.api.persistence.Persister;
import net.citizensnpcs.api.persistence.PersistenceLoader;
import net.citizensnpcs.trait.waypoint.triggers.WaypointTriggerRegistry;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.Bukkit;
import net.citizensnpcs.trait.waypoint.triggers.DelayTrigger;
import net.citizensnpcs.api.npc.NPC;
import java.util.Collections;
import net.citizensnpcs.api.util.Messaging;
import org.bukkit.command.CommandSender;
import com.google.common.collect.Lists;
import net.citizensnpcs.trait.waypoint.triggers.WaypointTrigger;
import java.util.List;
import net.citizensnpcs.api.persistence.Persist;
import org.bukkit.Location;

public class Waypoint implements Locatable
{
    @Persist(required = true)
    private Location location;
    @Persist
    private List<WaypointTrigger> triggers;
    
    public Waypoint() {
    }
    
    public Waypoint(final Location at) {
        this.location = at.clone();
    }
    
    public void addTrigger(final WaypointTrigger trigger) {
        if (this.triggers == null) {
            this.triggers = Lists.newArrayList();
        }
        this.triggers.add(trigger);
    }
    
    public void describeTriggers(final CommandSender sender) {
        String base = "";
        if (this.triggers == null) {
            return;
        }
        for (int i = 0; i < this.triggers.size(); ++i) {
            base = base + "\n    - " + this.triggers.get(i).description() + " [<hover:show_text:Remove trigger><click:run_command:/npc path remove_trigger " + i + "><u><red>-</click></hover>]";
        }
        Messaging.sendTr(sender, "citizens.editors.waypoints.triggers.list", base);
    }
    
    public double distance(final Waypoint dest) {
        return this.location.distance(dest.location);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        final Waypoint other = (Waypoint)obj;
        if (this.location == null) {
            if (other.location != null) {
                return false;
            }
        }
        else if (!this.location.equals((Object)other.location)) {
            return false;
        }
        if (this.triggers == null) {
            if (other.triggers != null) {
                return false;
            }
        }
        else if (!this.triggers.equals(other.triggers)) {
            return false;
        }
        return true;
    }
    
    @Override
    public Location getLocation() {
        return this.location.clone();
    }
    
    public List<WaypointTrigger> getTriggers() {
        return (this.triggers == null) ? Collections.emptyList() : this.triggers;
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        final int result = 31 + ((this.location == null) ? 0 : this.location.hashCode());
        return 31 * result + ((this.triggers == null) ? 0 : this.triggers.hashCode());
    }
    
    public void onReach(final NPC npc) {
        if (this.triggers == null) {
            return;
        }
        this.runTriggers(npc, 0);
    }
    
    private void runTriggers(final NPC npc, final int start) {
        for (int i = start; i < this.triggers.size(); ++i) {
            final WaypointTrigger trigger = this.triggers.get(i);
            trigger.onWaypointReached(npc, this.location);
            if (trigger instanceof DelayTrigger) {
                final int delay = ((DelayTrigger)trigger).getDelay();
                if (delay > 0) {
                    final int newStart = i + 1;
                    Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), (Runnable)new Runnable() {
                        @Override
                        public void run() {
                            Waypoint.this.runTriggers(npc, newStart);
                        }
                    }, (long)delay);
                    break;
                }
            }
        }
    }
    
    static {
        PersistenceLoader.registerPersistDelegate(WaypointTrigger.class, WaypointTriggerRegistry.class);
    }
}
