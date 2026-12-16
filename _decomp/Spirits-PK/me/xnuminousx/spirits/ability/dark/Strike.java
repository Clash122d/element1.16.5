// 
// Decompiled by Procyon v0.6.0
// 

package me.xnuminousx.spirits.ability.dark;

import lombok.Generated;
import me.xnuminousx.spirits.Methods;
import java.util.Iterator;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import me.xnuminousx.spirits.Main;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;
import me.xnuminousx.spirits.ability.api.DarkAbility;

public class Strike extends DarkAbility implements AddonAbility
{
    private long cooldown;
    private Location origin;
    private Location location;
    private int range;
    private Vector direction;
    private boolean progress;
    private double damage;
    
    public Strike(final Player player) {
        super(player);
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        this.setFields();
        this.start();
    }
    
    private void setFields() {
        this.cooldown = Main.plugin.getConfig().getLong("Abilities.Spirits.DarkSpirit.Strike.Cooldown");
        this.damage = Main.plugin.getConfig().getDouble("Abilities.Spirits.DarkSpirit.Strike.Damage");
        this.range = Main.plugin.getConfig().getInt("Abilities.Spirits.DarkSpirit.Strike.Range");
        this.origin = this.player.getLocation().clone().add(0.0, 1.0, 0.0);
        this.location = this.origin.clone();
        this.direction = this.player.getLocation().getDirection();
        this.progress = true;
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.player.getLocation()) || this.origin.distanceSquared(this.location) > this.range * this.range) {
            this.remove();
            return;
        }
        this.strike();
    }
    
    public void strike() {
        if (this.progress) {
            this.location.add(this.direction.multiply(1));
            ParticleEffect.CRIT.display(this.location, 0.0f, 0.0f, 0.0f, 0.0f, 1);
        }
        for (final Entity target : GeneralMethods.getEntitiesAroundPoint(this.location, 1.5)) {
            if (target instanceof final LivingEntity le) {
                if (le == this.player) {
                    continue;
                }
                if (le instanceof ArmorStand) {
                    continue;
                }
                final Location location = this.player.getLocation();
                this.progress = false;
                final Location tLoc = le.getLocation().clone();
                tLoc.setPitch(location.getPitch());
                tLoc.setYaw(location.getYaw());
                this.player.teleport(tLoc);
                DamageHandler.damageEntity(target, this.damage, (Ability)this);
                this.player.getWorld().playSound(location, Sound.ENTITY_PLAYER_BURP, 0.2f, 0.2f);
                this.bPlayer.addCooldown((Ability)this);
                this.remove();
            }
        }
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "Strike";
    }
    
    public String getDescription() {
        return Methods.setSpiritDescription(Methods.SpiritType.DARK, "Offense") + Main.plugin.getConfig().getString("Language.Abilities.DarkSpirit.Strike.Description");
    }
    
    public String getInstructions() {
        return Methods.setSpiritDescriptionColor(Methods.SpiritType.DARK) + Main.plugin.getConfig().getString("Language.Abilities.DarkSpirit.Strike.Instructions");
    }
    
    public String getAuthor() {
        return Methods.setSpiritDescriptionColor(Methods.SpiritType.DARK) + String.valueOf(Methods.getAuthor());
    }
    
    public String getVersion() {
        return Methods.setSpiritDescriptionColor(Methods.SpiritType.DARK) + Methods.getVersion();
    }
    
    public boolean isEnabled() {
        return Main.plugin.getConfig().getBoolean("Abilities.Spirits.DarkSpirit.Strike.Enabled");
    }
    
    public boolean isExplosiveAbility() {
        return false;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isIgniteAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    @Generated
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Generated
    public Location getOrigin() {
        return this.origin;
    }
    
    @Generated
    public int getRange() {
        return this.range;
    }
    
    @Generated
    public Vector getDirection() {
        return this.direction;
    }
    
    @Generated
    public boolean isProgress() {
        return this.progress;
    }
    
    @Generated
    public double getDamage() {
        return this.damage;
    }
    
    @Generated
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Generated
    public void setOrigin(final Location origin) {
        this.origin = origin;
    }
    
    @Generated
    public void setLocation(final Location location) {
        this.location = location;
    }
    
    @Generated
    public void setRange(final int range) {
        this.range = range;
    }
    
    @Generated
    public void setDirection(final Vector direction) {
        this.direction = direction;
    }
    
    @Generated
    public void setProgress(final boolean progress) {
        this.progress = progress;
    }
    
    @Generated
    public void setDamage(final double damage) {
        this.damage = damage;
    }
}
