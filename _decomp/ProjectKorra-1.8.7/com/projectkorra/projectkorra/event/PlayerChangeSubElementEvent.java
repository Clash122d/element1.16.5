// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import com.projectkorra.projectkorra.Element;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class PlayerChangeSubElementEvent extends Event
{
    private static final HandlerList handlers;
    private final CommandSender sender;
    private final Player target;
    private final Element.SubElement sub;
    private final Result result;
    
    public PlayerChangeSubElementEvent(final CommandSender sender, final Player target, final Element.SubElement sub, final Result result) {
        this.sender = sender;
        this.target = target;
        this.sub = sub;
        this.result = result;
    }
    
    public static HandlerList getHandlerList() {
        return PlayerChangeSubElementEvent.handlers;
    }
    
    public HandlerList getHandlers() {
        return PlayerChangeSubElementEvent.handlers;
    }
    
    public CommandSender getSender() {
        return this.sender;
    }
    
    public Player getTarget() {
        return this.target;
    }
    
    public Element.SubElement getSubElement() {
        return this.sub;
    }
    
    public Result getResult() {
        return this.result;
    }
    
    static {
        handlers = new HandlerList();
    }
    
    public enum Result
    {
        CHOOSE, 
        REMOVE, 
        ADD, 
        PERMAREMOVE;
    }
}
