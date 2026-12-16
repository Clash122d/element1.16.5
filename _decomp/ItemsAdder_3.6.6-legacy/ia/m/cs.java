// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.block.BlockState;
import org.bukkit.TreeType;
import org.bukkit.event.world.StructureGrowEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import org.bukkit.GameMode;
import org.bukkit.block.Block;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public final class cS implements U
{
    public void register(final Plugin plugin) {
        sf.a((Listener)this, plugin);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    protected void d(final BlockBreakEvent blockBreakEvent) {
        if (sf.g(blockBreakEvent)) {
            return;
        }
        if (f(blockBreakEvent.getBlock().getType())) {
            final Iterator iterator = blockBreakEvent.getBlock().getDrops(blockBreakEvent.getPlayer().getItemInHand()).iterator();
            while (iterator.hasNext()) {
                rR.a(blockBreakEvent.getBlock().getLocation(), (ItemStack)iterator.next());
            }
            blockBreakEvent.setCancelled(true);
            kY.ku().a(blockBreakEvent.getBlock(), Material.AIR, true);
        }
        else if (blockBreakEvent.getBlock().getType() == Material.PISTON && G.k().by.r(blockBreakEvent.getBlock())) {
            for (final Block block : rR.b(blockBreakEvent.getBlock(), false, true)) {
                if (block.getType() == Material.PISTON_HEAD) {
                    if (blockBreakEvent.getPlayer().getGameMode() == GameMode.CREATIVE) {
                        blockBreakEvent.setCancelled(true);
                        blockBreakEvent.getBlock().setType(Material.AIR, false);
                    }
                    block.setType(Material.AIR, false);
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    protected void a(final StructureGrowEvent structureGrowEvent) {
        if (structureGrowEvent.getSpecies().compareTo((Enum)TreeType.BROWN_MUSHROOM) != 0 && structureGrowEvent.getSpecies().compareTo((Enum)TreeType.RED_MUSHROOM) != 0) {
            return;
        }
        structureGrowEvent.setCancelled(true);
        for (final BlockState blockState : structureGrowEvent.getBlocks()) {
            if (!ra.L(blockState.getType())) {
                blockState.getLocation().getBlock().setType(blockState.getType());
            }
            G.k().by.a(blockState.getBlock(), true, true, true);
        }
    }
    
    public static boolean f(final Material material) {
        return material == Material.BROWN_MUSHROOM_BLOCK || material == Material.RED_MUSHROOM_BLOCK || material == Material.MUSHROOM_STEM;
    }
}
