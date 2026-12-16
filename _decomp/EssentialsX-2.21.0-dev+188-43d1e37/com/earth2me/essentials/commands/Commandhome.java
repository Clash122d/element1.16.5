// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import java.util.Objects;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.utils.StringUtil;
import org.bukkit.Location;
import java.util.concurrent.CompletableFuture;
import java.util.Locale;
import org.bukkit.command.CommandSender;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.Event;
import net.ess3.api.IUser;
import net.ess3.api.events.UserTeleportHomeEvent;
import com.earth2me.essentials.paperlib.PaperLib;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.OfflinePlayerStub;
import com.earth2me.essentials.Trade;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandhome extends EssentialsCommand
{
    public Commandhome() {
        super("home");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        final Trade charge = new Trade(this.getName(), this.ess);
        User player = user;
        String homeName = "";
        if (args.length > 0) {
            final String[] nameParts = args[0].split(":");
            if (nameParts[0].length() == args[0].length() || !user.isAuthorized("essentials.home.others")) {
                homeName = nameParts[0];
            }
            else {
                player = this.getPlayer(server, nameParts, 0, true, true);
                if (nameParts.length > 1) {
                    homeName = nameParts[1];
                }
            }
        }
        try {
            if ("bed".equalsIgnoreCase(homeName) && user.isAuthorized("essentials.home.bed")) {
                if (!player.getBase().isOnline() || player.getBase() instanceof OfflinePlayerStub) {
                    throw new TranslatableException("bedOffline", new Object[0]);
                }
                PaperLib.getBedSpawnLocationAsync(player.getBase(), true).thenAccept(location -> {
                    final CompletableFuture<Boolean> future = this.getNewExceptionFuture(user.getSource(), commandLabel);
                    if (location != null) {
                        final UserTeleportHomeEvent event = new UserTeleportHomeEvent(user, "bed", location, UserTeleportHomeEvent.HomeType.BED);
                        server.getPluginManager().callEvent((Event)event);
                        if (!event.isCancelled()) {
                            future.thenAccept(success -> {
                                if (success) {
                                    user.sendTl("teleportHome", "bed");
                                }
                                return;
                            });
                            user.getAsyncTeleport().teleport(location, charge, PlayerTeleportEvent.TeleportCause.COMMAND, future);
                        }
                    }
                    else {
                        this.showError((CommandSender)user.getBase(), new TranslatableException("bedMissing", new Object[0]), commandLabel);
                    }
                    return;
                });
                throw new NoChargeException();
            }
            else {
                this.goHome(user, player, homeName.toLowerCase(Locale.ENGLISH), charge, this.getNewExceptionFuture(user.getSource(), commandLabel));
            }
        }
        catch (final NotEnoughArgumentsException e) {
            final User finalPlayer = player;
            final CompletableFuture<Location> message = new CompletableFuture<Location>();
            message.thenAccept(bed -> {
                final List<String> homes = finalPlayer.getHomes();
                if (homes.isEmpty() && finalPlayer.equals(user)) {
                    if (this.ess.getSettings().isSpawnIfNoHome()) {
                        new UserTeleportHomeEvent(user, null, (bed != null) ? bed : finalPlayer.getWorld().getSpawnLocation(), (bed != null) ? UserTeleportHomeEvent.HomeType.BED : UserTeleportHomeEvent.HomeType.SPAWN);
                        final UserTeleportHomeEvent userTeleportHomeEvent;
                        final UserTeleportHomeEvent event2 = userTeleportHomeEvent;
                        server.getPluginManager().callEvent((Event)event2);
                        if (!event2.isCancelled()) {
                            user.getAsyncTeleport().respawn(charge, PlayerTeleportEvent.TeleportCause.COMMAND, this.getNewExceptionFuture(user.getSource(), commandLabel));
                        }
                    }
                    else {
                        this.showError((CommandSender)user.getBase(), new TranslatableException("noHomeSetPlayer", new Object[0]), commandLabel);
                    }
                }
                else if (homes.isEmpty() || !finalPlayer.hasValidHomes()) {
                    this.showError((CommandSender)user.getBase(), new TranslatableException("noHomeSetPlayer", new Object[0]), commandLabel);
                }
                else if (homes.size() == 1 && finalPlayer.equals(user)) {
                    try {
                        this.goHome(user, finalPlayer, homes.get(0), charge, this.getNewExceptionFuture(user.getSource(), commandLabel));
                    }
                    catch (final Exception exception) {
                        this.showError((CommandSender)user.getBase(), exception, commandLabel);
                    }
                }
                else {
                    final int count = homes.size();
                    if (user.isAuthorized("essentials.home.bed")) {
                        if (bed != null) {
                            homes.add(user.playerTl("bed", new Object[0]));
                        }
                        else {
                            homes.add(user.playerTl("bedNull", new Object[0]));
                        }
                    }
                    user.sendTl("homes", AdventureUtil.parsed(StringUtil.joinList(homes)), count, this.getHomeLimit(finalPlayer));
                }
                return;
            });
            if (!player.getBase().isOnline() || player.getBase() instanceof OfflinePlayerStub) {
                message.complete(null);
                return;
            }
            final CompletableFuture<Location> bedSpawnLocationAsync = PaperLib.getBedSpawnLocationAsync(player.getBase(), true);
            final CompletableFuture<Location> obj = message;
            Objects.requireNonNull(obj);
            bedSpawnLocationAsync.thenAccept((Consumer<? super Location>)obj::complete);
        }
        throw new NoChargeException();
    }
    
    private String getHomeLimit(final User player) {
        if (!player.getBase().isOnline()) {
            return "?";
        }
        if (player.isAuthorized("essentials.sethome.multiple.unlimited")) {
            return "*";
        }
        return Integer.toString(this.ess.getSettings().getHomeLimit(player));
    }
    
    private void goHome(final User user, final User player, final String home, final Trade charge, final CompletableFuture<Boolean> future) throws Exception {
        if (home.length() < 1) {
            throw new NotEnoughArgumentsException();
        }
        final Location loc = player.getHome(home);
        if (loc == null) {
            throw new NotEnoughArgumentsException();
        }
        if (user.getWorld() != loc.getWorld() && this.ess.getSettings().isWorldHomePermissions() && !user.isAuthorized("essentials.worlds." + loc.getWorld().getName())) {
            throw new TranslatableException("noPerm", new Object[] { "essentials.worlds." + loc.getWorld().getName() });
        }
        final UserTeleportHomeEvent event = new UserTeleportHomeEvent(user, home, loc, UserTeleportHomeEvent.HomeType.HOME);
        user.getServer().getPluginManager().callEvent((Event)event);
        if (!event.isCancelled()) {
            user.getAsyncTeleport().teleport(loc, charge, PlayerTeleportEvent.TeleportCause.COMMAND, future);
            future.thenAccept(success -> {
                if (success) {
                    user.sendTl("teleportHome", home);
                }
            });
        }
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        final boolean canVisitOthers = user.isAuthorized("essentials.home.others");
        final boolean canVisitBed = user.isAuthorized("essentials.home.bed");
        if (args.length == 1) {
            final List<String> homes = user.getHomes();
            if (canVisitBed) {
                homes.add("bed");
            }
            if (canVisitOthers) {
                final int sepIndex = args[0].indexOf(58);
                if (sepIndex < 0) {
                    this.getPlayers(server, user).forEach(player -> homes.add(player + ":"));
                }
                else {
                    final String namePart = args[0].substring(0, sepIndex);
                    User otherUser;
                    try {
                        otherUser = this.getPlayer(server, new String[] { namePart }, 0, true, true);
                    }
                    catch (final Exception ex) {
                        return homes;
                    }
                    otherUser.getHomes().forEach(home -> homes.add(namePart + ":" + home));
                    if (canVisitBed) {
                        homes.add(namePart + ":bed");
                    }
                }
            }
            return homes;
        }
        return Collections.emptyList();
    }
}
