// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.npc.skin;

import java.util.HashSet;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Set;
import com.google.common.collect.Sets;
import org.bukkit.World;
import net.citizensnpcs.api.util.Messaging;
import org.bukkit.scheduler.BukkitRunnable;
import javax.annotation.Nullable;
import org.bukkit.entity.Entity;
import java.util.Collection;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import com.google.common.base.Predicates;
import com.google.common.collect.Iterables;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.Settings;
import org.bukkit.entity.Player;
import net.citizensnpcs.api.CitizensAPI;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import org.bukkit.Bukkit;
import java.util.WeakHashMap;
import org.bukkit.Location;
import net.citizensnpcs.api.npc.NPCRegistry;
import java.util.UUID;
import java.util.Map;

public class SkinUpdateTracker
{
    private final Map<SkinnableEntity, Void> navigating;
    private final Map<UUID, PlayerTracker> playerTrackers;
    private final Map<String, NPCRegistry> registries;
    private final NPCNavigationUpdater updater;
    private static final Location CACHE_LOCATION;
    private static final float FIELD_OF_VIEW = 70.0f;
    private static final int MOVEMENT_SKIN_UPDATE_DISTANCE = 25;
    private static final Location NPC_LOCATION;
    
    public SkinUpdateTracker(final Map<String, NPCRegistry> registries) {
        this.navigating = new WeakHashMap<SkinnableEntity, Void>(25);
        this.playerTrackers = new HashMap<UUID, PlayerTracker>(Math.max(128, Math.min(1024, Bukkit.getMaxPlayers() / 2)));
        this.updater = new NPCNavigationUpdater();
        Preconditions.checkNotNull((Object)registries);
        this.registries = registries;
        this.updater.runTaskTimer(CitizensAPI.getPlugin(), 1L, 1L);
        new NPCNavigationTracker().runTaskTimer(CitizensAPI.getPlugin(), 3L, 7L);
    }
    
    private boolean canSee(final Player player, final SkinnableEntity skinnable, final boolean checkFov) {
        final Player entity = skinnable.getBukkitEntity();
        if (entity == null) {
            return false;
        }
        if (!player.canSee(entity)) {
            return false;
        }
        if (!player.getWorld().equals(entity.getWorld())) {
            return false;
        }
        final Location playerLoc = player.getLocation(SkinUpdateTracker.CACHE_LOCATION);
        final Location skinLoc = entity.getLocation(SkinUpdateTracker.NPC_LOCATION);
        if (playerLoc.distance(skinLoc) > Settings.Setting.NPC_SKIN_VIEW_DISTANCE.asDouble()) {
            return false;
        }
        if (checkFov) {
            final double deltaX = skinLoc.getX() - playerLoc.getX();
            final double deltaZ = skinLoc.getZ() - playerLoc.getZ();
            final double angle = Math.atan2(deltaX, deltaZ);
            final float skinYaw = Util.clamp(-(float)Math.toDegrees(angle));
            final float playerYaw = Util.clamp(playerLoc.getYaw());
            float upperBound = Util.clamp(playerYaw + 70.0f);
            final float lowerBound = Util.clamp(playerYaw - 70.0f);
            if (upperBound == -180.0 && playerYaw > 0.0f) {
                upperBound = 0.0f;
            }
            boolean hasMoved;
            if (playerYaw - 90.0f < -180.0f || playerYaw + 90.0f > 180.0f) {
                hasMoved = (skinYaw > lowerBound && skinYaw < upperBound);
            }
            else {
                hasMoved = (skinYaw < lowerBound || skinYaw > upperBound);
            }
            return hasMoved;
        }
        return true;
    }
    
    private Iterable<NPC> getAllNPCs() {
        return Iterables.filter(Iterables.concat((Iterable)CitizensAPI.getNPCRegistry(), Iterables.concat((Iterable)this.registries.values())), Predicates.notNull());
    }
    
    private List<SkinnableEntity> getNearbyNPCs(final Player player, final boolean reset, final boolean checkFov) {
        final List<SkinnableEntity> results = new ArrayList<SkinnableEntity>();
        final PlayerTracker tracker = this.getTracker(player, reset);
        for (final NPC npc : this.getAllNPCs()) {
            final SkinnableEntity skinnable = this.getSkinnable(npc);
            if (skinnable == null) {
                continue;
            }
            if (checkFov && tracker.fovVisibleSkins.contains(skinnable)) {
                continue;
            }
            if (!this.canSee(player, skinnable, checkFov)) {
                continue;
            }
            results.add(skinnable);
        }
        return results;
    }
    
    private void getNewVisibleNavigating(final Player player, final Collection<SkinnableEntity> output) {
        final PlayerTracker tracker = this.getTracker(player, false);
        for (final SkinnableEntity skinnable : this.navigating.keySet()) {
            if (tracker.fovVisibleSkins.contains(skinnable)) {
                continue;
            }
            if (!this.canSee(player, skinnable, true)) {
                continue;
            }
            output.add(skinnable);
        }
    }
    
    @Nullable
    private SkinnableEntity getSkinnable(final NPC npc) {
        final Entity entity = npc.getEntity();
        if (entity == null) {
            return null;
        }
        return (entity instanceof SkinnableEntity) ? entity : null;
    }
    
    private PlayerTracker getTracker(final Player player, final boolean reset) {
        PlayerTracker tracker = this.playerTrackers.get(player.getUniqueId());
        if (tracker == null) {
            tracker = new PlayerTracker(player);
            this.playerTrackers.put(player.getUniqueId(), tracker);
        }
        else if (reset) {
            tracker.hardReset(player);
        }
        return tracker;
    }
    
    public void onNPCDespawn(final NPC npc) {
        Preconditions.checkNotNull((Object)npc);
        this.playerTrackers.remove(npc.getUniqueId());
        final SkinnableEntity skinnable = this.getSkinnable(npc);
        if (skinnable == null) {
            return;
        }
        this.navigating.remove(skinnable);
        for (final PlayerTracker tracker : this.playerTrackers.values()) {
            tracker.fovVisibleSkins.remove(skinnable);
        }
    }
    
    public void onNPCNavigationBegin(final NPC npc) {
        Preconditions.checkNotNull((Object)npc);
        final SkinnableEntity skinnable = this.getSkinnable(npc);
        if (skinnable == null) {
            return;
        }
        this.navigating.put(skinnable, null);
    }
    
    public void onNPCNavigationComplete(final NPC npc) {
        Preconditions.checkNotNull((Object)npc);
        final SkinnableEntity skinnable = this.getSkinnable(npc);
        if (skinnable == null) {
            return;
        }
        this.navigating.remove(skinnable);
    }
    
    public void onNPCSpawn(final NPC npc) {
        Preconditions.checkNotNull((Object)npc);
        final SkinnableEntity skinnable = this.getSkinnable(npc);
        if (skinnable == null) {
            return;
        }
        this.resetNearbyPlayers(skinnable);
    }
    
    public void onPlayerMove(final Player player) {
        Preconditions.checkNotNull((Object)player);
        final PlayerTracker updateTracker = this.playerTrackers.get(player.getUniqueId());
        if (updateTracker == null) {
            return;
        }
        if (!updateTracker.shouldUpdate(player)) {
            return;
        }
        this.updatePlayer(player, 10L, false);
    }
    
    public void removePlayer(final UUID playerId) {
        Preconditions.checkNotNull((Object)playerId);
        this.playerTrackers.remove(playerId);
    }
    
    public void reset() {
        this.navigating.clear();
        this.playerTrackers.clear();
    }
    
    private void resetNearbyPlayers(final SkinnableEntity skinnable) {
        final Entity entity = (Entity)skinnable.getBukkitEntity();
        if (entity == null || !entity.isValid()) {
            return;
        }
        final double viewDistance = Settings.Setting.NPC_SKIN_VIEW_DISTANCE.asDouble();
        final Location location = entity.getLocation(SkinUpdateTracker.NPC_LOCATION);
        final List<Player> players = entity.getWorld().getPlayers();
        for (final Player player : players) {
            if (player.hasMetadata("NPC")) {
                continue;
            }
            final Location ploc = player.getLocation(SkinUpdateTracker.CACHE_LOCATION);
            if (ploc.getWorld() != location.getWorld()) {
                continue;
            }
            if (ploc.distance(location) > viewDistance) {
                continue;
            }
            final PlayerTracker tracker = this.playerTrackers.get(player.getUniqueId());
            if (tracker == null) {
                continue;
            }
            tracker.hardReset(player);
        }
    }
    
    public void updatePlayer(final Player player, final long delay, final boolean reset) {
        if (player.hasMetadata("NPC")) {
            return;
        }
        new BukkitRunnable() {
            public void run() {
                final List<SkinnableEntity> visible = SkinUpdateTracker.this.getNearbyNPCs(player, reset, false);
                for (final SkinnableEntity skinnable : visible) {
                    if (Messaging.isDebugging()) {
                        Messaging.debug("Sending skin from", skinnable.getBukkitEntity(), "to", player, "(" + delay + "t delay, reset", reset + ")");
                    }
                    skinnable.getSkinTracker().updateViewer(player);
                }
            }
        }.runTaskLater(CitizensAPI.getPlugin(), delay);
    }
    
    static {
        CACHE_LOCATION = new Location((World)null, 0.0, 0.0, 0.0);
        NPC_LOCATION = new Location((World)null, 0.0, 0.0, 0.0);
    }
    
    private class NPCNavigationTracker extends BukkitRunnable
    {
        public void run() {
            if (SkinUpdateTracker.this.navigating.isEmpty() || SkinUpdateTracker.this.playerTrackers.isEmpty()) {
                return;
            }
            final List<SkinnableEntity> nearby = new ArrayList<SkinnableEntity>(10);
            final Set<UUID> seen = Sets.newHashSet();
            for (final Player player : Bukkit.getOnlinePlayers()) {
                seen.add(player.getUniqueId());
                if (player.hasMetadata("NPC")) {
                    continue;
                }
                SkinUpdateTracker.this.getNewVisibleNavigating(player, nearby);
                for (final SkinnableEntity skinnable : nearby) {
                    final PlayerTracker tracker = SkinUpdateTracker.this.getTracker(player, false);
                    tracker.fovVisibleSkins.add(skinnable);
                    SkinUpdateTracker.this.updater.queue.offer(new UpdateInfo(player, skinnable));
                }
                nearby.clear();
            }
            SkinUpdateTracker.this.playerTrackers.keySet().removeIf(uuid -> !seen.contains(uuid));
        }
    }
    
    private class NPCNavigationUpdater extends BukkitRunnable
    {
        Queue<UpdateInfo> queue;
        
        private NPCNavigationUpdater() {
            this.queue = new ArrayDeque<UpdateInfo>(20);
        }
        
        public void run() {
            while (!this.queue.isEmpty()) {
                final UpdateInfo info = this.queue.remove();
                info.entity.getSkinTracker().updateViewer(info.player);
            }
        }
    }
    
    private class PlayerTracker
    {
        final Set<SkinnableEntity> fovVisibleSkins;
        boolean hasMoved;
        final Location location;
        float lowerBound;
        int rotationCount;
        float startYaw;
        float upperBound;
        
        PlayerTracker(final Player player) {
            this.fovVisibleSkins = new HashSet<SkinnableEntity>(10);
            this.location = new Location((World)null, 0.0, 0.0, 0.0);
            this.hardReset(player);
        }
        
        void hardReset(final Player player) {
            this.hasMoved = false;
            this.rotationCount = 0;
            final float lowerBound = 0.0f;
            this.startYaw = lowerBound;
            this.upperBound = lowerBound;
            this.lowerBound = lowerBound;
            this.fovVisibleSkins.clear();
            this.reset(player);
        }
        
        void reset(final Player player) {
            player.getLocation(this.location);
            if (this.rotationCount < 3) {
                final float rotationDegrees = Settings.Setting.NPC_SKIN_ROTATION_UPDATE_DEGREES.asFloat();
                final float yaw = Util.clamp(this.location.getYaw());
                this.startYaw = yaw;
                this.upperBound = Util.clamp(yaw + rotationDegrees);
                this.lowerBound = Util.clamp(yaw - rotationDegrees);
                if (this.upperBound == -180.0 && this.startYaw > 0.0f) {
                    this.upperBound = 0.0f;
                }
            }
        }
        
        boolean shouldUpdate(final Player player) {
            final Location currentLoc = player.getLocation(SkinUpdateTracker.CACHE_LOCATION);
            if (!currentLoc.getWorld().equals(this.location.getWorld())) {
                this.hardReset(player);
                return true;
            }
            if (!this.hasMoved) {
                return this.hasMoved = true;
            }
            if (this.rotationCount < 3) {
                final float yaw = Util.clamp(currentLoc.getYaw());
                boolean hasRotated;
                if (this.startYaw - 90.0f < -180.0f || this.startYaw + 90.0f > 180.0f) {
                    hasRotated = (yaw > this.lowerBound && yaw < this.upperBound);
                }
                else {
                    hasRotated = (yaw < this.lowerBound || yaw > this.upperBound);
                }
                if (hasRotated) {
                    ++this.rotationCount;
                    this.reset(player);
                    return true;
                }
            }
            if (currentLoc.distance(this.location) > 25.0) {
                this.reset(player);
                return true;
            }
            return false;
        }
    }
    
    private static class UpdateInfo
    {
        SkinnableEntity entity;
        Player player;
        
        UpdateInfo(final Player player, final SkinnableEntity entity) {
            this.player = player;
            this.entity = entity;
        }
    }
}
