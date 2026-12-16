// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import org.bukkit.Location;
import java.util.Collections;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import com.earth2me.essentials.CommandSource;
import java.util.concurrent.CompletableFuture;
import com.earth2me.essentials.RandomTeleport;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.Event;
import net.ess3.api.events.UserRandomTeleportEvent;
import net.ess3.api.TranslatableException;
import net.ess3.api.IUser;
import com.earth2me.essentials.Trade;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandtpr extends EssentialsCommand
{
    public Commandtpr() {
        super("tpr");
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        final Trade charge = new Trade(this.getName(), this.ess);
        charge.isAffordableFor(user);
        final RandomTeleport randomTeleport = this.ess.getRandomTeleport();
        final String defaultLocation = randomTeleport.getDefaultLocation().replace("{world}", user.getLocation().getWorld().getName());
        final String name = (args.length > 0) ? args[0] : defaultLocation;
        final User userToTeleport = (args.length > 1 && user.isAuthorized("essentials.tpr.others")) ? this.getPlayer(server, user, args, 1) : user;
        if (randomTeleport.isPerLocationPermission() && !user.isAuthorized("essentials.tpr.location." + name)) {
            throw new TranslatableException("warpUsePermission", new Object[0]);
        }
        final UserRandomTeleportEvent event = new UserRandomTeleportEvent(userToTeleport, name, randomTeleport.getCenter(name), randomTeleport.getMinRange(name), randomTeleport.getMaxRange(name));
        server.getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            return;
        }
        (event.isModified() ? randomTeleport.getRandomLocation(event.getCenter(), event.getMinRange(), event.getMaxRange()) : randomTeleport.getRandomLocation(name)).thenAccept(location -> {
            final CompletableFuture<Boolean> future = this.getNewExceptionFuture(user.getSource(), commandLabel);
            future.thenAccept(success -> {
                if (success) {
                    userToTeleport.sendTl("tprSuccess", new Object[0]);
                }
                return;
            });
            userToTeleport.getAsyncTeleport().teleport(location, charge, PlayerTeleportEvent.TeleportCause.COMMAND, future);
            return;
        });
        throw new NoChargeException();
    }
    
    @Override
    protected void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 2) {
            throw new NotEnoughArgumentsException();
        }
        final RandomTeleport randomTeleport = this.ess.getRandomTeleport();
        final User userToTeleport = this.getPlayer(server, sender, args, 1);
        final String name = args[0];
        final UserRandomTeleportEvent event = new UserRandomTeleportEvent(userToTeleport, name, randomTeleport.getCenter(name), randomTeleport.getMinRange(name), randomTeleport.getMaxRange(name));
        server.getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            return;
        }
        (event.isModified() ? randomTeleport.getRandomLocation(event.getCenter(), event.getMinRange(), event.getMaxRange()) : randomTeleport.getRandomLocation(name)).thenAccept(location -> {
            final CompletableFuture<Boolean> future = this.getNewExceptionFuture(sender, commandLabel);
            future.thenAccept(success -> {
                if (success) {
                    userToTeleport.sendTl("tprSuccess", new Object[0]);
                }
                return;
            });
            userToTeleport.getAsyncTeleport().now(location, false, PlayerTeleportEvent.TeleportCause.COMMAND, future);
        });
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        final RandomTeleport randomTeleport = this.ess.getRandomTeleport();
        if (args.length == 1) {
            if (randomTeleport.isPerLocationPermission()) {
                return randomTeleport.listLocations().stream().filter(name -> sender.isAuthorized("essentials.tpr.location." + name)).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
            }
            return randomTeleport.listLocations();
        }
        else {
            if (args.length == 2 && sender.isAuthorized("essentials.tpr.others")) {
                return this.getPlayers(server, sender);
            }
            return Collections.emptyList();
        }
    }
}
