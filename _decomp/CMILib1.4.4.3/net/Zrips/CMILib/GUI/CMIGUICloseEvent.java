// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.GUI;

import net.Zrips.CMILib.events.EventAnnotation;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.player.PlayerEvent;

public final class CMIGUICloseEvent extends PlayerEvent
{
    private static final HandlerList handlers;
    private final CMIGui gui;
    
    public CMIGUICloseEvent(final Player player, final CMIGui gui) {
        super(player);
        this.gui = gui;
    }
    
    public static final HandlerList getHandlerList() {
        return CMIGUICloseEvent.handlers;
    }
    
    @EventAnnotation(info = "Fired when player closed CMI gui")
    public final HandlerList getHandlers() {
        return CMIGUICloseEvent.handlers;
    }
    
    public CMIGui getGui() {
        return this.gui;
    }
    
    static {
        handlers = new HandlerList();
    }
}
