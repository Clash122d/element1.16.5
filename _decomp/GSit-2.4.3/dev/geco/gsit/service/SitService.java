// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.service;

import org.bukkit.block.data.Bisected;
import org.bukkit.block.data.type.Stairs;
import org.bukkit.Material;
import java.util.logging.Level;
import org.bukkit.Keyed;
import org.bukkit.Tag;
import dev.geco.gsit.api.event.EntityStopSitEvent;
import dev.geco.gsit.api.event.PreEntityStopSitEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.block.BlockFace;
import org.bukkit.Location;
import dev.geco.gsit.api.event.EntitySitEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import dev.geco.gsit.api.event.PreEntitySitEvent;
import org.bukkit.permissions.Permissible;
import java.util.Collections;
import org.bukkit.entity.Entity;
import java.util.Iterator;
import dev.geco.gsit.object.GStopReason;
import java.util.Collection;
import java.util.ArrayList;
import org.bukkit.entity.LivingEntity;
import java.util.HashSet;
import java.util.Set;
import org.bukkit.block.Block;
import dev.geco.gsit.object.GSeat;
import java.util.UUID;
import java.util.HashMap;
import dev.geco.gsit.GSitMain;

public class SitService
{
    public static final double STAIR_XZ_OFFSET = 0.123;
    public static final double STAIR_Y_OFFSET = 0.5;
    public static final String SIT_TAG = "GSit_sit";
    private final GSitMain gSitMain;
    private final double baseOffset;
    private final HashMap<UUID, GSeat> seats;
    private final HashMap<Block, Set<GSeat>> blockSeats;
    private final HashSet<UUID> entityBlocked;
    private int sitUsageCount;
    private long sitUsageNanoTime;
    
    public SitService(final GSitMain gSitMain) {
        this.seats = new HashMap<UUID, GSeat>();
        this.blockSeats = new HashMap<Block, Set<GSeat>>();
        this.entityBlocked = new HashSet<UUID>();
        this.sitUsageCount = 0;
        this.sitUsageNanoTime = 0L;
        this.gSitMain = gSitMain;
        this.baseOffset = (gSitMain.getVersionManager().isNewerOrVersion(20, 2) ? -0.05 : 0.2);
    }
    
    public double getBaseOffset() {
        return this.baseOffset;
    }
    
    public HashMap<UUID, GSeat> getAllSeats() {
        return this.seats;
    }
    
    public boolean isEntitySitting(final LivingEntity entity) {
        return this.seats.containsKey(entity.getUniqueId());
    }
    
    public GSeat getSeatByEntity(final LivingEntity entity) {
        return this.seats.get(entity.getUniqueId());
    }
    
    public void removeAllSeats() {
        for (final GSeat seat : new ArrayList(this.seats.values())) {
            this.removeSeat(seat, GStopReason.PLUGIN);
        }
    }
    
    public boolean isBlockWithSeat(final Block block) {
        return this.blockSeats.containsKey(block);
    }
    
    public boolean isEntityBlocked(final Entity entity) {
        return this.entityBlocked.contains(entity.getUniqueId());
    }
    
    public Set<GSeat> getSeatsByBlock(final Block block) {
        return this.blockSeats.getOrDefault(block, Collections.emptySet());
    }
    
    public boolean kickSeatEntitiesFromBlock(final Block block, final LivingEntity entity) {
        if (!this.isBlockWithSeat(block)) {
            return true;
        }
        if (!this.gSitMain.getPermissionService().hasPermission((Permissible)entity, "Kick.Sit", "Kick.*")) {
            return false;
        }
        for (final GSeat seat : this.getSeatsByBlock(block)) {
            if (!this.removeSeat(seat, GStopReason.KICKED)) {
                return false;
            }
        }
        return true;
    }
    
    public GSeat createSeat(final Block block, final LivingEntity entity) {
        return this.createSeat(block, entity, true, 0.0, 0.0, 0.0, entity.getLocation().getYaw(), this.gSitMain.getConfigService().CENTER_BLOCK);
    }
    
    public GSeat createSeat(final Block block, final LivingEntity entity, final boolean canRotate, final double xOffset, final double yOffset, final double zOffset, final float seatRotation, final boolean sitInBlockCenter) {
        if (this.entityBlocked.contains(entity.getUniqueId())) {
            return null;
        }
        final Location returnLocation = entity.getLocation();
        final Location seatLocation = this.getSeatLocation(block, returnLocation, xOffset, yOffset, zOffset, sitInBlockCenter);
        if (!this.gSitMain.getEntityUtil().isSitLocationValid(seatLocation)) {
            return null;
        }
        final PreEntitySitEvent preEntitySitEvent = new PreEntitySitEvent(entity, block);
        Bukkit.getPluginManager().callEvent((Event)preEntitySitEvent);
        if (preEntitySitEvent.isCancelled()) {
            return null;
        }
        seatLocation.setYaw(seatRotation);
        final Entity seatEntity = this.gSitMain.getEntityUtil().createSeatEntity(seatLocation, (Entity)entity, canRotate);
        if (seatEntity == null) {
            return null;
        }
        if (this.gSitMain.getConfigService().CUSTOM_MESSAGE && entity instanceof Player) {
            this.gSitMain.getMessageService().sendActionBarMessage((Player)entity, "Messages.action-sit-info", new Object[0]);
            if (this.gSitMain.getConfigService().ENHANCED_COMPATIBILITY) {
                this.gSitMain.getTaskService().runDelayed(() -> this.gSitMain.getMessageService().sendActionBarMessage((Player)entity, "Messages.action-sit-info", new Object[0]), (Entity)entity, 2L);
            }
        }
        final GSeat seat = new GSeat(block, seatLocation, entity, seatEntity, returnLocation);
        this.seats.put(entity.getUniqueId(), seat);
        this.blockSeats.computeIfAbsent(block, k -> new HashSet()).add(seat);
        ++this.sitUsageCount;
        Bukkit.getPluginManager().callEvent((Event)new EntitySitEvent(seat));
        return seat;
    }
    
    public Location getSeatLocation(final Block block, final Location location, final double xOffset, final double yOffset, final double zOffset, final boolean sitInBlockCenter) {
        double additionalOffset = sitInBlockCenter ? (block.getBoundingBox().getMinY() + block.getBoundingBox().getHeight()) : 0.0;
        additionalOffset = (sitInBlockCenter ? ((additionalOffset == 0.0) ? 1.0 : (additionalOffset - block.getY())) : additionalOffset) + this.gSitMain.getConfigService().S_SITMATERIALS.getOrDefault(block.getType(), 0.0);
        if (sitInBlockCenter) {
            return block.getLocation().add(0.5 + xOffset, yOffset - this.baseOffset + additionalOffset, 0.5 + zOffset);
        }
        return location.add(xOffset, yOffset - this.baseOffset + this.gSitMain.getConfigService().S_SITMATERIALS.getOrDefault(block.getType(), 0.0), zOffset);
    }
    
    public void moveSeat(final GSeat seat, final BlockFace blockDirection) {
        final LivingEntity entity = seat.getEntity();
        if (entity instanceof final Player player) {
            final PlayerMoveEvent playerMoveEvent = new PlayerMoveEvent(player, player.getLocation(), player.getLocation().add((double)blockDirection.getModX(), (double)blockDirection.getModY(), (double)blockDirection.getModZ()));
            Bukkit.getPluginManager().callEvent((Event)playerMoveEvent);
            if (playerMoveEvent.isCancelled()) {
                return;
            }
        }
        final Set<GSeat> blockSeatList = this.blockSeats.get(seat.getBlock());
        if (blockSeatList != null) {
            blockSeatList.remove(seat);
        }
        seat.setBlock(seat.getBlock().getRelative(blockDirection));
        this.blockSeats.computeIfAbsent(seat.getBlock(), k -> new HashSet()).add(seat);
        seat.setLocation(seat.getLocation().add((double)blockDirection.getModX(), (double)blockDirection.getModY(), (double)blockDirection.getModZ()));
        this.gSitMain.getEntityUtil().setEntityLocation(seat.getSeatEntity(), seat.getLocation());
    }
    
    public boolean removeSeat(final GSeat seat, final GStopReason stopReason) {
        return this.removeSeat(seat, stopReason, true);
    }
    
    public boolean removeSeat(final GSeat seat, final GStopReason stopReason, final boolean useSafeDismount) {
        final PreEntityStopSitEvent preEntityStopSitEvent = new PreEntityStopSitEvent(seat, stopReason);
        Bukkit.getPluginManager().callEvent((Event)preEntityStopSitEvent);
        if (preEntityStopSitEvent.isCancelled() && stopReason.isCancellable()) {
            return false;
        }
        final Entity entity = (Entity)seat.getEntity();
        this.entityBlocked.add(entity.getUniqueId());
        if (useSafeDismount) {
            this.handleSafeSeatDismount(seat);
        }
        final Set<GSeat> blockSeatList = this.blockSeats.remove(seat.getBlock());
        if (blockSeatList != null) {
            blockSeatList.remove(seat);
            if (blockSeatList.isEmpty()) {
                this.blockSeats.remove(seat.getBlock());
            }
        }
        this.seats.remove(entity.getUniqueId());
        seat.getSeatEntity().remove();
        this.entityBlocked.remove(entity.getUniqueId());
        Bukkit.getPluginManager().callEvent((Event)new EntityStopSitEvent(seat, stopReason));
        this.sitUsageNanoTime += seat.getLifetimeInNanoSeconds();
        return true;
    }
    
    public void handleSafeSeatDismount(final GSeat seat) {
        final Entity entity = (Entity)seat.getEntity();
        try {
            final Material blockType = seat.getBlock().getType();
            final Location upLocation = seat.getLocation().add(0.0, this.baseOffset + (Tag.STAIRS.isTagged((Keyed)blockType) ? 0.5 : 0.0) - this.gSitMain.getConfigService().S_SITMATERIALS.getOrDefault(blockType, 0.0), 0.0);
            final Location returnLocation = this.gSitMain.getConfigService().GET_UP_RETURN ? seat.getReturnLocation() : upLocation;
            final Location entityLocation = entity.getLocation();
            returnLocation.setYaw(entityLocation.getYaw());
            returnLocation.setPitch(entityLocation.getPitch());
            if (entity.isValid()) {
                this.gSitMain.getEntityUtil().setEntityLocation(entity, returnLocation);
            }
            if (seat.getSeatEntity().isValid() && !this.gSitMain.getVersionManager().isNewerOrVersion(17, 0)) {
                this.gSitMain.getEntityUtil().setEntityLocation(seat.getSeatEntity(), returnLocation);
            }
        }
        catch (final Throwable e) {
            if (!this.gSitMain.isFoliaServer()) {
                this.gSitMain.getLogger().log(Level.SEVERE, "Could not safely dismount the entity!", e);
            }
        }
    }
    
    public GSeat createStairSeatForEntity(final Block block, final LivingEntity entity) {
        final Stairs blockData = (Stairs)block.getBlockData();
        if (blockData.getHalf() != Bisected.Half.BOTTOM) {
            return this.createSeat(block, entity);
        }
        final BlockFace blockFace = blockData.getFacing().getOppositeFace();
        if (blockData.getShape() == Stairs.Shape.STRAIGHT) {
            return switch (blockFace) {
                case EAST -> this.createSeat(block, entity, false, 0.123, -0.5, 0.0, -90.0f, true);
                case SOUTH -> this.createSeat(block, entity, false, 0.0, -0.5, 0.123, 0.0f, true);
                case WEST -> this.createSeat(block, entity, false, -0.123, -0.5, 0.0, 90.0f, true);
                case NORTH -> this.createSeat(block, entity, false, 0.0, -0.5, -0.123, 180.0f, true);
                default -> null;
            };
        }
        final Stairs.Shape stairShape = blockData.getShape();
        if ((blockFace == BlockFace.NORTH && stairShape == Stairs.Shape.OUTER_RIGHT) || (blockFace == BlockFace.EAST && stairShape == Stairs.Shape.OUTER_LEFT) || (blockFace == BlockFace.NORTH && stairShape == Stairs.Shape.INNER_RIGHT) || (blockFace == BlockFace.EAST && stairShape == Stairs.Shape.INNER_LEFT)) {
            return this.createSeat(block, entity, false, 0.123, -0.5, -0.123, -135.0f, true);
        }
        if ((blockFace == BlockFace.NORTH && stairShape == Stairs.Shape.OUTER_LEFT) || (blockFace == BlockFace.WEST && stairShape == Stairs.Shape.OUTER_RIGHT) || (blockFace == BlockFace.NORTH && stairShape == Stairs.Shape.INNER_LEFT) || (blockFace == BlockFace.WEST && stairShape == Stairs.Shape.INNER_RIGHT)) {
            return this.createSeat(block, entity, false, -0.123, -0.5, -0.123, 135.0f, true);
        }
        if ((blockFace == BlockFace.SOUTH && stairShape == Stairs.Shape.OUTER_RIGHT) || (blockFace == BlockFace.WEST && stairShape == Stairs.Shape.OUTER_LEFT) || (blockFace == BlockFace.SOUTH && stairShape == Stairs.Shape.INNER_RIGHT) || (blockFace == BlockFace.WEST && stairShape == Stairs.Shape.INNER_LEFT)) {
            return this.createSeat(block, entity, false, -0.123, -0.5, 0.123, 45.0f, true);
        }
        if ((blockFace == BlockFace.SOUTH && stairShape == Stairs.Shape.OUTER_LEFT) || (blockFace == BlockFace.EAST && stairShape == Stairs.Shape.OUTER_RIGHT) || (blockFace == BlockFace.SOUTH && stairShape == Stairs.Shape.INNER_LEFT) || (blockFace == BlockFace.EAST && stairShape == Stairs.Shape.INNER_RIGHT)) {
            return this.createSeat(block, entity, false, 0.123, -0.5, 0.123, -45.0f, true);
        }
        return null;
    }
    
    public int getSitUsageCount() {
        return this.sitUsageCount;
    }
    
    public long getSitUsageTimeInSeconds() {
        return this.sitUsageNanoTime / 1000000000L;
    }
    
    public void resetSitUsageStats() {
        this.sitUsageCount = 0;
        this.sitUsageNanoTime = 0L;
    }
}
