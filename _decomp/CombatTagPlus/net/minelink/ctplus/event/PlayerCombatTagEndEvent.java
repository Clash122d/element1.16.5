// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus.event;

import lombok.Generated;
import java.util.UUID;
import net.minelink.ctplus.Tag;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public final class PlayerCombatTagEndEvent extends Event
{
    private static final HandlerList handlers;
    private final Tag tag;
    private final UUID player;
    
    public PlayerCombatTagEndEvent(final UUID player, final Tag tag) {
        this.player = player;
        this.tag = tag;
    }
    
    public static HandlerList getHandlerList() {
        return PlayerCombatTagEndEvent.handlers;
    }
    
    public HandlerList getHandlers() {
        return PlayerCombatTagEndEvent.handlers;
    }
    
    @Generated
    public Tag getTag() {
        return this.tag;
    }
    
    @Generated
    public UUID getPlayer() {
        return this.player;
    }
    
    static {
        handlers = new HandlerList();
    }
}
