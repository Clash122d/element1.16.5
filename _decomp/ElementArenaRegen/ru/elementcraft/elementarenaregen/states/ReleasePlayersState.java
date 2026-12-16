// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementarenaregen.states;

import ru.elementcraft.elementarenaregen.region.Cuboid;
import ru.elementcraft.elementarenaregen.utils.PlayerUtils;
import ru.elementcraft.elementarenaregen.region.Zone;

public class ReleasePlayersState extends ZoneState
{
    public ReleasePlayersState(final Zone zone) {
        super(zone);
    }
    
    @Override
    public void onAdded() {
        this.zone.getLogger().info("Starting player release for arena '" + this.zone.getName() + "'...");
    }
    
    @Override
    public void onRemove() {
        this.zone.getLogger().info("Player release for arena '" + this.zone.getName() + "' finished in " + (System.currentTimeMillis() - this.creationTime) + "ms");
    }
    
    @Override
    public void handle() {
        if (!this.zone.isLoaded()) {
            this.zone.getLogger().info("Arena with name '" + this.zone.getName() + "' is not loaded and can not be regenerated.");
            this.zone.setZoneState(new WaitingState(this.zone));
            return;
        }
        PlayerUtils.releasePlayers(this.zone);
        this.zone.setZoneState(new WaitingState(this.zone));
    }
}
