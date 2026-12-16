// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.avatar.elementsphere;

import com.jedk1.jedcore.JedCore;
import com.projectkorra.projectkorra.firebending.BlazeArc;
import org.bukkit.block.BlockFace;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.ability.FireAbility;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.GeneralMethods;
import com.jedk1.jedcore.util.VersionUtil;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.AvatarAbility;

public class ESFire extends AvatarAbility implements AddonAbility
{
    private Location location;
    private Vector direction;
    private double travelled;
    private long cooldown;
    private double range;
    private double damage;
    private long burnTime;
    private int speed;
    private boolean controllable;
    
    public ESFire(final Player player) {
        super(player);
        if (!hasAbility(player, (Class)ElementSphere.class)) {
            return;
        }
        final ElementSphere currES = (ElementSphere)getAbility(player, (Class)ElementSphere.class);
        if (currES.getFireUses() == 0) {
            return;
        }
        if (this.bPlayer.isOnCooldown("ESFire")) {
            return;
        }
        this.setFields();
        this.bPlayer.addCooldown("ESFire", this.getCooldown());
        currES.setFireUses(currES.getFireUses() - 1);
        this.location = player.getEyeLocation().clone().add(player.getEyeLocation().getDirection().multiply(1));
        this.direction = this.location.getDirection().clone();
        this.start();
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.cooldown = config.getLong("Abilities.Avatar.ElementSphere.Fire.Cooldown");
        this.range = config.getDouble("Abilities.Avatar.ElementSphere.Fire.Range");
        this.damage = config.getDouble("Abilities.Avatar.ElementSphere.Fire.Damage");
        this.burnTime = config.getLong("Abilities.Avatar.ElementSphere.Fire.BurnDuration");
        this.speed = config.getInt("Abilities.Avatar.ElementSphere.Fire.Speed");
        this.controllable = config.getBoolean("Abilities.Avatar.ElementSphere.Fire.Controllable");
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (this.travelled >= this.range) {
            this.remove();
            return;
        }
        this.advanceAttack();
    }
    
    private void advanceAttack() {
        for (int i = 0; i < this.speed; ++i) {
            ++this.travelled;
            if (this.travelled >= this.range) {
                return;
            }
            if (!this.player.isDead() && this.controllable) {
                this.direction = GeneralMethods.getDirection(this.player.getLocation(), VersionUtil.getTargetedLocation(this.player, this.range, Material.WATER, Material.WATER)).normalize();
            }
            this.location = this.location.add(this.direction.clone().multiply(1));
            if (GeneralMethods.isSolid(this.location.getBlock()) || isWater(this.location.getBlock())) {
                this.travelled = this.range;
                return;
            }
            ParticleEffect.LARGE_SMOKE.display(this.location, (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.01f, 2);
            ParticleEffect.FLAME.display(this.location, (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.02f, 5);
            FireAbility.playFirebendingSound(this.location);
            this.placeFire();
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.location, 2.5)) {
                if (entity instanceof LivingEntity && entity.getEntityId() != this.player.getEntityId() && !(entity instanceof ArmorStand)) {
                    DamageHandler.damageEntity(entity, this.damage, (Ability)this);
                    entity.setFireTicks(Math.round((float)(this.burnTime / 50L)));
                    this.travelled = this.range;
                }
            }
        }
    }
    
    private void placeFire() {
        if (GeneralMethods.isSolid(this.location.getBlock().getRelative(BlockFace.DOWN))) {
            this.location.getBlock().setType(Material.FIRE);
            new BlazeArc(this.player, this.location, this.direction, 2.0);
        }
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.location;
    }
    
    public String getName() {
        return "ElementSphere Fire";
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
        return config.getBoolean("Abilities.Avatar.ElementSphere.Enabled");
    }
}
