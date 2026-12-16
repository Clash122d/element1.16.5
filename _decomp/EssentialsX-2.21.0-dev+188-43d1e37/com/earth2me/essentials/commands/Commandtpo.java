// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import org.bukkit.event.player.PlayerTeleportEvent;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandtpo extends EssentialsCommand
{
    public Commandtpo() {
        super("tpo");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        switch (args.length) {
            case 0: {
                throw new NotEnoughArgumentsException();
            }
            case 1: {
                final User player = this.getPlayer(server, user, args, 0);
                if (user.getWorld() != player.getWorld() && this.ess.getSettings().isWorldTeleportPermissions() && !user.isAuthorized("essentials.worlds." + player.getWorld().getName())) {
                    throw new TranslatableException("noPerm", new Object[] { "essentials.worlds." + player.getWorld().getName() });
                }
                user.getAsyncTeleport().now(player.getBase(), false, PlayerTeleportEvent.TeleportCause.COMMAND, this.getNewExceptionFuture(user.getSource(), commandLabel));
                break;
            }
            default: {
                if (!user.isAuthorized("essentials.tp.others")) {
                    throw new TranslatableException("noPerm", new Object[] { "essentials.tp.others" });
                }
                final User target = this.getPlayer(server, user, args, 0);
                final User toPlayer = this.getPlayer(server, user, args, 1);
                if (target.getWorld() != toPlayer.getWorld() && this.ess.getSettings().isWorldTeleportPermissions() && !user.isAuthorized("essentials.worlds." + toPlayer.getWorld().getName())) {
                    throw new TranslatableException("noPerm", new Object[] { "essentials.worlds." + toPlayer.getWorld().getName() });
                }
                final CompletableFuture<Boolean> future = this.getNewExceptionFuture(user.getSource(), commandLabel);
                target.getAsyncTeleport().now(toPlayer.getBase(), false, PlayerTeleportEvent.TeleportCause.COMMAND, future);
                future.thenAccept(success -> {
                    if (success) {
                        target.sendTl("teleportAtoB", user.getDisplayName(), toPlayer.getDisplayName());
                    }
                    return;
                });
                break;
            }
        }
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1 || (args.length == 2 && user.isAuthorized("essentials.tp.others"))) {
            return this.getPlayers(server, user);
        }
        return Collections.emptyList();
    }
}
