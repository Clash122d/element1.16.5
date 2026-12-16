// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.commandapi.event;

import com.dbsoftwares.commandapi.command.SpigotCommand;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class CommandCreateEvent extends Event
{
    private static final HandlerList handlers;
    private SpigotCommand command;
    
    public CommandCreateEvent(final SpigotCommand command) {
        this.command = command;
    }
    
    public SpigotCommand getCommand() {
        return this.command;
    }
    
    public HandlerList getHandlers() {
        return CommandCreateEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return CommandCreateEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
