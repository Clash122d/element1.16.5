// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.waypoint.triggers;

import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.entity.EntityType;
import net.citizensnpcs.api.npc.NPC;
import com.google.common.base.Joiner;
import com.google.common.collect.Lists;
import java.util.Collection;
import org.bukkit.Location;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.util.PlayerAnimation;
import java.util.List;

public class AnimationTrigger implements WaypointTrigger
{
    @Persist(required = true)
    private final List<PlayerAnimation> animations;
    @Persist
    private final Location at;
    
    public AnimationTrigger(final Collection<PlayerAnimation> collection, final Location loc) {
        this.animations = Lists.newArrayList((Iterable)collection);
        this.at = loc;
    }
    
    @Override
    public String description() {
        return String.format("[[Animation]] animating %s", Joiner.on(", ").join((Iterable)this.animations));
    }
    
    @Override
    public void onWaypointReached(final NPC npc, final Location waypoint) {
        if (npc.getEntity().getType() != EntityType.PLAYER) {
            return;
        }
        if (this.at != null) {
            npc.teleport(this.at, PlayerTeleportEvent.TeleportCause.PLUGIN);
        }
        final Player player = (Player)npc.getEntity();
        for (final PlayerAnimation animation : this.animations) {
            animation.play(player);
        }
    }
}
