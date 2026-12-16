// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending;

import org.bukkit.Location;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Material;
import com.projectkorra.projectkorra.airbending.AirSpout;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import java.util.Random;
import com.projectkorra.projectkorra.ability.FireAbility;

public class FireJet extends FireAbility
{
    private boolean avatarStateToggled;
    private long time;
    private long duration;
    private long cooldown;
    private double speed;
    private Random random;
    
    public FireJet(final Player player) {
        super(player);
        final FireJet oldJet = CoreAbility.getAbility(player, FireJet.class);
        if (oldJet != null) {
            oldJet.remove();
            return;
        }
        if (this.bPlayer.isOnCooldown(this)) {
            return;
        }
        if (CoreAbility.hasAbility(player, AirSpout.class)) {
            final AirSpout abil = CoreAbility.getAbility(player, AirSpout.class);
            abil.remove();
        }
        this.avatarStateToggled = CoreAbility.getConfig().getBoolean("Abilities.Avatar.AvatarState.Fire.FireJet.IsAvatarStateToggle");
        this.duration = CoreAbility.getConfig().getLong("Abilities.Fire.FireJet.Duration");
        this.speed = CoreAbility.getConfig().getDouble("Abilities.Fire.FireJet.Speed");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Fire.FireJet.Cooldown");
        this.random = new Random();
        this.speed = this.getDayFactor(this.speed);
        final Block block = player.getLocation().getBlock();
        if (BlazeArc.isIgnitable(player, block) || block.getType() == Material.AIR || block.getType() == Material.STONE_SLAB || block.getType() == Material.OAK_SLAB || this.bPlayer.isAvatarState()) {
            player.setVelocity(player.getEyeLocation().getDirection().clone().normalize().multiply(this.speed));
            if (canFireGrief()) {
                if (block.getType() == Material.AIR) {
                    this.createTempFire(block.getLocation());
                }
            }
            else if (block.getType() == Material.AIR && !GeneralMethods.isRegionProtectedFromBuild(this.player, block.getLocation())) {
                block.setType(Material.FIRE);
            }
            ProjectKorra.flightHandler.createInstance(player, this.getName());
            player.setAllowFlight(true);
            this.time = System.currentTimeMillis();
            this.start();
            this.bPlayer.addCooldown(this);
        }
    }
    
    @Override
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if ((ElementalAbility.isWater(this.player.getLocation().getBlock()) || System.currentTimeMillis() > this.time + this.duration) && (!this.bPlayer.isAvatarState() || !this.avatarStateToggled)) {
            this.remove();
            return;
        }
        if (this.random.nextInt(2) == 0) {
            FireAbility.playFirebendingSound(this.player.getLocation());
        }
        ParticleEffect.FLAME.display(this.player.getLocation(), 0.6f, 0.6f, 0.6f, 0.0f, 20);
        ParticleEffect.SMOKE.display(this.player.getLocation(), 0.6f, 0.6f, 0.6f, 0.0f, 20);
        double timefactor;
        if (this.bPlayer.isAvatarState() && this.avatarStateToggled) {
            timefactor = 1.0;
        }
        else {
            timefactor = 1.0 - (System.currentTimeMillis() - this.time) / (2.0 * this.duration);
        }
        final Vector velocity = this.player.getEyeLocation().getDirection().clone().normalize().multiply(this.speed * timefactor);
        this.player.setVelocity(velocity);
        this.player.setFallDistance(0.0f);
    }
    
    @Override
    public void remove() {
        super.remove();
        ProjectKorra.flightHandler.removeInstance(this.player, this.getName());
    }
    
    @Override
    public String getName() {
        return "FireJet";
    }
    
    @Override
    public Location getLocation() {
        return (this.player != null) ? this.player.getLocation() : null;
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
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isAvatarStateToggled() {
        return this.avatarStateToggled;
    }
    
    public void setAvatarStateToggled(final boolean avatarStateToggled) {
        this.avatarStateToggled = avatarStateToggled;
    }
    
    public long getTime() {
        return this.time;
    }
    
    public void setTime(final long time) {
        this.time = time;
    }
    
    public long getDuration() {
        return this.duration;
    }
    
    public void setDuration(final long duration) {
        this.duration = duration;
    }
    
    public double getSpeed() {
        return this.speed;
    }
    
    public void setSpeed(final double speed) {
        this.speed = speed;
    }
}
