// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending.combo;

import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import org.bukkit.Location;
import java.util.List;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.util.Vector;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.earthbending.RaiseEarth;
import java.util.Map;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class EarthPillars extends EarthAbility implements ComboAbility
{
    public double radius;
    public double damage;
    public double power;
    public double fallThreshold;
    public boolean damaging;
    public Map<RaiseEarth, LivingEntity> entities;
    
    public EarthPillars(final Player player, final boolean fall) {
        super(player);
        this.setFields(fall);
        if (!this.bPlayer.canBendIgnoreBinds(this) || !EarthAbility.isEarthbendable(player.getLocation().getBlock().getRelative(BlockFace.DOWN), true, true, false)) {
            return;
        }
        if (fall && player.getFallDistance() < this.fallThreshold) {
            return;
        }
        for (final Entity e : GeneralMethods.getEntitiesAroundPoint(player.getLocation(), this.radius)) {
            if (e instanceof LivingEntity && e.getEntityId() != player.getEntityId() && EarthAbility.isEarthbendable(e.getLocation().getBlock().getRelative(BlockFace.DOWN), true, true, false)) {
                ParticleEffect.BLOCK_DUST.display(new ParticleEffect.BlockData(e.getLocation().clone().subtract(0.0, 1.0, 0.0).getBlock().getType()), 1.0f, 0.1f, 1.0f, 0.0f, 6, e.getLocation(), 255.0);
                this.affect((LivingEntity)e);
            }
        }
        if (this.entities.isEmpty()) {
            return;
        }
        this.start();
    }
    
    private void setFields(final boolean fall) {
        this.radius = CoreAbility.getConfig().getDouble("Abilities.Earth.EarthPillars.Radius");
        this.damage = CoreAbility.getConfig().getDouble("Abilities.Earth.EarthPillars.Damage.Value");
        this.power = CoreAbility.getConfig().getDouble("Abilities.Earth.EarthPillars.Power");
        this.damaging = CoreAbility.getConfig().getBoolean("Abilities.Earth.EarthPillars.Damage.Enabled");
        this.entities = new HashMap<RaiseEarth, LivingEntity>();
        if (fall) {
            this.fallThreshold = CoreAbility.getConfig().getDouble("Abilities.Earth.EarthPillars.FallThreshold");
            this.damaging = true;
            this.damage *= this.power;
            this.radius = this.fallThreshold;
            this.power += ((this.player.getFallDistance() > this.fallThreshold) ? this.player.getFallDistance() : this.fallThreshold) / 100.0;
        }
    }
    
    public void affect(final LivingEntity lent) {
        final RaiseEarth re = new RaiseEarth(this.player, lent.getLocation().clone().subtract(0.0, 1.0, 0.0), 3);
        this.entities.put(re, lent);
    }
    
    @Override
    public void progress() {
        final List<RaiseEarth> removal = new ArrayList<RaiseEarth>();
        for (final RaiseEarth abil : this.entities.keySet()) {
            if (abil.isRemoved() && abil.isStarted()) {
                final LivingEntity lent = this.entities.get(abil);
                if (!lent.isDead()) {
                    if (lent instanceof Player && !((Player)lent).isOnline()) {
                        continue;
                    }
                    lent.setVelocity(new Vector(0.0, this.power, 0.0));
                }
                if (this.damaging) {
                    DamageHandler.damageEntity((Entity)lent, this.damage, this);
                }
                removal.add(abil);
            }
        }
        for (final RaiseEarth remove : removal) {
            this.entities.remove(remove);
        }
        if (this.entities.isEmpty()) {
            this.bPlayer.addCooldown(this);
            this.remove();
        }
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public long getCooldown() {
        return CoreAbility.getConfig().getLong("Abilities.Earth.EarthPillars.Cooldown");
    }
    
    @Override
    public String getName() {
        return "EarthPillars";
    }
    
    @Override
    public Location getLocation() {
        return null;
    }
    
    @Override
    public Object createNewComboInstance(final Player player) {
        return new EarthPillars(player, false);
    }
    
    @Override
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> earthPillars = new ArrayList<ComboManager.AbilityInformation>();
        earthPillars.add(new ComboManager.AbilityInformation("Shockwave", ClickType.SHIFT_DOWN));
        earthPillars.add(new ComboManager.AbilityInformation("Shockwave", ClickType.SHIFT_UP));
        earthPillars.add(new ComboManager.AbilityInformation("Shockwave", ClickType.SHIFT_DOWN));
        earthPillars.add(new ComboManager.AbilityInformation("Catapult", ClickType.SHIFT_UP));
        return earthPillars;
    }
    
    @Override
    public String getInstructions() {
        return "Shockwave (Tap sneak) > Shockwave (Hold sneak) > Catapult (Release sneak)";
    }
}
