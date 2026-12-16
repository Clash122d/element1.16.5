// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist.event;

import com.sk89q.worldguard.blacklist.target.Target;
import com.sk89q.worldedit.math.BlockVector3;
import javax.annotation.Nullable;
import com.sk89q.worldguard.LocalPlayer;

public final class ItemUseBlacklistEvent extends ItemBlacklistEvent
{
    public ItemUseBlacklistEvent(@Nullable final LocalPlayer player, final BlockVector3 position, final Target target) {
        super(player, position, target);
    }
    
    @Override
    public String getDescription() {
        return "use";
    }
    
    @Override
    public EventType getEventType() {
        return EventType.USE;
    }
}
