// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments.handlers;

import org.bukkit.entity.Item;
import org.bukkit.event.Event;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.Block;
import org.bukkit.Material;
import org.bukkit.block.data.Ageable;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.EventPriority;
import ru.cwcode.tkach.customenchantments.listener.LastBlockBrokenListener;
import ru.cwcode.tkach.customenchantments.config.Properties;
import org.bukkit.event.block.BlockDropItemEvent;

public class AutoPlantingBlockBreakHandler extends EventHandler<BlockDropItemEvent>
{
    static Properties properties;
    static LastBlockBrokenListener lastBlockBrokenListener;
    
    public AutoPlantingBlockBreakHandler() {
        super(BlockDropItemEvent.class, EventPriority.HIGH);
        this.filterScope("block_drop_item_event_main_item");
    }
    
    @Override
    public void handleEvent(final BlockDropItemEvent event, final int level, final ItemStack __, final String itemScope, final ItemExtractor.Result items) {
        if (event.isCancelled()) {
            return;
        }
        final Block lastBlock = AutoPlantingBlockBreakHandler.lastBlockBrokenListener.getLastBlock();
        final BlockData blockData = lastBlock.getBlockData();
        if (blockData instanceof final Ageable ageable) {
            if (ageable.getMaximumAge() != ageable.getAge()) {
                return;
            }
        }
        event.getItems().removeIf(item -> {
            final ItemStack itemStack = item.getItemStack();
            final Material conversion = AutoPlantingBlockBreakHandler.properties.getAutoPlantingSeeds().get(itemStack.getType());
            if (conversion != null) {
                event.getBlock().setType(conversion);
                itemStack.subtract();
                return itemStack.getAmount() <= 0;
            }
            else {
                return false;
            }
        });
    }
}
