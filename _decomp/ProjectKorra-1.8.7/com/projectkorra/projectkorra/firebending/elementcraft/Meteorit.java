// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.skills.fire.MeteoritConfig;
import org.bukkit.event.HandlerList;
import org.bukkit.WorldBorder;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.block.Block;
import java.util.HashSet;
import org.bukkit.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Projectile;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.Particle;
import org.bukkit.util.Vector;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.bukkit.Material;
import java.util.Set;
import org.bukkit.Location;
import org.bukkit.entity.Fireball;
import org.bukkit.event.Listener;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.FireAbility;

public class Meteorit extends FireAbility implements Upgradeable, Listener
{
    private int level;
    private final double speed = 0.75;
    private final long cooldown;
    private final double damage;
    private final int explosionRadius = 2;
    private final double maxDistance = 30.0;
    private final int maxTicks = 50;
    private final int forceExplodeAfterTicks = 70;
    private Fireball fireball;
    private int ticksTravelled;
    private boolean hasExploded;
    private Location startLocation;
    private Location lastFireballLocation;
    private int stuckTicks;
    private static final int MAX_STUCK_TICKS = 15;
    private static final double MIN_MOVEMENT_DISTANCE = 0.1;
    private static final Set<Material> ABSOLUTELY_PROTECTED_BLOCKS;
    
    public Meteorit(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.cooldown = this.getSkillConfig().getCooldown();
        this.damage = this.getSkillConfig().getDamage(this.level);
        this.ticksTravelled = 0;
        this.hasExploded = false;
        this.lastFireballLocation = null;
        this.stuckTicks = 0;
        if (!this.isPlayerCanBend()) {
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(player, "Meteorit", player.getLocation())) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        this.fireball = (Fireball)player.launchProjectile((Class)Fireball.class);
        final Vector direction = player.getEyeLocation().getDirection();
        this.fireball.setDirection(direction);
        this.fireball.setVelocity(direction.multiply(0.75));
        this.fireball.setIsIncendiary(false);
        this.fireball.setYield(0.0f);
        this.startLocation = player.getLocation().clone();
        ProjectKorra.plugin.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)ProjectKorra.plugin);
        this.start();
    }
    
    public void progress() {
        if (this.fireball == null || !this.fireball.isValid() || this.hasExploded) {
            this.remove();
            return;
        }
        ++this.ticksTravelled;
        final Location currentLocation = this.fireball.getLocation();
        if (this.ticksTravelled % 3 == 0) {
            currentLocation.getWorld().spawnParticle(Particle.FLAME, currentLocation, 3, 0.2, 0.2, 0.2, 0.02);
            currentLocation.getWorld().spawnParticle(Particle.LAVA, currentLocation, 1);
        }
        if (this.ticksTravelled >= 70) {
            this.explode(currentLocation, "maximum time reached");
            return;
        }
        final double distanceFromStart = this.startLocation.distance(currentLocation);
        if (distanceFromStart >= 30.0) {
            this.explode(currentLocation, "maximum distance reached");
            return;
        }
        if (this.ticksTravelled >= 50) {
            this.explode(currentLocation, "standard lifetime exceeded");
            return;
        }
        if (this.isOutOfWorldBounds(currentLocation)) {
            this.explode(currentLocation, "out of world bounds");
            return;
        }
        if (this.isFireballStuck(currentLocation)) {
            this.explode(currentLocation, "fireball stuck");
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this.player, "Meteorit", currentLocation)) {
            this.remove();
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH)
    public void onProjectileHit(final ProjectileHitEvent event) {
        final Projectile entity = event.getEntity();
        if (!(entity instanceof Fireball)) {
            return;
        }
        final Fireball fb = (Fireball)entity;
        if (!fb.equals(this.fireball)) {
            return;
        }
        event.setCancelled(true);
        final Location hitLocation = fb.getLocation();
        this.explode(hitLocation, "projectile hit");
    }
    
    @EventHandler(priority = EventPriority.HIGH)
    public void onEntityDamage(final EntityDamageByEntityEvent event) {
        final Entity damager = event.getDamager();
        if (!(damager instanceof Fireball)) {
            return;
        }
        final Fireball fb = (Fireball)damager;
        if (!fb.equals(this.fireball)) {
            return;
        }
        event.setCancelled(true);
        final Location hitLocation = fb.getLocation();
        this.explode(hitLocation, "hit entity");
    }
    
    private void explode(final Location center, final String reason) {
        if (this.hasExploded) {
            return;
        }
        this.hasExploded = true;
        center.getWorld().playSound(center, Sound.ENTITY_GENERIC_EXPLODE, 2.0f, 0.8f);
        center.getWorld().spawnParticle(Particle.EXPLOSION_LARGE, center, 3, 0.5, 0.5, 0.5, 0.1);
        center.getWorld().spawnParticle(Particle.LAVA, center, 10, 1.0, 1.0, 1.0, 0.1);
        this.createSafeCrater(center);
        this.damageAndKnockback(center);
        this.remove();
    }
    
    private void createSafeCrater(final Location center) {
        final Set<Block> blocksToDestroy = new HashSet<Block>();
        for (int x = -2; x <= 2; ++x) {
            for (int y = -2; y <= 2; ++y) {
                for (int z = -2; z <= 2; ++z) {
                    final double distance = Math.sqrt(x * x + y * y + z * z);
                    if (distance <= 2.0) {
                        final Block block = center.clone().add((double)x, (double)y, (double)z).getBlock();
                        if (block.getType() != Material.AIR) {
                            if (this.canDestroyStrict(block)) {
                                blocksToDestroy.add(block);
                            }
                        }
                    }
                }
            }
        }
        for (Block block2 : blocksToDestroy) {
            if (this.canDestroyStrict(block2)) {
                try {
                    TempBlockManager.createTempBlock(block2, Material.AIR, false).setRevertTime(TimeUnit.SECONDS.toMillis(10L));
                }
                catch (final Exception e) {
                    ProjectKorra.log.warning("Failed to create TempBlock for Meteorit at " + String.valueOf(block2.getLocation()) + ": " + e.getMessage());
                }
            }
        }
    }
    
    private boolean canDestroyStrict(final Block block) {
        if (block == null) {
            return false;
        }
        final Material type = block.getType();
        if (Meteorit.ABSOLUTELY_PROTECTED_BLOCKS.contains(type)) {
            return false;
        }
        if (type.name().contains("SHULKER_BOX")) {
            return false;
        }
        if (type.name().contains("PORTAL")) {
            return false;
        }
        if (GeneralMethods.NON_BREAKABLE_SET.contains(type)) {
            return false;
        }
        if (!GeneralMethods.isBreakable(type)) {
            return false;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this.player, "Meteorit", block.getLocation())) {
            return false;
        }
        if (TempBlockManager.isTempBlock(block)) {
            return false;
        }
        if (type == Material.WATER || type == Material.LAVA) {
            return false;
        }
        try {
            if (type.getHardness() < 0.0f) {
                return false;
            }
        }
        catch (final Exception ex) {}
        return true;
    }
    
    private void damageAndKnockback(final Location center) {
        for (final LivingEntity entity : center.getWorld().getNearbyLivingEntities(center, 3.0)) {
            if (entity.equals(this.player)) {
                continue;
            }
            if (entity instanceof final Player targetPlayer) {
                if (GeneralMethods.isRegionProtectedFromBuild(this.player, "Meteorit", targetPlayer.getLocation())) {
                    continue;
                }
            }
            DamageHandler.damageEntity((Entity)entity, this.damage, this);
            Vector direction = entity.getLocation().toVector().subtract(center.toVector());
            if (direction.lengthSquared() == 0.0) {
                direction = new Vector(0, 1, 0);
            }
            else {
                direction.normalize();
            }
            final Vector horizontal = new Vector(direction.getX(), 0.0, direction.getZ()).normalize();
            final Vector knockback = new Vector(horizontal.getX(), 1.0, horizontal.getZ()).normalize();
            entity.setVelocity(knockback.multiply(2.0));
        }
    }
    
    private boolean isOutOfWorldBounds(final Location location) {
        if (location.getY() > location.getWorld().getMaxHeight() - 10 || location.getY() < location.getWorld().getMinHeight() + 10) {
            return true;
        }
        try {
            final WorldBorder border = location.getWorld().getWorldBorder();
            final double borderSize = border.getSize() / 2.0;
            final Location borderCenter = border.getCenter();
            final double distanceFromCenter = Math.max(Math.abs(location.getX() - borderCenter.getX()), Math.abs(location.getZ() - borderCenter.getZ()));
            return distanceFromCenter > borderSize - 100.0;
        }
        catch (final Exception e) {
            return Math.abs(location.getX()) > 2.9999E7 || Math.abs(location.getZ()) > 2.9999E7;
        }
    }
    
    private boolean isFireballStuck(final Location currentLocation) {
        if (this.lastFireballLocation == null) {
            this.lastFireballLocation = currentLocation.clone();
            return false;
        }
        final double distance = this.lastFireballLocation.distance(currentLocation);
        if (distance < 0.1) {
            ++this.stuckTicks;
            if (this.stuckTicks >= 15) {
                return true;
            }
        }
        else {
            this.stuckTicks = 0;
        }
        this.lastFireballLocation = currentLocation.clone();
        return false;
    }
    
    public void remove() {
        if (this.hasExploded) {
            return;
        }
        this.hasExploded = true;
        if (this.fireball != null && this.fireball.isValid()) {
            this.fireball.remove();
        }
        HandlerList.unregisterAll((Listener)this);
        super.remove();
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getName() {
        return "Meteorit";
    }
    
    public Location getLocation() {
        return (this.player != null) ? this.player.getLocation() : null;
    }
    
    public MeteoritConfig getSkillConfig() {
        return MeteoritConfig.getInstance();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.F;
    }
    
    static {
        ABSOLUTELY_PROTECTED_BLOCKS = Set.of(new Material[] { Material.END_PORTAL, Material.END_PORTAL_FRAME, Material.NETHER_PORTAL, Material.END_GATEWAY, Material.BEDROCK, Material.BARRIER, Material.OBSIDIAN, Material.CRYING_OBSIDIAN, Material.COMMAND_BLOCK, Material.CHAIN_COMMAND_BLOCK, Material.REPEATING_COMMAND_BLOCK, Material.STRUCTURE_BLOCK, Material.JIGSAW, Material.SPAWNER, Material.BEACON, Material.CONDUIT, Material.DRAGON_EGG, Material.CHEST, Material.TRAPPED_CHEST, Material.ENDER_CHEST, Material.SHULKER_BOX });
    }
}
