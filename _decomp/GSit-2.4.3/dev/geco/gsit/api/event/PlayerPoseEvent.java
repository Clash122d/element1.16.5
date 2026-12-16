// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.api.event;

import org.jetbrains.annotations.NotNull;
import org.bukkit.event.HandlerList;
import dev.geco.gsit.object.IGPose;
import org.bukkit.event.player.PlayerEvent;

public class PlayerPoseEvent extends PlayerEvent
{
    private final IGPose pose;
    private static final HandlerList handlers;
    
    public PlayerPoseEvent(@NotNull final IGPose pose) {
        super(pose.getPlayer());
        this.pose = pose;
    }
    
    @NotNull
    public IGPose getPose() {
        return this.pose;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return PlayerPoseEvent.handlers;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return PlayerPoseEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
