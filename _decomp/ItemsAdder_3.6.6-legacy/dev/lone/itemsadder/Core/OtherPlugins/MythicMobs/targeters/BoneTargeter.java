// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.MythicMobs.targeters;

import ia.m.aA;
import ia.m.ag;
import org.bukkit.entity.Entity;
import org.bukkit.Location;
import ia.m.ad;
import java.util.Collections;
import ia.m.ru;
import org.bukkit.entity.LivingEntity;
import io.lumine.mythic.bukkit.BukkitAdapter;
import io.lumine.mythic.api.adapters.AbstractLocation;
import java.util.Collection;
import io.lumine.mythic.api.skills.SkillMetadata;
import io.lumine.mythic.api.config.MythicLineConfig;
import io.lumine.mythic.api.skills.targeters.ILocationTargeter;

public class BoneTargeter implements ILocationTargeter
{
    private final String boneName;
    
    public BoneTargeter(final MythicLineConfig mythicLineConfig) {
        this.boneName = mythicLineConfig.getString(new String[] { "bone" });
    }
    
    public Collection<AbstractLocation> getLocations(final SkillMetadata skillMetadata) {
        final Entity adapt = BukkitAdapter.adapt(skillMetadata.getCaster().getEntity());
        if (!(adapt instanceof LivingEntity)) {
            ru.dU("Error loading MythicMobs entity: " + adapt.getName() + ". You must use only living entities. For example: ZOMBIE, SKELETON...");
            return (Collection<AbstractLocation>)Collections.emptyList();
        }
        final ag e = ad.Y().e(adapt);
        if (e != null) {
            final aA q = e.Q(this.boneName);
            if (q != null) {
                final double[] kh = q.jn.kh();
                return Collections.singletonList(BukkitAdapter.adapt(new Location(adapt.getWorld(), kh[0], kh[1], kh[2])));
            }
            ru.dV("[Mythicmobs] Warning: Unknown bone name for entity " + e.aP());
        }
        else {
            ru.dV("Warning: MythicMobs entity " + (adapt.getUniqueId() + " " + adapt.getName() + " - " + adapt.getLocation()) + " is not a custom entity!");
        }
        return (Collection<AbstractLocation>)Collections.emptyList();
    }
}
