// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import org.bukkit.event.player.PlayerTeleportEvent;
import net.ess3.api.IUser;
import com.earth2me.essentials.Trade;
import org.bukkit.Location;
import net.ess3.api.TranslatableException;
import org.bukkit.World;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandworld extends EssentialsCommand
{
    public Commandworld() {
        super("world");
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        World world3;
        if (args.length < 1) {
            World nether = null;
            final List<World> worlds = server.getWorlds();
            for (final World world2 : worlds) {
                if (world2.getEnvironment() == World.Environment.NETHER) {
                    nether = world2;
                    break;
                }
            }
            if (nether == null) {
                return;
            }
            world3 = ((user.getWorld() == nether) ? worlds.get(0) : nether);
        }
        else {
            world3 = this.ess.getWorld(EssentialsCommand.getFinalArg(args, 0));
            if (world3 == null) {
                user.sendTl("invalidWorld", new Object[0]);
                user.sendTl("possibleWorlds", server.getWorlds().size() - 1);
                user.sendTl("typeWorldName", new Object[0]);
                throw new NoChargeException();
            }
        }
        if (this.ess.getSettings().isWorldTeleportPermissions() && !user.isAuthorized("essentials.worlds." + world3.getName())) {
            throw new TranslatableException("noPerm", new Object[] { "essentials.worlds." + world3.getName() });
        }
        double factor;
        if (user.getWorld().getEnvironment() == World.Environment.NETHER && world3.getEnvironment() == World.Environment.NORMAL) {
            factor = 8.0;
        }
        else if (user.getWorld().getEnvironment() == World.Environment.NORMAL && world3.getEnvironment() == World.Environment.NETHER) {
            factor = 0.125;
        }
        else {
            factor = 1.0;
        }
        final Location loc = user.getLocation();
        final Location target = new Location(world3, loc.getBlockX() * factor + 0.5, (double)loc.getBlockY(), loc.getBlockZ() * factor + 0.5);
        final Trade charge = new Trade(this.getName(), this.ess);
        charge.isAffordableFor(user);
        user.getAsyncTeleport().teleport(target, charge, PlayerTeleportEvent.TeleportCause.COMMAND, this.getNewExceptionFuture(user.getSource(), commandLabel));
        throw new NoChargeException();
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            final List<String> worlds = Lists.newArrayList();
            for (final World world : server.getWorlds()) {
                if (this.ess.getSettings().isWorldTeleportPermissions() && !user.isAuthorized("essentials.worlds." + world.getName())) {
                    continue;
                }
                worlds.add(world.getName());
            }
            return worlds;
        }
        return Collections.emptyList();
    }
}
