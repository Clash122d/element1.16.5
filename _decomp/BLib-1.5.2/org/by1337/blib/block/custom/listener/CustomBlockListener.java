// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.block.custom.listener;

import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.Particle;
import org.by1337.blib.nbt.impl.CompoundTag;
import org.bukkit.Location;
import java.util.List;
import org.bukkit.block.PistonMoveReaction;
import org.bukkit.block.Block;
import java.util.ArrayList;
import org.bukkit.event.block.BlockPistonExtendEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import java.util.Iterator;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.by1337.blib.block.custom.CustomBlock;
import org.by1337.blib.block.custom.registry.BlockRegistry;
import org.bukkit.event.player.PlayerInteractEvent;
import org.by1337.blib.block.custom.data.CustomBlockData;
import org.by1337.blib.block.custom.registry.WorldRegistry;
import org.bukkit.event.Listener;

public class CustomBlockListener implements Listener
{
    private final WorldRegistry<CustomBlockData> worldRegistry;
    
    public CustomBlockListener(final WorldRegistry<CustomBlockData> worldRegistry) {
        this.worldRegistry = worldRegistry;
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onInteract(final PlayerInteractEvent event) {
        if (event.getClickedBlock() == null) {
            return;
        }
        final CustomBlockData data = this.worldRegistry.get(event.getClickedBlock().getLocation());
        if (data == null) {
            return;
        }
        final CustomBlock block = BlockRegistry.get().getCustomBlock(data.getId());
        block.onClick(event, data);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onBreak(final BlockBreakEvent event) {
        final CustomBlockData data = this.worldRegistry.get(event.getBlock().getLocation());
        if (data == null) {
            return;
        }
        final CustomBlock block = BlockRegistry.get().getCustomBlock(data.getId());
        block.onBreak(event, data);
        if (event.isCancelled()) {
            return;
        }
        block.remove(data);
        this.worldRegistry.remove(event.getBlock().getLocation());
        event.setCancelled(true);
        event.getBlock().setType(Material.AIR);
        for (final ItemStack itemStack : block.getDrop(data)) {
            if (itemStack != null) {
                if (itemStack.getType().isAir()) {
                    continue;
                }
                event.getBlock().getWorld().dropItemNaturally(event.getBlock().getLocation(), itemStack);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onPlace(final BlockPlaceEvent event) {
        final ItemStack item = event.getItemInHand();
        for (final CustomBlock value : BlockRegistry.get().getAll()) {
            if (value.isIt(item)) {
                final CustomBlock.OperationStatus<CustomBlockData> status = value.onPlace(event);
                if (status.getStatus().isCanceled()) {
                    event.setCancelled(true);
                    return;
                }
                this.worldRegistry.add(event.getBlockPlaced().getLocation(), status.getResult());
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPistonMove(final BlockPistonExtendEvent event) {
        if (event.isCancelled()) {
            return;
        }
        final List<CustomBlockData> customBlocks = new ArrayList<CustomBlockData>();
        for (final Block bukkitBlock : event.getBlocks()) {
            final CustomBlockData data = this.worldRegistry.get(bukkitBlock.getLocation());
            if (data == null) {
                continue;
            }
            customBlocks.add(data);
            final CustomBlock customBlock = BlockRegistry.get().getCustomBlock(data.getId());
            if (customBlock.getPistonMoveReaction() == PistonMoveReaction.BLOCK || customBlock.getPistonMoveReaction() == PistonMoveReaction.IGNORE) {
                event.setCancelled(true);
                return;
            }
        }
        for (int i = customBlocks.size() - 1; i >= 0; --i) {
            final CustomBlockData data2 = customBlocks.get(i);
            final CustomBlock customBlock2 = BlockRegistry.get().getCustomBlock(data2.getId());
            final Block block = event.getBlock().getWorld().getBlockAt(data2.getBlockX(), data2.getBlockY(), data2.getBlockZ());
            if (customBlock2.getPistonMoveReaction() == PistonMoveReaction.BREAK || block.getPistonMoveReaction() == PistonMoveReaction.BREAK) {
                this.doRemove(data2, block, customBlock2);
                return;
            }
            final Location location = block.getLocation();
            this.worldRegistry.remove(location);
            location.add(event.getDirection().getDirection());
            final CustomBlockData old = this.worldRegistry.remove(location);
            if (old != null) {
                this.doRemove(old, location.getBlock(), BlockRegistry.get().getCustomBlock(old.getId()));
            }
            customBlock2.onMove(event, location);
            if (event.isCancelled()) {
                BlockRegistry.getPlugin(customBlock2.getClass()).getLogger().severe("At this moment it is forbidden to cancel the event!");
                event.setCancelled(false);
            }
            final CompoundTag compoundTag = data2.getData().getAsCompoundTag("info");
            compoundTag.putInt("x", location.getBlockX());
            compoundTag.putInt("y", location.getBlockY());
            compoundTag.putInt("z", location.getBlockZ());
            this.worldRegistry.add(location, data2);
        }
    }
    
    private void doRemove(final CustomBlockData data, final Block block, final CustomBlock customBlock) {
        customBlock.remove(data);
        this.worldRegistry.remove(data.getWorld(), data.getBlockX(), data.getBlockY(), data.getBlockZ());
        block.getWorld().spawnParticle(Particle.BLOCK_CRACK, block.getLocation().add(0.5, 0.0, 0.5), 30, (Object)block.getBlockData());
        block.setType(Material.AIR);
        for (final ItemStack itemStack : customBlock.getDrop(data)) {
            if (itemStack != null) {
                if (itemStack.getType().isAir()) {
                    continue;
                }
                block.getWorld().dropItemNaturally(block.getLocation(), itemStack);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onExplode(final EntityExplodeEvent event) {
        this.explode(event.blockList());
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onExplode(final BlockExplodeEvent event) {
        this.explode(event.blockList());
    }
    
    private void explode(final List<Block> blockList) {
        blockList.removeIf(block -> {
            final CustomBlockData data = this.worldRegistry.get(block.getLocation());
            if (data == null) {
                return false;
            }
            else {
                final CustomBlock customBlock = BlockRegistry.get().getCustomBlock(data.getId());
                if (customBlock.explode(data).isAllowed()) {
                    customBlock.remove(data);
                    this.worldRegistry.remove(block.getLocation());
                    customBlock.getDrop(data).iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final ItemStack itemStack = iterator.next();
                        if (itemStack != null) {
                            if (itemStack.getType().isAir()) {
                                continue;
                            }
                            else {
                                block.getWorld().dropItemNaturally(block.getLocation(), itemStack);
                            }
                        }
                    }
                    block.getWorld().spawnParticle(Particle.BLOCK_CRACK, block.getLocation().add(0.5, 0.0, 0.5), 30, (Object)block.getBlockData());
                    block.setType(Material.AIR);
                }
                return true;
            }
        });
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onChange(final EntityChangeBlockEvent event) {
        final Block block = event.getBlock();
        final CustomBlockData data = this.worldRegistry.get(block.getLocation());
        if (data == null) {
            return;
        }
        final CustomBlock customBlock = BlockRegistry.get().getCustomBlock(data.getId());
        customBlock.onChange(event, data);
        if (!event.isCancelled()) {
            customBlock.remove(data);
            event.setCancelled(true);
            this.worldRegistry.remove(block.getLocation());
            for (final ItemStack itemStack : customBlock.getDrop(data)) {
                if (itemStack != null) {
                    if (itemStack.getType().isAir()) {
                        continue;
                    }
                    block.getWorld().dropItemNaturally(block.getLocation(), itemStack);
                }
            }
            block.getWorld().spawnParticle(Particle.BLOCK_CRACK, block.getLocation().add(0.5, 0.0, 0.5), 30, (Object)block.getBlockData());
            block.setType(Material.AIR);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void pluginUnload(final PluginDisableEvent event) {
        BlockRegistry.get().unregisterAll(event.getPlugin());
    }
}
