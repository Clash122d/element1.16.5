// 
// Decompiled by Procyon v0.6.0
// 

package ru.bd.energy.ability.energytp;

import org.bukkit.Material;
import org.bukkit.block.Block;
import java.util.Random;
import java.util.Collection;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import java.util.ArrayList;
import ru.bd.energy.Methods;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import java.util.List;
import org.bukkit.Location;
import ru.bd.energy.EnergyAbility;

public class EnergyTp extends EnergyAbility
{
    private int teleportationRadius;
    private double damage;
    private double damageRadius;
    private double particlesForTick;
    private long actionTime;
    private long startTime;
    private Location originLocation;
    private List<Entity> damaged;
    
    public EnergyTp(final Player player) {
        super(player);
        if (!this.bPlayer.canBend((CoreAbility)this) || this.bPlayer.isOnCooldown((Ability)this) || GeneralMethods.isRegionProtectedFromBuild((Ability)this, player.getLocation())) {
            return;
        }
        this.setFields();
        Methods.playSound(Sound.ENTITY_ENDERMITE_DEATH, player.getLocation());
        final Location loc = this.getTeleportationLocation();
        if (loc != null) {
            player.teleport(loc);
        }
        this.bPlayer.addCooldown((Ability)this);
        this.start();
    }
    
    private void setFields() {
        this.cooldown = this.config.getLong("Cooldown");
        this.teleportationRadius = this.config.getInt("TeleportationRadius");
        this.damage = this.config.getDouble("Damage");
        this.damageRadius = this.config.getDouble("DamageRadius");
        this.particlesForTick = this.config.getDouble("ParticlesForTick");
        this.actionTime = this.config.getLong("ActionTime");
        this.startTime = System.currentTimeMillis();
        this.originLocation = this.player.getLocation().clone();
        this.damaged = new ArrayList<Entity>();
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || this.bPlayer.isChiBlocked() || GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.player.getLocation())) {
            this.remove();
        }
        if (System.currentTimeMillis() - this.startTime > this.actionTime) {
            this.remove();
            return;
        }
        this.spawnParticle();
        this.damageEntities();
    }
    
    private void spawnParticle() {
        for (int i = 0; i < this.particlesForTick; ++i) {
            final Location loc = this.originLocation.clone().add(0.0, 2.0, 0.0);
            loc.add(this.getRandomValueInDamageRadius(), this.getRandomValueInDamageRadius(-this.damageRadius / 2.0), this.getRandomValueInDamageRadius());
            if (!GeneralMethods.isSolid(loc.getBlock())) {
                Methods.spawnDarkPurpleParticles(loc);
            }
        }
    }
    
    private double getRandomValueInDamageRadius(final double add) {
        final double radius = this.damageRadius + add;
        return Math.random() * radius * 2.0 - radius;
    }
    
    private double getRandomValueInDamageRadius() {
        return this.getRandomValueInDamageRadius(0.0);
    }
    
    private void damageEntities() {
        this.originLocation.getWorld().getNearbyEntities(this.originLocation, this.damageRadius, this.damageRadius / 2.0, this.damageRadius).stream().filter(entity -> entity instanceof LivingEntity && !entity.equals(this.player) && !this.damaged.contains(entity)).forEach(entity -> {
            DamageHandler.damageEntity(entity, this.damage, (Ability)this);
            this.damaged.add(entity);
        });
    }
    
    private Location getTeleportationLocation() {
        final List<Location> locations = new ArrayList<Location>(GeneralMethods.getCircle(this.originLocation, this.teleportationRadius, 0, false, true, 0));
        final Random rnd = new Random();
        while (!locations.isEmpty()) {
            final Location loc = locations.get(rnd.nextInt(locations.size()));
            if (this.isLocationAllowForTp(loc)) {
                loc.setYaw(this.player.getEyeLocation().getYaw());
                loc.setPitch(this.player.getEyeLocation().getPitch());
                return loc;
            }
            locations.remove(loc);
        }
        return null;
    }
    
    private boolean isLocationAllowForTp(final Location location) {
        if (!this.isBlockAllow(location.getBlock())) {
            return false;
        }
        final Block upBlock = location.clone().add(0.0, 1.0, 0.0).getBlock();
        return this.isBlockAllow(upBlock) && GeneralMethods.isSolid(location.clone().add(0.0, -1.0, 0.0).getBlock()) && !this.isLocationUnderGround(location);
    }
    
    private boolean isLocationUnderGround(final Location location) {
        for (int i = location.getBlockY() + 2; i < 255; ++i) {
            final Location loc = location.clone();
            loc.setY((double)i);
            final Material blockType = loc.getBlock().getType();
            if (!blockType.equals((Object)Material.AIR) && !blockType.equals((Object)Material.OAK_LEAVES)) {
                return true;
            }
        }
        return false;
    }
    
    private boolean isBlockAllow(final Block block) {
        return !GeneralMethods.isSolid(block) && !block.getType().equals((Object)Material.LAVA) && !block.getType().equals((Object)Material.LAVA);
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isIgniteAbility() {
        return false;
    }
    
    public boolean isExplosiveAbility() {
        return false;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getName() {
        return "EnergyTp";
    }
    
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    public String getInstructions() {
        return "\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0435: \u043d\u0430\u0436\u0430\u0442\u044c Shift";
    }
}
