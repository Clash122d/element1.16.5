// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.data.skill.upgrade.UpgradeMode;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class AsyncSkillUpgradeEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final Player player;
    private final Class<? extends CoreAbility> skill;
    private final UpgradeMode upgradeMode;
    private final int newLevel;
    private boolean cancelled;
    
    public static HandlerList getHandlerList() {
        return AsyncSkillUpgradeEvent.handlers;
    }
    
    public AsyncSkillUpgradeEvent(final Player player, final Class<? extends CoreAbility> skill, final UpgradeMode upgradeMode, final int newLevel) {
        super(true);
        this.cancelled = false;
        this.player = player;
        this.skill = skill;
        this.upgradeMode = upgradeMode;
        this.newLevel = newLevel;
    }
    
    public <T extends CoreAbility & Upgradeable> Class<T> getSkill() {
        return (Class<T>)this.skill;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return AsyncSkillUpgradeEvent.handlers;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancelled = cancel;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public UpgradeMode getUpgradeMode() {
        return this.upgradeMode;
    }
    
    @Generated
    public int getNewLevel() {
        return this.newLevel;
    }
    
    static {
        handlers = new HandlerList();
    }
}
