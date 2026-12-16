// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.chiblocking.combo;

import lombok.Generated;
import java.util.List;
import java.util.Collection;
import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import java.util.ArrayList;
import org.bukkit.Location;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.util.MovementHandler;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.ability.TargetableAbility;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.ChiAbility;

public class Immobilize extends ChiAbility implements ComboAbility, TargetableAbility
{
    private long duration;
    private long cooldown;
    private LivingEntity entityTarget;
    
    public Immobilize(final Player player) {
        super(player);
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Chi.Immobilize.Cooldown");
        this.duration = CoreAbility.getConfig().getLong("Abilities.Chi.Immobilize.ParalyzeDuration");
        final Entity entity = GeneralMethods.getTargetedEntity(player, 5.0);
        if (!(entity instanceof LivingEntity)) {
            return;
        }
        final LivingEntity livingEntity = (LivingEntity)entity;
        if (livingEntity instanceof final Player targetPlayer) {
            final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer(targetPlayer.getUniqueId());
            if (bendingPlayer != null && bendingPlayer.isUnderControlImmunity()) {
                return;
            }
        }
        this.entityTarget = livingEntity;
        if (!this.bPlayer.canBendIgnoreBinds(this)) {
            return;
        }
        if (this.entityTarget == null) {
            this.remove();
        }
        else {
            paralyze(this.entityTarget, this.duration);
            this.bPlayer.addCooldown(this);
        }
    }
    
    private static void paralyze(final LivingEntity target, final Long duration) {
        final MovementHandler mh = new MovementHandler(target, CoreAbility.getAbility(Immobilize.class));
        mh.stopWithDuration(duration / 1000L * 20L, String.valueOf(Element.CHI.getColor()) + "* Immobilized *");
    }
    
    @Override
    public String getName() {
        return "Immobilize";
    }
    
    @Override
    public void progress() {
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
    public Location getLocation() {
        return (this.entityTarget != null) ? this.entityTarget.getLocation() : null;
    }
    
    @Override
    public Object createNewComboInstance(final Player player) {
        return new Immobilize(player);
    }
    
    @Override
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> immobilize = new ArrayList<ComboManager.AbilityInformation>();
        immobilize.add(new ComboManager.AbilityInformation("QuickStrike", ClickType.LEFT_CLICK_ENTITY));
        immobilize.add(new ComboManager.AbilityInformation("SwiftKick", ClickType.LEFT_CLICK_ENTITY));
        immobilize.add(new ComboManager.AbilityInformation("QuickStrike", ClickType.LEFT_CLICK_ENTITY));
        immobilize.add(new ComboManager.AbilityInformation("QuickStrike", ClickType.LEFT_CLICK_ENTITY));
        return immobilize;
    }
    
    @Override
    public String getInstructions() {
        return "QuickStrike > SwiftKick > QuickStrike > QuickStrike";
    }
    
    @Override
    public Collection<LivingEntity> getTargetedEntities() {
        return List.of(this.entityTarget);
    }
    
    @Generated
    public long getDuration() {
        return this.duration;
    }
    
    @Generated
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Generated
    public LivingEntity getEntityTarget() {
        return this.entityTarget;
    }
    
    @Generated
    public void setDuration(final long duration) {
        this.duration = duration;
    }
    
    @Generated
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Generated
    public void setEntityTarget(final LivingEntity entityTarget) {
        this.entityTarget = entityTarget;
    }
}
