// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.waypoint.triggers;

import org.bukkit.Location;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.persistence.Persist;

public class SpeedTrigger implements WaypointTrigger
{
    @Persist
    private float speed;
    
    public SpeedTrigger() {
        this.speed = 1.0f;
    }
    
    public SpeedTrigger(final float speed) {
        this.speed = 1.0f;
        this.speed = speed;
    }
    
    @Override
    public String description() {
        return String.format("[[Speed]] change to %f", this.speed);
    }
    
    public float getSpeed() {
        return this.speed;
    }
    
    @Override
    public void onWaypointReached(final NPC npc, final Location waypoint) {
        npc.getNavigator().getDefaultParameters().speedModifier(this.speed);
    }
}
