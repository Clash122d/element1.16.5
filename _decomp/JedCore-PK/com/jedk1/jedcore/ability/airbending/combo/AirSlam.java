// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.airbending.combo;

import me.frep.vulcan.api.event.VulcanFlagEvent;
import java.time.Duration;
import com.projectkorra.projectkorra.ProjectKorra;
import com.jedk1.jedcore.JedCore;
import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import java.util.ArrayList;
import org.bukkit.Location;
import com.jedk1.jedcore.util.ThrownEntityTracker;
import com.projectkorra.projectkorra.object.HorizontalVelocityTracker;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.AirAbility;

public class AirSlam extends AirAbility implements AddonAbility, ComboAbility
{
    private long cooldown;
    private double power;
    private int range;
    private LivingEntity target;
    private long time;
    
    public AirSlam(final Player player) {
        super(player);
        if (!this.bPlayer.canBendIgnoreBinds((CoreAbility)this)) {
            return;
        }
        this.setFields();
        final Entity target = GeneralMethods.getTargetedEntity(player, (double)this.range);
        if (!(target instanceof LivingEntity)) {
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild((Ability)this, target.getLocation())) {
            return;
        }
        this.target = (LivingEntity)target;
        target.setVelocity(new Vector(0, 2, 0));
        this.time = System.currentTimeMillis();
        this.bPlayer.addCooldown((Ability)this);
        this.start();
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.cooldown = config.getLong("Abilities.Air.AirCombo.AirSlam.Cooldown");
        this.power = config.getDouble("Abilities.Air.AirCombo.AirSlam.Power");
        this.range = config.getInt("Abilities.Air.AirCombo.AirSlam.Range");
    }
    
    public void progress() {
        if (this.player == null || this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() > this.time + 50L) {
            final Vector dir = this.player.getLocation().getDirection();
            this.bypassAntiCheat((Entity)this.target);
            GeneralMethods.setVelocity((Entity)this.target, new Vector(dir.getX(), 0.05, dir.getZ()).multiply(this.power));
            new HorizontalVelocityTracker((Entity)this.target, this.player, 0L, (Ability)this);
            new ThrownEntityTracker((Ability)this, (Entity)this.target, this.player, 0L);
            this.target.setFallDistance(0.0f);
        }
        if (System.currentTimeMillis() > this.time + 400L) {
            this.remove();
            return;
        }
        playAirbendingParticles(this.target.getLocation(), 10);
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "AirSlam";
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
    
    public Object createNewComboInstance(final Player player) {
        return new AirSlam(player);
    }
    
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> combination = new ArrayList<ComboManager.AbilityInformation>();
        combination.add(new ComboManager.AbilityInformation("AirSwipe", ClickType.SHIFT_DOWN));
        combination.add(new ComboManager.AbilityInformation("AirBlast", ClickType.SHIFT_UP));
        combination.add(new ComboManager.AbilityInformation("AirBlast", ClickType.SHIFT_DOWN));
        return combination;
    }
    
    public String getInstructions() {
        return "AirSwipe (Hold Shift) > AirBlast (Release Shift) > AirBlast (Hold Shift)";
    }
    
    public String getDescription() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return "* JedCore Addon *\n" + config.getString("Abilities.Air.AirCombo.AirSlam.Description");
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
        return config.getBoolean("Abilities.Air.AirCombo.AirSlam.Enabled");
    }
    
    private void bypassAntiCheat(final Entity entity) {
        if (entity instanceof final Player player) {
            ProjectKorra.vulcanBypassManager.applyTempBypass(Duration.ofSeconds(5L), event -> {
                if (!event.getPlayer().equals(player)) {
                    return false;
                }
                else {
                    final String check = event.getCheck().getName();
                    return check.equals("jump") || check.equals("flight");
                }
            });
        }
    }
}
