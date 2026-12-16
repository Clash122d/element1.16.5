// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments.handlers;

import java.util.HashSet;
import org.bukkit.event.Event;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.Block;
import ru.cwcode.tkach.customenchantments.Utils;
import ru.cwcode.cwutils.event.EventUtils;
import org.bukkit.block.data.Levelled;
import org.bukkit.Material;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.EventPriority;
import org.bukkit.entity.Player;
import java.util.Set;
import org.bukkit.event.player.PlayerMoveEvent;

public class LavaTravellerMoveHandler extends EventHandler<PlayerMoveEvent>
{
    static final Set<Player> HANDLING_MOVE_EVENT;
    
    public LavaTravellerMoveHandler() {
        super(PlayerMoveEvent.class, EventPriority.HIGHEST);
        this.filterScope("player_move_event_boots");
    }
    
    @Override
    public void handleEvent(final PlayerMoveEvent event, final int level, final ItemStack boots, final String itemScope, final ItemExtractor.Result items) {
        if (event.isCancelled()) {
            return;
        }
        if (event.getFrom().toVector().equals((Object)event.getTo().toVector())) {
            return;
        }
        if (event.getPlayer().isInLava()) {
            return;
        }
        try {
            LavaTravellerMoveHandler.HANDLING_MOVE_EVENT.add(event.getPlayer());
            int replacedBlocks = 0;
            for (int i = -1; i <= 1; ++i) {
                for (int j = -1; j <= 1; ++j) {
                    final Block relative = event.getTo().getBlock().getRelative(i, -1, j);
                    if (relative.getType() == Material.LAVA) {
                        final BlockData blockData = relative.getBlockData();
                        if (blockData instanceof final Levelled levelled) {
                            if (EventUtils.canBreak(event.getPlayer(), relative.getLocation())) {
                                relative.setType((0 == levelled.getLevel()) ? Material.OBSIDIAN : Material.COBBLESTONE);
                                ++replacedBlocks;
                            }
                        }
                    }
                }
            }
            Utils.subtractDurability(boots, replacedBlocks, 0.0);
        }
        finally {
            LavaTravellerMoveHandler.HANDLING_MOVE_EVENT.remove(event.getPlayer());
        }
    }
    
    static {
        HANDLING_MOVE_EVENT = new HashSet<Player>();
    }
}
