// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.waterbending;

import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.jedk1.jedcore.JedCore;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.jedk1.jedcore.util.RegenTempBlock;
import com.projectkorra.projectkorra.GeneralMethods;
import com.jedk1.jedcore.util.VersionUtil;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class DrainBlast extends WaterAbility implements AddonAbility
{
    private Location location;
    private Vector direction;
    private double travelled;
    private double blastRange;
    private double blastDamage;
    private double blastSpeed;
    private int holdRange;
    
    public DrainBlast(final Player player, final double range, final double damage, final double speed, final int holdrange) {
        super(player);
        this.blastRange = range;
        this.blastDamage = damage;
        this.blastSpeed = speed;
        this.holdRange = holdrange;
        this.location = player.getEyeLocation().clone().add(player.getEyeLocation().getDirection().multiply(this.holdRange));
        this.start();
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (this.travelled >= this.blastRange) {
            this.remove();
            return;
        }
        this.advanceAttack();
    }
    
    private void advanceAttack() {
        for (int i = 0; i < this.blastSpeed; ++i) {
            ++this.travelled;
            if (this.travelled >= this.blastRange) {
                return;
            }
            if (!this.player.isDead()) {
                this.direction = GeneralMethods.getDirection(this.player.getLocation(), VersionUtil.getTargetedLocation(this.player, this.blastRange, Material.WATER, Material.WATER)).normalize();
            }
            this.location = this.location.add(this.direction.clone().multiply(1));
            if (GeneralMethods.isSolid(this.location.getBlock()) || !this.isTransparent(this.location.getBlock())) {
                this.travelled = this.blastRange;
                return;
            }
            playWaterbendingSound(this.location);
            RegenTempBlock.addTempRegen(this.location.getBlock(), Material.WATER, (byte)0, 100L);
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.location, 2.5)) {
                if (entity instanceof LivingEntity && entity.getEntityId() != this.player.getEntityId() && !(entity instanceof ArmorStand)) {
                    DamageHandler.damageEntity(entity, this.blastDamage, (Ability)this);
                    this.travelled = this.blastRange;
                }
            }
        }
    }
    
    public long getCooldown() {
        return 0L;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "Drain";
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
        return "* JedCore Addon *\n" + config.getString("Abilities.Water.Drain.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Water.Drain.Enabled");
    }
}
