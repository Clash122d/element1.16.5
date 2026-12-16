// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import org.bukkit.event.Event;
import net.ess3.api.events.TPARequestEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import com.earth2me.essentials.AsyncTeleport;
import com.earth2me.essentials.Trade;
import com.earth2me.essentials.IUser;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandtpa extends EssentialsCommand
{
    public Commandtpa() {
        super("tpa");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 1) {
            throw new NotEnoughArgumentsException();
        }
        final User player = this.getPlayer(server, user, args, 0);
        if (user.getName().equalsIgnoreCase(player.getName())) {
            throw new NotEnoughArgumentsException();
        }
        if (!player.isAuthorized("essentials.tpaccept")) {
            throw new TranslatableException("teleportNoAcceptPermission", new Object[] { player.getDisplayName() });
        }
        if (!player.isTeleportEnabled()) {
            throw new TranslatableException("teleportDisabled", new Object[] { player.getDisplayName() });
        }
        if (user.getWorld() != player.getWorld() && this.ess.getSettings().isWorldTeleportPermissions() && !user.isAuthorized("essentials.worlds." + player.getWorld().getName())) {
            throw new TranslatableException("noPerm", new Object[] { "essentials.worlds." + player.getWorld().getName() });
        }
        if (player.hasOutstandingTpaRequest(user.getName(), false)) {
            throw new TranslatableException("requestSentAlready", new Object[] { player.getDisplayName() });
        }
        if (player.isAutoTeleportEnabled() && !player.isIgnoredPlayer(user)) {
            final Trade charge = new Trade(this.getName(), this.ess);
            final AsyncTeleport teleport = user.getAsyncTeleport();
            teleport.setTpType(AsyncTeleport.TeleportType.TPA);
            final CompletableFuture<Boolean> future = this.getNewExceptionFuture(user.getSource(), commandLabel);
            teleport.teleport(player.getBase(), charge, PlayerTeleportEvent.TeleportCause.COMMAND, future);
            future.thenAccept(success -> {
                if (success) {
                    player.sendTl("requestAcceptedAuto", user.getDisplayName());
                    user.sendTl("requestAcceptedFromAuto", player.getDisplayName());
                }
                return;
            });
            throw new NoChargeException();
        }
        if (!player.isIgnoredPlayer(user)) {
            final TPARequestEvent tpaEvent = new TPARequestEvent(user.getSource(), player, false);
            this.ess.getServer().getPluginManager().callEvent((Event)tpaEvent);
            if (tpaEvent.isCancelled()) {
                throw new TranslatableException("teleportRequestCancelled", new Object[] { player.getDisplayName() });
            }
            player.requestTeleport(user, false);
            player.sendTl("teleportRequest", user.getDisplayName());
            player.sendTl("typeTpaccept", new Object[0]);
            player.sendTl("typeTpdeny", new Object[0]);
            if (this.ess.getSettings().getTpaAcceptCancellation() != 0L) {
                player.sendTl("teleportRequestTimeoutInfo", this.ess.getSettings().getTpaAcceptCancellation());
            }
        }
        user.sendTl("requestSent", player.getDisplayName());
        if (user.isAuthorized("essentials.tpacancel")) {
            user.sendTl("typeTpacancel", new Object[0]);
        }
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return this.getPlayers(server, user);
        }
        return Collections.emptyList();
    }
}
