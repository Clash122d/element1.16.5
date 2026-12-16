// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementarenaregen.states;

import ru.elementcraft.elementarenaregen.region.Zone;

public class WaitingState extends ZoneState
{
    public WaitingState(final Zone zone) {
        super(zone);
    }
    
    @Override
    public void onAdded() {
        this.zone.getLogger().info("Waiting some time for arena '" + this.zone.getName() + "'...");
    }
    
    @Override
    public void onRemove() {
    }
    
    @Override
    public void handle() {
        if (System.currentTimeMillis() - this.creationTime > this.zone.getRegenDelay().toMillis()) {
            if (!this.zone.isLoaded()) {
                this.zone.getLogger().info("Arena with name '" + this.zone.getName() + "' is not loaded and can not be regenerated.");
                this.zone.setZoneState(new WaitingState(this.zone));
                return;
            }
            this.zone.setZoneState(new ScanChangedBlocksState(this.zone));
        }
    }
}
