// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments.handlers;

import org.bukkit.event.Event;
import org.bukkit.inventory.meta.ItemMeta;
import net.kyori.adventure.audience.Audience;
import org.bukkit.inventory.meta.Damageable;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.EventPriority;
import ru.cwcode.tkach.customenchantments.config.Messages;
import org.bukkit.event.block.BlockBreakEvent;

public class ToolSaveBlockBreakHandler extends EventHandler<BlockBreakEvent>
{
    private static Messages messages;
    
    public ToolSaveBlockBreakHandler() {
        super(BlockBreakEvent.class, EventPriority.HIGH);
        this.filterScope("block_break_event_main_item");
    }
    
    @Override
    public void handleEvent(final BlockBreakEvent event, final int level, final ItemStack tool, final String itemScope, final ItemExtractor.Result items) {
        if (event.isCancelled()) {
            return;
        }
        final ItemMeta itemMeta = tool.getItemMeta();
        if (itemMeta instanceof final Damageable damageable) {
            if (damageable.getDamage() + 25 > tool.getType().getMaxDurability()) {
                event.setCancelled(true);
                ToolSaveBlockBreakHandler.messages.toolSaveNotify.send((Audience)event.getPlayer());
            }
        }
    }
}
