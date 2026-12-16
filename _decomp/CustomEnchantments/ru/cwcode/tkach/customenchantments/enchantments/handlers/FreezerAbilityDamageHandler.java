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
import com.projectkorra.projectkorra.event.AbilityDamageEntityEvent;

public class FreezerAbilityDamageHandler extends EventHandler<AbilityDamageEntityEvent>
{
    private static Properties properties;
    WeakReference<AbilityDamageEntityEvent> lastHandled;
    
    public FreezerAbilityDamageHandler() {
        super(AbilityDamageEntityEvent.class, EventPriority.HIGHEST);
        this.lastHandled = null;
        this.filterScope("ability_damage_entity_event_caster_inventory");
    }
    
    @Override
    public void handleEvent(final AbilityDamageEntityEvent event, final int level, final ItemStack item, final String itemScope, final ItemExtractor.Result items) {
        if (event.isCancelled()) {
            return;
        }
        if (this.lastHandled != null && this.lastHandled.get() == event) {
            return;
        }
        this.lastHandled = new WeakReference<AbilityDamageEntityEvent>(event);
        if (!Rand.testChance(FreezerAbilityDamageHandler.properties.getFreezerChance())) {
            return;
        }
        final Entity entity = event.getEntity();
        if (entity instanceof final LivingEntity le) {
            le.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, FreezerAbilityDamageHandler.properties.getFreezerDurationTicks(), FreezerAbilityDamageHandler.properties.getFreezerAmplifier(), false, false, false));
        }
    }
}
