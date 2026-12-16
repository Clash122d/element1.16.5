// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending;

import java.util.Random;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.Effect;
import org.bukkit.Material;
import com.projectkorra.projectkorra.util.ParticleEffect;
import java.util.concurrent.ThreadLocalRandom;
import java.util.Iterator;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class Catapult extends EarthAbility
{
    private double stageTimeMult;
    private long cooldown;
    private Location origin;
    private Location target;
    private int stage;
    private long stageStart;
    private boolean charging;
    private boolean activationHandled;
    private Vector up;
    private double angle;
    private boolean cancelWithAngle;
    
    public Catapult(final Player player, final boolean sneak) {
        super(player);
        this.setFields();
        final Block b = player.getLocation().getBlock().getRelative(BlockFace.DOWN, 1);
        if (!ElementalAbility.isEarth(b) && !ElementalAbility.isSand(b) && !ElementalAbility.isMetal(b)) {
            return;
        }
        if (!this.bPlayer.canBend(this)) {
            return;
        }
        if (this.bPlayer.isAvatarState()) {
            this.cooldown = CoreAbility.getConfig().getLong("Abilities.Avatar.AvatarState.Earth.Catapult.Cooldown");
        }
        this.charging = sneak;
        this.start();
    }
    
    private void setFields() {
        this.stageTimeMult = CoreAbility.getConfig().getDouble("Abilities.Earth.Catapult.StageTimeMult");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Earth.Catapult.Cooldown");
        this.angle = Math.toRadians(CoreAbility.getConfig().getDouble("Abilities.Earth.Catapult.Angle"));
        this.cancelWithAngle = CoreAbility.getConfig().getBoolean("Abilities.Earth.Catapult.CancelWithAngle");
        this.activationHandled = false;
        this.stage = 1;
        this.stageStart = System.currentTimeMillis();
        this.up = new Vector(0, 1, 0);
    }
    
    private void moveEarth(final Vector apply, final Vector direction) {
        for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.origin, 2.0)) {
            if (entity.getEntityId() != this.player.getEntityId()) {
                entity.setVelocity(apply);
            }
        }
        this.moveEarth(this.origin.clone().subtract(direction), direction, 3, false);
    }
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBendIgnoreBindsCooldowns(this)) {
            this.remove();
            return;
        }
        if (this.charging) {
            if (this.stage == 4 || !this.player.isSneaking()) {
                this.charging = false;
            }
            else if (System.currentTimeMillis() - this.stageStart >= Math.max(0.0, this.stageTimeMult * (this.stage - 1)) * 1000.0) {
                ++this.stage;
                this.stageStart = System.currentTimeMillis();
                final Random random = ThreadLocalRandom.current();
                ParticleEffect.BLOCK_DUST.display(new ParticleEffect.BlockData(Material.DIRT), random.nextFloat(), random.nextFloat(), random.nextFloat(), 0.0f, 20, this.player.getLocation(), 257.0);
                ParticleEffect.BLOCK_DUST.display(new ParticleEffect.BlockData(Material.DIRT), random.nextFloat(), random.nextFloat(), random.nextFloat(), 0.0f, 20, this.player.getLocation().add(0.0, 0.5, 0.0), 257.0);
                this.player.getWorld().playEffect(this.player.getLocation(), Effect.GHAST_SHOOT, 0, 10);
            }
            return;
        }
        final Block b = this.player.getLocation().getBlock().getRelative(BlockFace.DOWN, 1);
        if (!ElementalAbility.isEarth(b) && !ElementalAbility.isSand(b) && !ElementalAbility.isMetal(b)) {
            this.remove();
            return;
        }
        Vector direction = null;
        if (!this.activationHandled) {
            this.origin = this.player.getLocation().clone();
            direction = this.player.getEyeLocation().getDirection().clone().normalize();
            if (!this.bPlayer.canBend(this)) {
                this.activationHandled = true;
                this.remove();
                return;
            }
            this.activationHandled = true;
            this.bPlayer.addCooldown(this);
        }
        if (this.up.angle(this.player.getEyeLocation().getDirection()) > this.angle) {
            if (this.cancelWithAngle) {
                this.remove();
                return;
            }
            direction = this.up;
        }
        this.target = this.origin.clone().add(direction.clone().normalize().multiply(this.stage + 0.5));
        final Vector apply = this.target.clone().toVector().subtract(this.origin.clone().toVector());
        this.player.setVelocity(apply);
        this.moveEarth(apply, direction);
        this.remove();
    }
    
    @Override
    public String getName() {
        return "Catapult";
    }
    
    @Override
    public Location getLocation() {
        if (this.player != null) {
            return this.player.getLocation();
        }
        return null;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public Location getOrigin() {
        return this.origin;
    }
    
    public void setOrigin(final Location origin) {
        this.origin = origin;
    }
    
    public Location getTarget() {
        return this.target;
    }
    
    public void setTarget(final Location target) {
        this.target = target;
    }
}
