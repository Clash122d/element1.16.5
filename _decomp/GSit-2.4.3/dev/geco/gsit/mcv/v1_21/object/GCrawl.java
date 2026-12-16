// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.mcv.v1_21.object;

import net.minecraft.network.protocol.game.PacketPlayOutEntityDestroy;
import org.bukkit.event.HandlerList;
import org.bukkit.block.Block;
import net.minecraft.network.protocol.game.PacketPlayOutEntityTeleport;
import net.minecraft.network.protocol.game.PacketPlayOutEntityMetadata;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.PacketPlayOutSpawnEntity;
import org.bukkit.block.BlockFace;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import dev.geco.gsit.object.GStopReason;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.entity.Entity;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityToggleSwimEvent;
import org.bukkit.craftbukkit.v1_21_R1.entity.CraftPlayer;
import org.bukkit.Material;
import org.bukkit.event.Listener;
import org.bukkit.block.data.BlockData;
import org.bukkit.Location;
import net.minecraft.server.level.EntityPlayer;
import org.bukkit.entity.Player;
import dev.geco.gsit.GSitMain;
import dev.geco.gsit.object.IGCrawl;

public class GCrawl implements IGCrawl
{
    private final GSitMain gSitMain;
    private final Player player;
    private final EntityPlayer serverPlayer;
    protected final BoxEntity boxEntity;
    private Location blockLocation;
    private boolean boxEntityExist;
    protected final BlockData blockData;
    private final Listener listener;
    private final Listener moveListener;
    private final Listener stopListener;
    private boolean finished;
    private final long spawnTime;
    
    public GCrawl(final Player player) {
        this.gSitMain = GSitMain.getInstance();
        this.boxEntityExist = false;
        this.blockData = Material.BARRIER.createBlockData();
        this.finished = false;
        this.spawnTime = System.nanoTime();
        this.player = player;
        this.serverPlayer = ((CraftPlayer)player).getHandle();
        this.boxEntity = new BoxEntity(player.getLocation());
        this.listener = (Listener)new Listener() {
            @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
            public void entityToggleSwimEvent(final EntityToggleSwimEvent event) {
                if (event.getEntity() == player) {
                    event.setCancelled(true);
                }
            }
            
            @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
            public void playerInteractEvent(final PlayerInteractEvent event) {
                if (event.isAsynchronous() || event.getPlayer() != player || GCrawl.this.blockLocation == null || !GCrawl.this.blockLocation.getBlock().equals((Object)event.getClickedBlock()) || event.getHand() != EquipmentSlot.HAND) {
                    return;
                }
                event.setCancelled(true);
                GCrawl.this.gSitMain.getTaskService().run(() -> {
                    if (!GCrawl.this.finished) {
                        GCrawl.this.buildBlock(GCrawl.this.blockLocation);
                    }
                }, false, (Entity)player);
            }
        };
        this.moveListener = (Listener)new Listener() {
            @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
            public void playerMoveEvent(final PlayerMoveEvent event) {
                if (event.isAsynchronous() || event.getPlayer() != player) {
                    return;
                }
                final Location fromLocation = event.getFrom();
                final Location toLocation = event.getTo();
                if (fromLocation.getX() != toLocation.getX() || fromLocation.getZ() != toLocation.getZ() || fromLocation.getY() != toLocation.getY()) {
                    GCrawl.this.tick(toLocation);
                }
            }
        };
        this.stopListener = (Listener)new Listener() {
            @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
            public void playerToggleSneakEvent(final PlayerToggleSneakEvent event) {
                if (!event.isAsynchronous() && event.getPlayer() == player && event.isSneaking()) {
                    GCrawl.this.gSitMain.getCrawlService().stopCrawl(GCrawl.this, GStopReason.GET_UP);
                }
            }
        };
    }
    
    @Override
    public void start() {
        this.player.setSwimming(true);
        Bukkit.getPluginManager().registerEvents(this.listener, (Plugin)this.gSitMain);
        this.gSitMain.getTaskService().runDelayed(() -> {
            Bukkit.getPluginManager().registerEvents(this.moveListener, (Plugin)this.gSitMain);
            if (this.gSitMain.getConfigService().C_GET_UP_SNEAK) {
                Bukkit.getPluginManager().registerEvents(this.stopListener, (Plugin)this.gSitMain);
            }
            this.tick(this.player.getLocation());
        }, false, (Entity)this.player, 1L);
    }
    
    private void tick(final Location location) {
        if (this.finished || !this.checkCrawlValid()) {
            return;
        }
        final Location tickLocation = location.clone();
        final Block locationBlock = tickLocation.getBlock();
        final int blockSize = (int)((tickLocation.getY() - tickLocation.getBlockY()) * 100.0);
        tickLocation.setY(tickLocation.getBlockY() + ((blockSize >= 40) ? 2.49 : 1.49));
        final Block aboveBlock = tickLocation.getBlock();
        final boolean hasSolidBlockAbove = aboveBlock.getBoundingBox().contains(tickLocation.toVector()) && !aboveBlock.getCollisionShape().getBoundingBoxes().isEmpty();
        final boolean canPlaceBlock = this.isValidArea(locationBlock.getRelative(BlockFace.UP), aboveBlock, (this.blockLocation != null) ? this.blockLocation.getBlock() : null);
        final boolean canSetBarrier = canPlaceBlock && (aboveBlock.getType().isAir() || hasSolidBlockAbove);
        if (this.blockLocation == null || !aboveBlock.equals((Object)this.blockLocation.getBlock())) {
            this.destoryBlock();
            if (canSetBarrier && !hasSolidBlockAbove) {
                this.buildBlock(tickLocation);
                return;
            }
        }
        if (canSetBarrier || hasSolidBlockAbove) {
            this.destoryEntity();
            return;
        }
        final Location playerLocation = location.clone();
        this.gSitMain.getTaskService().run(() -> {
            if (!this.finished) {
                final int height = (locationBlock.getBoundingBox().getHeight() >= 0.4 || playerLocation.getY() % 0.015625 == 0.0) ? ((this.player.getFallDistance() > 0.7) ? 0 : blockSize) : 0;
                playerLocation.setY(playerLocation.getY() + ((height >= 40) ? 1.5 : 0.5));
                this.boxEntity.b((height >= 40) ? (100 - height) : 0);
                if (!this.boxEntityExist) {
                    this.boxEntity.a_(playerLocation.getX(), playerLocation.getY(), playerLocation.getZ());
                    this.serverPlayer.c.b((Packet)new PacketPlayOutSpawnEntity(this.boxEntity.an(), this.boxEntity.cz(), this.boxEntity.dt(), this.boxEntity.dv(), this.boxEntity.dz(), this.boxEntity.dG(), this.boxEntity.dE(), this.boxEntity.am(), 0, this.boxEntity.dr(), (double)this.boxEntity.ct()));
                    this.boxEntityExist = true;
                    this.serverPlayer.c.b((Packet)new PacketPlayOutEntityMetadata(this.boxEntity.an(), this.boxEntity.ar().c()));
                }
                else {
                    this.serverPlayer.c.b((Packet)new PacketPlayOutEntityMetadata(this.boxEntity.an(), this.boxEntity.ar().c()));
                    this.boxEntity.setPosRaw(playerLocation.getX(), playerLocation.getY(), playerLocation.getZ(), true);
                    this.serverPlayer.c.b((Packet)new PacketPlayOutEntityTeleport((net.minecraft.world.entity.Entity)this.boxEntity));
                }
            }
        }, true, playerLocation);
    }
    
    @Override
    public void stop() {
        this.finished = true;
        HandlerList.unregisterAll(this.listener);
        HandlerList.unregisterAll(this.moveListener);
        HandlerList.unregisterAll(this.stopListener);
        this.player.setSwimming(false);
        this.destoryBlock();
        this.destoryEntity();
    }
    
    private void buildBlock(final Location location) {
        this.blockLocation = location;
        if (this.blockLocation != null) {
            this.player.sendBlockChange(this.blockLocation, this.blockData);
        }
    }
    
    private void destoryBlock() {
        if (this.blockLocation == null) {
            return;
        }
        this.player.sendBlockChange(this.blockLocation, this.blockLocation.getBlock().getBlockData());
        this.blockLocation = null;
    }
    
    private void destoryEntity() {
        if (!this.boxEntityExist) {
            return;
        }
        this.serverPlayer.c.b((Packet)new PacketPlayOutEntityDestroy(new int[] { this.boxEntity.an() }));
        this.boxEntityExist = false;
    }
    
    private boolean checkCrawlValid() {
        if (this.serverPlayer.bf() || this.player.isFlying()) {
            this.gSitMain.getCrawlService().stopCrawl(this, GStopReason.ENVIRONMENT);
            return false;
        }
        return true;
    }
    
    private boolean isValidArea(final Block blockUp, final Block aboveBlock, final Block locationBlock) {
        return blockUp.equals((Object)aboveBlock) || blockUp.equals((Object)locationBlock);
    }
    
    @Override
    public Player getPlayer() {
        return this.player;
    }
    
    @Override
    public long getLifetimeInNanoSeconds() {
        return System.nanoTime() - this.spawnTime;
    }
    
    @Override
    public String toString() {
        return this.boxEntity.cz().toString();
    }
}
