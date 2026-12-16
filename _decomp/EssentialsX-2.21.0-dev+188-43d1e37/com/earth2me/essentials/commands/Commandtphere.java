// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import net.ess3.api.IUser;
import org.bukkit.event.player.PlayerTeleportEvent;
import com.earth2me.essentials.Trade;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandtphere extends EssentialsCommand
{
    public Commandtphere() {
        super("tphere");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        final User player = this.getPlayer(server, user, args, 0);
        if (!player.isTeleportEnabled()) {
            throw new TranslatableException("teleportDisabled", new Object[] { player.getDisplayName() });
        }
        if (user.getWorld() != player.getWorld() && this.ess.getSettings().isWorldTeleportPermissions() && !user.isAuthorized("essentials.worlds." + user.getWorld().getName())) {
            throw new TranslatableException("noPerm", new Object[] { "essentials.worlds." + user.getWorld().getName() });
        }
        user.getAsyncTeleport().teleportPlayer(player, user.getBase(), new Trade(this.getName(), this.ess), PlayerTeleportEvent.TeleportCause.COMMAND, this.getNewExceptionFuture(user.getSource(), commandLabel));
        throw new NoChargeException();
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return this.getPlayers(server, user);
        }
        return Collections.emptyList();
    }
}
