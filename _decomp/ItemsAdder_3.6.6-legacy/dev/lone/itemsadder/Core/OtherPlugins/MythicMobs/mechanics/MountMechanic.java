// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.MythicMobs.mechanics;

import ia.m.aB;
import ia.m.ag;
import org.bukkit.entity.Entity;
import ia.m.ad;
import ia.m.ru;
import org.bukkit.entity.LivingEntity;
import io.lumine.mythic.bukkit.BukkitAdapter;
import io.lumine.mythic.api.skills.SkillResult;
import io.lumine.mythic.api.adapters.AbstractEntity;
import io.lumine.mythic.api.skills.SkillMetadata;
import dev.lone.itemsadder.Core.OtherPlugins.MythicMobs.MythicMobsHook;
import io.lumine.mythic.api.config.MythicLineConfig;
import io.lumine.mythic.core.skills.mechanics.CustomMechanic;
import io.lumine.mythic.api.skills.ITargetedEntitySkill;
import io.lumine.mythic.core.skills.SkillMechanic;

public class MountMechanic extends SkillMechanic implements ITargetedEntitySkill
{
    private final String seatName;
    private final Boolean locked;
    private final Boolean control;
    
    public MountMechanic(final CustomMechanic customMechanic, final String s, final MythicLineConfig mythicLineConfig) {
        super(customMechanic.getManager(), s, mythicLineConfig);
        this.setAsyncSafe(false);
        this.seatName = mythicLineConfig.getString(new String[] { "bone" });
        this.locked = MythicMobsHook.getBoolean(mythicLineConfig, new String[] { "locked", "lock" });
        this.control = MythicMobsHook.getBoolean(mythicLineConfig, new String[] { "control" });
    }
    
    public SkillResult castAtEntity(final SkillMetadata skillMetadata, final AbstractEntity abstractEntity) {
        final Entity adapt = BukkitAdapter.adapt(skillMetadata.getCaster().getEntity());
        if (!(adapt instanceof LivingEntity)) {
            ru.dU("Error loading MythicMobs entity: " + adapt.getName() + ". You must use only living entities. For example: ZOMBIE, SKELETON...");
            return SkillResult.INVALID_TARGET;
        }
        final ag e = ad.Y().e(adapt);
        if (e == null) {
            ru.dV("Warning: MythicMobs entity " + (adapt.getUniqueId() + " " + adapt.getName() + " - " + adapt.getLocation()) + " is not a custom entity!");
            return SkillResult.INVALID_TARGET;
        }
        if (this.seatName == null) {
            return SkillResult.INVALID_CONFIG;
        }
        final aB u = e.U(this.seatName);
        if (u == null) {
            return SkillResult.INVALID_CONFIG;
        }
        if (abstractEntity.getBukkitEntity() instanceof LivingEntity) {
            if (this.locked != null) {
                u.a(this.locked);
            }
            ad.Y().a((LivingEntity)abstractEntity.getBukkitEntity(), u);
            if (this.control != null) {
                u.setCanControl(this.control);
            }
            return SkillResult.SUCCESS;
        }
        return SkillResult.INVALID_CONFIG;
    }
}
