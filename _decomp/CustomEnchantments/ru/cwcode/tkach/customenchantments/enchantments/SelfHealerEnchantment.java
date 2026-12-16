// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments;

import com.projectkorra.projectkorra.event.AbilityDamageEntityEvent;
import org.bukkit.event.Event;
import org.bukkit.entity.Entity;
import java.util.Collection;
import org.bukkit.entity.LivingEntity;
import ru.cwcode.cwutils.numbers.Rand;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import java.lang.ref.WeakReference;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.bukkit.enchantments.EnchantmentTarget;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.EventHandler;
import ru.cwcode.tkach.customenchantments.config.Properties;

public class SelfHealerEnchantment extends CustomEnchantment
{
    static Properties properties;
    
    public SelfHealerEnchantment() {
        super("self_healer");
        this.registerEventHandler(new EntityDamageByEntityHandler());
        this.registerEventHandler(new AbilityDamageHandler());
    }
    
    @NotNull
    public EnchantmentTarget getItemTarget() {
        return EnchantmentTarget.ALL;
    }
    
    @Override
    public boolean canEnchantItem(@NotNull final ItemStack item) {
        return true;
    }
    
    private static class EntityDamageByEntityHandler extends EventHandler<EntityDamageByEntityEvent>
    {
        WeakReference<EntityDamageByEntityEvent> lastHandled;
        
        public EntityDamageByEntityHandler() {
            super(EntityDamageByEntityEvent.class);
            this.lastHandled = null;
            this.filterScope("entity_damage_by_entity_event_damaged_inventory");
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
            if (!Rand.testChance(SelfHealerEnchantment.properties.getSelfHealerChance())) {
                return;
            }
            final Entity entity = event.getEntity();
            if (entity instanceof final LivingEntity le) {
                le.addPotionEffects((Collection)SelfHealerEnchantment.properties.getSelfHealerEffects());
            }
        }
    }
    
    private static class AbilityDamageHandler extends EventHandler<AbilityDamageEntityEvent>
    {
        WeakReference<AbilityDamageEntityEvent> lastHandled;
        
        public AbilityDamageHandler() {
            super(AbilityDamageEntityEvent.class);
            this.lastHandled = null;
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
            if (!Rand.testChance(SelfHealerEnchantment.properties.getSelfHealerChance())) {
                return;
            }
            final Entity entity = event.getEntity();
            if (entity instanceof final LivingEntity le) {
                le.addPotionEffects((Collection)SelfHealerEnchantment.properties.getSelfHealerEffects());
            }
        }
    }
}
