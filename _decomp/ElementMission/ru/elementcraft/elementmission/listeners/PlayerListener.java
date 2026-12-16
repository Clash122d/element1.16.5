// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmission.listeners;

import lombok.Generated;
import com.projectkorra.projectkorra.event.EntityBendingDeathEvent;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.AreaEffectCloud;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.elementmission.repository.WrappedCache;
import org.bukkit.entity.Player;
import ru.elementcraft.elementmission.repository.entity.MissionEntity;
import java.util.concurrent.ForkJoinPool;
import org.bukkit.event.player.PlayerJoinEvent;
import ru.elementcraft.elementmission.repository.MissionRepository;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    private final MissionRepository missionRepository;
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerJoinEvent(final PlayerJoinEvent e) {
        final Player player = e.getPlayer();
        final WrappedCache wrapper = this.missionRepository.getCachedMissionEntityByUUID(player.getUniqueId());
        ForkJoinPool.commonPool().execute(() -> {
            final MissionEntity missionEntity = this.missionRepository.getByUUID(player.getUniqueId());
            final String address = player.getAddress().getHostString();
            missionEntity.setAddress(address);
            final List<MissionEntity> sameAddresses = this.missionRepository.getMissionEntitiesByAddress(address);
            int found = 0;
            sameAddresses.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final MissionEntity entity = iterator.next();
                if (entity.getUuid().equals(player.getUniqueId())) {
                    continue;
                }
                else if (entity.isMultiAccount()) {
                    continue;
                }
                else {
                    ++found;
                }
            }
            if (found > 0) {
                missionEntity.setMultiAccount(true);
            }
            wrapper.setData(missionEntity);
            this.missionRepository.save(missionEntity);
        });
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerQuitEvent(final PlayerQuitEvent e) {
        final Player player = e.getPlayer();
        final WrappedCache wrapper = this.missionRepository.getCachedMissionEntityByUUID(player.getUniqueId());
        ForkJoinPool.commonPool().execute(() -> {
            final MissionEntity missionEntity = wrapper.getData();
            if (missionEntity != null) {
                this.missionRepository.save(missionEntity);
            }
        });
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onEntityDamageByEntityEvent(final EntityDamageByEntityEvent e) {
        if (e.isCancelled()) {
            return;
        }
        LivingEntity entity = null;
        final Entity entity2 = e.getEntity();
        if (entity2 instanceof final LivingEntity livingEntity2) {
            final LivingEntity livingEntity = entity = livingEntity2;
        }
        if (entity == null) {
            return;
        }
        if (entity.isDead()) {
            return;
        }
        if (entity.hasMetadata("NPC")) {
            return;
        }
        Player damager = null;
        if (e.getDamager() instanceof final Player player3) {
            damager = player3;
        }
        else {
            final Entity damager2 = e.getDamager();
            if (damager2 instanceof final AreaEffectCloud afc) {
                if (afc.getSource() instanceof final Player player) {
                    damager = player;
                }
            }
            else {
                final Entity damager3 = e.getDamager();
                if (damager3 instanceof final Projectile proj) {
                    if (proj.getShooter() instanceof final Player player2) {
                        damager = player2;
                    }
                }
            }
        }
        if (damager == null) {
            return;
        }
        if (!damager.isOnline()) {
            return;
        }
        if (damager.hasMetadata("NPC")) {
            return;
        }
        if (damager.isDead()) {
            return;
        }
        if (entity == damager) {
            return;
        }
        if (e.getFinalDamage() <= 0.0) {
            return;
        }
        if (e.getFinalDamage() < entity.getHealth()) {
            return;
        }
        final WrappedCache cache = this.missionRepository.getCachedMissionEntityByUUID(damager.getUniqueId());
        final MissionEntity missionEntity = cache.getData();
        if (missionEntity != null) {
            missionEntity.getOrCreateEntityKill(entity.getType()).increment();
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onEntityBendingDeathEvent(final EntityBendingDeathEvent e) {
        final Entity entity = e.getEntity();
        final Player damager = e.getAttacker();
        if (damager == null) {
            return;
        }
        final WrappedCache cache = this.missionRepository.getCachedMissionEntityByUUID(damager.getUniqueId());
        final MissionEntity missionEntity = cache.getData();
        if (missionEntity != null) {
            missionEntity.getOrCreateEntityMagicKill(entity.getType()).increment();
        }
    }
    
    @Generated
    public PlayerListener(final MissionRepository missionRepository) {
        this.missionRepository = missionRepository;
    }
}
