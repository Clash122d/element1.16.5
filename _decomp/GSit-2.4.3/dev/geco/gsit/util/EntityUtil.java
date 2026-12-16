// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.util;

import dev.geco.gsit.object.IGCrawl;
import dev.geco.gsit.object.IGPose;
import org.bukkit.entity.Pose;
import dev.geco.gsit.object.GSeat;
import java.util.HashSet;
import java.util.Collections;
import java.util.UUID;
import java.util.Set;
import org.bukkit.entity.Player;
import org.bukkit.entity.AreaEffectCloud;
import org.bukkit.World;
import org.bukkit.entity.ArmorStand;
import org.bukkit.util.Consumer;
import java.lang.reflect.Method;
import java.util.logging.Level;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import dev.geco.gsit.GSitMain;

public class EntityUtil implements IEntityUtil
{
    private final GSitMain gSitMain;
    
    public EntityUtil(final GSitMain gSitMain) {
        this.gSitMain = gSitMain;
    }
    
    @Override
    public void setEntityLocation(final Entity entity, final Location location) {
        try {
            final Method getHandle = entity.getClass().getMethod("getHandle", (Class[])new Class[0]);
            final Object serverEntity = getHandle.invoke(entity, new Object[0]);
            final Method setPositionRotationMethod = serverEntity.getClass().getMethod("setPositionRotation", Double.TYPE, Double.TYPE, Double.TYPE, Float.TYPE, Float.TYPE);
            setPositionRotationMethod.invoke(serverEntity, location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch());
        }
        catch (final Throwable e) {
            this.gSitMain.getLogger().log(Level.SEVERE, "Could not set entity location", e);
        }
    }
    
    @Override
    public boolean isSitLocationValid(final Location location) {
        try {
            final Consumer<ArmorStand> armorStandConsumer = (Consumer<ArmorStand>)(armorStand -> {
                try {
                    armorStand.setInvisible(true);
                }
                catch (final Throwable e) {
                    try {
                        ArmorStand.class.getMethod("setVisible", Boolean.TYPE).invoke(armorStand, false);
                    }
                    catch (final Throwable t) {}
                }
                try {
                    armorStand.setMarker(true);
                }
                catch (final Throwable t2) {}
            });
            final World world = location.getWorld();
            final Method spawnMethod = world.getClass().getMethod("spawn", Location.class, Class.class, Consumer.class);
            final Entity seatEntity = (Entity)spawnMethod.invoke(world, location, ArmorStand.class, armorStandConsumer);
            final boolean valid = seatEntity.isValid();
            seatEntity.remove();
            return valid;
        }
        catch (final Throwable e) {
            this.gSitMain.getLogger().log(Level.SEVERE, "Could not check sit location", e);
            return false;
        }
    }
    
    @Override
    public boolean isPlayerSitLocationValid(final Location location) {
        try {
            final Consumer<AreaEffectCloud> areaEffectCloudConsumer = (Consumer<AreaEffectCloud>)(areaEffectCloud -> {
                try {
                    areaEffectCloud.setRadius(0.0f);
                }
                catch (final Throwable t) {}
            });
            final World world = location.getWorld();
            final Method spawnMethod = world.getClass().getMethod("spawn", Location.class, Class.class, Consumer.class);
            final Entity playerSeatEntity = (Entity)spawnMethod.invoke(world, location, AreaEffectCloud.class, areaEffectCloudConsumer);
            final boolean valid = playerSeatEntity.isValid();
            playerSeatEntity.remove();
            return valid;
        }
        catch (final Throwable e) {
            this.gSitMain.getLogger().log(Level.SEVERE, "Could not check player sit location", e);
            return false;
        }
    }
    
    @Override
    public Entity createSeatEntity(final Location location, final Entity entity, final boolean canRotate) {
        try {
            final boolean[] riding = { true };
            final Consumer<ArmorStand> consumer = (Consumer<ArmorStand>)(armorStand -> {
                try {
                    armorStand.setInvisible(true);
                }
                catch (final Throwable e) {
                    try {
                        ArmorStand.class.getMethod("setVisible", Boolean.TYPE).invoke(armorStand, false);
                    }
                    catch (final Throwable t) {}
                }
                try {
                    armorStand.setGravity(false);
                }
                catch (final Throwable t2) {}
                try {
                    armorStand.setMarker(true);
                }
                catch (final Throwable t3) {}
                try {
                    armorStand.setInvulnerable(true);
                }
                catch (final Throwable t4) {}
                try {
                    armorStand.setSmall(true);
                }
                catch (final Throwable t5) {}
                try {
                    armorStand.setBasePlate(false);
                }
                catch (final Throwable t6) {}
                armorStand.addScoreboardTag("GSit_SeatEntity");
                if (!this.gSitMain.getConfigService().ENHANCED_COMPATIBILITY && entity != null && entity.isValid()) {
                    riding[0] = armorStand.addPassenger(entity);
                }
            });
            final World world = location.getWorld();
            final Method spawnMethod = world.getClass().getMethod("spawn", Location.class, Class.class, Consumer.class);
            final Entity seatEntity = (Entity)spawnMethod.invoke(world, location, ArmorStand.class, consumer);
            if (this.gSitMain.getConfigService().ENHANCED_COMPATIBILITY && entity != null && entity.isValid()) {
                riding[0] = seatEntity.addPassenger(entity);
            }
            if (entity != null && entity.isValid() && (!riding[0] || !seatEntity.getPassengers().contains(entity))) {
                seatEntity.remove();
                return null;
            }
            return seatEntity;
        }
        catch (final Throwable e) {
            this.gSitMain.getLogger().log(Level.SEVERE, "Could not spawn entity", e);
            return null;
        }
    }
    
    @Override
    public Set<UUID> createPlayerSeatEntities(final Player player, final Player target) {
        if (player == null || !player.isValid()) {
            return Collections.emptySet();
        }
        final int maxEntities = this.gSitMain.getPlayerSitService().getSeatEntityStackCount();
        Entity lastEntity = (Entity)target;
        final Set<UUID> playerSeatEntityIds = new HashSet<UUID>();
        try {
            final World world = target.getWorld();
            final Method spawnMethod = world.getClass().getMethod("spawn", Location.class, Class.class, Consumer.class);
            for (int entityCount = 1; entityCount <= maxEntities; ++entityCount) {
                final Entity finalLastEntity = lastEntity;
                final int finalEntityCount = entityCount;
                final Consumer<AreaEffectCloud> areaEffectCloudConsumer = (Consumer<AreaEffectCloud>)(areaEffectCloud -> {
                    try {
                        areaEffectCloud.setRadius(0.0f);
                    }
                    catch (final Throwable t) {}
                    try {
                        areaEffectCloud.setDuration(Integer.MAX_VALUE);
                    }
                    catch (final Throwable t2) {}
                    try {
                        areaEffectCloud.setGravity(false);
                    }
                    catch (final Throwable t3) {}
                    try {
                        areaEffectCloud.setInvulnerable(true);
                    }
                    catch (final Throwable t4) {}
                    areaEffectCloud.addScoreboardTag("GSit_PlayerSeatEntity");
                    finalLastEntity.addPassenger((Entity)areaEffectCloud);
                    if (finalEntityCount == maxEntities) {
                        areaEffectCloud.addPassenger((Entity)player);
                    }
                });
                lastEntity = (Entity)spawnMethod.invoke(world, finalLastEntity.getLocation(), AreaEffectCloud.class, areaEffectCloudConsumer);
                playerSeatEntityIds.add(lastEntity.getUniqueId());
            }
        }
        catch (final Throwable e) {
            this.gSitMain.getLogger().log(Level.SEVERE, "Could not spawn entity", e);
        }
        return playerSeatEntityIds;
    }
    
    @Override
    public IGPose createPose(final GSeat seat, final Pose pose) {
        return null;
    }
    
    @Override
    public IGCrawl createCrawl(final Player player) {
        return null;
    }
}
