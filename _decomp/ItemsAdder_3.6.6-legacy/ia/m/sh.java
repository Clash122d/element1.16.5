// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.block.BlockState;
import org.bukkit.block.Block;
import org.bukkit.event.block.BlockPlaceEvent;

public class sh extends BlockPlaceEvent
{
    public sh(final Block block, final BlockState blockState, final Block block2, final ItemStack itemStack, final Player player, final boolean b) {
        super(block, blockState, block2, itemStack, player, b);
    }
}
