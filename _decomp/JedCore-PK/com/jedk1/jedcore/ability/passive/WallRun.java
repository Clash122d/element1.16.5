// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.passive;

import lombok.Generated;
import com.jedk1.jedcore.JedCore;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.ability.AirAbility;
import org.bukkit.Material;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.Location;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.Element;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.jedk1.jedcore.JCMethods;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import java.util.List;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.ChiAbility;

public class WallRun extends ChiAbility implements AddonAbility
{
    private long cooldown;
    private long duration;
    private boolean enabled;
    private boolean particles;
    private boolean air;
    private boolean earth;
    private boolean water;
    private boolean fire;
    private boolean chi;
    private List<String> invalid;
    private long time;
    
    public WallRun(final Player player) {
        super(player);
        this.setFields();
        if (!this.enabled) {
            return;
        }
        if (this.bPlayer.isOnCooldown("WallRun")) {
            return;
        }
        if (hasAbility(player, (Class)WallRun.class)) {
            ((WallRun)getAbility(player, (Class)WallRun.class)).remove();
            return;
        }
        if (player.getGameMode().equals((Object)GameMode.SPECTATOR)) {
            return;
        }
        this.time = System.currentTimeMillis();
        if (this.isEligible() && !JCMethods.isDisabledWorld(player.getWorld())) {
            this.start();
        }
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.enabled = config.getBoolean("Abilities.Passives.WallRun.Enabled");
        this.cooldown = config.getLong("Abilities.Passives.WallRun.Cooldown");
        this.duration = config.getLong("Abilities.Passives.WallRun.Duration");
        this.particles = config.getBoolean("Abilities.Passives.WallRun.Particles");
        this.air = config.getBoolean("Abilities.Passives.WallRun.Air");
        this.earth = config.getBoolean("Abilities.Passives.WallRun.Earth");
        this.water = config.getBoolean("Abilities.Passives.WallRun.Water");
        this.fire = config.getBoolean("Abilities.Passives.WallRun.Fire");
        this.chi = config.getBoolean("Abilities.Passives.WallRun.Chi");
        this.invalid = config.getStringList("Abilities.Passives.WallRun.InvalidBlocks");
    }
    
    private boolean isEligible() {
        return this.player.isSprinting() && this.bPlayer.isToggled() && ((this.bPlayer.hasElement(Element.AIR) && this.air) || (this.bPlayer.hasElement(Element.EARTH) && this.earth) || (this.bPlayer.hasElement(Element.WATER) && this.water) || (this.bPlayer.hasElement(Element.FIRE) && this.fire) || (this.bPlayer.hasElement(Element.CHI) && this.chi));
    }
    
    private boolean isAgainstWall() {
        final Location location = this.player.getLocation();
        return (location.getBlock().getRelative(BlockFace.NORTH).getType().isSolid() && !this.invalid.contains(location.getBlock().getRelative(BlockFace.NORTH).getType().name())) || (location.getBlock().getRelative(BlockFace.SOUTH).getType().isSolid() && !this.invalid.contains(location.getBlock().getRelative(BlockFace.SOUTH).getType().name())) || (location.getBlock().getRelative(BlockFace.WEST).getType().isSolid() && !this.invalid.contains(location.getBlock().getRelative(BlockFace.WEST).getType().name())) || (location.getBlock().getRelative(BlockFace.EAST).getType().isSolid() && !this.invalid.contains(location.getBlock().getRelative(BlockFace.EAST).getType().name()));
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || this.player.isOnGround()) {
            this.remove();
            return;
        }
        if (!this.isAgainstWall()) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() > this.time + this.duration) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() - this.time > 50L) {
            this.bPlayer.addCooldown("WallRun", this.getCooldown());
        }
        if (this.particles) {
            ParticleEffect.CRIT.display(this.player.getLocation(), (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.0f, 4);
            ParticleEffect.BLOCK_CRACK.display((ParticleEffect.ParticleData)new ParticleEffect.BlockData(Material.STONE, (byte)0), (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.1f, 3, this.player.getLocation(), 32.0);
            AirAbility.playAirbendingParticles(this.player.getLocation(), 5);
        }
        final Vector dir = this.player.getLocation().getDirection();
        dir.multiply(1.15);
        this.player.setVelocity(dir);
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "WallRun";
    }
    
    public boolean isHiddenAbility() {
        return true;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public String getAuthor() {
        return JedCore.dev;
    }
    
    public String getVersion() {
        return JedCore.version;
    }
    
    public String getDescription() {
        return null;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Passives.WallRun.Enabled");
    }
    
    @Generated
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Generated
    public void setDuration(final long duration) {
        this.duration = duration;
    }
    
    @Generated
    public void setEnabled(final boolean enabled) {
        this.enabled = enabled;
    }
    
    @Generated
    public void setParticles(final boolean particles) {
        this.particles = particles;
    }
    
    @Generated
    public void setAir(final boolean air) {
        this.air = air;
    }
    
    @Generated
    public void setEarth(final boolean earth) {
        this.earth = earth;
    }
    
    @Generated
    public void setWater(final boolean water) {
        this.water = water;
    }
    
    @Generated
    public void setFire(final boolean fire) {
        this.fire = fire;
    }
    
    @Generated
    public void setChi(final boolean chi) {
        this.chi = chi;
    }
    
    @Generated
    public void setInvalid(final List<String> invalid) {
        this.invalid = invalid;
    }
    
    @Generated
    public void setTime(final long time) {
        this.time = time;
    }
    
    @Generated
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Generated
    public long getDuration() {
        return this.duration;
    }
    
    @Generated
    public boolean isParticles() {
        return this.particles;
    }
    
    @Generated
    public boolean isAir() {
        return this.air;
    }
    
    @Generated
    public boolean isEarth() {
        return this.earth;
    }
    
    @Generated
    public boolean isWater() {
        return this.water;
    }
    
    @Generated
    public boolean isFire() {
        return this.fire;
    }
    
    @Generated
    public boolean isChi() {
        return this.chi;
    }
    
    @Generated
    public List<String> getInvalid() {
        return this.invalid;
    }
    
    @Generated
    public long getTime() {
        return this.time;
    }
}
