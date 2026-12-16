// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import org.bukkit.Location;
import org.bukkit.entity.Entity;
import com.earth2me.essentials.Mob;
import com.earth2me.essentials.utils.VersionUtil;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandbeezooka extends EssentialsCommand
{
    public Commandbeezooka() {
        super("beezooka");
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (VersionUtil.getServerBukkitVersion().isLowerThan(VersionUtil.v1_15_R01)) {
            user.sendTl("unsupportedFeature", new Object[0]);
            return;
        }
        final Entity bee = Mob.BEE.spawn(user.getWorld(), server, user.getBase().getEyeLocation());
        bee.setVelocity(user.getBase().getEyeLocation().getDirection().multiply(2));
        this.ess.scheduleSyncDelayedTask(() -> {
            final Location loc = bee.getLocation();
            bee.remove();
            loc.getWorld().createExplosion(loc, 0.0f);
        }, 20L);
    }
}
