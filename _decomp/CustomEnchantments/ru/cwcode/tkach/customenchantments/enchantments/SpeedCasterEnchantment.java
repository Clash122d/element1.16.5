// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments;

import org.bukkit.event.Event;
import ru.cwcode.cwutils.numbers.Rand;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.event.EventPriority;
import java.lang.ref.WeakReference;
import com.projectkorra.projectkorra.event.PlayerCooldownChangeEvent;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.bukkit.enchantments.EnchantmentTarget;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.EventHandler;
import ru.cwcode.tkach.customenchantments.config.Properties;

public class SpeedCasterEnchantment extends CustomEnchantment
{
    private static Properties properties;
    
    public SpeedCasterEnchantment() {
        super("speed_caster");
        this.registerEventHandler(new AbilityCooldownHandler());
    }
    
    @NotNull
    public EnchantmentTarget getItemTarget() {
        return EnchantmentTarget.ALL;
    }
    
    @Override
    public boolean canEnchantItem(@NotNull final ItemStack item) {
        return true;
    }
    
    private static class AbilityCooldownHandler extends EventHandler<PlayerCooldownChangeEvent>
    {
        WeakReference<PlayerCooldownChangeEvent> lastHandled;
        
        public AbilityCooldownHandler() {
            super(PlayerCooldownChangeEvent.class, EventPriority.HIGH);
            this.lastHandled = null;
            this.filterScope("player_cooldown_change_event_caster_inventory");
        }
        
        @Override
        public void handleEvent(final PlayerCooldownChangeEvent event, final int level, final ItemStack item, final String itemScope, final ItemExtractor.Result items) {
            if (event.isCancelled()) {
                return;
            }
            if (this.lastHandled != null && this.lastHandled.get() == event) {
                return;
            }
            this.lastHandled = new WeakReference<PlayerCooldownChangeEvent>(event);
            if (event.getResult() != PlayerCooldownChangeEvent.Result.ADDED) {
                return;
            }
            if (!Rand.testChance(SpeedCasterEnchantment.properties.getSpeedCasterChance())) {
                return;
            }
            event.setCancelled(true);
        }
    }
}
