// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.mcv.v1_18_2.util;

import dev.geco.gsit.mcv.v1_18_2.object.GCrawl;
import dev.geco.gsit.object.IGCrawl;
import dev.geco.gsit.mcv.v1_18_2.object.GPose;
import dev.geco.gsit.object.IGPose;
import org.bukkit.entity.Pose;
import dev.geco.gsit.object.GSeat;
import net.minecraft.world.level.entity.EntityAccess;
import dev.geco.gsit.mcv.v1_18_2.object.PlayerSeatEntity;
import java.util.HashSet;
import java.util.Collections;
import java.util.UUID;
import java.util.Set;
import org.bukkit.entity.Player;
import dev.geco.gsit.mcv.v1_18_2.object.SeatEntity;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftEntity;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import dev.geco.gsit.GSitMain;
import dev.geco.gsit.util.IEntityUtil;

public class EntityUtil implements IEntityUtil
{
    private final GSitMain gSitMain;
    
    public EntityUtil(final GSitMain gSitMain) {
        this.gSitMain = gSitMain;
    }
    
    @Override
    public void setEntityLocation(final Entity entity, final Location location) {
        ((CraftEntity)entity).getHandle().b(location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch());
    }
    
    @Override
    public boolean isSitLocationValid(final Location location) {
        return true;
    }
    
    @Override
    public boolean isPlayerSitLocationValid(final Location location) {
        return true;
    }
    
    @Override
    public Entity createSeatEntity(final Location location, final Entity entity, final boolean canRotate) {
        if (entity == null || !entity.isValid()) {
            return null;
        }
        final net.minecraft.world.entity.Entity rider = ((CraftEntity)entity).getHandle();
        final SeatEntity seatEntity = new SeatEntity(location);
        boolean riding = true;
        if (!this.gSitMain.getConfigService().ENHANCED_COMPATIBILITY) {
            riding = rider.a((net.minecraft.world.entity.Entity)seatEntity, true);
        }
        if (!this.spawnEntity((net.minecraft.world.entity.Entity)seatEntity)) {
            return null;
        }
        if (this.gSitMain.getConfigService().ENHANCED_COMPATIBILITY) {
            riding = rider.a((net.minecraft.world.entity.Entity)seatEntity, true);
        }
        if (!riding || !seatEntity.au.contains((Object)rider)) {
            seatEntity.ah();
            return null;
        }
        if (canRotate) {
            seatEntity.startRotate();
        }
        return (Entity)seatEntity.getBukkitEntity();
    }
    
    @Override
    public Set<UUID> createPlayerSeatEntities(final Player player, final Player target) {
        if (player == null || !player.isValid()) {
            return Collections.emptySet();
        }
        net.minecraft.world.entity.Entity topEntity = ((CraftEntity)target).getHandle();
        final int maxEntities = this.gSitMain.getPlayerSitService().getSeatEntityStackCount();
        if (maxEntities <= 0) {
            ((CraftEntity)player).getHandle().a(topEntity, true);
            return Collections.emptySet();
        }
        final Set<UUID> playerSeatEntityIds = new HashSet<UUID>();
        for (int entityCount = 1; entityCount <= maxEntities; ++entityCount) {
            final net.minecraft.world.entity.Entity playerSeatEntity = (net.minecraft.world.entity.Entity)new PlayerSeatEntity(target.getLocation());
            playerSeatEntity.a(topEntity, true);
            if (entityCount == maxEntities) {
                ((CraftEntity)player).getHandle().a(playerSeatEntity, true);
            }
            if (!this.spawnEntity(playerSeatEntity)) {
                ((CraftEntity)player).getHandle().a(topEntity, true);
                return playerSeatEntityIds;
            }
            playerSeatEntityIds.add(playerSeatEntity.cm());
            topEntity = playerSeatEntity;
        }
        return playerSeatEntityIds;
    }
    
    private boolean spawnEntity(final net.minecraft.world.entity.Entity entity) {
        return entity.s.getWorld().getHandle().O.a((EntityAccess)entity);
    }
    
    @Override
    public IGPose createPose(final GSeat seat, final Pose pose) {
        return new GPose(seat, pose);
    }
    
    @Override
    public IGCrawl createCrawl(final Player player) {
        return new GCrawl(player);
    }
}
