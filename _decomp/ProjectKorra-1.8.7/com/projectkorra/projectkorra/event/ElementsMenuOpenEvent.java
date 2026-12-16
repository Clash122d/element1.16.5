// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import com.projectkorra.projectkorra.menu.view.ElementsViewSettings;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class ElementsMenuOpenEvent extends Event
{
    private static final HandlerList handlers;
    private final Player player;
    private ElementsViewSettings settings;
    
    public static HandlerList getHandlerList() {
        return ElementsMenuOpenEvent.handlers;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return ElementsMenuOpenEvent.handlers;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public ElementsViewSettings getSettings() {
        return this.settings;
    }
    
    @Generated
    public ElementsMenuOpenEvent(final Player player, final ElementsViewSettings settings) {
        this.player = player;
        this.settings = settings;
    }
    
    @Generated
    public void setSettings(final ElementsViewSettings settings) {
        this.settings = settings;
    }
    
    static {
        handlers = new HandlerList();
    }
}
