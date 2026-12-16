// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.MythicMobs.mechanics;

import ia.m.ag;
import org.bukkit.entity.Entity;
import ia.m.ad;
import ia.m.ru;
import org.bukkit.entity.LivingEntity;
import io.lumine.mythic.bukkit.BukkitAdapter;
import io.lumine.mythic.api.skills.SkillResult;
import io.lumine.mythic.api.adapters.AbstractEntity;
import io.lumine.mythic.api.skills.SkillMetadata;
import io.lumine.mythic.api.config.MythicLineConfig;
import io.lumine.mythic.core.skills.mechanics.CustomMechanic;
import io.lumine.mythic.api.skills.ITargetedEntitySkill;
import io.lumine.mythic.core.skills.SkillMechanic;

public class CustomEntityMechanic extends SkillMechanic implements ITargetedEntitySkill
{
    private final String namespacedId;
    private final String playerSkin;
    private final String animationPlay;
    private final boolean animationStop;
    private final String animationIdle;
    private final String animationWalk;
    private final String animationAttack;
    private final String animationDeath;
    
    public CustomEntityMechanic(final CustomMechanic customMechanic, final String s, final MythicLineConfig mythicLineConfig) {
        super(customMechanic.getManager(), s, mythicLineConfig);
        this.setAsyncSafe(false);
        this.playerSkin = mythicLineConfig.getString(new String[] { "playerskin" }, (String)null, new String[0]);
        if (this.playerSkin == null) {
            this.namespacedId = mythicLineConfig.getString(new String[] { "id", "model", "entity" });
        }
        else {
            this.namespacedId = "_iainternal:player";
        }
        this.animationPlay = mythicLineConfig.getString(new String[] { "play" });
        this.animationStop = mythicLineConfig.getBoolean("stop");
        this.animationIdle = mythicLineConfig.getString("idle");
        this.animationWalk = mythicLineConfig.getString("walk");
        this.animationAttack = mythicLineConfig.getString("attack");
        this.animationDeath = mythicLineConfig.getString("death");
    }
    
    public SkillResult castAtEntity(final SkillMetadata skillMetadata, final AbstractEntity abstractEntity) {
        final Entity adapt = BukkitAdapter.adapt(skillMetadata.getCaster().getEntity());
        if (!(adapt instanceof LivingEntity)) {
            ru.dU("Error loading MythicMobs entity: " + adapt.getName() + ". You must use only living entities. For example: ZOMBIE, SKELETON...");
            return SkillResult.INVALID_TARGET;
        }
        this.setAsyncSafe(false);
        ag ag;
        if (this.namespacedId != null) {
            if (!ad.Y().fy.containsKey(this.namespacedId)) {
                ru.dU("Unknown custom entity id '" + this.namespacedId + "' in MythicMobs config.");
                return SkillResult.CONDITION_FAILED;
            }
            ag = ad.Y().a(this.namespacedId, this.playerSkin, (LivingEntity)adapt, true, true, false, true);
        }
        else {
            ag = ad.Y().e(adapt);
        }
        this.setAsyncSafe(true);
        if (ag != null) {
            if (this.animationIdle != null) {
                ag.b(ag.T(this.animationIdle));
            }
            if (this.animationWalk != null) {
                ag.c(ag.T(this.animationWalk));
            }
            if (this.animationAttack != null) {
                ag.d(ag.T(this.animationAttack));
            }
            if (this.animationDeath != null) {
                ag.e(ag.T(this.animationDeath));
            }
            if (this.animationStop) {
                ag.aA().ce();
            }
            else if (this.animationPlay != null) {
                ag.playAnim(this.animationPlay, 0);
            }
            return SkillResult.SUCCESS;
        }
        ru.dV("Warning: MythicMobs entity " + (adapt.getUniqueId() + " " + adapt.getName() + " - " + adapt.getLocation()) + " is not a custom entity!");
        return SkillResult.INVALID_TARGET;
    }
}
