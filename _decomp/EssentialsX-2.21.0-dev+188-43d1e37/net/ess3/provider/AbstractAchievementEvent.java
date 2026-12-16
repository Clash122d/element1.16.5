// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider;

import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class AbstractAchievementEvent extends Event
{
    private static final HandlerList handlers;
    private final Player player;
    private final String name;
    
    public AbstractAchievementEvent(final Player player, final String name) {
        this.player = player;
        this.name = name;
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public String getName() {
        return this.name;
    }
    
    public HandlerList getHandlers() {
        return AbstractAchievementEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return AbstractAchievementEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
