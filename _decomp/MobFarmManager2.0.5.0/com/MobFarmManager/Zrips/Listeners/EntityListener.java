// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips.Listeners;

import org.bukkit.event.EventPriority;
import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import com.MobFarmManager.Zrips.Util.EntityTypeContainer;
import org.bukkit.World;
import org.bukkit.entity.LivingEntity;
import org.bukkit.Chunk;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import net.Zrips.CMILib.Version.Version;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import java.util.List;
import org.bukkit.entity.Entity;
import java.util.NoSuchElementException;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import com.MobFarmManager.Zrips.MFM;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.Listener;

public class EntityListener implements Listener
{
    @EventHandler
    public void onCreatureSpawnEvent(final CreatureSpawnEvent creatureSpawnEvent) {
        if (creatureSpawnEvent.isCancelled()) {
            return;
        }
        if (!MFM.getInstance().getConfigManager().isCheckOnEntitySpawn()) {
            return;
        }
        if (creatureSpawnEvent.getSpawnReason() == CreatureSpawnEvent.SpawnReason.SLIME_SPLIT) {
            return;
        }
        if (!MFM.getInstance().getSpawnReasonManager().isThisReasonToCheck(creatureSpawnEvent.getSpawnReason().toString())) {
            return;
        }
        try {
            if (!creatureSpawnEvent.getLocation().getWorld().isChunkLoaded(creatureSpawnEvent.getLocation().getBlockX() / 16, creatureSpawnEvent.getLocation().getBlockZ() / 16)) {
                return;
            }
        }
        catch (final Throwable t) {}
        final Chunk chunk = creatureSpawnEvent.getLocation().getChunk();
        final LivingEntity entity = creatureSpawnEvent.getEntity();
        final ArrayList list = new ArrayList();
        if (MFM.getInstance().getConfigManager().isGroupChunks()) {
            final World world = creatureSpawnEvent.getEntity().getLocation().getWorld();
            final Chunk chunk2 = creatureSpawnEvent.getEntity().getLocation().getChunk();
            int groupChunksRadius = MFM.getInstance().getConfigManager().getGroupChunksRadius();
            if (groupChunksRadius < 0) {
                groupChunksRadius = 0;
            }
            for (int i = chunk2.getX() + groupChunksRadius; i >= chunk2.getX() - groupChunksRadius; --i) {
                for (int j = chunk2.getZ() + groupChunksRadius; j >= chunk2.getZ() - groupChunksRadius; --j) {
                    try {
                        if (!world.isChunkLoaded(i, j)) {
                            continue;
                        }
                    }
                    catch (final Throwable t2) {}
                    try {
                        final Entity[] entities = world.getChunkAt(i, j).getEntities();
                        if (entities.length > 0) {
                            list.addAll(Arrays.asList(entities));
                        }
                    }
                    catch (final NoSuchElementException ex) {}
                }
            }
        }
        else {
            try {
                if (chunk.getEntities().length > 0) {
                    list.addAll(Arrays.asList(chunk.getEntities()));
                }
            }
            catch (final NoSuchElementException ex2) {
                return;
            }
        }
        if (creatureSpawnEvent.getEntity() != null) {
            list.add(creatureSpawnEvent.getEntity());
        }
        if (creatureSpawnEvent.getSpawnReason() == CreatureSpawnEvent.SpawnReason.NATURAL) {
            final EntityTypeContainer typeContainer = MFM.getInstance().getEntityTypeManager().getTypeContainer((Entity)entity);
            if (typeContainer != null && !typeContainer.isNaturalSpawn()) {
                creatureSpawnEvent.setCancelled(true);
                return;
            }
        }
        if (MFM.getInstance().getChunkManager().CheckChunk(list, (Entity)entity, null, null, false, null).isSame()) {
            if (Version.isCurrentEqualOrHigher(Version.v1_16_R1) && creatureSpawnEvent.getSpawnReason().toString().equalsIgnoreCase("DEFAULT")) {
                Bukkit.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)MFM.getInstance(), () -> creatureSpawnEvent2.getEntity().remove(), 5L);
                return;
            }
            creatureSpawnEvent.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void CreatureSpawnEvent(final CreatureSpawnEvent creatureSpawnEvent) {
        if (!MFM.getInstance().getConfigManager().isPreventIronGolemSpawn()) {
            return;
        }
        if (creatureSpawnEvent.getSpawnReason().equals((Object)CreatureSpawnEvent.SpawnReason.VILLAGE_DEFENSE) && creatureSpawnEvent.getEntityType() == EntityType.IRON_GOLEM) {
            creatureSpawnEvent.setCancelled(true);
        }
    }
}
