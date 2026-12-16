// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments.handlers;

import org.bukkit.event.Event;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.entity.EntityDeathEvent;

public class BoosterHandler extends EventHandler<EntityDeathEvent>
{
    public BoosterHandler() {
        super(EntityDeathEvent.class);
        this.filterScope("entity_death_event_killer_main_item");
    }
    
    @Override
    public void handleEvent(final EntityDeathEvent event, final int level, final ItemStack item, final String itemScope, final ItemExtractor.Result items) {
        if (event.isCancelled()) {
            return;
        }
        event.setDroppedExp(event.getDroppedExp() * (level + 1));
    }
}
