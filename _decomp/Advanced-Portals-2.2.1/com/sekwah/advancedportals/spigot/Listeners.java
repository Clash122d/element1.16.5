// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.spigot;

import org.bukkit.block.BlockState;
import org.bukkit.block.EndGateway;
import org.bukkit.Material;
import com.sekwah.advancedportals.spigot.connector.container.SpigotWorldContainer;
import org.bukkit.event.world.ChunkLoadEvent;
import java.util.List;
import org.bukkit.block.Block;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockFromToEvent;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.block.BlockPhysicsEvent;
import com.sekwah.advancedportals.core.serializeddata.BlockLocation;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityCombustEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerPortalEvent;
import com.sekwah.advancedportals.core.connector.containers.EntityContainer;
import com.sekwah.advancedportals.spigot.connector.container.SpigotEntityContainer;
import org.bukkit.event.entity.EntityPortalEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.Location;
import com.sekwah.advancedportals.spigot.utils.ContainerHelpers;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventHandler;
import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;
import com.sekwah.advancedportals.spigot.connector.container.SpigotPlayerContainer;
import org.bukkit.event.player.PlayerJoinEvent;
import com.sekwah.advancedportals.core.repository.ConfigRepository;
import com.sekwah.advancedportals.core.services.PortalServices;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.CoreListeners;
import org.bukkit.event.Listener;

public class Listeners implements Listener
{
    @Inject
    private CoreListeners coreListeners;
    @Inject
    private PortalServices portalServices;
    @Inject
    private ConfigRepository configRepository;
    
    @EventHandler
    public void onJoinEvent(final PlayerJoinEvent event) {
        this.coreListeners.playerJoin(new SpigotPlayerContainer(event.getPlayer()));
    }
    
    @EventHandler
    public void onPlayerQuitEvent(final PlayerQuitEvent event) {
        this.coreListeners.playerLeave(new SpigotPlayerContainer(event.getPlayer()));
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onMoveEvent(final PlayerMoveEvent event) {
        final Location to = event.getTo();
        this.coreListeners.playerMove(new SpigotPlayerContainer(event.getPlayer()), ContainerHelpers.toPlayerLocation(to));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onEntityPortalEvent(final EntityPortalEvent event) {
        if (!this.coreListeners.entityPortalEvent(new SpigotEntityContainer(event.getEntity()))) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPortalEvent(final PlayerPortalEvent event) {
        if (!this.coreListeners.playerPortalEvent(new SpigotPlayerContainer(event.getPlayer()), ContainerHelpers.toPlayerLocation(event.getFrom()))) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onDamEvent(final EntityDamageEvent event) {
        if (event.getEntity() instanceof Player && (event.getCause() == EntityDamageEvent.DamageCause.LAVA || event.getCause() == EntityDamageEvent.DamageCause.FIRE || event.getCause() == EntityDamageEvent.DamageCause.FIRE_TICK) && this.coreListeners.preventEntityCombust(new SpigotEntityContainer(event.getEntity()))) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onCombustEntityEvent(final EntityCombustEvent event) {
        if (this.coreListeners.preventEntityCombust(new SpigotEntityContainer(event.getEntity()))) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH)
    public void onBlockPlace(final BlockPlaceEvent event) {
        if (!event.isCancelled()) {
            final Location blockloc = event.getBlock().getLocation();
            if (!this.coreListeners.blockPlace(new SpigotPlayerContainer(event.getPlayer()), new BlockLocation(blockloc.getWorld().getName(), blockloc.getBlockX(), blockloc.getBlockY(), blockloc.getBlockZ()), event.getBlockPlaced().getType().toString(), event.getItemInHand().getType().toString(), event.getItemInHand().getItemMeta().getDisplayName())) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH)
    public void onPhysicsEvent(final BlockPhysicsEvent event) {
        if (!this.coreListeners.physicsEvent(ContainerHelpers.toBlockLocation(event.getBlock().getLocation()), event.getBlock().getType().toString())) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler
    public void onWorldChangeEvent(final PlayerChangedWorldEvent event) {
        this.coreListeners.worldChange(new SpigotPlayerContainer(event.getPlayer()));
    }
    
    @EventHandler
    public void onItemInteract(final PlayerInteractEvent event) {
        if (!event.isCancelled() && (event.getAction() == Action.LEFT_CLICK_BLOCK || event.getAction() == Action.RIGHT_CLICK_BLOCK) && event.getItem() != null) {
            if (event.getClickedBlock() == null) {
                return;
            }
            if (event.getItem().getItemMeta() == null) {
                return;
            }
            final Location blockloc = event.getClickedBlock().getLocation();
            if (blockloc.getWorld() == null) {
                return;
            }
            final boolean allowEvent = this.coreListeners.playerInteractWithBlock(new SpigotPlayerContainer(event.getPlayer()), event.getClickedBlock().getType().toString(), event.getMaterial().toString(), event.getItem().getItemMeta().getDisplayName(), new BlockLocation(blockloc.getWorld().getName(), blockloc.getBlockX(), blockloc.getBlockY(), blockloc.getBlockZ()), event.getAction() == Action.LEFT_CLICK_BLOCK);
            event.setCancelled(!allowEvent);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void spawnMobEvent(final CreatureSpawnEvent event) {
        if (event.getSpawnReason() == CreatureSpawnEvent.SpawnReason.NETHER_PORTAL && this.portalServices.inPortalRegionProtected(ContainerHelpers.toPlayerLocation(event.getLocation()))) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH)
    public void onBlockFromTo(final BlockFromToEvent event) {
        if (!this.configRepository.getStopWaterFlow()) {
            return;
        }
        if (!this.coreListeners.blockPlace(null, ContainerHelpers.toBlockLocation(event.getBlock().getLocation()), event.getBlock().getType().toString(), null, null) || !this.coreListeners.blockPlace(null, ContainerHelpers.toBlockLocation(event.getToBlock().getLocation()), event.getBlock().getType().toString(), null, null)) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH)
    public void onBlockBreak(final BlockBreakEvent event) {
        final ItemStack itemInHand = event.getPlayer().getItemInHand();
        if (!this.coreListeners.blockBreak(new SpigotPlayerContainer(event.getPlayer()), ContainerHelpers.toBlockLocation(event.getBlock().getLocation()), event.getBlock().getType().toString(), (itemInHand == null) ? null : itemInHand.getType().toString(), (itemInHand == null || itemInHand.getItemMeta() == null) ? null : itemInHand.getItemMeta().getDisplayName())) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH)
    public void onExplosion(final EntityExplodeEvent event) {
        if (!this.configRepository.getPortalProtection()) {
            return;
        }
        final List<Block> blockList = event.blockList();
        for (int i = 0; i < blockList.size(); ++i) {
            final Block block = blockList.get(i);
            if (this.portalServices.inPortalRegionProtected(ContainerHelpers.toBlockLocation(block.getLocation()))) {
                blockList.remove(i);
                --i;
            }
        }
    }
    
    @EventHandler
    public void onChunkLoad(final ChunkLoadEvent event) {
        if (!this.configRepository.getDisableGatewayBeam()) {
            return;
        }
        final SpigotWorldContainer world = new SpigotWorldContainer(event.getWorld());
        final BlockState[] tileEntities2;
        final BlockState[] tileEntities = tileEntities2 = event.getChunk().getTileEntities();
        for (final BlockState block : tileEntities2) {
            if (block.getType() == Material.END_GATEWAY) {
                final Location loc = block.getLocation();
                if (this.portalServices.inPortalRegion(new BlockLocation(loc.getWorld().getName(), loc.getBlockX(), loc.getBlockY(), loc.getBlockZ()), 2)) {
                    final EndGateway tileState = (EndGateway)block;
                    tileState.setAge(Long.MIN_VALUE);
                    tileState.update();
                }
            }
        }
    }
}
