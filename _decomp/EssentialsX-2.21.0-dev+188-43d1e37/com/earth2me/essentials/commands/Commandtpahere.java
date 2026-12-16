// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import org.bukkit.event.Event;
import net.ess3.api.events.TPARequestEvent;
import com.earth2me.essentials.IUser;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandtpahere extends EssentialsCommand
{
    public Commandtpahere() {
        super("tpahere");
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
        if (user.getWorld() != player.getWorld() && this.ess.getSettings().isWorldTeleportPermissions() && !user.isAuthorized("essentials.worlds." + user.getWorld().getName())) {
            throw new TranslatableException("noPerm", new Object[] { "essentials.worlds." + user.getWorld().getName() });
        }
        if (player.hasOutstandingTpaRequest(user.getName(), true)) {
            throw new TranslatableException("requestSentAlready", new Object[] { player.getDisplayName() });
        }
        if (!player.isIgnoredPlayer(user)) {
            final TPARequestEvent tpaEvent = new TPARequestEvent(user.getSource(), player, true);
            this.ess.getServer().getPluginManager().callEvent((Event)tpaEvent);
            if (tpaEvent.isCancelled()) {
                throw new TranslatableException("teleportRequestCancelled", new Object[] { player.getDisplayName() });
            }
            player.requestTeleport(user, true);
            player.sendTl("teleportHereRequest", user.getDisplayName());
            player.sendTl("typeTpaccept", new Object[0]);
            player.sendTl("typeTpdeny", new Object[0]);
            if (this.ess.getSettings().getTpaAcceptCancellation() != 0L) {
                player.sendTl("teleportRequestTimeoutInfo", this.ess.getSettings().getTpaAcceptCancellation());
            }
        }
        user.sendTl("requestSent", player.getDisplayName());
        user.sendTl("typeTpacancel", new Object[0]);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return this.getPlayers(server, user);
        }
        return Collections.emptyList();
    }
}
