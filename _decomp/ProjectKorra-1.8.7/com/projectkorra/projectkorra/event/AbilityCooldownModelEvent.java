// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import com.projectkorra.projectkorra.config.skills.SkillsGeneralConfig;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class AbilityCooldownModelEvent extends Event
{
    private static final HandlerList handlers;
    private final Player player;
    private final CoreAbility ability;
    private int model;
    
    public static HandlerList getHandlerList() {
        return AbilityCooldownModelEvent.handlers;
    }
    
    public AbilityCooldownModelEvent(final Player player, final CoreAbility ability) {
        super(!Bukkit.isPrimaryThread());
        this.model = SkillsGeneralConfig.getInstance().getCustomModelDataOnCooldown();
        this.player = player;
        this.ability = ability;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return AbilityCooldownModelEvent.handlers;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public CoreAbility getAbility() {
        return this.ability;
    }
    
    @Generated
    public int getModel() {
        return this.model;
    }
    
    @Generated
    public void setModel(final int model) {
        this.model = model;
    }
    
    static {
        handlers = new HandlerList();
    }
}
