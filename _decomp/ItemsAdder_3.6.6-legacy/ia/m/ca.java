// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.block.BlockFace;
import org.bukkit.GameMode;
import org.bukkit.block.Biome;
import org.bukkit.Chunk;
import dev.lone.itemsadder.Main;
import org.bukkit.ChatColor;
import org.bukkit.event.Event$Result;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.FluidLevelChangeEvent;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Levelled;
import org.bukkit.Material;
import org.bukkit.event.block.BlockFromToEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerBucketFillEvent;
import org.bukkit.entity.EntityType;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import org.bukkit.block.Block;
import org.bukkit.event.block.BlockPistonExtendEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.event.Event;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public class ca implements U
{
    private final G og;
    
    public ca(final Plugin plugin, final G og) {
        this.og = og;
        sf.a((Listener)this, plugin);
        og.aZ.a(new dr<Event>((Class<Event>)PlayerInteractEvent.class, (dv<Event>)this::e));
        og.aZ.a(new dr<Event>((Class<Event>)PlayerItemConsumeEvent.class, (dv<Event>)this::a));
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    private void a(final BlockPistonExtendEvent blockPistonExtendEvent) {
        for (final Block block : blockPistonExtendEvent.getBlocks()) {
            if (!bJ.e(block)) {
                continue;
            }
            if (!this.og.a(block.getChunk()).P(block)) {
                continue;
            }
            blockPistonExtendEvent.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    private void a(final EntityChangeBlockEvent entityChangeBlockEvent) {
        if (entityChangeBlockEvent.getEntityType() != EntityType.FALLING_BLOCK) {
            return;
        }
        if (!entityChangeBlockEvent.getTo().isSolid()) {
            return;
        }
        this.f(entityChangeBlockEvent.getBlock());
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    private void a(final PlayerBucketFillEvent playerBucketFillEvent) {
        final Block block = playerBucketFillEvent.getBlock();
        final String f = this.f(block);
        if (f != null) {
            final String s = G.k().bO.get(f);
            if (s != null) {
                playerBucketFillEvent.setItemStack(G.k().z(s));
                this.f(block);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    private void a(final BlockPlaceEvent blockPlaceEvent) {
        if (sf.j(blockPlaceEvent)) {
            return;
        }
        this.f(blockPlaceEvent.getBlockReplacedState().getBlock());
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    private void a(final BlockFromToEvent blockFromToEvent) {
        final Block block = blockFromToEvent.getBlock();
        final Block toBlock = blockFromToEvent.getToBlock();
        if (block.getType() != Material.WATER || !jr.aM(toBlock)) {
            return;
        }
        final di a = this.og.a(block.getChunk());
        final String z = a.Z(block);
        if (z == null) {
            return;
        }
        blockFromToEvent.setCancelled(true);
        if (!(block.getBlockData() instanceof Levelled)) {
            return;
        }
        if (((Levelled)block.getBlockData()).getLevel() == 0) {
            final Levelled levelled = (Levelled)Material.WATER.createBlockData();
            levelled.setLevel(1);
            toBlock.setBlockData((BlockData)levelled, false);
            final String aa = a.aa(block);
            final String[] split = z.split(":");
            a.c(toBlock, z);
            a.d(toBlock, aa);
            kz.kp().d(toBlock, split[0], split[1]);
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    private void a(final FluidLevelChangeEvent fluidLevelChangeEvent) {
        final Block block = fluidLevelChangeEvent.getBlock();
        if (block.getType() != Material.WATER) {
            return;
        }
        if (this.og.a(block.getChunk()).Z(block) != null) {
            if (block.getBlockData() instanceof Levelled && fluidLevelChangeEvent.getNewData() instanceof Levelled) {
                fluidLevelChangeEvent.setCancelled(true);
            }
            else if (fluidLevelChangeEvent.getNewData().getMaterial().isAir()) {
                this.f(block);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    private void a(final PlayerInteractEvent playerInteractEvent) {
        if (playerInteractEvent.getItem() != null && (playerInteractEvent.getItem().getType() == Material.GLASS_BOTTLE || playerInteractEvent.getItem().getType() == Material.POTION)) {
            if (G.k().isCustomItem(playerInteractEvent.getItem())) {
                return;
            }
            if (playerInteractEvent.getAction() == Action.RIGHT_CLICK_BLOCK) {
                final Block relative = playerInteractEvent.getClickedBlock().getRelative(playerInteractEvent.getBlockFace());
                if (relative.getType() == Material.WATER && this.og.b(relative).Z(relative) != null) {
                    playerInteractEvent.setCancelled(true);
                }
            }
        }
    }
    
    @ds
    private void a(final PlayerItemConsumeEvent playerItemConsumeEvent, final eL el, final ItemStack itemStack) {
        if (!el.uu.aJ("liquid_bucket")) {
            return;
        }
        playerItemConsumeEvent.setCancelled(true);
    }
    
    @ds
    private void e(final PlayerInteractEvent playerInteractEvent, final eL el, final ItemStack itemStack) {
        if (playerInteractEvent.useInteractedBlock() == Event$Result.DENY) {
            return;
        }
        if (rm.o(playerInteractEvent)) {
            return;
        }
        if (playerInteractEvent.getAction() != Action.RIGHT_CLICK_BLOCK || playerInteractEvent.getClickedBlock() == null) {
            return;
        }
        final Block relative = playerInteractEvent.getClickedBlock().getRelative(playerInteractEvent.getBlockFace());
        if (!jr.aM(relative)) {
            return;
        }
        if (!el.uu.aJ("liquid_bucket")) {
            return;
        }
        if (!rs.b(relative, playerInteractEvent.getPlayer())) {
            return;
        }
        playerInteractEvent.setCancelled(true);
        final bJ bj = (bJ)el.uu.aK("liquid_bucket");
        if (bj.er().getNamespacedID().equals(kz.kp().bn(relative)) && relative.getBlockData() instanceof Levelled && ((Levelled)relative.getBlockData()).getLevel() == 0) {
            kz.kp().d(relative, bj.er().getNamespace(), bj.er().getId());
            return;
        }
        if (kz.kp().s(bj.er().getNamespace(), bj.er().getId()) == null) {
            ru.dU("Fluid " + bj.er().getNamespacedID() + " is not completely registered. Please restart the server.");
            ru.n(playerInteractEvent.getPlayer(), ChatColor.RED + "Fluid " + bj.er().getNamespacedID() + " is not completely registered. Please ask an admin to restart the server.");
            return;
        }
        final di b = this.og.b(relative);
        if (b.h(relative.getChunk())) {
            final Iterator<String> iterator = b.i(relative.getChunk()).iterator();
            while (iterator.hasNext()) {
                if (!bj.er().getNamespacedID().equals(iterator.next())) {
                    ru.n(playerInteractEvent.getPlayer(), Main.Ax.dR("liquid-bucket-place-near-error"));
                    return;
                }
            }
        }
        for (final Chunk chunk : rR.c(relative.getLocation(), 1)) {
            final Iterator<String> iterator3 = this.og.a(chunk).i(chunk).iterator();
            while (iterator3.hasNext()) {
                if (!bj.er().getNamespacedID().equals(iterator3.next())) {
                    ru.n(playerInteractEvent.getPlayer(), Main.Ax.dR("liquid-bucket-place-near-error"));
                    return;
                }
            }
        }
        b.c(relative, bj.er().getNamespacedID());
        b.d(relative, kz.a(relative, Biome.PLAINS).getKey().toString());
        if (!bj.er().getNamespacedID().equals(kz.kp().bn(relative))) {
            kz.kp().d(relative, bj.er().getNamespace(), bj.er().getId());
        }
        rA.b(() -> block.setType(Material.WATER), 2L);
        if (playerInteractEvent.getPlayer().getGameMode() != GameMode.CREATIVE) {
            rm.av(playerInteractEvent.getItem());
            playerInteractEvent.getPlayer().getInventory().addItem(new ItemStack[] { new ItemStack(Material.BUCKET) });
        }
    }
    
    private String f(final Block block) {
        final di a = this.og.a(block.getChunk());
        if (!a.P(block)) {
            return null;
        }
        final String aa = a.aa(block);
        if (aa == null) {
            return null;
        }
        final String z = a.Z(block);
        final String[] split = aa.split(":");
        final String[] split2 = z.split(":");
        kz.kp().a(block.getLocation(), split[0], split[1], false);
        a.ae(block);
        this.a(block, split2);
        return z;
    }
    
    private void a(final Block block, final String[] array) {
        final BlockFace[] ut = rR.Ut;
        for (int length = ut.length, i = 0; i < length; ++i) {
            final Block relative = block.getRelative(ut[i]);
            if (relative.getType() == Material.WATER && this.og.a(relative.getChunk()).Z(relative) != null) {
                kz.kp().d(relative, array[0], array[1]);
                break;
            }
        }
    }
}
