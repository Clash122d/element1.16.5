// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments.handlers;

import org.bukkit.event.Event;
import net.kyori.adventure.audience.Audience;
import ru.cwcode.tkach.locale.Placeholder;
import ru.cwcode.cwutils.items.ItemStackUtils;
import ru.cwcode.cwutils.numbers.Rand;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.EventPriority;
import ru.cwcode.tkach.customenchantments.config.Properties;
import ru.cwcode.tkach.customenchantments.config.Messages;
import org.bukkit.event.entity.PlayerDeathEvent;

public class RestoreArmorHandler extends EventHandler<PlayerDeathEvent>
{
    private static Messages messages;
    private static Properties properties;
    
    public RestoreArmorHandler() {
        super(PlayerDeathEvent.class, EventPriority.LOW);
        this.filterScope("player_death_event_armor");
    }
    
    @Override
    public void handleEvent(final PlayerDeathEvent event, final int level, final ItemStack item, final String itemScope, final ItemExtractor.Result items) {
        if (event.isCancelled()) {
            return;
        }
        if (Rand.testChance(RestoreArmorHandler.properties.getSaveArmorChance()) && event.getDrops().remove(item)) {
            event.getItemsToKeep().add(item);
            RestoreArmorHandler.messages.cashbackNotify.send((Audience)event.getEntity(), Placeholder.add("item", ItemStackUtils.getDisplayNameWithoutBrackets(item)));
        }
    }
}
