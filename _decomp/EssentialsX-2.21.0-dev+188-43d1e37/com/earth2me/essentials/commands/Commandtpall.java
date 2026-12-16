// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import java.util.Iterator;
import org.bukkit.Location;
import org.bukkit.event.player.PlayerTeleportEvent;
import com.earth2me.essentials.User;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandtpall extends EssentialsCommand
{
    public Commandtpall() {
        super("tpall");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length >= 1) {
            final User target = this.getPlayer(server, sender, args, 0);
            this.teleportAllPlayers(server, sender, target, commandLabel);
            return;
        }
        if (sender.isPlayer()) {
            this.teleportAllPlayers(server, sender, this.ess.getUser(sender.getPlayer()), commandLabel);
            return;
        }
        throw new NotEnoughArgumentsException();
    }
    
    private void teleportAllPlayers(final Server server, final CommandSource sender, final User target, final String label) {
        sender.sendTl("teleportAll", new Object[0]);
        final Location loc = target.getLocation();
        for (final User player : this.ess.getOnlineUsers()) {
            if (target == player) {
                continue;
            }
            if (sender.getSender().equals((Object)target.getBase()) && target.getWorld() != player.getWorld() && this.ess.getSettings().isWorldTeleportPermissions() && !target.isAuthorized("essentials.worlds." + target.getWorld().getName())) {
                continue;
            }
            player.getAsyncTeleport().now(loc, false, PlayerTeleportEvent.TeleportCause.COMMAND, this.getNewExceptionFuture(sender, label));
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
