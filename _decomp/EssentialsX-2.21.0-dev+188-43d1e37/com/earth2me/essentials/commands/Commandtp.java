// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import com.earth2me.essentials.Console;
import com.earth2me.essentials.CommandSource;
import java.util.concurrent.CompletableFuture;
import org.bukkit.Location;
import org.bukkit.event.player.PlayerTeleportEvent;
import net.ess3.api.IUser;
import com.earth2me.essentials.Trade;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandtp extends EssentialsCommand
{
    public Commandtp() {
        super("tp");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        final CompletableFuture<Boolean> future = this.getNewExceptionFuture(user.getSource(), commandLabel);
        switch (args.length) {
            case 0: {
                throw new NotEnoughArgumentsException();
            }
            case 1: {
                final User player = this.getPlayer(server, user, args, 0, false, true);
                if (!player.isTeleportEnabled()) {
                    throw new TranslatableException("teleportDisabled", new Object[] { player.getDisplayName() });
                }
                if (!player.getBase().isOnline()) {
                    if (user.isAuthorized("essentials.tpoffline")) {
                        throw new TranslatableException("teleportOffline", new Object[] { player.getDisplayName() });
                    }
                    throw new PlayerNotFoundException();
                }
                else {
                    if (user.getWorld() != player.getWorld() && this.ess.getSettings().isWorldTeleportPermissions() && !user.isAuthorized("essentials.worlds." + player.getWorld().getName())) {
                        throw new TranslatableException("noPerm", new Object[] { "essentials.worlds." + player.getWorld().getName() });
                    }
                    final Trade charge = new Trade(this.getName(), this.ess);
                    charge.isAffordableFor(user);
                    user.getAsyncTeleport().teleport(player.getBase(), charge, PlayerTeleportEvent.TeleportCause.COMMAND, future);
                    throw new NoChargeException();
                }
                break;
            }
            case 3: {
                if (!user.isAuthorized("essentials.tp.position")) {
                    throw new TranslatableException("noPerm", new Object[] { "essentials.tp.position" });
                }
                final double x2 = args[0].startsWith("~") ? (user.getLocation().getX() + ((args[0].length() > 1) ? Double.parseDouble(args[0].substring(1)) : 0.0)) : Double.parseDouble(args[0]);
                final double y2 = args[1].startsWith("~") ? (user.getLocation().getY() + ((args[1].length() > 1) ? Double.parseDouble(args[1].substring(1)) : 0.0)) : Double.parseDouble(args[1]);
                final double z2 = args[2].startsWith("~") ? (user.getLocation().getZ() + ((args[2].length() > 1) ? Double.parseDouble(args[2].substring(1)) : 0.0)) : Double.parseDouble(args[2]);
                if (x2 > 3.0E7 || y2 > 3.0E7 || z2 > 3.0E7 || x2 < -3.0E7 || y2 < -3.0E7 || z2 < -3.0E7) {
                    throw new NotEnoughArgumentsException(user.playerTl("teleportInvalidLocation", new Object[0]));
                }
                final Location locpos = new Location(user.getWorld(), x2, y2, z2, user.getLocation().getYaw(), user.getLocation().getPitch());
                user.getAsyncTeleport().now(locpos, false, PlayerTeleportEvent.TeleportCause.COMMAND, future);
                future.thenAccept(success -> {
                    if (success) {
                        user.sendTl("teleporting", locpos.getWorld().getName(), locpos.getBlockX(), locpos.getBlockY(), locpos.getBlockZ());
                    }
                    return;
                });
                break;
            }
            case 4: {
                if (!user.isAuthorized("essentials.tp.others")) {
                    throw new TranslatableException("noPerm", new Object[] { "essentials.tp.others" });
                }
                if (!user.isAuthorized("essentials.tp.position")) {
                    throw new TranslatableException("noPerm", new Object[] { "essentials.tp.position" });
                }
                final User target2 = this.getPlayer(server, user, args, 0);
                final double x3 = args[1].startsWith("~") ? (target2.getLocation().getX() + ((args[1].length() > 1) ? Double.parseDouble(args[1].substring(1)) : 0.0)) : Double.parseDouble(args[1]);
                final double y3 = args[2].startsWith("~") ? (target2.getLocation().getY() + ((args[2].length() > 1) ? Double.parseDouble(args[2].substring(1)) : 0.0)) : Double.parseDouble(args[2]);
                final double z3 = args[3].startsWith("~") ? (target2.getLocation().getZ() + ((args[3].length() > 1) ? Double.parseDouble(args[3].substring(1)) : 0.0)) : Double.parseDouble(args[3]);
                if (x3 > 3.0E7 || y3 > 3.0E7 || z3 > 3.0E7 || x3 < -3.0E7 || y3 < -3.0E7 || z3 < -3.0E7) {
                    throw new NotEnoughArgumentsException(user.playerTl("teleportInvalidLocation", new Object[0]));
                }
                final Location locposother = new Location(target2.getWorld(), x3, y3, z3, target2.getLocation().getYaw(), target2.getLocation().getPitch());
                if (!target2.isTeleportEnabled()) {
                    throw new TranslatableException("teleportDisabled", new Object[] { target2.getDisplayName() });
                }
                user.sendTl("teleporting", locposother.getWorld().getName(), locposother.getBlockX(), locposother.getBlockY(), locposother.getBlockZ());
                target2.getAsyncTeleport().now(locposother, false, PlayerTeleportEvent.TeleportCause.COMMAND, future);
                future.thenAccept(success -> {
                    if (success) {
                        target2.sendTl("teleporting", locposother.getWorld().getName(), locposother.getBlockX(), locposother.getBlockY(), locposother.getBlockZ());
                    }
                    return;
                });
                break;
            }
            default: {
                if (!user.isAuthorized("essentials.tp.others")) {
                    throw new TranslatableException("noPerm", new Object[] { "essentials.tp.others" });
                }
                final User target3 = this.getPlayer(server, user, args, 0);
                final User toPlayer = this.getPlayer(server, user, args, 1);
                if (!target3.isTeleportEnabled()) {
                    throw new TranslatableException("teleportDisabled", new Object[] { target3.getDisplayName() });
                }
                if (!toPlayer.isTeleportEnabled()) {
                    throw new TranslatableException("teleportDisabled", new Object[] { toPlayer.getDisplayName() });
                }
                if (target3.getWorld() != toPlayer.getWorld() && this.ess.getSettings().isWorldTeleportPermissions() && !user.isAuthorized("essentials.worlds." + toPlayer.getWorld().getName())) {
                    throw new TranslatableException("noPerm", new Object[] { "essentials.worlds." + toPlayer.getWorld().getName() });
                }
                target3.sendTl("teleportAtoB", user.getDisplayName(), toPlayer.getDisplayName());
                target3.getAsyncTeleport().now(toPlayer.getBase(), false, PlayerTeleportEvent.TeleportCause.COMMAND, future);
                break;
            }
        }
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 2) {
            throw new NotEnoughArgumentsException();
        }
        final User target = this.getPlayer(server, args, 0, true, false);
        if (args.length == 2) {
            final User toPlayer = this.getPlayer(server, args, 1, true, false);
            target.sendTl("teleportAtoB", Console.DISPLAY_NAME, toPlayer.getDisplayName());
            target.getAsyncTeleport().now(toPlayer.getBase(), false, PlayerTeleportEvent.TeleportCause.COMMAND, this.getNewExceptionFuture(sender, commandLabel));
        }
        else {
            if (args.length <= 3) {
                throw new NotEnoughArgumentsException();
            }
            final double x = args[1].startsWith("~") ? (target.getLocation().getX() + ((args[1].length() > 1) ? Double.parseDouble(args[1].substring(1)) : 0.0)) : Double.parseDouble(args[1]);
            final double y = args[2].startsWith("~") ? (target.getLocation().getY() + ((args[2].length() > 1) ? Double.parseDouble(args[2].substring(1)) : 0.0)) : Double.parseDouble(args[2]);
            final double z = args[3].startsWith("~") ? (target.getLocation().getZ() + ((args[3].length() > 1) ? Double.parseDouble(args[3].substring(1)) : 0.0)) : Double.parseDouble(args[3]);
            if (x > 3.0E7 || y > 3.0E7 || z > 3.0E7 || x < -3.0E7 || y < -3.0E7 || z < -3.0E7) {
                throw new NotEnoughArgumentsException(sender.tl("teleportInvalidLocation", new Object[0]));
            }
            final Location loc = new Location(target.getWorld(), x, y, z, target.getLocation().getYaw(), target.getLocation().getPitch());
            sender.sendTl("teleporting", loc.getWorld().getName(), loc.getBlockX(), loc.getBlockY(), loc.getBlockZ());
            final CompletableFuture<Boolean> future = this.getNewExceptionFuture(sender, commandLabel);
            target.getAsyncTeleport().now(loc, false, PlayerTeleportEvent.TeleportCause.COMMAND, future);
            future.thenAccept(success -> {
                if (success) {
                    target.sendTl("teleporting", loc.getWorld().getName(), loc.getBlockX(), loc.getBlockY(), loc.getBlockZ());
                }
            });
        }
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1 || (args.length == 2 && user.isAuthorized("essentials.tp.others"))) {
            return this.getPlayers(server, user);
        }
        return Collections.emptyList();
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1 || args.length == 2) {
            return this.getPlayers(server, sender);
        }
        return Collections.emptyList();
    }
}
