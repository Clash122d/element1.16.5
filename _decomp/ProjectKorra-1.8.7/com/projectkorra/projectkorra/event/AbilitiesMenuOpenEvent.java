// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import com.projectkorra.projectkorra.menu.view.AbilitiesViewSettings;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class AbilitiesMenuOpenEvent extends Event
{
    private static final HandlerList handlers;
    private final Player player;
    private final String element;
    private boolean viewHudArrow;
    private AbilitiesViewSettings settings;
    
    public static HandlerList getHandlerList() {
        return AbilitiesMenuOpenEvent.handlers;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return AbilitiesMenuOpenEvent.handlers;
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
    public boolean isViewHudArrow() {
        return this.viewHudArrow;
    }
    
    @Generated
    public AbilitiesViewSettings getSettings() {
        return this.settings;
    }
    
    @Generated
    public AbilitiesMenuOpenEvent(final Player player, final String element, final boolean viewHudArrow, final AbilitiesViewSettings settings) {
        this.player = player;
        this.element = element;
        this.viewHudArrow = viewHudArrow;
        this.settings = settings;
    }
    
    @Generated
    public void setViewHudArrow(final boolean viewHudArrow) {
        this.viewHudArrow = viewHudArrow;
    }
    
    @Generated
    public void setSettings(final AbilitiesViewSettings settings) {
        this.settings = settings;
    }
    
    static {
        handlers = new HandlerList();
    }
}
