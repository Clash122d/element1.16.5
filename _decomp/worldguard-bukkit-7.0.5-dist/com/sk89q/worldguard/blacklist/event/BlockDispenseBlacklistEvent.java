// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist.event;

import com.sk89q.worldguard.blacklist.target.Target;
import com.sk89q.worldedit.math.BlockVector3;
import javax.annotation.Nullable;
import com.sk89q.worldguard.LocalPlayer;

public final class BlockDispenseBlacklistEvent extends BlockBlacklistEvent
{
    public BlockDispenseBlacklistEvent(@Nullable final LocalPlayer player, final BlockVector3 position, final Target target) {
        super(player, position, target);
    }
    
    @Override
    public String getDescription() {
        return "dispense";
    }
    
    @Override
    public String getLoggerMessage() {
        return this.getPosition() + " tried to " + this.getDescription() + " " + this.getTarget().getFriendlyName();
    }
    
    @Override
    public EventType getEventType() {
        return EventType.DISPENSE;
    }
}
