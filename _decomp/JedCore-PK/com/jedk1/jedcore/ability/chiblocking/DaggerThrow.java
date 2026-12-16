// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.chiblocking;

import java.util.Optional;
import com.projectkorra.projectkorra.ability.util.Collision;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import com.jedk1.jedcore.JedCore;
import com.jedk1.jedcore.JCMethods;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import java.util.Iterator;
import com.jedk1.jedcore.util.AbilitySelector;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import org.bukkit.entity.Arrow;
import org.bukkit.Location;
import java.util.List;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.ChiAbility;

public class DaggerThrow extends ChiAbility implements AddonAbility
{
    private static List<AbilityInteraction> interactions;
    private static boolean particles;
    private static double damage;
    private Location location;
    private long time;
    private int shots;
    private long cooldown;
    private boolean limitEnabled;
    private int maxShots;
    private int hits;
    private List<Arrow> arrows;
    
    public DaggerThrow(final Player player) {
        super(player);
        this.shots = 1;
        this.hits = 0;
        this.arrows = new ArrayList<Arrow>();
        if (this instanceof DamageAbility) {
            return;
        }
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        if (this.bPlayer.isOnCooldown("DaggerThrowShot")) {
            return;
        }
        if (hasAbility(player, (Class)DaggerThrow.class)) {
            final DaggerThrow dt = (DaggerThrow)getAbility(player, (Class)DaggerThrow.class);
            dt.shootArrow();
            return;
        }
        this.setFields();
        this.time = System.currentTimeMillis() + 500L;
        this.start();
        this.shootArrow();
    }
    
    public static void damageEntityFromArrow(final Player player, final LivingEntity entity, final Arrow arrow) {
        if (GeneralMethods.isRegionProtectedFromBuild((Player)arrow.getShooter(), "DaggerThrow", arrow.getLocation())) {
            return;
        }
        arrow.setVelocity(new Vector(0, 0, 0));
        entity.setNoDamageTicks(0);
        final double prevHealth = entity.getHealth();
        final Player shooter = (Player)arrow.getShooter();
        final DamageAbility da = new DamageAbility(shooter);
        DamageHandler.damageEntity((Entity)entity, DaggerThrow.damage, (Ability)da);
        da.remove();
        if (prevHealth > entity.getHealth()) {
            arrow.remove();
        }
        if (!(entity instanceof Player)) {
            return;
        }
        final DaggerThrow dt = (DaggerThrow)CoreAbility.getAbility(shooter, (Class)DaggerThrow.class);
        if (dt == null) {
            return;
        }
        final DaggerThrow daggerThrow2;
        final DaggerThrow daggerThrow = daggerThrow2 = dt;
        ++daggerThrow2.hits;
        final Player target = (Player)entity;
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(target);
        for (final AbilityInteraction interaction : DaggerThrow.interactions) {
            if (!interaction.enabled) {
                continue;
            }
            if (dt.hits < interaction.hitRequirement) {
                continue;
            }
            final CoreAbility abilityDefinition = AbilitySelector.getAbility(interaction.name);
            if (abilityDefinition == null) {
                continue;
            }
            final CoreAbility ability = CoreAbility.getAbility(target, (Class)abilityDefinition.getClass());
            if (ability == null) {
                continue;
            }
            ability.remove();
            bPlayer.addCooldown((Ability)ability, interaction.cooldown);
        }
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.cooldown = config.getLong("Abilities.Chi.DaggerThrow.Cooldown");
        this.limitEnabled = config.getBoolean("Abilities.Chi.DaggerThrow.MaxDaggers.Enabled");
        this.maxShots = config.getInt("Abilities.Chi.DaggerThrow.MaxDaggers.Amount");
        DaggerThrow.particles = config.getBoolean("Abilities.Chi.DaggerThrow.ParticleTrail");
        DaggerThrow.damage = config.getDouble("Abilities.Chi.DaggerThrow.Damage");
        this.loadInteractions();
    }
    
    private void loadInteractions() {
        DaggerThrow.interactions.clear();
        final String path = "Abilities.Chi.DaggerThrow.Interactions";
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        final ConfigurationSection section = config.getConfigurationSection("Abilities.Chi.DaggerThrow.Interactions");
        for (final String abilityName : section.getKeys(false)) {
            DaggerThrow.interactions.add(new AbilityInteraction(abilityName));
        }
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() > this.time) {
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
            return;
        }
        if (this.shots > this.maxShots && this.limitEnabled) {
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
        }
    }
    
    private void shootArrow() {
        if (JCMethods.removeItemFromInventory(this.player, Material.ARROW, 1)) {
            ++this.shots;
            this.location = this.player.getEyeLocation();
            final Vector vector = this.location.toVector().add(this.location.getDirection().multiply(2.5)).toLocation(this.location.getWorld()).toVector().subtract(this.player.getEyeLocation().toVector());
            final Arrow arrow = (Arrow)this.player.launchProjectile((Class)Arrow.class);
            arrow.setVelocity(vector);
            arrow.getLocation().setDirection(vector);
            arrow.setKnockbackStrength(0);
            arrow.setBounce(false);
            arrow.setMetadata("daggerthrow", (MetadataValue)new FixedMetadataValue((Plugin)JedCore.plugin, (Object)"1"));
            if (DaggerThrow.particles) {
                arrow.setCritical(true);
            }
            this.arrows.add(arrow);
            this.time = System.currentTimeMillis() + 500L;
            this.bPlayer.addCooldown("DaggerThrowShot", 100L);
        }
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public List<Location> getLocations() {
        return this.arrows.stream().map((Function<? super Object, ?>)Entity::getLocation).collect((Collector<? super Object, ?, List<Location>>)Collectors.toList());
    }
    
    public double getCollisionRadius() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getDouble("Abilities.Chi.DaggerThrow.AbilityCollisionRadius");
    }
    
    public void handleCollision(final Collision collision) {
        if (collision.isRemovingFirst()) {
            final Location location = collision.getLocationFirst();
            final Optional<Arrow> collidedObject = this.arrows.stream().filter(arrow -> arrow.getLocation().equals((Object)location)).findAny();
            if (collidedObject.isPresent()) {
                this.arrows.remove(collidedObject.get());
                collidedObject.get().remove();
            }
        }
    }
    
    public String getName() {
        return "DaggerThrow";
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
        return "* JedCore Addon *\n" + config.getString("Abilities.Chi.DaggerThrow.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Chi.DaggerThrow.Enabled");
    }
    
    static {
        DaggerThrow.interactions = new ArrayList<AbilityInteraction>();
    }
    
    public static class DamageAbility extends DaggerThrow
    {
        public DamageAbility(final Player player) {
            super(player);
            this.start();
        }
        
        @Override
        public long getCooldown() {
            return 0L;
        }
        
        @Override
        public Location getLocation() {
            return null;
        }
        
        @Override
        public String getName() {
            return "DaggerThrow";
        }
        
        @Override
        public boolean isHarmlessAbility() {
            return false;
        }
        
        @Override
        public boolean isSneakAbility() {
            return false;
        }
        
        @Override
        public void progress() {
            this.remove();
        }
    }
    
    private class AbilityInteraction
    {
        public boolean enabled;
        public long cooldown;
        public int hitRequirement;
        public String name;
        
        public AbilityInteraction(final String abilityName) {
            this.name = abilityName;
            this.loadConfig();
        }
        
        public void loadConfig() {
            final ConfigurationSection config = JedCoreConfig.getConfig(DaggerThrow.this.player);
            this.enabled = config.getBoolean("Abilities.Chi.DaggerThrow.Interactions." + this.name + ".Enabled", true);
            this.cooldown = config.getLong("Abilities.Chi.DaggerThrow.Interactions." + this.name + ".Cooldown", 1000L);
            this.hitRequirement = config.getInt("Abilities.Chi.DaggerThrow.Interactions." + this.name + ".HitsRequired", 1);
        }
    }
}
