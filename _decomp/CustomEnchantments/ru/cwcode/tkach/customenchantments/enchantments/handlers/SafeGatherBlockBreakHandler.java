// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments.handlers;

import org.bukkit.event.Event;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Ageable;
import ru.cwcode.cwutils.numbers.Rand;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.EventPriority;
import ru.cwcode.tkach.customenchantments.config.Properties;
import org.bukkit.event.block.BlockBreakEvent;

public class SafeGatherBlockBreakHandler extends EventHandler<BlockBreakEvent>
{
    private static Properties properties;
    
    public SafeGatherBlockBreakHandler() {
        super(BlockBreakEvent.class, EventPriority.HIGHEST);
        this.filterScope("block_break_event_main_item");
    }
    
    @Override
    public void handleEvent(final BlockBreakEvent event, final int level, final ItemStack item, final String itemScope, final ItemExtractor.Result items) {
        if (event.isCancelled()) {
            return;
        }
        if (!Rand.testChance(SafeGatherBlockBreakHandler.properties.getAutoPlantingChancePerLevel() * level)) {
            return;
        }
        final BlockData blockData = event.getBlock().getBlockData();
        if (blockData instanceof final Ageable ageable) {
            if (ageable.getMaximumAge() != ageable.getAge()) {
                event.setCancelled(true);
            }
        }
    }
}
