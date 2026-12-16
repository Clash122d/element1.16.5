// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.spawn;

import org.bukkit.Location;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.Event;
import net.essentialsx.api.v2.events.UserTeleportSpawnEvent;
import java.util.Collections;
import java.util.List;
import com.earth2me.essentials.Console;
import com.earth2me.essentials.commands.NotEnoughArgumentsException;
import com.earth2me.essentials.CommandSource;
import com.earth2me.essentials.commands.NoChargeException;
import java.util.concurrent.CompletableFuture;
import net.ess3.api.IUser;
import com.earth2me.essentials.Trade;
import com.earth2me.essentials.User;
import org.bukkit.Server;
import com.earth2me.essentials.commands.EssentialsCommand;

public class Commandspawn extends EssentialsCommand
{
    public Commandspawn() {
        super("spawn");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        final Trade charge = new Trade(this.getName(), this.ess);
        charge.isAffordableFor((IUser)user);
        if (args.length > 0 && user.isAuthorized("essentials.spawn.others")) {
            final User otherUser = this.getPlayer(server, user, args, 0);
            final CompletableFuture<Boolean> future = new CompletableFuture<Boolean>();
            future.thenAccept(success -> {
                if (success && !otherUser.equals((Object)user)) {
                    otherUser.sendTl("teleportAtoB", new Object[] { user.getDisplayName(), "spawn" });
                }
                return;
            });
            this.respawn(user.getSource(), user, otherUser, charge, commandLabel, future);
        }
        else {
            this.respawn(user.getSource(), user, user, charge, commandLabel, new CompletableFuture<Boolean>());
        }
        throw new NoChargeException();
    }
    
    protected void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length == 0) {
            throw new NotEnoughArgumentsException();
        }
        final User user = this.getPlayer(server, args, 0, true, false);
        final CompletableFuture<Boolean> future = new CompletableFuture<Boolean>();
        this.respawn(sender, null, user, null, commandLabel, future);
        future.thenAccept(success -> {
            if (success) {
                user.sendTl("teleportAtoB", new Object[] { Console.DISPLAY_NAME, "spawn" });
            }
        });
    }
    
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1 && sender.isAuthorized("essentials.spawn.others")) {
            return this.getPlayers(server, sender);
        }
        return Collections.emptyList();
    }
    
    private void respawn(final CommandSource sender, final User teleportOwner, final User teleportee, final Trade charge, final String commandLabel, final CompletableFuture<Boolean> future) throws Exception {
        final Location spawn = ((SpawnStorage)this.module).getSpawn(teleportee.getGroup());
        if (spawn == null) {
            return;
        }
        future.exceptionally(e -> {
            this.showError(sender.getSender(), e, commandLabel);
            return Boolean.valueOf(false);
        });
        final UserTeleportSpawnEvent spawnEvent = new UserTeleportSpawnEvent((IUser)teleportee, (IUser)teleportOwner, teleportee.getGroup(), spawn);
        this.ess.getServer().getPluginManager().callEvent((Event)spawnEvent);
        if (spawnEvent.isCancelled()) {
            return;
        }
        if (teleportOwner == null) {
            teleportee.getAsyncTeleport().now(spawn, false, PlayerTeleportEvent.TeleportCause.COMMAND, (CompletableFuture)future);
        }
        else {
            teleportOwner.getAsyncTeleport().teleportPlayer((IUser)teleportee, spawn, charge, PlayerTeleportEvent.TeleportCause.COMMAND, (CompletableFuture)future);
        }
        future.thenAccept(success -> {
            if (success) {
                sender.sendTl("teleporting", new Object[] { spawn.getWorld().getName(), spawn.getBlockX(), spawn.getBlockY(), spawn.getBlockZ() });
            }
        });
    }
}
