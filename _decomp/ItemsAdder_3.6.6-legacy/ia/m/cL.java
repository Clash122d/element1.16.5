// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Iterator;
import org.bukkit.event.block.BlockPistonExtendEvent;
import org.bukkit.event.entity.EntityDamageEvent$DamageCause;
import org.bukkit.event.entity.EntityDamageByBlockEvent;
import org.bukkit.event.block.Action;
import org.bukkit.event.Event$Result;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Location;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Levelled;
import org.bukkit.Material;
import org.bukkit.event.block.BlockFromToEvent;
import org.bukkit.GameMode;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public class cl implements U
{
    final Plugin oB;
    final G oC;
    
    public cl(final Plugin ob, final G oc) {
        this.oB = ob;
        this.oC = oc;
        sf.a((Listener)this, ob);
        if (iY.FW) {
            try {
                sf.a((Listener)new cm(), ob);
            }
            catch (final Throwable t) {
                ru.b("Failed to register Paper event listener for tripwires.", t);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    private void a(final BlockPlaceEvent blockPlaceEvent) {
        if (sf.j(blockPlaceEvent)) {
            return;
        }
        if (!this.oC.f(blockPlaceEvent.getItemInHand())) {
            return;
        }
        final eZ ez = (eZ)this.oC.c(blockPlaceEvent.getItemInHand());
        ez.aB(blockPlaceEvent.getBlockPlaced());
        this.oC.b(blockPlaceEvent.getBlockPlaced()).b(blockPlaceEvent.getBlockPlaced(), ez.getNamespacedID());
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    private void a(final BlockBreakEvent blockBreakEvent) {
        if (sf.g(blockBreakEvent)) {
            return;
        }
        final Block block = blockBreakEvent.getBlock();
        if (!this.a(block, blockBreakEvent)) {
            this.a(block.getRelative(BlockFace.UP), blockBreakEvent);
        }
    }
    
    private boolean a(final Block block, final BlockBreakEvent blockBreakEvent) {
        if (!eZ.aC(block)) {
            return false;
        }
        final di b = this.oC.b(block);
        final String y = b.Y(block);
        if (y == null) {
            return false;
        }
        blockBreakEvent.setDropItems(false);
        final eZ ez = this.oC.a(eZ.class, y);
        if (ez != null) {
            if (blockBreakEvent.getPlayer().getGameMode() != GameMode.CREATIVE) {
                if (ra.bv(block)) {
                    ez.b(blockBreakEvent.getPlayer().getItemInHand(), block.getLocation());
                }
                else {
                    rR.a(block.getLocation(), ez.clone().clone());
                }
            }
        }
        else {
            ru.dV(blockBreakEvent.getPlayer().getName() + " mined unknown crop " + y + " " + rR.M(block.getLocation()));
        }
        b.ae(block);
        return true;
    }
    
    @EventHandler(ignoreCancelled = true)
    private void a(final BlockFromToEvent blockFromToEvent) {
        if (blockFromToEvent.getBlock().getType() != Material.WATER) {
            return;
        }
        final Location location = blockFromToEvent.getToBlock().getLocation();
        final Block toBlock = blockFromToEvent.getToBlock();
        if (eZ.aC(toBlock)) {
            final di b = this.oC.b(toBlock);
            final String y = b.Y(toBlock);
            if (y == null) {
                return;
            }
            blockFromToEvent.setCancelled(true);
            final eZ ez = this.oC.a(eZ.class, y);
            if (ez != null) {
                if (ra.bv(toBlock)) {
                    ez.y(toBlock.getLocation());
                }
                else {
                    final ItemStack clone = ez.clone();
                    clone.setAmount(1);
                    rR.a(location, clone);
                }
            }
            else {
                ru.dV("Someone mined unknown crop " + y + " " + rR.M(toBlock.getLocation()));
            }
            blockFromToEvent.getToBlock().setType(Material.WATER);
            final Levelled blockData = (Levelled)blockFromToEvent.getToBlock().getBlockData();
            blockData.setLevel(1);
            blockFromToEvent.getToBlock().setBlockData((BlockData)blockData);
            b.ae(toBlock);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    private void a(final PlayerInteractEvent playerInteractEvent) {
        if (playerInteractEvent.useInteractedBlock() == Event$Result.DENY) {
            return;
        }
        final Block clickedBlock = playerInteractEvent.getClickedBlock();
        if (playerInteractEvent.getAction() == Action.PHYSICAL && clickedBlock != null && clickedBlock.getType() == Material.FARMLAND) {
            final Block relative = clickedBlock.getRelative(BlockFace.UP);
            if (eZ.aC(relative)) {
                final di b = this.oC.b(relative);
                final String y = b.Y(relative);
                if (y == null) {
                    return;
                }
                playerInteractEvent.setCancelled(true);
                final eZ ez = (eZ)this.oC.n(y);
                if (ez != null) {
                    if (!ra.bv(relative)) {
                        final ItemStack clone = ez.clone();
                        clone.setAmount(1);
                        rR.a(relative.getLocation(), clone);
                    }
                    else {
                        ez.y(relative.getLocation());
                    }
                }
                else {
                    ru.dV("Someone mined unknown crop '" + y + "' " + rR.M(relative.getLocation()));
                }
                b.a(relative, true, true);
                clickedBlock.setType(Material.DIRT);
            }
            return;
        }
        if (playerInteractEvent.getAction() == Action.RIGHT_CLICK_BLOCK) {
            if (clickedBlock == null) {
                return;
            }
            if (clickedBlock.getType() == Material.SWEET_BERRY_BUSH) {
                if (!ra.bv(clickedBlock)) {
                    if (playerInteractEvent.getItem() == null || playerInteractEvent.getItem().getType() != Material.BONE_MEAL) {
                        if (G.c(clickedBlock)) {
                            playerInteractEvent.setCancelled(true);
                        }
                    }
                }
                else {
                    final String y2 = this.oC.b(clickedBlock).Y(clickedBlock);
                    if (y2 == null) {
                        return;
                    }
                    playerInteractEvent.setCancelled(true);
                    ra.setAge(clickedBlock, 1);
                    final eZ ez2 = (eZ)this.oC.n(y2);
                    if (ez2 != null) {
                        ez2.y(clickedBlock.getLocation());
                    }
                    else {
                        ru.dV(playerInteractEvent.getPlayer().getName() + " mined unknown crop " + y2 + " " + rR.M(clickedBlock.getLocation()));
                    }
                }
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    private void a(final EntityDamageByBlockEvent entityDamageByBlockEvent) {
        if (entityDamageByBlockEvent.getCause() != EntityDamageEvent$DamageCause.CONTACT) {
            return;
        }
        if (entityDamageByBlockEvent.getDamager() == null) {
            return;
        }
        if (this.oC.b(entityDamageByBlockEvent.getDamager()).Y(entityDamageByBlockEvent.getDamager()) != null) {
            entityDamageByBlockEvent.setCancelled(true);
            entityDamageByBlockEvent.setDamage(0.0);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    private void a(final BlockPistonExtendEvent blockPistonExtendEvent) {
        for (Block block : blockPistonExtendEvent.getBlocks()) {
            if (eZ.aC(block)) {
                final di b = this.oC.b(block);
                final String y = b.Y(block);
                if (y == null) {
                    return;
                }
                final eZ ez = (eZ)this.oC.n(y);
                if (ez != null) {
                    if (!ra.bv(block)) {
                        final ItemStack clone = ez.clone();
                        clone.setAmount(1);
                        rR.a(block.getLocation(), clone);
                    }
                    else {
                        ez.y(block.getLocation());
                    }
                }
                else {
                    ru.dV("A piston has broken an unknown crop '" + y + "' " + rR.M(block.getLocation()));
                }
                b.a(block, true, true);
            }
        }
    }
}
