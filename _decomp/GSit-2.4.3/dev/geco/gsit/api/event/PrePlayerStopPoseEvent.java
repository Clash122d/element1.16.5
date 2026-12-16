// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.api.event;

import org.jetbrains.annotations.NotNull;
import org.bukkit.event.HandlerList;
import dev.geco.gsit.object.GStopReason;
import dev.geco.gsit.object.IGPose;
import org.bukkit.event.Cancellable;
import org.bukkit.event.player.PlayerEvent;

public class PrePlayerStopPoseEvent extends PlayerEvent implements Cancellable
{
    private final IGPose pose;
    private final GStopReason reason;
    private boolean cancel;
    private static final HandlerList handlers;
    
    public PrePlayerStopPoseEvent(@NotNull final IGPose pose, @NotNull final GStopReason reason) {
        super(pose.getPlayer());
        this.cancel = false;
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
    
    public boolean isCancelled() {
        return this.cancel;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancel = cancelled;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return PrePlayerStopPoseEvent.handlers;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return PrePlayerStopPoseEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
