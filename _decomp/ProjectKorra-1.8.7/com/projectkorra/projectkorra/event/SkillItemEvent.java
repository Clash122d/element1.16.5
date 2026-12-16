// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import lombok.Generated;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import org.bukkit.inventory.ItemStack;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public abstract class SkillItemEvent extends Event implements Cancellable
{
    private final Player player;
    private final SkillConfig<?> skillConfig;
    private final CoreAbility skill;
    private final ItemStack itemStack;
    private boolean cancelled;
    
    public <T extends CoreAbility & Upgradeable> T getSkill() {
        return (T)this.skill;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public SkillConfig<?> getSkillConfig() {
        return this.skillConfig;
    }
    
    @Generated
    public ItemStack getItemStack() {
        return this.itemStack;
    }
    
    @Generated
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    @Generated
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    @Generated
    public SkillItemEvent(final Player player, final SkillConfig<?> skillConfig, final CoreAbility skill, final ItemStack itemStack) {
        this.cancelled = false;
        this.player = player;
        this.skillConfig = skillConfig;
        this.skill = skill;
        this.itemStack = itemStack;
    }
}
