// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class AbilitiesMenuTitleBuildEvent extends Event
{
    private static final HandlerList handlers;
    private final Player player;
    private final String element;
    private final StringBuilder titleBuilder;
    
    public static HandlerList getHandlerList() {
        return AbilitiesMenuTitleBuildEvent.handlers;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return AbilitiesMenuTitleBuildEvent.handlers;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public String getElement() {
        return this.element;
    }
    
    @Generated
    public StringBuilder getTitleBuilder() {
        return this.titleBuilder;
    }
    
    @Generated
    public AbilitiesMenuTitleBuildEvent(final Player player, final String element, final StringBuilder titleBuilder) {
        this.player = player;
        this.element = element;
        this.titleBuilder = titleBuilder;
    }
    
    static {
        handlers = new HandlerList();
    }
}
