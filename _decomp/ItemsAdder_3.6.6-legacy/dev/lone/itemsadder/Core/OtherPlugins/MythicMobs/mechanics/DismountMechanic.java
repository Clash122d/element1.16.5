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
import io.lumine.mythic.api.config.MythicLineConfig;
import io.lumine.mythic.core.skills.mechanics.CustomMechanic;
import io.lumine.mythic.api.skills.ITargetedEntitySkill;
import io.lumine.mythic.core.skills.SkillMechanic;

public class DismountMechanic extends SkillMechanic implements ITargetedEntitySkill
{
    private final String[] seatsNames;
    private final boolean all;
    
    public DismountMechanic(final CustomMechanic customMechanic, final String s, final MythicLineConfig mythicLineConfig) {
        super(customMechanic.getManager(), s, mythicLineConfig);
        this.setAsyncSafe(false);
        final String string = mythicLineConfig.getString(new String[] { "bones" });
        if (string.contains(",")) {
            this.seatsNames = string.split(",");
        }
        else {
            this.seatsNames = new String[] { string };
        }
        this.all = mythicLineConfig.getBoolean("all");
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
        if (this.all) {
            ad.Y().f(e);
            return SkillResult.SUCCESS;
        }
        if (this.seatsNames == null) {
            return SkillResult.INVALID_CONFIG;
        }
        final String[] seatsNames = this.seatsNames;
        final int length = seatsNames.length;
        final int n = 0;
        if (n >= length) {
            return SkillResult.CONDITION_FAILED;
        }
        final aB u = e.U(seatsNames[n]);
        if (u == null) {
            return SkillResult.INVALID_CONFIG;
        }
        if (abstractEntity.getBukkitEntity() instanceof LivingEntity) {
            ad.Y().a(u);
            return SkillResult.SUCCESS;
        }
        return SkillResult.INVALID_CONFIG;
    }
}
