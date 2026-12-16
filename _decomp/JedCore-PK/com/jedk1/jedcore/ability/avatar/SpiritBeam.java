// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.avatar;

import com.jedk1.jedcore.JedCore;
import java.util.Iterator;
import org.bukkit.util.Vector;
import com.jedk1.jedcore.util.RegenTempBlock;
import com.jedk1.jedcore.JCMethods;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.bukkit.Material;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.AvatarAbility;

public class SpiritBeam extends AvatarAbility implements AddonAbility
{
    private Location location;
    private long duration;
    private long cooldown;
    private double range;
    private boolean avatarOnly;
    private double damage;
    private boolean blockDamage;
    private long regen;
    private double radius;
    private long time;
    
    public SpiritBeam(final Player player) {
        super(player);
        if (this.bPlayer.isOnCooldown((Ability)this)) {
            return;
        }
        this.setFields();
        if (this.avatarOnly && !this.bPlayer.isAvatarState()) {
            return;
        }
        this.time = System.currentTimeMillis();
        this.start();
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.duration = config.getInt("Abilities.Avatar.SpiritBeam.Duration");
        this.cooldown = config.getInt("Abilities.Avatar.SpiritBeam.Cooldown");
        this.damage = config.getDouble("Abilities.Avatar.SpiritBeam.Damage");
        this.range = config.getInt("Abilities.Avatar.SpiritBeam.Range");
        this.avatarOnly = config.getBoolean("Abilities.Avatar.SpiritBeam.AvatarStateOnly");
        this.blockDamage = config.getBoolean("Abilities.Avatar.SpiritBeam.BlockDamage.Enabled");
        this.regen = config.getLong("Abilities.Avatar.SpiritBeam.BlockDamage.Regen");
        this.radius = config.getDouble("Abilities.Avatar.SpiritBeam.BlockDamage.Radius");
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreBindsCooldowns((CoreAbility)this)) {
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
            return;
        }
        if (System.currentTimeMillis() > this.time + this.duration) {
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
            return;
        }
        if (!this.player.isSneaking()) {
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
            return;
        }
        if (this.avatarOnly && !this.bPlayer.isAvatarState()) {
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
            return;
        }
        this.createBeam();
    }
    
    private void createBeam() {
        this.location = this.player.getLocation().add(0.0, 1.2, 0.0);
        final Vector direction = this.location.getDirection();
        for (double i = 0.0; i < this.range; i += 0.5) {
            this.location = this.location.add(direction.multiply(0.5).normalize());
            if (GeneralMethods.isRegionProtectedFromBuild(this.player, "SpiritBeam", this.location)) {
                return;
            }
            ParticleEffect.WITCH_MAGIC.display(this.location, 0.0f, 0.0f, 0.0f, 0.0f, 1);
            ParticleEffect.WITCH_MAGIC.display(this.location, (float)Math.random() / 3.0f, (float)Math.random() / 3.0f, (float)Math.random() / 3.0f, 0.0f, 1);
            ParticleEffect.BLOCK_CRACK.display((ParticleEffect.ParticleData)new ParticleEffect.BlockData(Material.NETHER_PORTAL, (byte)0), (float)Math.random() / 3.0f, (float)Math.random() / 3.0f, (float)Math.random() / 3.0f, 0.1f, 1, this.location, 100.0);
            ParticleEffect.BLOCK_CRACK.display((ParticleEffect.ParticleData)new ParticleEffect.BlockData(Material.NETHER_PORTAL, (byte)0), direction, 0.1f, this.location, 100.0);
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.location, 2.0)) {
                if (entity instanceof LivingEntity && entity.getEntityId() != this.player.getEntityId() && !(entity instanceof ArmorStand)) {
                    entity.setFireTicks(100);
                    DamageHandler.damageEntity(entity, this.damage, (Ability)this);
                }
            }
            if (this.location.getBlock().getType().isSolid()) {
                this.location.getWorld().createExplosion(this.location, 0.0f);
                if (this.blockDamage) {
                    for (final Location loc : GeneralMethods.getCircle(this.location, (int)this.radius, 0, false, true, 0)) {
                        if (JCMethods.isUnbreakable(loc.getBlock())) {
                            continue;
                        }
                        RegenTempBlock.addTempRegen(loc.getBlock(), Material.AIR, (byte)0, this.regen);
                    }
                }
                return;
            }
        }
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.location;
    }
    
    public String getName() {
        return "SpiritBeam";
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
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return "* JedCore Addon *\n" + config.getString("Abilities.Avatar.SpiritBeam.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Avatar.SpiritBeam.Enabled");
    }
}
