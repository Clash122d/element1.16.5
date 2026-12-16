// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments.handlers;

import org.bukkit.event.Event;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.EventPriority;
import ru.cwcode.tkach.customenchantments.config.Properties;
import com.projectkorra.projectkorra.event.PlayerCooldownChangeEvent;

public class FastCastingAbilityCooldownHandler extends EventHandler<PlayerCooldownChangeEvent>
{
    private static Properties properties;
    
    public FastCastingAbilityCooldownHandler() {
        super(PlayerCooldownChangeEvent.class, EventPriority.HIGH);
        this.filterScope("player_cooldown_change_event_armor");
    }
    
    @Override
    public void handleEvent(final PlayerCooldownChangeEvent event, final int level, final ItemStack item, final String itemScope, final ItemExtractor.Result items) {
        if (event.isCancelled()) {
            return;
        }
        if (event.getResult() == PlayerCooldownChangeEvent.Result.REMOVED) {
            return;
        }
        event.setCooldown((long)(event.getCooldown() - event.getCooldown() * (level * FastCastingAbilityCooldownHandler.properties.getFastCastingReloadModifierPerLevel())));
    }
}
