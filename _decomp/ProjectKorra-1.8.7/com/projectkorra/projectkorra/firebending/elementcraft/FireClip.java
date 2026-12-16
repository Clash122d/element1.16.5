// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending.elementcraft;

import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.collision.Collider;
import com.projectkorra.projectkorra.util.CollisionDetector;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.util.collision.Sphere;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.skills.fire.FireClipConfig;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.Ability;
import java.util.concurrent.TimeUnit;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import java.util.List;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.FireAbility;

public class FireClip extends FireAbility implements Upgradeable
{
    int level;
    private final List<FireShot> shots;
    public int amount;
    private long cooldown;
    private int startAmount;
    private int fireTicks;
    private int range;
    private int shotCooldownSeconds;
    private double damage;
    private double collisionRadius;
    private double shotSpeed;
    private long lastShotMillis;
    
    public FireClip(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.cooldown = this.getSkillConfig().getCooldown();
        this.startAmount = this.getSkillConfig().getShots(this.level);
        this.fireTicks = 3000;
        this.range = 30;
        this.shotCooldownSeconds = this.getSkillConfig().getInsideCooldown(this.level);
        this.damage = 3.0;
        this.collisionRadius = 0.9;
        this.shotSpeed = 0.75;
        this.shots = new ArrayList<FireShot>();
        if (!this.trySetCooldown()) {
            return;
        }
        this.amount = this.startAmount;
        this.start();
    }
    
    public static void fireShot(final Player player) {
        final FireClip fs = CoreAbility.getAbility(player, FireClip.class);
        if (fs != null) {
            fs.fireShot();
        }
    }
    
    @Override
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreCooldowns(this)) {
            this.amount = 0;
        }
        this.shots.removeIf(shot -> !shot.progress());
        if (this.amount <= 0 && this.shots.isEmpty()) {
            this.remove();
            return;
        }
        if (this.amount > 0) {
            this.displayFireBalls();
        }
    }
    
    public void fireShot() {
        if (this.amount >= 1) {
            if (this.lastShotMillis != 0L && System.currentTimeMillis() - this.lastShotMillis < TimeUnit.SECONDS.toMillis(this.shotCooldownSeconds)) {
                return;
            }
            --this.amount;
            this.shots.add(new FireShot(this, this.player, this.getRightHandPos(), this.range, this.fireTicks, this.damage));
            this.lastShotMillis = System.currentTimeMillis();
        }
    }
    
    public Location getRightHandPos() {
        return GeneralMethods.getRightSide(this.player.getLocation(), 0.55).add(0.0, 1.2, 0.0);
    }
    
    private void displayFireBalls() {
        final Location loc = this.getRightHandPos().toVector().add(this.player.getEyeLocation().getDirection().clone().multiply(0.8)).toLocation(this.player.getWorld());
        ParticleEffect.FLAME.display(loc, 0.0f, 0.0f, 0.0f, 0.01f, 3);
        ParticleEffect.SMOKE.display(loc, 0.0f, 0.0f, 0.0f, 0.01f, 3);
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public Location getLocation() {
        return null;
    }
    
    @Override
    public List<Location> getLocations() {
        return this.shots.stream().map(shot -> shot.location).collect((Collector<? super Object, ?, List<Location>>)Collectors.toList());
    }
    
    @Override
    public String getName() {
        return "FireClip";
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public FireClipConfig getSkillConfig() {
        return FireClipConfig.getInstance();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.D;
    }
    
    public class FireShot
    {
        private final Ability ability;
        private final Player player;
        private final int range;
        private final int fireTicks;
        private final double damage;
        private Location location;
        private double distanceTravelled;
        private Vector direction;
        
        public FireShot(final Ability ability, final Player player, final Location location, final int range, final int fireTicks, final double damage) {
            this.direction = null;
            this.ability = ability;
            this.player = player;
            this.location = location;
            this.range = range;
            this.fireTicks = fireTicks;
            this.damage = damage;
        }
        
        public boolean progress() {
            if (this.player.isDead() || !this.player.isOnline()) {
                return false;
            }
            if (this.distanceTravelled >= this.range) {
                return false;
            }
            Vector dir = this.direction;
            if (dir == null) {
                dir = this.player.getLocation().getDirection().clone().normalize().multiply(FireClip.this.shotSpeed);
                this.direction = dir;
            }
            this.location = this.location.add(dir);
            this.distanceTravelled += FireClip.this.shotSpeed;
            if (this.distanceTravelled >= this.range) {
                return false;
            }
            if (GeneralMethods.isSolid(this.location.getBlock()) || ElementalAbility.isWater(this.location.getBlock())) {
                return false;
            }
            ParticleEffect.SMOKE.display(this.location, 0.0f, 0.0f, 0.0f, 0.01f, 2);
            ParticleEffect.FLAME.display(this.location, 0.0f, 0.0f, 0.0f, 0.02f, 5);
            final Sphere collider = new Sphere(this.location.toVector(), FireClip.this.collisionRadius);
            final boolean hit = CollisionDetector.checkEntityCollisions(this.player, collider, entity -> {
                DamageHandler.damageEntity(entity, this.damage, this.ability);
                return true;
            });
            return !hit;
        }
    }
}
