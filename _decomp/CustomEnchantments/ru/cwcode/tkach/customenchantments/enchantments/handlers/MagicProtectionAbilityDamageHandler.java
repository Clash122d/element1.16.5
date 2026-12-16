// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments.handlers;

import org.bukkit.event.Event;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.EventPriority;
import ru.cwcode.tkach.customenchantments.config.Properties;
import com.projectkorra.projectkorra.event.AbilityDamageEntityEvent;

public class MagicProtectionAbilityDamageHandler extends EventHandler<AbilityDamageEntityEvent>
{
    private static Properties properties;
    
    public MagicProtectionAbilityDamageHandler() {
        super(AbilityDamageEntityEvent.class, EventPriority.HIGH);
        this.filterScope("ability_damage_entity_event_caster_armor");
    }
    
    @Override
    public void handleEvent(final AbilityDamageEntityEvent event, final int level, final ItemStack item, final String itemScope, final ItemExtractor.Result items) {
        if (event.isCancelled()) {
            return;
        }
        final double modifier = Math.min(1.0, MagicProtectionAbilityDamageHandler.properties.getMagicProtectionPerLevelModifier() * level);
        event.setDamage(event.getDamage() - event.getDamage() * modifier);
    }
}
