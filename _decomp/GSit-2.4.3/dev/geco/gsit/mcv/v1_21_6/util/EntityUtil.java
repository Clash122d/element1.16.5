// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.mcv.v1_21_6.util;

import dev.geco.gsit.mcv.v1_21_6.object.GCrawl;
import dev.geco.gsit.object.IGCrawl;
import dev.geco.gsit.mcv.v1_21_6.object.GPose;
import dev.geco.gsit.object.IGPose;
import org.bukkit.entity.Pose;
import dev.geco.gsit.object.GSeat;
import net.minecraft.world.level.entity.LevelEntityGetter;
import java.util.logging.Level;
import net.minecraft.world.level.entity.EntityAccess;
import dev.geco.gsit.mcv.v1_21_6.object.PlayerSeatEntity;
import java.util.HashSet;
import java.util.Collections;
import java.util.UUID;
import java.util.Set;
import org.bukkit.entity.Player;
import dev.geco.gsit.mcv.v1_21_6.object.SeatEntity;
import org.bukkit.craftbukkit.v1_21_R5.entity.CraftEntity;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import java.util.List;
import net.minecraft.world.level.entity.PersistentEntitySectionManager;
import net.minecraft.server.level.WorldServer;
import java.util.ArrayList;
import java.lang.reflect.Field;
import dev.geco.gsit.GSitMain;
import dev.geco.gsit.util.IEntityUtil;

public class EntityUtil implements IEntityUtil
{
    private final GSitMain gSitMain;
    private Field entityManager;
    
    public EntityUtil(final GSitMain gSitMain) {
        this.entityManager = null;
        this.gSitMain = gSitMain;
        final List<Field> entityManagerFieldList = new ArrayList<Field>();
        for (final Field field : WorldServer.class.getDeclaredFields()) {
            if (field.getType().equals(PersistentEntitySectionManager.class)) {
                entityManagerFieldList.add(field);
            }
        }
        if (entityManagerFieldList.isEmpty()) {
            return;
        }
        this.entityManager = entityManagerFieldList.getFirst();
        if (this.entityManager != null) {
            this.entityManager.setAccessible(true);
        }
    }
    
    @Override
    public void setEntityLocation(final Entity entity, final Location location) {
        ((CraftEntity)entity).getHandle().a(location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch());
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
        if (!riding || !seatEntity.aR.contains((Object)rider)) {
            seatEntity.at();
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
            playerSeatEntityIds.add(playerSeatEntity.cK());
            topEntity = playerSeatEntity;
        }
        return playerSeatEntityIds;
    }
    
    private boolean spawnEntity(final net.minecraft.world.entity.Entity entity) {
        if (this.entityManager != null) {
            try {
                final PersistentEntitySectionManager<net.minecraft.world.entity.Entity> entityLookup = (PersistentEntitySectionManager<net.minecraft.world.entity.Entity>)this.entityManager.get(entity.ai().getWorld().getHandle());
                return entityLookup.a((EntityAccess)entity);
            }
            catch (final Throwable e) {
                this.gSitMain.getLogger().log(Level.SEVERE, "Could not spawn entity", e);
                return false;
            }
        }
        try {
            final LevelEntityGetter<net.minecraft.world.entity.Entity> levelEntityGetter = (LevelEntityGetter<net.minecraft.world.entity.Entity>)entity.ai().I();
            return (boolean)levelEntityGetter.getClass().getMethod("addNewEntity", net.minecraft.world.entity.Entity.class).invoke(levelEntityGetter, entity);
        }
        catch (final Throwable e) {
            this.gSitMain.getLogger().log(Level.SEVERE, "Could not spawn entity", e);
            return false;
        }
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
