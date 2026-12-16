// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments.handlers;

import org.bukkit.event.Event;
import org.bukkit.Material;
import org.bukkit.entity.Item;
import java.util.List;
import org.bukkit.persistence.PersistentDataType;
import ru.cwcode.tkach.customenchantments.Tags;
import java.util.ArrayList;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.BlockDropItemEvent;

public class BlockDropItemEventFilterHandler extends EventHandler<BlockDropItemEvent>
{
    public BlockDropItemEventFilterHandler() {
        super(BlockDropItemEvent.class, EventPriority.LOW);
        this.filterScope("block_drop_item_event_main_item");
    }
    
    @Override
    public void handleEvent(final BlockDropItemEvent event, final int level, final ItemStack item, final String itemScope, final ItemExtractor.Result __) {
        final List<Item> items = event.getItems();
        if (items.isEmpty()) {
            return;
        }
        final ArrayList<Material> filterItems = (ArrayList<Material>)item.getPersistentDataContainer().get(Tags.FILTER_ITEMS, (PersistentDataType)Tags.FILTER_ITEMS_TYPE);
        if (filterItems == null) {
            return;
        }
        items.removeIf(x -> filterItems.contains(x.getItemStack().getType()));
    }
}
