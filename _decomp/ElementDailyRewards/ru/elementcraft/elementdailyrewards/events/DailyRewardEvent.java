// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdailyrewards.events;

import lombok.Generated;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class DailyRewardEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final Player player;
    private int count;
    private boolean cancelled;
    
    public HandlerList getHandlers() {
        return DailyRewardEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return DailyRewardEvent.handlers;
    }
    
    @Generated
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof DailyRewardEvent)) {
            return false;
        }
        final DailyRewardEvent other = (DailyRewardEvent)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getCount() != other.getCount()) {
            return false;
        }
        if (this.isCancelled() != other.isCancelled()) {
            return false;
        }
        final Object this$player = this.getPlayer();
        final Object other$player = other.getPlayer();
        if (this$player == null) {
            if (other$player == null) {
                return true;
            }
        }
        else if (this$player.equals(other$player)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof DailyRewardEvent;
    }
    
    @Generated
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getCount();
        result = result * 59 + (this.isCancelled() ? 79 : 97);
        final Object $player = this.getPlayer();
        result = result * 59 + (($player == null) ? 43 : $player.hashCode());
        return result;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public int getCount() {
        return this.count;
    }
    
    @Generated
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    @Generated
    public void setCount(final int count) {
        this.count = count;
    }
    
    @Generated
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    @Generated
    public String toString() {
        return "DailyRewardEvent(player=" + String.valueOf(this.getPlayer()) + ", count=" + this.getCount() + ", cancelled=" + this.isCancelled();
    }
    
    @Generated
    public DailyRewardEvent(final Player player, final int count, final boolean cancelled) {
        this.player = player;
        this.count = count;
        this.cancelled = cancelled;
    }
    
    static {
        handlers = new HandlerList();
    }
}
