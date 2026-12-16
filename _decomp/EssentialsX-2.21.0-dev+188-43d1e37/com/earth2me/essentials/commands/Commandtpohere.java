// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import org.bukkit.event.player.PlayerTeleportEvent;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandtpohere extends EssentialsCommand
{
    public Commandtpohere() {
        super("tpohere");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 1) {
            throw new NotEnoughArgumentsException();
        }
        final User player = this.getPlayer(server, user, args, 0);
        if (user.getWorld() != player.getWorld() && this.ess.getSettings().isWorldTeleportPermissions() && !user.isAuthorized("essentials.worlds." + user.getWorld().getName())) {
            throw new TranslatableException("noPerm", new Object[] { "essentials.worlds." + user.getWorld().getName() });
        }
        player.getAsyncTeleport().now(user.getBase(), false, PlayerTeleportEvent.TeleportCause.COMMAND, this.getNewExceptionFuture(user.getSource(), commandLabel));
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return this.getPlayers(server, user);
        }
        return Collections.emptyList();
    }
}
