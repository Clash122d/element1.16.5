// 
// Decompiled by Procyon v0.6.0
// 

package me.xnuminousx.spirits.ability.light;

import me.xnuminousx.spirits.Methods;
import org.bukkit.Sound;
import java.util.Random;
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
import me.xnuminousx.spirits.ability.api.LightAbility;

public class Alleviate extends LightAbility implements AddonAbility
{
    private LivingEntity target;
    private Location location;
    private Location origin;
    private Location entityCheck;
    private Vector direction;
    private int currPoint;
    private int healDuration;
    private int nightVisDuration;
    private double range;
    private double selfDamage;
    private long time;
    private long potInt;
    private long healInt;
    private long otherCooldown;
    private long selfCooldown;
    private long chargeTime;
    private String hexColor;
    private String selfHexColor;
    private boolean progress;
    private boolean playingAlleviate;
    private boolean removeNegPots;
    
    public Alleviate(final Player player) {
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
        this.otherCooldown = Main.plugin.getConfig().getLong("Abilities.Spirits.LightSpirit.Alleviate.Others.Cooldown");
        this.range = Main.plugin.getConfig().getDouble("Abilities.Spirits.LightSpirit.Alleviate.Others.Range");
        this.potInt = Main.plugin.getConfig().getLong("Abilities.Spirits.LightSpirit.Alleviate.Others.PotionInterval");
        this.healInt = Main.plugin.getConfig().getLong("Abilities.Spirits.LightSpirit.Alleviate.Others.HealInterval");
        this.selfDamage = Main.plugin.getConfig().getDouble("Abilities.Spirits.LightSpirit.Alleviate.Others.SelfDamage");
        this.hexColor = Main.plugin.getConfig().getString("Abilities.Spirits.LightSpirit.Alleviate.Others.ParticleColor (Has to be 6 characters)");
        this.selfCooldown = Main.plugin.getConfig().getLong("Abilities.Spirits.LightSpirit.Alleviate.Self.Cooldown");
        this.chargeTime = Main.plugin.getConfig().getLong("Abilities.Spirits.LightSpirit.Alleviate.Self.ChargeTime");
        this.healDuration = Main.plugin.getConfig().getInt("Abilities.Spirits.LightSpirit.Alleviate.Self.HealDuration");
        this.nightVisDuration = Main.plugin.getConfig().getInt("Abilities.Spirits.LightSpirit.Alleviate.Self.NightVisionDuration");
        this.removeNegPots = Main.plugin.getConfig().getBoolean("Abilities.Spirits.LightSpirit.Alleviate.Self.RemoveNegativePotionEffects");
        this.selfHexColor = Main.plugin.getConfig().getString("Abilities.Spirits.LightSpirit.Alleviate.Self.ParticleColor (Has to be 6 characters)");
        this.origin = this.player.getLocation().clone().add(0.0, 1.0, 0.0);
        this.location = this.origin.clone();
        this.direction = this.player.getLocation().getDirection();
        this.progress = true;
        this.playingAlleviate = false;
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
                this.progressSanctity(200, 0.04f);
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
                this.progressAlleviate(200, 0.04f, (Entity)this.target, this.target.getLocation().clone());
            }
            return;
        }
        this.remove();
    }
    
    public void progressAlleviate(final int points, final float size, final Entity target, final Location location) {
        this.playingAlleviate = true;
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
            location.subtract(x, y, z);
        }
        if (System.currentTimeMillis() - this.time > this.potInt) {
            for (final PotionEffect targetEffect : le.getActivePotionEffects()) {
                if (isNegativeEffect(targetEffect.getType())) {
                    le.removePotionEffect(targetEffect.getType());
                }
            }
            this.bPlayer.addCooldown((Ability)this, this.otherCooldown);
        }
        if (System.currentTimeMillis() - this.time > this.healInt) {
            le.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 100, 1), true);
            this.bPlayer.addCooldown((Ability)this, this.otherCooldown);
            this.remove();
            return;
        }
        if (!this.player.isSneaking()) {
            this.bPlayer.addCooldown((Ability)this, this.otherCooldown);
        }
        if (new Random().nextInt(20) == 0) {
            target.getWorld().playSound(target.getLocation(), Sound.ENTITY_ENDER_EYE_DEATH, 1.0f, 1.0f);
        }
    }
    
    public void progressSanctity(final int points, final float size) {
        if (this.playingAlleviate) {
            return;
        }
        final Location location = this.player.getLocation();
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
            GeneralMethods.displayColoredParticle(location, this.selfHexColor, 0.0f, 0.0f, 0.0f);
            location.subtract(x, y, z);
        }
        if (System.currentTimeMillis() > this.time + this.chargeTime) {
            for (final PotionEffect playerEffects : this.player.getActivePotionEffects()) {
                if (isNegativeEffect(playerEffects.getType()) && this.removeNegPots) {
                    this.player.removePotionEffect(playerEffects.getType());
                }
            }
            this.player.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, this.healDuration * 100, 1), true);
            this.player.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, this.nightVisDuration * 100, 1));
            this.bPlayer.addCooldown((Ability)this, this.selfCooldown);
            this.remove();
            return;
        }
        if (!this.player.isSneaking()) {
            this.bPlayer.addCooldown((Ability)this, this.selfCooldown);
        }
        if (new Random().nextInt(20) == 0) {
            this.player.getWorld().playSound(this.player.getLocation(), Sound.ENTITY_ENDER_EYE_DEATH, 1.0f, 1.0f);
        }
    }
    
    public long getCooldown() {
        return 0L;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "Alleviate";
    }
    
    public String getDescription() {
        return Methods.setSpiritDescription(Methods.SpiritType.LIGHT, "Utility") + Main.plugin.getConfig().getString("Language.Abilities.LightSpirit.Alleviate.Description");
    }
    
    public String getInstructions() {
        return Methods.setSpiritDescriptionColor(Methods.SpiritType.LIGHT) + Main.plugin.getConfig().getString("Language.Abilities.LightSpirit.Alleviate.Instructions");
    }
    
    public String getAuthor() {
        return Methods.setSpiritDescriptionColor(Methods.SpiritType.LIGHT) + String.valueOf(Methods.getAuthor());
    }
    
    public String getVersion() {
        return Methods.setSpiritDescriptionColor(Methods.SpiritType.LIGHT) + Methods.getVersion();
    }
    
    public boolean isEnabled() {
        return Main.plugin.getConfig().getBoolean("Abilities.Spirits.LightSpirit.Alleviate.Enabled");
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
