// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.waypoint.triggers;

import java.util.Iterator;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.util.Messaging;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import net.citizensnpcs.api.npc.NPC;
import com.google.common.base.Joiner;
import com.google.common.collect.Lists;
import java.util.Collection;
import net.citizensnpcs.api.persistence.Persist;
import java.util.List;

public class ChatTrigger implements WaypointTrigger
{
    @Persist(required = true)
    private List<String> lines;
    @Persist
    private double radius;
    
    public ChatTrigger() {
        this.radius = -1.0;
    }
    
    public ChatTrigger(final double radius, final Collection<String> chatLines) {
        this.radius = -1.0;
        this.radius = radius;
        this.lines = Lists.newArrayList((Iterable)chatLines);
    }
    
    @Override
    public String description() {
        return String.format("[[Chat]] [radius %f, %s]", this.radius, Joiner.on(", ").join((Iterable)this.lines));
    }
    
    @Override
    public void onWaypointReached(final NPC npc, final Location waypoint) {
        if (this.radius <= 0.0) {
            for (final Player player : npc.getEntity().getWorld().getPlayers()) {
                for (final String line : this.lines) {
                    Messaging.send((CommandSender)player, line);
                }
            }
        }
        else {
            for (final Player player : CitizensAPI.getLocationLookup().getNearbyPlayers(npc.getStoredLocation(), this.radius)) {
                for (final String line : this.lines) {
                    Messaging.send((CommandSender)player, line);
                }
            }
        }
    }
}
