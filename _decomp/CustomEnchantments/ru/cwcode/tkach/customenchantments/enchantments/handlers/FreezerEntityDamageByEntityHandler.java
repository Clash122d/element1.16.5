// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments.handlers;

import org.bukkit.event.Event;
import org.bukkit.entity.Entity;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.entity.LivingEntity;
import ru.cwcode.cwutils.numbers.Rand;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.EventPriority;
import java.lang.ref.WeakReference;
import ru.cwcode.tkach.customenchantments.config.Properties;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class FreezerEntityDamageByEntityHandler extends EventHandler<EntityDamageByEntityEvent>
{
    private static Properties properties;
    WeakReference<EntityDamageByEntityEvent> lastHandled;
    
    public FreezerEntityDamageByEntityHandler() {
        super(EntityDamageByEntityEvent.class, EventPriority.HIGHEST);
        this.lastHandled = null;
        this.filterScope("entity_damage_by_entity_event_damager_inventory");
    }
    
    @Override
    public void handleEvent(final EntityDamageByEntityEvent event, final int level, final ItemStack item, final String itemScope, final ItemExtractor.Result items) {
        if (event.isCancelled()) {
            return;
        }
        if (this.lastHandled != null && this.lastHandled.get() == event) {
            return;
        }
        this.lastHandled = new WeakReference<EntityDamageByEntityEvent>(event);
        if (!Rand.testChance(FreezerEntityDamageByEntityHandler.properties.getFreezerChance())) {
            return;
        }
        final Entity entity = event.getEntity();
        if (entity instanceof final LivingEntity le) {
            le.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, FreezerEntityDamageByEntityHandler.properties.getFreezerDurationTicks(), FreezerEntityDamageByEntityHandler.properties.getFreezerAmplifier(), false, false, false));
        }
    }
}
