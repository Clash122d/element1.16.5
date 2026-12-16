// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import org.bukkit.Location;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.entity.LivingEntity;
import com.earth2me.essentials.utils.LocationUtil;
import com.earth2me.essentials.IUser;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandantioch extends EssentialsCommand
{
    public Commandantioch() {
        super("antioch");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length > 0) {
            this.ess.broadcastMessage(user, "...lobbest thou thy Holy Hand Grenade of Antioch towards thy foe,");
            this.ess.broadcastMessage(user, "who being naughty in My sight, shall snuff it.");
        }
        final Location loc = LocationUtil.getTarget((LivingEntity)user.getBase());
        loc.getWorld().spawn(loc, (Class)TNTPrimed.class);
    }
}
