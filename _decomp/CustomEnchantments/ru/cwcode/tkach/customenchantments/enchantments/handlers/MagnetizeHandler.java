// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments.handlers;

import org.bukkit.entity.Item;
import org.bukkit.event.Event;
import org.bukkit.entity.Entity;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.BlockDropItemEvent;

public class MagnetizeHandler extends EventHandler<BlockDropItemEvent>
{
    public MagnetizeHandler() {
        super(BlockDropItemEvent.class, EventPriority.HIGHEST);
        this.filterScope("block_drop_item_event_main_item");
    }
    
    @Override
    public void handleEvent(final BlockDropItemEvent event, final int level, final ItemStack __, final String itemScope, final ItemExtractor.Result result) {
        if (event.isCancelled()) {
            return;
        }
        event.getItems().forEach(item -> item.teleport((Entity)event.getPlayer()));
    }
}
