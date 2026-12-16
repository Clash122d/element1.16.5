// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtasks.events;

import lombok.Generated;
import ru.elementcraft.elementtasks.model.TaskType;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class TaskCompleteEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final Player player;
    private TaskType taskType;
    private boolean cancelled;
    
    public HandlerList getHandlers() {
        return TaskCompleteEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return TaskCompleteEvent.handlers;
    }
    
    @Generated
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof TaskCompleteEvent)) {
            return false;
        }
        final TaskCompleteEvent other = (TaskCompleteEvent)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isCancelled() != other.isCancelled()) {
            return false;
        }
        final Object this$player = this.getPlayer();
        final Object other$player = other.getPlayer();
        Label_0078: {
            if (this$player == null) {
                if (other$player == null) {
                    break Label_0078;
                }
            }
            else if (this$player.equals(other$player)) {
                break Label_0078;
            }
            return false;
        }
        final Object this$taskType = this.getTaskType();
        final Object other$taskType = other.getTaskType();
        if (this$taskType == null) {
            if (other$taskType == null) {
                return true;
            }
        }
        else if (this$taskType.equals(other$taskType)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof TaskCompleteEvent;
    }
    
    @Generated
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isCancelled() ? 79 : 97);
        final Object $player = this.getPlayer();
        result = result * 59 + (($player == null) ? 43 : $player.hashCode());
        final Object $taskType = this.getTaskType();
        result = result * 59 + (($taskType == null) ? 43 : $taskType.hashCode());
        return result;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public TaskType getTaskType() {
        return this.taskType;
    }
    
    @Generated
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    @Generated
    public void setTaskType(final TaskType taskType) {
        this.taskType = taskType;
    }
    
    @Generated
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    @Generated
    public String toString() {
        return "TaskCompleteEvent(player=" + String.valueOf(this.getPlayer()) + ", taskType=" + String.valueOf(this.getTaskType()) + ", cancelled=" + this.isCancelled();
    }
    
    @Generated
    public TaskCompleteEvent(final Player player, final TaskType taskType, final boolean cancelled) {
        this.player = player;
        this.taskType = taskType;
        this.cancelled = cancelled;
    }
    
    static {
        handlers = new HandlerList();
    }
}
