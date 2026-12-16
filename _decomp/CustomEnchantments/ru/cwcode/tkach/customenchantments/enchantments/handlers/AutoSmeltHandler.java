// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments.handlers;

import org.bukkit.event.Event;
import org.bukkit.entity.Item;
import java.util.List;
import java.util.Collection;
import org.bukkit.block.Container;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.customenchantments.service.AutoSmeltService;
import org.bukkit.event.block.BlockDropItemEvent;

public class AutoSmeltHandler extends EventHandler<BlockDropItemEvent>
{
    private static AutoSmeltService autoSmeltService;
    
    public AutoSmeltHandler() {
        super(BlockDropItemEvent.class);
        this.filterScope("block_drop_item_event_main_item");
    }
    
    @Override
    public void handleEvent(final BlockDropItemEvent event, final int level, final ItemStack tool, final String itemScope, final ItemExtractor.Result items) {
        if (event.isCancelled()) {
            return;
        }
        if (event.getBlockState() instanceof Container) {
            return;
        }
        final List<Item> smelted = event.getItems().stream().peek(x -> {
            final ItemStack itemStack = x.getItemStack();
            final ItemStack smeltedItem = AutoSmeltHandler.autoSmeltService.smelt(itemStack);
            if (itemStack != smeltedItem) {
                x.setItemStack(smeltedItem);
            }
            return;
        }).toList();
        event.getItems().clear();
        event.getItems().addAll(smelted);
    }
}
