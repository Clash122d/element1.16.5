// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments.handlers;

import org.bukkit.event.Event;
import org.bukkit.entity.Entity;
import java.util.Collection;
import org.bukkit.entity.LivingEntity;
import ru.cwcode.cwutils.numbers.Rand;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.EventPriority;
import ru.cwcode.tkach.customenchantments.config.Properties;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class ParalysisHandler extends EventHandler<EntityDamageByEntityEvent>
{
    private static Properties properties;
    
    public ParalysisHandler() {
        super(EntityDamageByEntityEvent.class, EventPriority.HIGHEST);
        this.filterScope("entity_damage_by_entity_event_damager_main_hand");
    }
    
    @Override
    public void handleEvent(final EntityDamageByEntityEvent event, final int level, final ItemStack item, final String itemScope, final ItemExtractor.Result items) {
        if (event.isCancelled()) {
            return;
        }
        if (Rand.testChance(ParalysisHandler.properties.getParalysisEffectsChance())) {
            final Entity entity2 = event.getEntity();
            if (entity2 instanceof final LivingEntity entity) {
                entity.addPotionEffects((Collection)ParalysisHandler.properties.getParalysisEffects());
            }
        }
    }
}
