// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.avatar.elementsphere;

import lombok.Generated;
import com.jedk1.jedcore.JedCore;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.jedk1.jedcore.util.RegenTempBlock;
import com.projectkorra.projectkorra.ability.WaterAbility;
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

public class ESWater extends AvatarAbility implements AddonAbility
{
    private Location location;
    private Vector direction;
    private double travelled;
    private long cooldown;
    private double range;
    private double damage;
    private int speed;
    
    public ESWater(final Player player) {
        super(player);
        if (!hasAbility(player, (Class)ElementSphere.class)) {
            return;
        }
        final ElementSphere currES = (ElementSphere)getAbility(player, (Class)ElementSphere.class);
        if (currES.getWaterUses() == 0) {
            return;
        }
        if (this.bPlayer.isOnCooldown("ESWater")) {
            return;
        }
        this.setFields();
        this.bPlayer.addCooldown("ESWater", this.getCooldown());
        currES.setWaterUses(currES.getWaterUses() - 1);
        this.location = player.getEyeLocation().clone().add(player.getEyeLocation().getDirection().multiply(1));
        this.start();
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.cooldown = config.getLong("Abilities.Avatar.ElementSphere.Water.Cooldown");
        this.range = config.getDouble("Abilities.Avatar.ElementSphere.Water.Range");
        this.damage = config.getDouble("Abilities.Avatar.ElementSphere.Water.Damage");
        this.speed = config.getInt("Abilities.Avatar.ElementSphere.Water.Speed");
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
            if (!this.player.isDead()) {
                this.direction = GeneralMethods.getDirection(this.player.getLocation(), VersionUtil.getTargetedLocation(this.player, this.range, Material.WATER)).normalize();
            }
            this.location = this.location.add(this.direction.clone().multiply(1));
            if (GeneralMethods.isSolid(this.location.getBlock()) || !this.isTransparent(this.location.getBlock())) {
                this.travelled = this.range;
                return;
            }
            WaterAbility.playWaterbendingSound(this.location);
            RegenTempBlock.addTempRegenLiquid(this.location.getBlock(), Material.WATER, 0, 100L);
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.location, 2.5)) {
                if (entity instanceof LivingEntity && entity.getEntityId() != this.player.getEntityId() && !(entity instanceof ArmorStand)) {
                    DamageHandler.damageEntity(entity, this.damage, (Ability)this);
                    this.travelled = this.range;
                }
            }
        }
    }
    
    public String getName() {
        return "ElementSphere Water";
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
    
    @Generated
    public Location getLocation() {
        return this.location;
    }
    
    @Generated
    public long getCooldown() {
        return this.cooldown;
    }
}
