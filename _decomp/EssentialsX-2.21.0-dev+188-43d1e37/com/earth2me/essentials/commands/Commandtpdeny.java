// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import net.essentialsx.api.v2.events.TeleportRequestResponseEvent;
import com.earth2me.essentials.IUser;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandtpdeny extends EssentialsCommand
{
    public Commandtpdeny() {
        super("tpdeny");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        final boolean denyAll = args.length > 0 && (args[0].equals("*") || args[0].equalsIgnoreCase("all"));
        if (!user.hasPendingTpaRequests(false, false)) {
            throw new TranslatableException("noPendingRequest", new Object[0]);
        }
        IUser.TpaRequest denyRequest;
        if (args.length > 0) {
            if (denyAll) {
                this.denyAllRequests(user);
                return;
            }
            denyRequest = user.getOutstandingTpaRequest(this.getPlayer(server, user, args, 0).getName(), false);
        }
        else {
            denyRequest = user.getNextTpaRequest(false, true, false);
        }
        if (denyRequest == null) {
            throw new TranslatableException("noPendingRequest", new Object[0]);
        }
        final User player = this.ess.getUser(denyRequest.getRequesterUuid());
        if (player == null || !player.getBase().isOnline()) {
            throw new TranslatableException("noPendingRequest", new Object[0]);
        }
        if (this.sendEvent(user, player, denyRequest)) {
            return;
        }
        user.sendTl("requestDenied", new Object[0]);
        player.sendTl("requestDeniedFrom", user.getDisplayName());
        user.removeTpaRequest(denyRequest.getName());
    }
    
    private void denyAllRequests(final User user) {
        int count = 0;
        IUser.TpaRequest request;
        while ((request = user.getNextTpaRequest(false, true, false)) != null) {
            final User player = this.ess.getUser(request.getRequesterUuid());
            if (this.sendEvent(user, player, request)) {
                continue;
            }
            if (player != null && player.getBase().isOnline()) {
                player.sendTl("requestDeniedFrom", user.getDisplayName());
            }
            user.removeTpaRequest(request.getName());
            ++count;
        }
        user.sendTl("requestDeniedAll", count);
    }
    
    private boolean sendEvent(final User user, final User player, final IUser.TpaRequest request) {
        final TeleportRequestResponseEvent event = new TeleportRequestResponseEvent(user, player, request, false);
        Bukkit.getPluginManager().callEvent((Event)event);
        final boolean cancelled = event.isCancelled();
        if (cancelled && this.ess.getSettings().isDebug()) {
            this.ess.getLogger().info("TPA deny cancelled by API for " + user.getName() + " (requested by " + player.getName() + ")");
        }
        return event.isCancelled();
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
}
