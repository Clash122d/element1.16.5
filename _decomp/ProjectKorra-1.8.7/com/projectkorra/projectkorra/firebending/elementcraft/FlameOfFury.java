// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.skills.fire.FlameOfFuryConfig;
import org.bukkit.Location;
import com.projectkorra.projectkorra.util.ParticleEffect;
import java.util.Iterator;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import com.projectkorra.projectkorra.GeneralMethods;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.FastSet;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.bukkit.entity.Mob;
import java.util.Set;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.FireAbility;

public class FlameOfFury extends FireAbility implements Upgradeable
{
    int level;
    private long cooldown;
    private long durationTicks;
    private int aggroRadius;
    private long ticksLived;
    private final Set<Mob> targetedEntities;
    private Player target;
    
    public FlameOfFury(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.cooldown = this.getSkillConfig().getCooldown();
        this.durationTicks = this.getSkillConfig().getDuration(this.level);
        this.aggroRadius = this.getSkillConfig().getAggroRadius(this.level);
        this.targetedEntities = (Set<Mob>)FastSet.objects.create();
        if (GeneralMethods.isRegionProtectedFromBuild(player, "FlameOfFury", player.getLocation())) {
            return;
        }
        final Entity entity = GeneralMethods.getTargetedEntity(player, 10.0);
        if (entity instanceof final Player targetPlayer) {
            if (targetPlayer.isValid()) {
                if (GeneralMethods.isRegionProtectedFromBuild(player, "FlameOfFury", targetPlayer.getLocation())) {
                    return;
                }
                if (!this.trySetCooldown()) {
                    return;
                }
                (this.target = targetPlayer).setMetadata("FlameOfFury", (MetadataValue)new FixedMetadataValue((Plugin)ProjectKorra.getPlugin(), (Object)true));
                for (final Entity e : GeneralMethods.getEntitiesAroundPoint(this.target.getLocation(), this.aggroRadius)) {
                    if (e instanceof final Mob mob) {
                        mob.setTarget((LivingEntity)this.target);
                        this.targetedEntities.add(mob);
                    }
                }
                this.start();
            }
        }
    }
    
    @Override
    public void progress() {
        if (this.ticksLived++ >= this.durationTicks || !this.target.isOnline() || !this.target.isValid()) {
            this.remove();
            return;
        }
        final Location particleLoc = this.target.getEyeLocation().add(0.0, 1.0, 0.0);
        ParticleEffect.FLAME.display(0.0f, 0.0f, 0.0f, 0.0f, 1, particleLoc, 256.0);
    }
    
    @Override
    public void remove() {
        super.remove();
        if (this.target != null && this.target.isValid()) {
            this.target.removeMetadata("FlameOfFury", (Plugin)ProjectKorra.getPlugin());
        }
        for (final Mob mob : this.targetedEntities) {
            if (mob.isValid() && this.target != null && this.target.equals(mob.getTarget())) {
                mob.setTarget((LivingEntity)null);
            }
        }
        this.targetedEntities.clear();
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
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public String getName() {
        return "FlameOfFury";
    }
    
    @Override
    public Location getLocation() {
        return (this.player == null) ? null : this.player.getLocation();
    }
    
    @Override
    public FlameOfFuryConfig getSkillConfig() {
        return FlameOfFuryConfig.getInstance();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.G;
    }
}
