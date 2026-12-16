// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist.event;

import com.google.common.base.Preconditions;
import com.sk89q.worldguard.blacklist.target.Target;
import com.sk89q.worldedit.math.BlockVector3;
import javax.annotation.Nullable;
import com.sk89q.worldguard.LocalPlayer;

abstract class AbstractBlacklistEvent implements BlacklistEvent
{
    @Nullable
    private final LocalPlayer player;
    private final BlockVector3 position;
    private final Target target;
    
    AbstractBlacklistEvent(@Nullable final LocalPlayer player, final BlockVector3 position, final Target target) {
        Preconditions.checkNotNull((Object)position);
        Preconditions.checkNotNull((Object)target);
        this.player = player;
        this.position = position;
        this.target = target;
    }
    
    @Nullable
    @Override
    public LocalPlayer getPlayer() {
        return this.player;
    }
    
    @Override
    public String getCauseName() {
        return (this.player != null) ? this.player.getName() : this.position.toString();
    }
    
    @Override
    public BlockVector3 getPosition() {
        return this.position;
    }
    
    @Override
    public Target getTarget() {
        return this.target;
    }
    
    protected String getPlayerName() {
        return (this.player == null) ? "(unknown)" : this.player.getName();
    }
}
