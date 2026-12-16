// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import lombok.Generated;
import com.projectkorra.projectkorra.Element;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class ElementChangeDebugEvent extends Event
{
    private static final HandlerList handlers;
    private final Player player;
    private final Element element;
    private final Action action;
    private final Throwable throwable;
    
    public HandlerList getHandlers() {
        return ElementChangeDebugEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return ElementChangeDebugEvent.handlers;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public Element getElement() {
        return this.element;
    }
    
    @Generated
    public Action getAction() {
        return this.action;
    }
    
    @Generated
    public Throwable getThrowable() {
        return this.throwable;
    }
    
    @Generated
    public ElementChangeDebugEvent(final Player player, final Element element, final Action action, final Throwable throwable) {
        this.player = player;
        this.element = element;
        this.action = action;
        this.throwable = throwable;
    }
    
    static {
        handlers = new HandlerList();
    }
    
    public enum Action
    {
        ADD, 
        REMOVE, 
        CLEAR;
    }
}
