// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import org.jetbrains.annotations.NotNull;
import org.bukkit.inventory.ItemStack;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;

public class SkillItemInventoryClickEvent extends SkillItemEvent
{
    private static final HandlerList handlers;
    
    public static HandlerList getHandlerList() {
        return SkillItemInventoryClickEvent.handlers;
    }
    
    public SkillItemInventoryClickEvent(final Player player, final SkillConfig<?> skillConfig, final CoreAbility skill, final ItemStack itemStack) {
        super(player, skillConfig, skill, itemStack);
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return SkillItemInventoryClickEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
