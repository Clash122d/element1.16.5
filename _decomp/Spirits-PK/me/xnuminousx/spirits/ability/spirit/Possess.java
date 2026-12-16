// 
// Decompiled by Procyon v0.6.0
// 

package me.xnuminousx.spirits.ability.spirit;

import me.xnuminousx.spirits.Methods;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.util.ParticleEffect;
import java.util.Random;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import me.xnuminousx.spirits.Main;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.ability.AddonAbility;
import me.xnuminousx.spirits.ability.api.SpiritAbility;

public class Possess extends SpiritAbility implements AddonAbility
{
    private LivingEntity target;
    private double range;
    private long time;
    private long duration;
    private double damage;
    private long cooldown;
    private boolean progress;
    private Vector direction;
    private Location entityCheck;
    private Location origin;
    private boolean allowPossession;
    
    public Possess(final Player player) {
        super(player);
        this.target = null;
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        this.setFields();
        this.time = System.currentTimeMillis();
        player.getWorld().playSound(player.getLocation(), Sound.ENTITY_ELDER_GUARDIAN_AMBIENT, 0.2f, 1.0f);
        this.start();
    }
    
    private void setFields() {
        this.cooldown = Main.plugin.getConfig().getLong("Abilities.Spirits.Neutral.Possess.Cooldown");
        this.range = Main.plugin.getConfig().getDouble("Abilities.Spirits.Neutral.Possess.Radius");
        this.damage = Main.plugin.getConfig().getDouble("Abilities.Spirits.Neutral.Possess.Damage");
        this.duration = Main.plugin.getConfig().getLong("Abilities.Spirits.Neutral.Possess.Duration");
        this.origin = this.player.getLocation().clone().add(0.0, 1.0, 0.0);
        this.entityCheck = this.origin.clone();
        this.direction = this.player.getLocation().getDirection();
        this.progress = true;
        this.allowPossession = true;
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.player.getLocation()) || this.origin.distanceSquared(this.entityCheck) > this.range * this.range) {
            this.remove();
            return;
        }
        if (this.bPlayer.isParalyzed()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.getBoundAbilityName().equals(this.getName())) {
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
            return;
        }
        if (this.player.isSneaking()) {
            this.checkEntities();
            return;
        }
        this.remove();
    }
    
    public void checkEntities() {
        if (this.progress) {
            this.entityCheck.add(this.direction.multiply(1));
        }
        if (this.target == null) {
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.entityCheck, 1.5)) {
                if (entity instanceof LivingEntity && entity.getUniqueId() != this.player.getUniqueId()) {
                    this.target = (LivingEntity)entity;
                }
            }
        }
        else {
            this.progress = false;
            this.entityCheck = this.target.getLocation();
            if (this.target instanceof final Player tPlayer) {
                if (tPlayer.isFlying()) {
                    tPlayer.setFlying(false);
                }
            }
            if (System.currentTimeMillis() > this.time + this.duration) {
                DamageHandler.damageEntity((Entity)this.target, this.damage, (Ability)this);
                this.player.getWorld().playSound(this.player.getLocation(), Sound.ENTITY_PLAYER_ATTACK_SWEEP, 1.5f, 0.5f);
                this.remove();
                return;
            }
            this.possess(this.target, this.player.getLocation());
        }
    }
    
    public void possess(final LivingEntity target, final Location location) {
        if (this.allowPossession) {
            this.bPlayer.addCooldown((Ability)this);
            final Location targetLoc = target.getLocation().clone();
            if (targetLoc.getWorld().getName().equals("pvp") && !this.player.getWorld().getName().equals("pvp")) {
                this.remove();
                return;
            }
            targetLoc.setPitch(location.getPitch());
            targetLoc.setYaw(location.getYaw());
            this.player.teleport(targetLoc);
            final Vector vec = targetLoc.getDirection().normalize().multiply(0);
            target.setVelocity(vec);
            if (new Random().nextInt(10) == 0) {
                this.player.getWorld().playSound(targetLoc, Sound.ENTITY_ELDER_GUARDIAN_AMBIENT, 0.1f, 2.0f);
            }
            ParticleEffect.DRAGON_BREATH.display(targetLoc, 0.3f, 1.0f, 0.3f, 0.02f, 1);
            target.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, 120, 2), true);
            target.addPotionEffect(new PotionEffect(PotionEffectType.CONFUSION, 100, 2), true);
            this.player.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 120, 2), true);
        }
    }
    
    public void remove() {
        if (this.player.hasPotionEffect(PotionEffectType.INVISIBILITY)) {
            this.player.removePotionEffect(PotionEffectType.INVISIBILITY);
        }
        super.remove();
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "Possess";
    }
    
    public String getDescription() {
        return String.valueOf(Methods.setSpiritDescription(Methods.SpiritType.NEUTRAL, "Offense")) + Main.plugin.getConfig().getString("Language.Abilities.Spirit.Possess.Description");
    }
    
    public String getInstructions() {
        return String.valueOf(Methods.setSpiritDescriptionColor(Methods.SpiritType.NEUTRAL)) + Main.plugin.getConfig().getString("Language.Abilities.Spirit.Possess.Instructions");
    }
    
    public String getAuthor() {
        return String.valueOf(Methods.setSpiritDescriptionColor(Methods.SpiritType.NEUTRAL)) + String.valueOf(Methods.getAuthor());
    }
    
    public String getVersion() {
        return String.valueOf(Methods.setSpiritDescriptionColor(Methods.SpiritType.NEUTRAL)) + Methods.getVersion();
    }
    
    public boolean isEnabled() {
        return Main.plugin.getConfig().getBoolean("Abilities.Spirits.Neutral.Possess.Enabled");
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
