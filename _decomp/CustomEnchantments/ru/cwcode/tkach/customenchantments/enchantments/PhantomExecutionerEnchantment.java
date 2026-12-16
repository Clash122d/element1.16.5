// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments;

import org.bukkit.event.Event;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Phantom;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.event.EventPriority;
import java.lang.ref.WeakReference;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.bukkit.enchantments.EnchantmentTarget;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.EventHandler;
import ru.cwcode.tkach.customenchantments.config.Properties;

public class PhantomExecutionerEnchantment extends CustomEnchantment
{
    private static Properties properties;
    
    public PhantomExecutionerEnchantment() {
        super("phantom_executioner");
        this.registerEventHandler(new EntityDamageHandler());
    }
    
    @NotNull
    public EnchantmentTarget getItemTarget() {
        return EnchantmentTarget.ALL;
    }
    
    @Override
    public boolean canEnchantItem(@NotNull final ItemStack item) {
        return true;
    }
    
    private static class EntityDamageHandler extends EventHandler<EntityDamageByEntityEvent>
    {
        WeakReference<EntityDamageByEntityEvent> lastHandled;
        
        public EntityDamageHandler() {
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
            final Entity entity = event.getEntity();
            if (entity instanceof final Phantom phantom) {
                phantom.damage(100.0, event.getEntity());
                event.setCancelled(true);
            }
        }
    }
}
