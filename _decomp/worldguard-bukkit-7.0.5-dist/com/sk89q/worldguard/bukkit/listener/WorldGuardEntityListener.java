// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener;

import org.bukkit.event.vehicle.VehicleEnterEvent;
import org.bukkit.event.entity.EntityBreakDoorEvent;
import org.bukkit.entity.Enderman;
import org.bukkit.entity.FallingBlock;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.entity.EntityRegainHealthEvent;
import org.bukkit.event.entity.CreeperPowerEvent;
import org.bukkit.event.entity.PigZapEvent;
import org.bukkit.event.entity.EntityTransformEvent;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldguard.protection.regions.ProtectedCuboidRegion;
import com.sk89q.worldedit.math.BlockVector3;
import org.bukkit.block.BlockState;
import org.bukkit.event.world.PortalCreateEvent;
import com.sk89q.worldguard.protection.flags.Flag;
import java.util.Set;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.entity.EntityType;
import org.bukkit.event.entity.ExplosionPrimeEvent;
import java.util.Iterator;
import org.bukkit.World;
import org.bukkit.Location;
import org.bukkit.entity.Wither;
import org.bukkit.entity.EnderDragon;
import com.sk89q.worldguard.bukkit.BukkitWorldConfiguration;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.inventory.ItemStack;
import com.sk89q.worldguard.protection.regions.RegionQuery;
import org.bukkit.projectiles.ProjectileSource;
import com.sk89q.worldguard.bukkit.util.Entities;
import org.bukkit.entity.WitherSkull;
import org.bukkit.entity.Fireball;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import org.bukkit.entity.Tameable;
import org.bukkit.entity.Creeper;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.minecart.ExplosiveMinecart;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.ItemFrame;
import org.bukkit.entity.Projectile;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import com.sk89q.worldguard.protection.flags.StateFlag;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.entity.Wolf;
import org.bukkit.event.entity.EntityDamageByBlockEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import com.sk89q.worldguard.config.WorldConfiguration;
import com.sk89q.worldguard.config.ConfigurationManager;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.Material;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import org.bukkit.event.entity.EntityInteractEvent;
import org.bukkit.plugin.Plugin;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import org.bukkit.event.Listener;

public class WorldGuardEntityListener implements Listener
{
    private WorldGuardPlugin plugin;
    
    public WorldGuardEntityListener(final WorldGuardPlugin plugin) {
        this.plugin = plugin;
    }
    
    public void registerEvents() {
        this.plugin.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)this.plugin);
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onEntityInteract(final EntityInteractEvent event) {
        final Entity entity = event.getEntity();
        final Block block = event.getBlock();
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(entity.getWorld()));
        if (block.getType() == Material.FARMLAND && wcfg.disableCreatureCropTrampling) {
            event.setCancelled(true);
            return;
        }
        if (block.getType() == Material.TURTLE_EGG && wcfg.disableCreatureTurtleEggTrampling) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH)
    public void onEntityDeath(final EntityDeathEvent event) {
        final WorldConfiguration wcfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager().get(BukkitAdapter.adapt(event.getEntity().getWorld()));
        if (event instanceof PlayerDeathEvent && wcfg.disableDeathMessages) {
            ((PlayerDeathEvent)event).setDeathMessage("");
        }
    }
    
    private void onEntityDamageByBlock(final EntityDamageByBlockEvent event) {
        final Entity defender = event.getEntity();
        final EntityDamageEvent.DamageCause type = event.getCause();
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(defender.getWorld()));
        if (defender instanceof Wolf && ((Wolf)defender).isTamed()) {
            if (wcfg.antiWolfDumbness && type != EntityDamageEvent.DamageCause.VOID) {
                event.setCancelled(true);
            }
        }
        else if (defender instanceof Player) {
            final Player player = (Player)defender;
            final LocalPlayer localPlayer = WorldGuardPlugin.inst().wrapPlayer(player);
            if (wcfg.disableLavaDamage && type == EntityDamageEvent.DamageCause.LAVA) {
                event.setCancelled(true);
                player.setFireTicks(0);
                return;
            }
            if (wcfg.disableContactDamage && type == EntityDamageEvent.DamageCause.CONTACT) {
                event.setCancelled(true);
                return;
            }
            if (wcfg.teleportOnVoid && type == EntityDamageEvent.DamageCause.VOID) {
                localPlayer.findFreePosition();
                if (wcfg.safeFallOnVoid) {
                    localPlayer.resetFallDistance();
                }
                event.setCancelled(true);
                return;
            }
            if (wcfg.disableVoidDamage && type == EntityDamageEvent.DamageCause.VOID) {
                event.setCancelled(true);
                return;
            }
            if (type == EntityDamageEvent.DamageCause.BLOCK_EXPLOSION && (wcfg.disableExplosionDamage || wcfg.blockOtherExplosions || (wcfg.explosionFlagCancellation && !StateFlag.test(WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().queryState(localPlayer.getLocation(), (RegionAssociable)null, Flags.OTHER_EXPLOSION))))) {
                event.setCancelled(true);
            }
        }
        else if (type == EntityDamageEvent.DamageCause.BLOCK_EXPLOSION && (wcfg.blockOtherExplosions || (wcfg.explosionFlagCancellation && !StateFlag.test(WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().queryState(BukkitAdapter.adapt(defender.getLocation()), (RegionAssociable)null, Flags.OTHER_EXPLOSION))))) {
            event.setCancelled(true);
        }
    }
    
    private void onEntityDamageByEntity(final EntityDamageByEntityEvent event) {
        if (event.getDamager() instanceof Projectile) {
            this.onEntityDamageByProjectile(event);
            return;
        }
        final Entity attacker = event.getDamager();
        final Entity defender = event.getEntity();
        final WorldConfiguration wcfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager().get(BukkitAdapter.adapt(defender.getWorld()));
        if (defender instanceof ItemFrame) {
            if (this.checkItemFrameProtection(attacker, (ItemFrame)defender)) {
                event.setCancelled(true);
                return;
            }
        }
        else if (defender instanceof ArmorStand && !(attacker instanceof Player) && wcfg.blockEntityArmorStandDestroy) {
            event.setCancelled(true);
            return;
        }
        if (attacker instanceof EnderCrystal && wcfg.useRegions && wcfg.explosionFlagCancellation && !WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().getApplicableRegions(BukkitAdapter.adapt(defender.getLocation())).testState(null, Flags.OTHER_EXPLOSION)) {
            event.setCancelled(true);
            return;
        }
        if (defender instanceof Player) {
            final Player player = (Player)defender;
            final LocalPlayer localPlayer = this.plugin.wrapPlayer(player);
            if (wcfg.disableLightningDamage && event.getCause() == EntityDamageEvent.DamageCause.LIGHTNING) {
                event.setCancelled(true);
                return;
            }
            if (wcfg.disableExplosionDamage) {
                switch (event.getCause()) {
                    case BLOCK_EXPLOSION:
                    case ENTITY_EXPLOSION: {
                        event.setCancelled(true);
                        return;
                    }
                }
            }
            if (attacker != null) {
                if ((attacker instanceof TNTPrimed || attacker instanceof ExplosiveMinecart) && wcfg.blockTNTExplosions) {
                    event.setCancelled(true);
                    return;
                }
                if (attacker instanceof LivingEntity && !(attacker instanceof Player)) {
                    if (attacker instanceof Creeper && wcfg.blockCreeperExplosions) {
                        event.setCancelled(true);
                        return;
                    }
                    if (wcfg.disableMobDamage) {
                        event.setCancelled(true);
                        return;
                    }
                    if (wcfg.useRegions) {
                        final ApplicableRegionSet set = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().getApplicableRegions(localPlayer.getLocation());
                        if (!set.testState(localPlayer, Flags.MOB_DAMAGE) && !(attacker instanceof Tameable)) {
                            event.setCancelled(true);
                        }
                    }
                }
            }
        }
    }
    
    private void onEntityDamageByProjectile(final EntityDamageByEntityEvent event) {
        final Entity defender = event.getEntity();
        final ProjectileSource source = ((Projectile)event.getDamager()).getShooter();
        if (source instanceof LivingEntity) {
            final Entity attacker = (Entity)source;
            final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
            final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(defender.getWorld()));
            if (defender instanceof Player) {
                final Player player = (Player)defender;
                final LocalPlayer localPlayer = this.plugin.wrapPlayer(player);
                if (!(attacker instanceof Player)) {
                    if (wcfg.disableMobDamage) {
                        event.setCancelled(true);
                        return;
                    }
                    if (wcfg.useRegions && !WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().getApplicableRegions(localPlayer.getLocation()).testState(localPlayer, Flags.MOB_DAMAGE)) {
                        event.setCancelled(true);
                        return;
                    }
                    if (event.getDamager() instanceof Fireball) {
                        final Fireball fireball = (Fireball)event.getDamager();
                        if (fireball instanceof WitherSkull) {
                            if (wcfg.blockWitherSkullExplosions) {
                                event.setCancelled(true);
                                return;
                            }
                        }
                        else if (wcfg.blockFireballExplosions) {
                            event.setCancelled(true);
                            return;
                        }
                        if (wcfg.useRegions) {
                            final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
                            if (!query.testState(localPlayer.getLocation(), localPlayer, Flags.GHAST_FIREBALL) && wcfg.explosionFlagCancellation) {
                                event.setCancelled(true);
                            }
                        }
                    }
                }
            }
            else if (defender instanceof ItemFrame) {
                if (this.checkItemFrameProtection(attacker, (ItemFrame)defender)) {
                    event.setCancelled(true);
                }
            }
            else if (defender instanceof ArmorStand && Entities.isNonPlayerCreature(attacker) && wcfg.blockEntityArmorStandDestroy) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onEntityDamage(final EntityDamageEvent event) {
        if (event instanceof EntityDamageByEntityEvent) {
            this.onEntityDamageByEntity((EntityDamageByEntityEvent)event);
            return;
        }
        if (event instanceof EntityDamageByBlockEvent) {
            this.onEntityDamageByBlock((EntityDamageByBlockEvent)event);
            return;
        }
        final Entity defender = event.getEntity();
        final EntityDamageEvent.DamageCause type = event.getCause();
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(defender.getWorld()));
        if (defender instanceof Wolf && ((Wolf)defender).isTamed()) {
            if (wcfg.antiWolfDumbness) {
                event.setCancelled(true);
            }
        }
        else if (defender instanceof Player) {
            final Player player = (Player)defender;
            final LocalPlayer localPlayer = WorldGuardPlugin.inst().wrapPlayer(player);
            if (type == EntityDamageEvent.DamageCause.WITHER) {
                if (wcfg.disableMobDamage) {
                    event.setCancelled(true);
                    return;
                }
                if (wcfg.useRegions) {
                    final ApplicableRegionSet set = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().getApplicableRegions(localPlayer.getLocation());
                    if (!set.testState(this.plugin.wrapPlayer(player), Flags.MOB_DAMAGE)) {
                        event.setCancelled(true);
                        return;
                    }
                }
            }
            if (type == EntityDamageEvent.DamageCause.DROWNING && cfg.hasAmphibiousMode(localPlayer)) {
                player.setRemainingAir(player.getMaximumAir());
                event.setCancelled(true);
                return;
            }
            final ItemStack helmet = player.getInventory().getHelmet();
            if (type == EntityDamageEvent.DamageCause.DROWNING && wcfg.pumpkinScuba && helmet != null && (helmet.getType() == Material.CARVED_PUMPKIN || helmet.getType() == Material.JACK_O_LANTERN)) {
                player.setRemainingAir(player.getMaximumAir());
                event.setCancelled(true);
                return;
            }
            if (wcfg.disableFallDamage && type == EntityDamageEvent.DamageCause.FALL) {
                event.setCancelled(true);
                return;
            }
            if (wcfg.disableFireDamage && (type == EntityDamageEvent.DamageCause.FIRE || type == EntityDamageEvent.DamageCause.FIRE_TICK)) {
                event.setCancelled(true);
                return;
            }
            if (wcfg.disableDrowningDamage && type == EntityDamageEvent.DamageCause.DROWNING) {
                player.setRemainingAir(player.getMaximumAir());
                event.setCancelled(true);
                return;
            }
            if (wcfg.teleportOnSuffocation && type == EntityDamageEvent.DamageCause.SUFFOCATION) {
                localPlayer.findFreePosition();
                event.setCancelled(true);
                return;
            }
            if (wcfg.disableSuffocationDamage && type == EntityDamageEvent.DamageCause.SUFFOCATION) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onEntityExplode(final EntityExplodeEvent event) {
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final Location l = event.getLocation();
        final World world = l.getWorld();
        final BukkitWorldConfiguration wcfg = (BukkitWorldConfiguration)cfg.get(BukkitAdapter.adapt(world));
        final Entity ent = event.getEntity();
        if (cfg.activityHaltToggle) {
            ent.remove();
            event.setCancelled(true);
            return;
        }
        if (ent instanceof Creeper) {
            if (wcfg.blockCreeperExplosions) {
                event.setCancelled(true);
                return;
            }
            if (wcfg.blockCreeperBlockDamage) {
                event.blockList().clear();
                return;
            }
        }
        else if (ent instanceof EnderDragon) {
            if (wcfg.blockEnderDragonBlockDamage) {
                event.blockList().clear();
                return;
            }
        }
        else if (ent instanceof TNTPrimed || ent instanceof ExplosiveMinecart) {
            if (wcfg.blockTNTExplosions) {
                event.setCancelled(true);
                return;
            }
            if (wcfg.blockTNTBlockDamage) {
                event.blockList().clear();
                return;
            }
        }
        else if (ent instanceof Fireball) {
            if (ent instanceof WitherSkull) {
                if (wcfg.blockWitherSkullExplosions) {
                    event.setCancelled(true);
                    return;
                }
                if (wcfg.blockWitherSkullBlockDamage) {
                    event.blockList().clear();
                    return;
                }
            }
            else {
                if (wcfg.blockFireballExplosions) {
                    event.setCancelled(true);
                    return;
                }
                if (wcfg.blockFireballBlockDamage) {
                    event.blockList().clear();
                    return;
                }
            }
            if (wcfg.useRegions) {
                for (final Block block : event.blockList()) {
                    if (!WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().getApplicableRegions(BukkitAdapter.adapt(block.getLocation())).testState(null, Flags.GHAST_FIREBALL)) {
                        event.blockList().clear();
                        if (wcfg.explosionFlagCancellation) {
                            event.setCancelled(true);
                        }
                        return;
                    }
                }
            }
        }
        else if (ent instanceof Wither) {
            if (wcfg.blockWitherExplosions) {
                event.setCancelled(true);
                return;
            }
            if (wcfg.blockWitherBlockDamage) {
                event.blockList().clear();
                return;
            }
            if (wcfg.useRegions) {
                for (final Block block : event.blockList()) {
                    if (!StateFlag.test(WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().queryState(BukkitAdapter.adapt(block.getLocation()), (RegionAssociable)null, Flags.WITHER_DAMAGE))) {
                        event.blockList().clear();
                        event.setCancelled(true);
                        return;
                    }
                }
            }
        }
        else {
            if (wcfg.blockOtherExplosions) {
                event.setCancelled(true);
                return;
            }
            if (wcfg.useRegions) {
                for (final Block block : event.blockList()) {
                    if (!WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().getApplicableRegions(BukkitAdapter.adapt(block.getLocation())).testState(null, Flags.OTHER_EXPLOSION)) {
                        event.blockList().clear();
                        if (wcfg.explosionFlagCancellation) {
                            event.setCancelled(true);
                        }
                        return;
                    }
                }
            }
        }
        if (wcfg.signChestProtection) {
            for (final Block block : event.blockList()) {
                if (wcfg.isChestProtected(BukkitAdapter.adapt(block.getLocation()))) {
                    event.blockList().clear();
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onExplosionPrime(final ExplosionPrimeEvent event) {
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(event.getEntity().getWorld()));
        final Entity ent = event.getEntity();
        if (cfg.activityHaltToggle) {
            ent.remove();
            event.setCancelled(true);
            return;
        }
        if (event.getEntityType() == EntityType.WITHER) {
            if (wcfg.blockWitherExplosions) {
                event.setCancelled(true);
            }
        }
        else if (event.getEntityType() == EntityType.WITHER_SKULL) {
            if (wcfg.blockWitherSkullExplosions) {
                event.setCancelled(true);
            }
        }
        else if (event.getEntityType() == EntityType.FIREBALL) {
            if (wcfg.blockFireballExplosions) {
                event.setCancelled(true);
            }
        }
        else if (event.getEntityType() == EntityType.CREEPER) {
            if (wcfg.blockCreeperExplosions) {
                event.setCancelled(true);
            }
        }
        else if ((event.getEntityType() == EntityType.PRIMED_TNT || event.getEntityType() == EntityType.MINECART_TNT) && wcfg.blockTNTExplosions) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onCreatureSpawn(final CreatureSpawnEvent event) {
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        if (cfg.activityHaltToggle) {
            event.setCancelled(true);
            return;
        }
        final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(event.getEntity().getWorld()));
        if (!wcfg.blockPluginSpawning && event.getSpawnReason() == CreatureSpawnEvent.SpawnReason.CUSTOM) {
            return;
        }
        if (Entities.isConsideredBuildingIfUsed((Entity)event.getEntity())) {
            return;
        }
        if (wcfg.allowTamedSpawns && event.getEntity() instanceof Tameable && ((Tameable)event.getEntity()).isTamed()) {
            return;
        }
        final EntityType entityType = event.getEntityType();
        final com.sk89q.worldedit.world.entity.EntityType weEntityType = BukkitAdapter.adapt(entityType);
        if (weEntityType != null && wcfg.blockCreatureSpawn.contains(weEntityType)) {
            event.setCancelled(true);
            return;
        }
        final Location eventLoc = event.getLocation();
        if (wcfg.useRegions && cfg.useRegionsCreatureSpawnEvent) {
            final ApplicableRegionSet set = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().getApplicableRegions(BukkitAdapter.adapt(eventLoc));
            if (!set.testState(null, Flags.MOB_SPAWNING)) {
                event.setCancelled(true);
                return;
            }
            final Set<com.sk89q.worldedit.world.entity.EntityType> entityTypes = set.queryValue(null, (Flag<Set<com.sk89q.worldedit.world.entity.EntityType>>)Flags.DENY_SPAWN);
            if (entityTypes != null && weEntityType != null && entityTypes.contains(weEntityType)) {
                event.setCancelled(true);
                return;
            }
        }
        if (wcfg.blockGroundSlimes && entityType == EntityType.SLIME && eventLoc.getY() >= 60.0 && event.getSpawnReason() == CreatureSpawnEvent.SpawnReason.NATURAL) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onCreatePortal(final PortalCreateEvent event) {
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final com.sk89q.worldedit.world.World world = BukkitAdapter.adapt(event.getWorld());
        final WorldConfiguration wcfg = cfg.get(world);
        if (wcfg.regionNetherPortalProtection && event.getReason() == PortalCreateEvent.CreateReason.NETHER_PAIR && !event.getBlocks().isEmpty()) {
            final RegionManager regionManager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(world);
            if (regionManager == null) {
                return;
            }
            LocalPlayer associable = null;
            if (event.getEntity() instanceof Player) {
                associable = this.plugin.wrapPlayer((Player)event.getEntity());
                if (WorldGuard.getInstance().getPlatform().getSessionManager().hasBypass(associable, world)) {
                    return;
                }
            }
            BlockVector3 min = null;
            BlockVector3 max = null;
            for (final BlockState block : event.getBlocks()) {
                final BlockVector3 loc = BlockVector3.at(block.getX(), block.getY(), block.getZ());
                min = ((min == null) ? loc : loc.getMinimum(min));
                max = ((max == null) ? loc : loc.getMaximum(max));
            }
            final ProtectedCuboidRegion target = new ProtectedCuboidRegion("__portal_check", true, min, max);
            final ApplicableRegionSet regions = regionManager.getApplicableRegions(target);
            if (!regions.testState(associable, Flags.BUILD, Flags.BLOCK_PLACE)) {
                if (associable != null) {
                    associable.print("Destination is an a protected area.");
                }
                event.setCancelled(true);
            }
        }
        if (event.getEntity() instanceof EnderDragon && wcfg.blockEnderDragonPortalCreation) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onEntityTransform(final EntityTransformEvent event) {
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final Entity entity = event.getEntity();
        final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(entity.getWorld()));
        final EntityType type = entity.getType();
        if (wcfg.disableVillagerZap && type == EntityType.VILLAGER && event.getTransformReason() == EntityTransformEvent.TransformReason.LIGHTNING) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onPigZap(final PigZapEvent event) {
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final Entity entity = (Entity)event.getEntity();
        final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(entity.getWorld()));
        if (wcfg.disablePigZap) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onCreeperPower(final CreeperPowerEvent event) {
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(event.getEntity().getWorld()));
        if (wcfg.disableCreeperPower) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onEntityRegainHealth(final EntityRegainHealthEvent event) {
        final EntityRegainHealthEvent.RegainReason regainReason = event.getRegainReason();
        if (regainReason != EntityRegainHealthEvent.RegainReason.REGEN && regainReason != EntityRegainHealthEvent.RegainReason.SATIATED) {
            return;
        }
        final Entity ent = event.getEntity();
        final World world = ent.getWorld();
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(world));
        if (wcfg.disableHealthRegain) {
            event.setCancelled(true);
            return;
        }
        if (wcfg.useRegions && ent instanceof Player && !WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().testState(BukkitAdapter.adapt(ent.getLocation()), WorldGuardPlugin.inst().wrapPlayer((Player)ent), Flags.HEALTH_REGEN)) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onFoodChange(final FoodLevelChangeEvent event) {
        if (event.getItem() != null) {
            return;
        }
        final HumanEntity ent = event.getEntity();
        if (!(ent instanceof Player)) {
            return;
        }
        final LocalPlayer player = WorldGuardPlugin.inst().wrapPlayer((Player)ent);
        if (event.getFoodLevel() > player.getFoodLevel()) {
            return;
        }
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = cfg.get(player.getWorld());
        if (wcfg.useRegions && !WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().testState(player.getLocation(), player, Flags.HUNGER_DRAIN)) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onEntityChangeBlock(final EntityChangeBlockEvent event) {
        final Entity ent = event.getEntity();
        final Block block = event.getBlock();
        final Location location = block.getLocation();
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(ent.getWorld()));
        if (ent instanceof FallingBlock) {
            final Material id = event.getBlock().getType();
            if (id == Material.GRAVEL && wcfg.noPhysicsGravel) {
                event.setCancelled(true);
                return;
            }
            if (id == Material.SAND && wcfg.noPhysicsSand) {
                event.setCancelled(true);
            }
        }
        else if (ent instanceof Enderman) {
            if (wcfg.disableEndermanGriefing) {
                event.setCancelled(true);
            }
        }
        else if (ent.getType() == EntityType.WITHER) {
            if (wcfg.blockWitherBlockDamage || wcfg.blockWitherExplosions) {
                event.setCancelled(true);
                return;
            }
            if (wcfg.useRegions && !StateFlag.test(WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().queryState(BukkitAdapter.adapt(location), (RegionAssociable)null, Flags.WITHER_DAMAGE))) {
                event.setCancelled(true);
            }
        }
        else if (event instanceof EntityBreakDoorEvent && wcfg.blockZombieDoorDestruction) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onVehicleEnter(final VehicleEnterEvent event) {
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(event.getEntered().getWorld()));
        if (wcfg.blockEntityVehicleEntry && !(event.getEntered() instanceof Player)) {
            event.setCancelled(true);
        }
    }
    
    private boolean checkItemFrameProtection(final Entity attacker, final ItemFrame defender) {
        final World world = attacker.getWorld();
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(world));
        return (wcfg.useRegions && !(attacker instanceof Player) && !StateFlag.test(WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().queryState(BukkitAdapter.adapt(defender.getLocation()), (RegionAssociable)null, Flags.ENTITY_ITEM_FRAME_DESTROY))) || (wcfg.blockEntityItemFrameDestroy && !(attacker instanceof Player));
    }
}
