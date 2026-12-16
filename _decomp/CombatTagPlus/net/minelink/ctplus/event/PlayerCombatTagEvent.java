// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus.event;

import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.player.PlayerEvent;

public final class PlayerCombatTagEvent extends PlayerEvent implements Cancellable
{
    private static final HandlerList handlers;
    private final Player victim;
    private final Player attacker;
    private boolean cancelled;
    private int tagDuration;
    
    public PlayerCombatTagEvent(final Player victim, final Player attacker, final int tagDuration) {
        super((victim != null) ? victim : attacker);
        this.victim = victim;
        this.attacker = attacker;
        this.tagDuration = tagDuration;
    }
    
    public static HandlerList getHandlerList() {
        return PlayerCombatTagEvent.handlers;
    }
    
    public HandlerList getHandlers() {
        return PlayerCombatTagEvent.handlers;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    public Player getVictim() {
        return this.victim;
    }
    
    public Player getAttacker() {
        return this.attacker;
    }
    
    public int getTagDuration() {
        return this.tagDuration;
    }
    
    public void setTagDuration(final int tagDuration) {
        this.tagDuration = tagDuration;
    }
    
    static {
        handlers = new HandlerList();
    }
}
