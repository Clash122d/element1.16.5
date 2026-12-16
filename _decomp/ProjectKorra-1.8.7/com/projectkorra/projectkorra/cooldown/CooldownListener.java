// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.cooldown;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.event.AbilityCooldownModelEvent;
import org.bukkit.event.Listener;

public class CooldownListener implements Listener
{
    @EventHandler(priority = EventPriority.HIGHEST)
    void onAbilityCooldownModel(final AbilityCooldownModelEvent event) {
        final CoreAbility ability = event.getAbility();
        if (!(ability instanceof Upgradeable)) {
            return;
        }
        final int model = ability.getSkillConfig().getModelDataIfNotLearned();
        event.setModel(model);
    }
}
