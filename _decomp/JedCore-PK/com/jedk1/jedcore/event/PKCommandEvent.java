// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.event;

import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class PKCommandEvent extends Event
{
    public static final HandlerList handlers;
    private Player sender;
    private CommandType type;
    private String[] args;
    
    public PKCommandEvent(final Player sender, final String[] args, final CommandType type) {
        this.sender = sender;
        this.type = type;
        this.args = args;
    }
    
    public static HandlerList getHandlerList() {
        return PKCommandEvent.handlers;
    }
    
    public Player getSender() {
        return this.sender;
    }
    
    public CommandType getType() {
        return this.type;
    }
    
    public String[] getArgs() {
        return this.args;
    }
    
    public HandlerList getHandlers() {
        return PKCommandEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
    
    public enum CommandType
    {
        ADD, 
        BIND, 
        CHECK, 
        CHOOSE, 
        CLEAR, 
        DISPLAY, 
        GIVE, 
        HELP, 
        IMPORT, 
        INVINCIBLE, 
        PERMREMOVE, 
        PRESET, 
        RELOAD, 
        REMOVE, 
        TOGGLE, 
        VERSION, 
        WHO, 
        JEDCORE, 
        SCOREBOARD;
        
        public static CommandType getType(final String string) {
            for (final CommandType element : values()) {
                if (element.toString().equalsIgnoreCase(string)) {
                    return element;
                }
            }
            return null;
        }
    }
}
