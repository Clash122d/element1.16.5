// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import org.bukkit.Location;
import java.util.concurrent.CompletableFuture;
import org.bukkit.event.player.PlayerTeleportEvent;
import com.earth2me.essentials.AsyncTeleport;
import com.earth2me.essentials.Trade;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import net.essentialsx.api.v2.events.TeleportRequestResponseEvent;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import com.earth2me.essentials.IUser;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandtpaccept extends EssentialsCommand
{
    public Commandtpaccept() {
        super("tpaccept");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        final boolean acceptAll = args.length > 0 && (args[0].equals("*") || args[0].equalsIgnoreCase("all"));
        if (!user.hasPendingTpaRequests(true, acceptAll)) {
            throw new TranslatableException("noPendingRequest", new Object[0]);
        }
        if (args.length > 0) {
            if (acceptAll) {
                this.acceptAllRequests(user, commandLabel);
                throw new NoChargeException();
            }
            user.sendTl("requestAccepted", new Object[0]);
            this.handleTeleport(user, user.getOutstandingTpaRequest(this.getPlayer(server, user, args, 0).getName(), true), commandLabel);
        }
        else {
            user.sendTl("requestAccepted", new Object[0]);
            this.handleTeleport(user, user.getNextTpaRequest(true, false, false), commandLabel);
        }
        throw new NoChargeException();
    }
    
    private void acceptAllRequests(final User user, final String commandLabel) throws Exception {
        int count = 0;
        IUser.TpaRequest request;
        while ((request = user.getNextTpaRequest(true, true, true)) != null) {
            try {
                this.handleTeleport(user, request, commandLabel);
                ++count;
            }
            catch (final Exception e) {
                this.ess.showError(user.getSource(), e, commandLabel);
            }
            finally {
                user.removeTpaRequest(request.getName());
            }
        }
        user.sendTl("requestAcceptedAll", count);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            final List<String> options = new ArrayList<String>(user.getPendingTpaKeys());
            options.add("*");
            return options;
        }
        return Collections.emptyList();
    }
    
    private void handleTeleport(final User user, final IUser.TpaRequest request, final String commandLabel) throws Exception {
        if (request == null) {
            throw new TranslatableException("noPendingRequest", new Object[0]);
        }
        final User requester = this.ess.getUser(request.getRequesterUuid());
        if (!requester.getBase().isOnline()) {
            user.removeTpaRequest(request.getName());
            throw new TranslatableException("noPendingRequest", new Object[0]);
        }
        if (request.isHere() && ((!requester.isAuthorized("essentials.tpahere") && !requester.isAuthorized("essentials.tpaall")) || (user.getWorld() != requester.getWorld() && this.ess.getSettings().isWorldTeleportPermissions() && !user.isAuthorized("essentials.worlds." + user.getWorld().getName())))) {
            throw new TranslatableException("noPendingRequest", new Object[0]);
        }
        if (!request.isHere() && (!requester.isAuthorized("essentials.tpa") || (user.getWorld() != requester.getWorld() && this.ess.getSettings().isWorldTeleportPermissions() && !user.isAuthorized("essentials.worlds." + requester.getWorld().getName())))) {
            throw new TranslatableException("noPendingRequest", new Object[0]);
        }
        final TeleportRequestResponseEvent event = new TeleportRequestResponseEvent(user, requester, request, true);
        Bukkit.getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            if (this.ess.getSettings().isDebug()) {
                this.ess.getLogger().info("TPA accept cancelled by API for " + user.getName() + " (requested by " + requester.getName() + ")");
            }
            return;
        }
        final Trade charge = new Trade(this.getName(), this.ess);
        requester.sendTl("requestAcceptedFrom", user.getDisplayName());
        final CompletableFuture<Boolean> future = this.getNewExceptionFuture(requester.getSource(), commandLabel);
        future.exceptionally(e -> {
            user.sendTl("pendingTeleportCancelled", new Object[0]);
            return Boolean.valueOf(false);
        });
        if (request.isHere()) {
            final Location loc = request.getLocation();
            final AsyncTeleport teleport = requester.getAsyncTeleport();
            teleport.setTpType(AsyncTeleport.TeleportType.TPA);
            future.thenAccept(success -> {
                if (success) {
                    requester.sendTl("teleporting", loc.getWorld().getName(), loc.getBlockX(), loc.getBlockY(), loc.getBlockZ());
                }
                return;
            });
            teleport.teleportPlayer(user, loc, charge, PlayerTeleportEvent.TeleportCause.COMMAND, future);
        }
        else {
            final AsyncTeleport teleport2 = requester.getAsyncTeleport();
            teleport2.setTpType(AsyncTeleport.TeleportType.TPA);
            teleport2.teleport(user.getBase(), charge, PlayerTeleportEvent.TeleportCause.COMMAND, future);
        }
        user.removeTpaRequest(request.getName());
    }
}
