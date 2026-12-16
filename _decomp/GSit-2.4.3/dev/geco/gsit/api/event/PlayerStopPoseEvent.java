// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.api.event;

import org.jetbrains.annotations.NotNull;
import org.bukkit.event.HandlerList;
import dev.geco.gsit.object.GStopReason;
import dev.geco.gsit.object.IGPose;
import org.bukkit.event.player.PlayerEvent;

public class PlayerStopPoseEvent extends PlayerEvent
{
    private final IGPose pose;
    private final GStopReason reason;
    private static final HandlerList handlers;
    
    public PlayerStopPoseEvent(@NotNull final IGPose pose, @NotNull final GStopReason reason) {
        super(pose.getPlayer());
        this.pose = pose;
        this.reason = reason;
    }
    
    @NotNull
    public IGPose getPose() {
        return this.pose;
    }
    
    @NotNull
    public GStopReason getReason() {
        return this.reason;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return PlayerStopPoseEvent.handlers;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return PlayerStopPoseEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
