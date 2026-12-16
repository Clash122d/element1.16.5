// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.api.IWarps;
import com.earth2me.essentials.utils.StringUtil;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import net.ess3.api.IUser;
import net.essentialsx.api.v2.events.WarpModifyEvent;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.utils.NumberUtil;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandsetwarp extends EssentialsCommand
{
    public Commandsetwarp() {
        super("setwarp");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length == 0) {
            throw new NotEnoughArgumentsException();
        }
        if (NumberUtil.isInt(args[0]) || args[0].isEmpty()) {
            throw new TranslatableException("invalidWarpName", new Object[0]);
        }
        final IWarps warps = this.ess.getWarps();
        Location warpLoc = null;
        try {
            warpLoc = warps.getWarp(args[0]);
        }
        catch (final WarpNotFoundException ex) {}
        if (warpLoc == null) {
            final WarpModifyEvent event = new WarpModifyEvent(user, args[0], null, user.getLocation(), WarpModifyEvent.WarpModifyCause.CREATE);
            Bukkit.getServer().getPluginManager().callEvent((Event)event);
            if (event.isCancelled()) {
                return;
            }
            warps.setWarp(user, args[0], user.getLocation());
        }
        else {
            if (!user.isAuthorized("essentials.warp.overwrite." + StringUtil.safeString(args[0]))) {
                throw new TranslatableException("warpOverwrite", new Object[0]);
            }
            final WarpModifyEvent event = new WarpModifyEvent(user, args[0], warpLoc, user.getLocation(), WarpModifyEvent.WarpModifyCause.UPDATE);
            Bukkit.getServer().getPluginManager().callEvent((Event)event);
            if (event.isCancelled()) {
                return;
            }
            warps.setWarp(user, args[0], user.getLocation());
        }
        user.sendTl("warpSet", args[0]);
    }
}
