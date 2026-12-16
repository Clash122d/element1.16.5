// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.MythicMobs.mechanics;

import java.util.Iterator;
import ia.m.ag;
import org.bukkit.entity.Entity;
import java.util.Map;
import ia.m.aA;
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

public class BoneMechanic extends SkillMechanic implements ITargetedEntitySkill
{
    private final Boolean all;
    private final String boneName;
    private final Boolean visible;
    private final Integer color;
    private final Boolean enchant;
    
    public BoneMechanic(final CustomMechanic customMechanic, final String s, final MythicLineConfig mythicLineConfig) {
        super(customMechanic.getManager(), s, mythicLineConfig);
        this.setAsyncSafe(false);
        this.all = MythicMobsHook.getBoolean(mythicLineConfig, new String[] { "all" });
        this.boneName = mythicLineConfig.getString("name");
        this.visible = MythicMobsHook.getBoolean(mythicLineConfig, new String[] { "visible", "vis" });
        this.color = MythicMobsHook.getInteger(mythicLineConfig, new String[] { "color", "col" });
        this.enchant = MythicMobsHook.getBoolean(mythicLineConfig, new String[] { "enchant", "ench" });
    }
    
    public SkillResult castAtEntity(final SkillMetadata skillMetadata, final AbstractEntity abstractEntity) {
        final Entity adapt = BukkitAdapter.adapt(skillMetadata.getCaster().getEntity());
        if (!(adapt instanceof LivingEntity)) {
            ru.dU("Error loading MythicMobs entity: " + adapt.getName() + ". You must use only living entities. For example: ZOMBIE, SKELETON...");
            return SkillResult.INVALID_TARGET;
        }
        final ag e = ad.Y().e(adapt);
        if (e != null) {
            if (this.all != null && this.all) {
                final Iterator<Map.Entry<String, aA>> iterator = e.gn.entrySet().iterator();
                while (iterator.hasNext()) {
                    this.handle(e, ((Map.Entry<K, aA>)iterator.next()).getValue());
                }
                return SkillResult.SUCCESS;
            }
            if (this.boneName == null) {
                return SkillResult.INVALID_CONFIG;
            }
            final aA q = e.Q(this.boneName);
            if (q != null) {
                this.handle(e, q);
                return SkillResult.SUCCESS;
            }
            return SkillResult.INVALID_CONFIG;
        }
        else {
            if (adapt.isDead()) {
                return SkillResult.SUCCESS;
            }
            ru.dV("Warning: MythicMobs entity " + (adapt.getUniqueId() + " " + adapt.getName() + " - " + adapt.getLocation()) + " is not a custom entity!");
            return SkillResult.INVALID_TARGET;
        }
    }
    
    private void handle(final ag ag, final aA aa) {
        if (this.visible != null) {
            aa.a(ag.ay(), this.visible);
        }
        if (this.enchant != null) {
            aa.setEnchanted(this.enchant);
        }
        if (this.color != null) {
            aa.setColor(this.color);
        }
    }
}
