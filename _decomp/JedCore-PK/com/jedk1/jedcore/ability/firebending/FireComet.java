// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.firebending;

import com.jedk1.jedcore.JedCore;
import java.util.List;
import com.jedk1.jedcore.util.TempFallingBlock;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.jedk1.jedcore.util.RegenTempBlock;
import com.jedk1.jedcore.JCMethods;
import org.bukkit.block.BlockState;
import java.util.ArrayList;
import java.util.Iterator;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.jedk1.jedcore.util.VersionUtil;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import java.util.Random;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.FireAbility;

public class FireComet extends FireAbility implements AddonAbility
{
    private long cooldown;
    private long charge;
    private long regen;
    private int range;
    private double damage;
    private double blastRadius;
    private boolean cometOnly;
    private boolean avatarBypass;
    private Location location;
    private Location launchLoc;
    private Vector vector;
    private int angle;
    private boolean fire;
    private long time;
    private int point;
    private Random rand;
    
    public FireComet(final Player player) {
        super(player);
        this.rand = new Random();
        if (!this.bPlayer.canBend((CoreAbility)this) || hasAbility(player, (Class)FireComet.class)) {
            return;
        }
        this.setFields();
        if (!isSozinsComet(player.getWorld()) && GeneralMethods.hasRPG() && this.getSozinsCometOnly() && (!this.bPlayer.isAvatarState() || !this.getAvatarBypassComet())) {
            return;
        }
        this.start();
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        if (isSozinsComet(this.player.getWorld()) || this.bPlayer.isAvatarState()) {
            this.cooldown = config.getLong("Abilities.Fire.FireComet.SozinsComet.Cooldown");
            this.charge = config.getLong("Abilities.Fire.FireComet.SozinsComet.ChargeUp");
            this.damage = config.getDouble("Abilities.Fire.FireComet.SozinsComet.Damage");
            this.blastRadius = config.getDouble("Abilities.Fire.FireComet.SozinsComet.BlastRadius");
        }
        else {
            this.cooldown = config.getLong("Abilities.Fire.FireComet.Cooldown");
            this.charge = config.getLong("Abilities.Fire.FireComet.ChargeUp");
            this.damage = config.getDouble("Abilities.Fire.FireComet.Damage");
            this.blastRadius = config.getDouble("Abilities.Fire.FireComet.BlastRadius");
        }
        this.regen = config.getLong("Abilities.Fire.FireComet.RegenDelay");
        this.range = config.getInt("Abilities.Fire.FireComet.Range");
        this.cometOnly = config.getBoolean("Abilities.Fire.FireComet.SozinsCometOnly");
        this.avatarBypass = config.getBoolean("Abilities.Fire.FireComet.AvatarStateBypassComet");
        this.time = System.currentTimeMillis();
    }
    
    public void progress() {
        if (this.player == null || !this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() > this.getTime() + this.getCharge()) {
            if (GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.player.getLocation())) {
                this.remove();
                return;
            }
            if (!this.isFired()) {
                if (!this.player.isSneaking()) {
                    this.vector = this.player.getLocation().getDirection();
                    if (this.location == null) {
                        this.location = VersionUtil.getTargetedLocation(this.player, 6.0, new Material[0]);
                    }
                    this.launchLoc = this.location.clone();
                    this.setFired(true);
                }
                else {
                    this.location = VersionUtil.getTargetedLocation(this.player, 6.0, new Material[0]);
                }
            }
            else if (!this.advance()) {
                this.blast();
                this.remove();
                return;
            }
            this.displayComet();
        }
        else {
            if (!this.player.isSneaking()) {
                this.remove();
                return;
            }
            if (!this.bPlayer.canBendIgnoreBindsCooldowns((CoreAbility)this)) {
                this.remove();
                return;
            }
            this.location = VersionUtil.getTargetedLocation(this.player, 6.0, new Material[0]);
            this.displayChargingAnim();
        }
    }
    
    public boolean advance() {
        playFirebendingSound(this.location = this.location.add(this.vector.multiply(1)));
        if (this.location.distance(this.launchLoc) > this.range || !this.isTransparent(this.location.getBlock())) {
            return false;
        }
        for (final Entity e : GeneralMethods.getEntitiesAroundPoint(this.location, 3.0)) {
            if (e instanceof LivingEntity && e.getEntityId() != this.player.getEntityId()) {
                return false;
            }
        }
        return true;
    }
    
    public void blast() {
        final List<BlockState> blocks = new ArrayList<BlockState>();
        for (final Location loc : GeneralMethods.getCircle(this.location, (int)this.blastRadius, 0, false, true, 0)) {
            if (JCMethods.isUnbreakable(loc.getBlock())) {
                continue;
            }
            if (GeneralMethods.isRegionProtectedFromBuild((Ability)this, loc)) {
                continue;
            }
            blocks.add(loc.getBlock().getState());
            RegenTempBlock.addTempRegen(loc.getBlock(), Material.AIR, (byte)0, this.getRegenDelay());
        }
        for (final Entity e : GeneralMethods.getEntitiesAroundPoint(this.location, this.blastRadius)) {
            if (e instanceof Player && e == this.player) {
                continue;
            }
            if (GeneralMethods.isRegionProtectedFromBuild((Ability)this, e.getLocation())) {
                continue;
            }
            if (!(e instanceof LivingEntity)) {
                continue;
            }
            DamageHandler.damageEntity(e, this.getDamage(), (Ability)this);
        }
        ParticleEffect.FLAME.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.5f, 20, this.location, 257.0);
        ParticleEffect.LARGE_SMOKE.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.5f, 20, this.location, 257.0);
        ParticleEffect.FIREWORKS_SPARK.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.5f, 20, this.location, 257.0);
        ParticleEffect.LARGE_SMOKE.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.5f, 20, this.location, 257.0);
        this.location.getWorld().playSound(this.location, this.rand.nextBoolean() ? Sound.ENTITY_FIREWORK_ROCKET_BLAST : Sound.ENTITY_FIREWORK_ROCKET_BLAST_FAR, 5.0f, 1.0f);
        this.location.getWorld().playSound(this.location, Sound.ENTITY_GENERIC_EXPLODE, 5.0f, 0.8f);
        int i = 0;
        for (final BlockState block : blocks) {
            double x = this.rand.nextDouble() / 3.0;
            double z = this.rand.nextDouble() / 3.0;
            x = (this.rand.nextBoolean() ? (-x) : x);
            z = (this.rand.nextBoolean() ? (-z) : z);
            if (++i % 2 == 0) {
                new TempFallingBlock(block.getLocation(), block.getType(), block.getData().getData(), this.vector.clone().add(new Vector(x, 0.0, z)).normalize().multiply(-1), (Ability)this);
            }
        }
    }
    
    public void displayChargingAnim() {
        this.angle += 10;
        final Location location = this.location.clone();
        final double angle = this.angle * 3.141592653589793 / 180.0;
        final double xRotation = 2.199114857512855;
        final Vector v = new Vector(Math.cos(angle + this.point), Math.sin(angle), 0.0).multiply(2.2);
        final Vector v2 = v.clone();
        this.rotateAroundAxisX(v, 2.199114857512855);
        this.rotateAroundAxisY(v, -(location.getYaw() * 3.141592653589793 / 180.0 - 1.575));
        this.rotateAroundAxisX(v2, -2.199114857512855);
        this.rotateAroundAxisY(v2, -(location.getYaw() * 3.141592653589793 / 180.0 - 1.575));
        ParticleEffect.FLAME.display(0.0f, 0.0f, 0.0f, 0.02f, 1, location.clone().add(v), 257.0);
        ParticleEffect.LARGE_SMOKE.display(0.0f, 0.0f, 0.0f, 0.02f, 1, location.clone().add(v), 257.0);
        ParticleEffect.FLAME.display(0.0f, 0.0f, 0.0f, 0.01f, 1, location.clone().add(v2), 257.0);
        ParticleEffect.LARGE_SMOKE.display(0.0f, 0.0f, 0.0f, 0.02f, 1, location.clone().add(v2), 257.0);
        if (this.angle == 360) {
            this.angle = 0;
        }
        final long init = this.getTime() + this.getCharge();
        final int percentage = (int)((init - System.currentTimeMillis()) * 100L / this.getCharge());
        final double size = (1.0f - percentage / 100.0f) * 1.5;
        for (int i = 0; i < 360; i += 45) {
            for (final Location l : JCMethods.getVerticalCirclePoints(location.clone().subtract(0.0, size, 0.0), 45, size, (float)i)) {
                ParticleEffect.FLAME.display(0.0f, 0.0f, 0.0f, 0.02f, 1, l, 257.0);
            }
        }
        if (size == 1.5) {
            ParticleEffect.LARGE_EXPLODE.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.03f, 3, this.location, 257.0);
        }
    }
    
    public void displayComet() {
        for (int angle = 0; angle < 360; angle += 45) {
            for (final Location l : JCMethods.getVerticalCirclePoints(this.location.clone().subtract(0.0, 1.5, 0.0), 45, 1.5, (float)angle)) {
                ParticleEffect.FLAME.display(0.0f, 0.0f, 0.0f, 0.05f, 1, l, 257.0);
            }
        }
        ++this.point;
        final Location location = this.location.clone();
        for (int i = -180; i < 180; i += 45) {
            final double angle2 = i * 3.141592653589793 / 180.0;
            final double xRotation = 2.199114857512855;
            final Vector v = new Vector(Math.cos(angle2 + this.point), Math.sin(angle2 + this.point), 0.0).multiply(2.2);
            final Vector v2 = v.clone();
            this.rotateAroundAxisX(v, 2.199114857512855);
            this.rotateAroundAxisY(v, -(location.getYaw() * 3.141592653589793 / 180.0 - 1.575));
            this.rotateAroundAxisX(v2, -2.199114857512855);
            this.rotateAroundAxisY(v2, -(location.getYaw() * 3.141592653589793 / 180.0 - 1.575));
            ParticleEffect.FLAME.display(0.0f, 0.0f, 0.0f, 0.02f, 1, location.clone().add(v), 257.0);
            ParticleEffect.LARGE_SMOKE.display(0.0f, 0.0f, 0.0f, 0.02f, 1, location.clone().add(v), 257.0);
            ParticleEffect.FLAME.display(0.0f, 0.0f, 0.0f, 0.01f, 1, location.clone().add(v2), 257.0);
            ParticleEffect.LARGE_SMOKE.display(0.0f, 0.0f, 0.0f, 0.02f, 1, location.clone().add(v2), 257.0);
        }
        if (this.point == 360) {
            this.point = 0;
        }
    }
    
    private Vector rotateAroundAxisX(final Vector v, final double angle) {
        final double cos = Math.cos(angle);
        final double sin = Math.sin(angle);
        final double y = v.getY() * cos - v.getZ() * sin;
        final double z = v.getY() * sin + v.getZ() * cos;
        return v.setY(y).setZ(z);
    }
    
    private Vector rotateAroundAxisY(final Vector v, final double angle) {
        final double cos = Math.cos(angle);
        final double sin = Math.sin(angle);
        final double x = v.getX() * cos + v.getZ() * sin;
        final double z = v.getX() * -sin + v.getZ() * cos;
        return v.setX(x).setZ(z);
    }
    
    public void remove() {
        if (this.player != null && this.player.isOnline() && this.isFired()) {
            this.bPlayer.addCooldown((Ability)this);
        }
        super.remove();
    }
    
    public double getDamage() {
        return this.damage;
    }
    
    public int getRange() {
        return this.range;
    }
    
    public boolean isFired() {
        return this.fire;
    }
    
    public void setFired(final boolean fire) {
        this.fire = fire;
    }
    
    public long getCharge() {
        return this.charge;
    }
    
    public long getTime() {
        return this.time;
    }
    
    public boolean getSozinsCometOnly() {
        return this.cometOnly;
    }
    
    public boolean getAvatarBypassComet() {
        return this.avatarBypass;
    }
    
    public long getRegenDelay() {
        return this.regen;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "FireComet";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public String getAuthor() {
        return JedCore.dev;
    }
    
    public String getVersion() {
        return JedCore.version;
    }
    
    public String getDescription() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return "* JedCore Addon *\n" + config.getString("Abilities.Fire.FireComet.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Fire.FireComet.Enabled");
    }
}
