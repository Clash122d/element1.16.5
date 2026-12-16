// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import java.util.Iterator;
import org.bukkit.event.Event;
import net.ess3.api.IUser;
import net.ess3.api.events.TPARequestEvent;
import com.earth2me.essentials.User;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandtpaall extends EssentialsCommand
{
    public Commandtpaall() {
        super("tpaall");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length >= 1) {
            final User target = this.getPlayer(server, sender, args, 0);
            this.tpaAll(sender, target);
            return;
        }
        if (sender.isPlayer()) {
            this.tpaAll(sender, this.ess.getUser(sender.getPlayer()));
            return;
        }
        throw new NotEnoughArgumentsException();
    }
    
    private void tpaAll(final CommandSource sender, final User target) {
        sender.sendTl("teleportAAll", new Object[0]);
        for (final User player : this.ess.getOnlineUsers()) {
            if (target == player) {
                continue;
            }
            if (!player.isTeleportEnabled()) {
                continue;
            }
            if (sender.getSender().equals((Object)target.getBase()) && target.getWorld() != player.getWorld() && this.ess.getSettings().isWorldTeleportPermissions() && !target.isAuthorized("essentials.worlds." + target.getWorld().getName())) {
                continue;
            }
            try {
                final TPARequestEvent tpaEvent = new TPARequestEvent(sender, player, true);
                this.ess.getServer().getPluginManager().callEvent((Event)tpaEvent);
                if (tpaEvent.isCancelled()) {
                    sender.sendTl("teleportRequestCancelled", player.getDisplayName());
                }
                else {
                    player.requestTeleport(target, true);
                    player.sendTl("teleportHereRequest", target.getDisplayName());
                    player.sendTl("typeTpaccept", new Object[0]);
                    if (this.ess.getSettings().getTpaAcceptCancellation() == 0L) {
                        continue;
                    }
                    player.sendTl("teleportRequestTimeoutInfo", this.ess.getSettings().getTpaAcceptCancellation());
                }
            }
            catch (final Exception ex) {
                this.ess.showError(sender, ex, this.getName());
            }
        }
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return this.getPlayers(server, sender);
        }
        return Collections.emptyList();
    }
}
