// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Iterator;
import net.ess3.api.TranslatableException;
import org.bukkit.Server;
import com.earth2me.essentials.User;

public class Commandtpacancel extends EssentialsCommand
{
    public Commandtpacancel() {
        super("tpacancel");
    }
    
    public static boolean cancelTeleportRequest(final User user, final User requester) {
        return user.removeTpaRequest(requester.getName()) != null;
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length == 0) {
            int cancellations = 0;
            for (final User onlineUser : this.ess.getOnlineUsers()) {
                if (onlineUser == user) {
                    continue;
                }
                if (!cancelTeleportRequest(onlineUser, user)) {
                    continue;
                }
                ++cancellations;
            }
            if (cancellations <= 0) {
                throw new TranslatableException("noPendingRequest", new Object[0]);
            }
            user.sendTl("teleportRequestAllCancelled", cancellations);
        }
        else {
            final User targetPlayer = this.getPlayer(server, user, args, 0);
            if (cancelTeleportRequest(targetPlayer, user)) {
                user.sendTl("teleportRequestSpecificCancelled", targetPlayer.getName());
            }
        }
    }
}
