// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments.handlers;

import org.bukkit.event.Event;
import org.bukkit.entity.ExperienceOrb;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.EventPriority;
import ru.cwcode.tkach.customenchantments.config.Properties;
import com.destroystokyo.paper.event.player.PlayerPickupExperienceEvent;

public class ExperienceBonusHandler extends EventHandler<PlayerPickupExperienceEvent>
{
    private static Properties properties;
    
    public ExperienceBonusHandler() {
        super(PlayerPickupExperienceEvent.class, EventPriority.HIGH);
        this.filterScope("player_pickup_experience_event_main_hand");
    }
    
    @Override
    public void handleEvent(final PlayerPickupExperienceEvent event, final int level, final ItemStack item, final String itemScope, final ItemExtractor.Result items) {
        final ExperienceOrb experienceOrb = event.getExperienceOrb();
        experienceOrb.setExperience((int)(experienceOrb.getExperience() * (1.0 + ExperienceBonusHandler.properties.getExperienceBonusModifierPerLevel() * level)));
    }
}
