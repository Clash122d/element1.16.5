// 
// Decompiled by Procyon v0.6.0
// 

package me.xnuminousx.spirits.ability.dark;

import me.xnuminousx.spirits.Methods;
import org.bukkit.Sound;
import java.util.Random;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.potion.PotionEffect;
import java.util.Iterator;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import me.xnuminousx.spirits.Main;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.ability.AddonAbility;
import me.xnuminousx.spirits.ability.api.DarkAbility;

public class Intoxicate extends DarkAbility implements AddonAbility
{
    LivingEntity target;
    private Location location;
    private Location origin;
    private Location entityCheck;
    private Vector direction;
    private int currPoint;
    private double range;
    private double selfDamage;
    private long time;
    private long potInt;
    private long harmInt;
    private long cooldown;
    private String hexColor;
    private boolean progress;
    
    public Intoxicate(final Player player) {
        super(player);
        this.target = null;
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        this.setFields();
        this.time = System.currentTimeMillis();
        this.start();
    }
    
    private void setFields() {
        this.cooldown = Main.plugin.getConfig().getLong("Abilities.Spirits.DarkSpirit.Intoxicate.Cooldown");
        this.range = Main.plugin.getConfig().getDouble("Abilities.Spirits.DarkSpirit.Intoxicate.Radius");
        this.potInt = Main.plugin.getConfig().getLong("Abilities.Spirits.DarkSpirit.Intoxicate.PotionInterval");
        this.harmInt = Main.plugin.getConfig().getLong("Abilities.Spirits.DarkSpirit.Intoxicate.HarmInterval");
        this.selfDamage = Main.plugin.getConfig().getDouble("Abilities.Spirits.DarkSpirit.Intoxicate.SelfDamage");
        this.hexColor = Main.plugin.getConfig().getString("Abilities.Spirits.DarkSpirit.Intoxicate.ParticleColor (Has to be 6 characters)");
        this.origin = this.player.getLocation().clone().add(0.0, 1.0, 0.0);
        this.location = this.origin.clone();
        this.direction = this.player.getLocation().getDirection();
        this.progress = true;
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.location)) {
            this.remove();
            return;
        }
        if (!this.bPlayer.getBoundAbilityName().equals(this.getName())) {
            this.remove();
            return;
        }
        if (this.player.isSneaking()) {
            if (this.progress) {
                (this.entityCheck = this.location).add(this.direction.multiply(1));
            }
            if (this.origin.distanceSquared(this.entityCheck) > this.range * this.range) {
                this.progress = false;
            }
            if (this.target == null) {
                for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.entityCheck, 1.0)) {
                    if (entity instanceof LivingEntity && entity.getUniqueId() != this.player.getUniqueId()) {
                        this.target = (LivingEntity)entity;
                    }
                }
            }
            else {
                this.progress = false;
                this.entityCheck = this.target.getLocation();
                this.effect(200, 0.04f, (Entity)this.target, this.target.getLocation().clone());
            }
            return;
        }
        this.remove();
    }
    
    public void effect(final int points, final float size, final Entity target, final Location location) {
        final LivingEntity le = (LivingEntity)target;
        for (int i = 0; i < 6; ++i) {
            this.currPoint += 360 / points;
            if (this.currPoint > 360) {
                this.currPoint = 0;
            }
            final double angle = this.currPoint * 3.141592653589793 / 180.0 * Math.cos(3.141592653589793);
            final double x = size * (12.566370614359172 - angle) * Math.cos(angle + i);
            final double y = 1.2 * Math.cos(angle) + 1.2;
            final double z = size * (12.566370614359172 - angle) * Math.sin(angle + i);
            location.add(x, y, z);
            GeneralMethods.displayColoredParticle(location, this.hexColor, 0.0f, 0.0f, 0.0f);
            GeneralMethods.displayColoredParticle(location, "000000", 0.0f, 0.0f, 0.0f);
            location.subtract(x, y, z);
        }
        if (System.currentTimeMillis() - this.time > this.potInt) {
            for (final PotionEffect targetEffect : le.getActivePotionEffects()) {
                if (isPositiveEffect(targetEffect.getType())) {
                    le.removePotionEffect(targetEffect.getType());
                }
            }
            this.bPlayer.addCooldown((Ability)this);
        }
        if (System.currentTimeMillis() - this.time > this.harmInt) {
            le.addPotionEffect(new PotionEffect(PotionEffectType.WITHER, 100, 1), true);
            le.addPotionEffect(new PotionEffect(PotionEffectType.HUNGER, 1000, 1), true);
            le.addPotionEffect(new PotionEffect(PotionEffectType.CONFUSION, 300, 1), true);
            DamageHandler.damageEntity((Entity)this.player, this.selfDamage, (Ability)this);
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
            return;
        }
        if (new Random().nextInt(20) == 0) {
            this.player.getWorld().playSound(this.player.getLocation(), Sound.ENTITY_ENDER_EYE_DEATH, 1.0f, -1.0f);
        }
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "Intoxicate";
    }
    
    public String getDescription() {
        return String.valueOf(Methods.setSpiritDescription(Methods.SpiritType.DARK, "Offense")) + Main.plugin.getConfig().getString("Language.Abilities.DarkSpirit.Intoxicate.Description");
    }
    
    public String getInstructions() {
        return String.valueOf(Methods.setSpiritDescriptionColor(Methods.SpiritType.DARK)) + Main.plugin.getConfig().getString("Language.Abilities.DarkSpirit.Intoxicate.Instructions");
    }
    
    public String getAuthor() {
        return String.valueOf(Methods.setSpiritDescriptionColor(Methods.SpiritType.DARK)) + String.valueOf(Methods.getAuthor());
    }
    
    public String getVersion() {
        return String.valueOf(Methods.setSpiritDescriptionColor(Methods.SpiritType.DARK)) + Methods.getVersion();
    }
    
    public boolean isEnabled() {
        return Main.plugin.getConfig().getBoolean("Abilities.Spirits.DarkSpirit.Intoxicate.Enabled");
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
        return true;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
}
