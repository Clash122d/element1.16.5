// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.airbending.combo;

import com.jedk1.jedcore.JedCore;
import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import org.bukkit.Location;
import java.util.Iterator;
import com.projectkorra.projectkorra.object.HorizontalVelocityTracker;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.util.Vector;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import java.util.List;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.FlightAbility;

public class SwiftStream extends FlightAbility implements AddonAbility, ComboAbility
{
    public long cooldown;
    public double dragFactor;
    public long duration;
    private List<LivingEntity> affectedEntities;
    private long startTime;
    
    public SwiftStream(final Player player) {
        super(player);
        this.affectedEntities = new ArrayList<LivingEntity>();
        if (!this.bPlayer.canBendIgnoreBinds((CoreAbility)this) || !this.bPlayer.canUseFlight()) {
            return;
        }
        this.setFields();
        this.startTime = System.currentTimeMillis();
        this.launch();
        this.start();
        this.bPlayer.addCooldown((Ability)this);
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.cooldown = config.getLong("Abilities.Air.AirCombo.SwiftStream.Cooldown");
        this.dragFactor = config.getDouble("Abilities.Air.AirCombo.SwiftStream.DragFactor");
        this.duration = config.getLong("Abilities.Air.AirCombo.SwiftStream.Duration");
    }
    
    public void launch() {
        Vector v = this.player.getEyeLocation().getDirection().normalize();
        v = v.multiply(5);
        v.add(new Vector(0.0, 0.2, 0.0));
        GeneralMethods.setVelocity((Entity)this.player, v);
    }
    
    public void affectNearby() {
        for (final Entity e : GeneralMethods.getEntitiesAroundPoint(this.player.getLocation(), 2.5)) {
            if (e instanceof LivingEntity && !this.affectedEntities.contains(e) && e.getEntityId() != this.player.getEntityId()) {
                Vector v = this.player.getVelocity().clone();
                v = v.multiply(this.dragFactor);
                v = v.setY(this.player.getVelocity().getY());
                v = v.add(new Vector(0.0, 0.15, 0.0));
                GeneralMethods.setVelocity(e, v);
                this.affectedEntities.add((LivingEntity)e);
                new HorizontalVelocityTracker(e, this.player, 200L, (Ability)this);
            }
        }
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreBindsCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() > this.startTime + this.duration) {
            this.remove();
            return;
        }
        playAirbendingParticles(this.player.getLocation(), 4);
        this.affectNearby();
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "SwiftStream";
    }
    
    public boolean isHiddenAbility() {
        return true;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public Object createNewComboInstance(final Player player) {
        return new SwiftStream(player);
    }
    
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> combination = new ArrayList<ComboManager.AbilityInformation>();
        combination.add(new ComboManager.AbilityInformation("Flight", ClickType.SHIFT_UP));
        combination.add(new ComboManager.AbilityInformation("Flight", ClickType.LEFT_CLICK));
        combination.add(new ComboManager.AbilityInformation("Flight", ClickType.LEFT_CLICK));
        return combination;
    }
    
    public String getInstructions() {
        return "Flight (Start Flying) > Flight (Release Shift) > Flight (Left Click) > Flight (Left Click)";
    }
    
    public String getDescription() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return "* JedCore Addon *\n" + config.getString("Abilities.Air.AirCombo.SwiftStream.Description");
    }
    
    public String getAuthor() {
        return JedCore.dev;
    }
    
    public String getVersion() {
        return JedCore.version;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Air.AirCombo.SwiftStream.Enabled");
    }
}
