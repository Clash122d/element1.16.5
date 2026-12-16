// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import org.bukkit.Location;
import org.bukkit.event.player.PlayerTeleportEvent;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandtpoffline extends EssentialsCommand
{
    public Commandtpoffline() {
        super("tpoffline");
    }
    
    public void run(final Server server, final User user, final String label, final String[] args) throws Exception {
        if (args.length == 0) {
            throw new NotEnoughArgumentsException();
        }
        final User target = this.getPlayer(server, args, 0, true, true);
        final Location logout = target.getLogoutLocation();
        if (logout == null) {
            user.sendTl("teleportOfflineUnknown", user.getDisplayName());
            throw new NoChargeException();
        }
        if (user.getWorld() != logout.getWorld() && this.ess.getSettings().isWorldTeleportPermissions() && !user.isAuthorized("essentials.worlds." + logout.getWorld().getName())) {
            throw new TranslatableException("noPerm", new Object[] { "essentials.worlds." + logout.getWorld().getName() });
        }
        user.sendTl("teleporting", logout.getWorld().getName(), logout.getBlockX(), logout.getBlockY(), logout.getBlockZ());
        user.getAsyncTeleport().now(logout, false, PlayerTeleportEvent.TeleportCause.COMMAND, this.getNewExceptionFuture(user.getSource(), label));
    }
}
