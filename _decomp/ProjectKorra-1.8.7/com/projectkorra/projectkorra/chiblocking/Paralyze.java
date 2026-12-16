// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.chiblocking;

import lombok.Generated;
import java.util.List;
import java.util.Collection;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.command.Commands;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.util.MovementHandler;
import com.projectkorra.projectkorra.airbending.Suffocate;
import org.bukkit.entity.Creature;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.TargetableAbility;
import com.projectkorra.projectkorra.ability.ChiAbility;

public class Paralyze extends ChiAbility implements TargetableAbility
{
    @Attribute("Cooldown")
    private long cooldown;
    private LivingEntity entityTarget;
    
    public Paralyze(final Player sourceplayer, final Entity targetEntity) {
        super(sourceplayer);
        if (!(targetEntity instanceof LivingEntity)) {
            return;
        }
        final LivingEntity livingEntity = (LivingEntity)targetEntity;
        if (livingEntity instanceof final Player targetPlayer) {
            final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer(targetPlayer.getUniqueId());
            if (bendingPlayer != null && bendingPlayer.isUnderControlImmunity()) {
                return;
            }
        }
        if (!this.bPlayer.canBend(this)) {
            return;
        }
        this.entityTarget = livingEntity;
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Chi.Paralyze.Cooldown");
        this.start();
    }
    
    private static void paralyze(final LivingEntity entity) {
        if (entity instanceof final Creature creature) {
            creature.setTarget((LivingEntity)null);
        }
        if (entity instanceof final Player player) {
            if (Suffocate.isChannelingSphere(player)) {
                Suffocate.remove(player);
            }
        }
        final MovementHandler mh = new MovementHandler(entity, CoreAbility.getAbility(Paralyze.class));
        mh.stopWithDuration(getDuration() / 1000L * 20L, String.valueOf(Element.CHI.getColor()) + "* \u0412\u044b \u043f\u0430\u0440\u0430\u043b\u0438\u0437\u043e\u0432\u0430\u043d\u044b *");
        entity.getWorld().playSound(entity.getLocation(), Sound.ENTITY_ENDER_DRAGON_HURT, 2.0f, 0.0f);
    }
    
    public static long getDuration() {
        return CoreAbility.getConfig().getLong("Abilities.Chi.Paralyze.Duration");
    }
    
    @Override
    public void progress() {
        if (this.bPlayer.canBend(this)) {
            final LivingEntity entityTarget = this.entityTarget;
            if (entityTarget instanceof final Player targetPlayer) {
                if (Commands.invincible.contains(targetPlayer.getName())) {
                    this.remove();
                    return;
                }
            }
            paralyze(this.entityTarget);
            this.bPlayer.addCooldown(this);
        }
        this.remove();
    }
    
    @Override
    public String getName() {
        return "Paralyze";
    }
    
    @Override
    public Location getLocation() {
        return (this.entityTarget != null) ? this.entityTarget.getLocation() : null;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public void remove() {
        final LivingEntity entityTarget = this.entityTarget;
        if (entityTarget instanceof final Player targetPlayer) {
            targetPlayer.setSneaking(false);
        }
        super.remove();
    }
    
    @Override
    public Collection<LivingEntity> getTargetedEntities() {
        return List.of(this.entityTarget);
    }
    
    @Generated
    public LivingEntity getEntityTarget() {
        return this.entityTarget;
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
