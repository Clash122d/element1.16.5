// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.managers;

import java.util.HashSet;
import java.math.RoundingMode;
import java.math.BigDecimal;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Projectile;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import java.util.Iterator;
import org.bukkit.World;
import org.bukkit.entity.LivingEntity;
import net.diecode.killermoney.functions.CashTransferHandler;
import net.diecode.killermoney.objects.PlayerWorldProperties;
import net.diecode.killermoney.functions.CExpHandler;
import net.diecode.killermoney.functions.CCommandHandler;
import net.diecode.killermoney.functions.CItemHandler;
import net.diecode.killermoney.functions.MoneyHandler;
import net.diecode.killermoney.objects.WorldProperties;
import net.diecode.killermoney.BukkitMain;
import org.bukkit.command.CommandSender;
import net.diecode.killermoney.enums.LanguageString;
import org.bukkit.entity.Player;
import net.diecode.killermoney.configs.DefaultConfig;
import net.diecode.killermoney.functions.AntiFarmingHandler;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.SpawnerSpawnEvent;
import java.util.Set;
import net.diecode.killermoney.objects.EntityDamage;
import java.util.ArrayList;
import java.util.UUID;
import net.diecode.killermoney.objects.EntityProperties;
import org.bukkit.entity.EntityType;
import java.util.HashMap;
import org.bukkit.event.Listener;

public class EntityManager implements Listener
{
    private static final HashMap<EntityType, EntityProperties> entityProperties;
    private static final HashMap<UUID, ArrayList<EntityDamage>> entityDamages;
    public static final Set<UUID> spawnerEntities;
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void onSpawnerSpawn(final SpawnerSpawnEvent event) {
        EntityManager.spawnerEntities.add(event.getEntity().getUniqueId());
    }
    
    @EventHandler
    public void onEntityDeath(final EntityDeathEvent e) {
        final Player killerPlayer = e.getEntity().getKiller();
        Player victimPlayer = null;
        final LivingEntity victim = e.getEntity();
        final World world = victim.getWorld();
        final EntityType victimType = e.getEntityType();
        final EntityProperties ep = getEntityProperties(victimType);
        if (AntiFarmingHandler.getSpawnedEntities().contains(victim.getUniqueId())) {
            AntiFarmingHandler.getSpawnedEntities().remove(victim.getUniqueId());
            return;
        }
        if (!isCriteriaOk(ep, victim.getWorld().getName())) {
            return;
        }
        if (killerPlayer == null) {
            return;
        }
        if (!DefaultConfig.getAllowedGameModes().contains(killerPlayer.getGameMode())) {
            return;
        }
        if (victimType == EntityType.PLAYER) {
            victimPlayer = (Player)victim;
            if (killerPlayer.equals(victimPlayer)) {
                return;
            }
            if (victimPlayer.hasPermission("km.bypass.cashtransfer")) {
                LanguageManager.send((CommandSender)killerPlayer, LanguageString.GENERAL_KILLED_PLAYER_HAS_BYPASS, victimPlayer.getName());
                return;
            }
        }
        if (BukkitMain.getMobArenaHandler() != null && DefaultConfig.isDisableRewardsInArena() && BukkitMain.getMobArenaHandler().isPlayerInArena(killerPlayer)) {
            return;
        }
        for (final WorldProperties wp : ep.getWorldProperties()) {
            if (wp.getWorlds().contains("*") || wp.getWorlds().contains(world.getName())) {
                final ArrayList<EntityDamage> damagers = EntityManager.entityDamages.get(victim.getUniqueId());
                if (wp.getMoneyProperties() != null && wp.getMoneyProperties().isEnabled()) {
                    MoneyHandler.process(wp.getMoneyProperties(), damagers, victim, killerPlayer);
                }
                if (wp.getCItemProperties() != null && wp.getCItemProperties().isEnabled()) {
                    if (!wp.getCItemProperties().isKeepDefaultItems()) {
                        e.getDrops().clear();
                    }
                    CItemHandler.process(wp.getCItemProperties(), victim, killerPlayer, victim.getLocation());
                }
                if (wp.getCCommandProperties() != null && wp.getCCommandProperties().isEnabled()) {
                    CCommandHandler.process(wp.getCCommandProperties(), victim, killerPlayer);
                }
                if (wp.getCExpProperties() != null && wp.getCExpProperties().isEnabled()) {
                    e.setDroppedExp(0);
                    CExpHandler.process(wp.getCExpProperties(), victim.getLocation(), killerPlayer);
                }
                if (!(wp instanceof PlayerWorldProperties)) {
                    continue;
                }
                final PlayerWorldProperties pwp = (PlayerWorldProperties)wp;
                if (pwp.getCashTransferProperties() == null || !pwp.getCashTransferProperties().isEnabled()) {
                    continue;
                }
                CashTransferHandler.process(pwp.getCashTransferProperties(), damagers, killerPlayer, victimPlayer);
            }
        }
        removeEntityFromDamages(victim.getUniqueId());
    }
    
    @EventHandler
    public void onEntityDamage(final EntityDamageByEntityEvent e) {
        final Entity entity2 = e.getEntity();
        if (!(entity2 instanceof LivingEntity)) {
            return;
        }
        final LivingEntity entity = (LivingEntity)entity2;
        Player damager = null;
        final EntityProperties ep = getEntityProperties(entity.getType());
        if (e.getDamager() instanceof final Player player) {
            damager = player;
        }
        final Entity damager2 = e.getDamager();
        if (damager2 instanceof final Projectile shoot) {
            if (shoot.getShooter() instanceof final Player player2) {
                damager = player2;
            }
        }
        if (damager == null) {
            return;
        }
        if (!damager.equals(entity) && isCriteriaOk(ep, entity.getWorld().getName())) {
            increaseDamage(entity, damager.getUniqueId(), e.getDamage());
        }
    }
    
    public static void increaseDamage(final LivingEntity entity, final UUID uuid, double dmg) {
        final UUID euuid = entity.getUniqueId();
        if (entity.getHealth() < dmg) {
            dmg = entity.getHealth();
        }
        final BigDecimal damage = new BigDecimal(dmg).setScale(2, RoundingMode.HALF_EVEN);
        if (EntityManager.entityDamages.containsKey(euuid)) {
            final ArrayList<EntityDamage> damages = EntityManager.entityDamages.get(euuid);
            for (final EntityDamage ed : damages) {
                if (ed.getPlayerUUID().equals(uuid)) {
                    ed.increaseDamage(damage);
                    return;
                }
            }
            damages.add(new EntityDamage(uuid, damage));
        }
        else {
            final ArrayList<EntityDamage> damages = new ArrayList<EntityDamage>();
            damages.add(new EntityDamage(uuid, damage));
            EntityManager.entityDamages.put(euuid, damages);
        }
    }
    
    public static void removeEntityFromDamages(final UUID euuid) {
        EntityManager.entityDamages.remove(euuid);
    }
    
    public static boolean isCriteriaOk(final EntityProperties ep, final String world) {
        if (ep == null) {
            return false;
        }
        for (final WorldProperties wp : ep.getWorldProperties()) {
            if (wp.getWorlds().contains("*") || wp.getWorlds().contains(world)) {
                return true;
            }
        }
        return false;
    }
    
    public static String getEntityName(final EntityType entityType) {
        final EntityProperties entityProperties = getEntityProperties(entityType);
        if (entityProperties == null) {
            return entityType.name();
        }
        return entityProperties.getEntityName();
    }
    
    public static HashMap<EntityType, EntityProperties> getEntityProperties() {
        return EntityManager.entityProperties;
    }
    
    public static EntityProperties getEntityProperties(final EntityType entityType) {
        return EntityManager.entityProperties.get(entityType);
    }
    
    public static WorldProperties getWorldProperties(final EntityProperties entityProperties, final String world) {
        for (final WorldProperties wp : entityProperties.getWorldProperties()) {
            if (wp.getWorlds().contains("*") || wp.getWorlds().contains(world)) {
                return wp;
            }
        }
        return null;
    }
    
    public static HashMap<UUID, ArrayList<EntityDamage>> getEntityDamages() {
        return EntityManager.entityDamages;
    }
    
    static {
        entityProperties = new HashMap<EntityType, EntityProperties>();
        entityDamages = new HashMap<UUID, ArrayList<EntityDamage>>();
        spawnerEntities = new HashSet<UUID>();
    }
}
