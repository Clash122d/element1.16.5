// 
// Decompiled by Procyon v0.6.0
// 

package me.xnuminousx.spirits.ability.light;

import me.xnuminousx.spirits.Methods;
import org.bukkit.block.Block;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import me.xnuminousx.spirits.Main;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;
import me.xnuminousx.spirits.ability.api.LightAbility;

public class Orb extends LightAbility implements AddonAbility
{
    private long time;
    private long cooldown;
    private Location location;
    private Location targetLoc;
    private long chargeTime;
    private boolean isCharged;
    private boolean checkEntities;
    private boolean registerOrbLoc;
    private boolean progressExplosion;
    private boolean playDormant;
    private boolean requireGround;
    private long duration;
    private int plantRange;
    private int blindDuration;
    private int nauseaDuration;
    private int potionAmp;
    private double detonateRange;
    private double effectRange;
    private double damage;
    
    public Orb(final Player player) {
        super(player);
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        this.setFields();
        this.time = System.currentTimeMillis();
        this.start();
    }
    
    private void setFields() {
        this.cooldown = Main.plugin.getConfig().getLong("Abilities.Spirits.LightSpirit.Orb.Cooldown");
        this.chargeTime = Main.plugin.getConfig().getLong("Abilities.Spirits.LightSpirit.Orb.ChargeTime");
        this.duration = Main.plugin.getConfig().getLong("Abilities.Spirits.LightSpirit.Orb.Duration");
        this.damage = Main.plugin.getConfig().getDouble("Abilities.Spirits.LightSpirit.Orb.Damage");
        this.plantRange = Main.plugin.getConfig().getInt("Abilities.Spirits.LightSpirit.Orb.PlaceRange");
        this.detonateRange = Main.plugin.getConfig().getInt("Abilities.Spirits.LightSpirit.Orb.DetonateRange");
        this.effectRange = Main.plugin.getConfig().getInt("Abilities.Spirits.LightSpirit.Orb.EffectRange");
        this.blindDuration = Main.plugin.getConfig().getInt("Abilities.Spirits.LightSpirit.Orb.BlindnessDuration");
        this.nauseaDuration = Main.plugin.getConfig().getInt("Abilities.Spirits.LightSpirit.Orb.NauseaDuration");
        this.potionAmp = Main.plugin.getConfig().getInt("Abilities.Spirits.LightSpirit.Orb.PotionPower");
        this.requireGround = Main.plugin.getConfig().getBoolean("Abilities.Spirits.LightSpirit.Orb.RequireGround");
        this.location = this.player.getLocation();
        this.isCharged = false;
        this.checkEntities = false;
        this.registerOrbLoc = true;
        this.progressExplosion = false;
        this.playDormant = false;
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.location)) {
            this.remove();
            return;
        }
        if (!this.isCharged) {
            if (!this.player.isSneaking()) {
                this.remove();
                return;
            }
            if (System.currentTimeMillis() > this.time + this.chargeTime) {
                this.isCharged = true;
            }
        }
        else {
            if (this.player.isSneaking() && !this.playDormant) {
                final Location eyeLoc = this.player.getEyeLocation().add(this.player.getEyeLocation().getDirection().multiply(3));
                ParticleEffect.CRIT.display(eyeLoc, 0.0f, 0.0f, 0.0f, 0.0f, 2);
            }
            else {
                this.playDormant = true;
                if (this.registerOrbLoc) {
                    this.targetLoc = GeneralMethods.getTargetedLocation(this.player, this.plantRange);
                    if (this.requireGround && !this.canSpawn(this.targetLoc)) {
                        this.remove();
                        return;
                    }
                    this.registerOrbLoc = false;
                }
                this.displayOrb(this.targetLoc);
            }
            this.explodeOrb();
        }
    }
    
    public void displayOrb(final Location location) {
        if (this.playDormant) {
            this.progressExplosion = false;
            ParticleEffect.ENCHANTMENT_TABLE.display(location, 3.0f, 1.0f, 3.0f, 0.0f, 1);
            ParticleEffect.END_ROD.display(location, 0.0f, 0.0f, 0.0f, 0.0f, 2);
            ParticleEffect.MAGIC_CRIT.display(location, 0.2f, 0.2f, 0.2f, 0.0f, 3);
            if (this.player.isSneaking()) {
                this.progressExplosion = true;
                this.playDormant = false;
            }
        }
        if (System.currentTimeMillis() > this.time + this.duration) {
            this.playDormant = false;
            ParticleEffect.FIREWORKS_SPARK.display(location, 0.0f, 0.0f, 0.0f, 0.05f, 10);
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
            return;
        }
        this.bPlayer.addCooldown((Ability)this, this.duration);
        this.checkEntities = true;
    }
    
    public void explodeOrb() {
        if (this.checkEntities) {
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.targetLoc, this.detonateRange)) {
                if (entity instanceof LivingEntity && entity.getUniqueId() != this.player.getUniqueId()) {
                    this.progressExplosion = true;
                    this.playDormant = false;
                }
            }
        }
        if (this.progressExplosion) {
            ParticleEffect.FIREWORKS_SPARK.display(this.targetLoc, 0.2f, 0.2f, 0.2f, 0.5f, 50);
            ParticleEffect.END_ROD.display(this.targetLoc, 2.0f, 3.0f, 2.0f, 0.0f, 30);
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.targetLoc, this.effectRange)) {
                if (entity instanceof LivingEntity && entity.getUniqueId() != this.player.getUniqueId()) {
                    final LivingEntity le = (LivingEntity)entity;
                    le.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, this.blindDuration, this.potionAmp));
                    le.addPotionEffect(new PotionEffect(PotionEffectType.CONFUSION, this.nauseaDuration, this.potionAmp));
                    DamageHandler.damageEntity(entity, this.damage, (Ability)this);
                }
            }
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
        }
    }
    
    private boolean canSpawn(final Location loc) {
        final Block targetBlock = loc.getBlock();
        return targetBlock.getRelative(BlockFace.DOWN).getType() != Material.AIR || targetBlock.getRelative(BlockFace.UP).getType() != Material.AIR || targetBlock.getRelative(BlockFace.EAST).getType() != Material.AIR || targetBlock.getRelative(BlockFace.WEST).getType() != Material.AIR || targetBlock.getRelative(BlockFace.NORTH).getType() != Material.AIR || targetBlock.getRelative(BlockFace.SOUTH).getType() != Material.AIR;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "Orb";
    }
    
    public String getDescription() {
        return String.valueOf(Methods.setSpiritDescription(Methods.SpiritType.LIGHT, "Offense")) + Main.plugin.getConfig().getString("Language.Abilities.LightSpirit.Orb.Description");
    }
    
    public String getInstructions() {
        return String.valueOf(Methods.setSpiritDescriptionColor(Methods.SpiritType.LIGHT)) + Main.plugin.getConfig().getString("Language.Abilities.LightSpirit.Orb.Instructions");
    }
    
    public String getAuthor() {
        return String.valueOf(Methods.setSpiritDescriptionColor(Methods.SpiritType.LIGHT)) + String.valueOf(Methods.getAuthor());
    }
    
    public String getVersion() {
        return String.valueOf(Methods.setSpiritDescriptionColor(Methods.SpiritType.LIGHT)) + Methods.getVersion();
    }
    
    public boolean isEnabled() {
        return Main.plugin.getConfig().getBoolean("Abilities.Spirits.LightSpirit.Orb.Enabled");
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
}
