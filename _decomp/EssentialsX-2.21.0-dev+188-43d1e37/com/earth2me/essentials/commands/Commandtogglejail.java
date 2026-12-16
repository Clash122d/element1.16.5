// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.utils.EnumUtil;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import com.earth2me.essentials.User;
import com.earth2me.essentials.Trade;
import java.util.concurrent.CompletableFuture;
import org.bukkit.event.player.PlayerTeleportEvent;
import com.earth2me.essentials.ISettings;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.I18n;
import java.util.logging.Level;
import com.earth2me.essentials.utils.DateUtil;
import org.bukkit.event.Event;
import net.ess3.api.IUser;
import net.ess3.api.events.JailStatusChangeEvent;
import com.google.common.collect.Iterables;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;
import org.bukkit.Statistic;

public class Commandtogglejail extends EssentialsCommand
{
    private static final Statistic PLAY_ONE_TICK;
    
    public Commandtogglejail() {
        super("togglejail");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length == 0) {
            throw new NotEnoughArgumentsException();
        }
        final User player = this.getPlayer(server, args, 0, true, true);
        Label_0383: {
            if (!player.isJailed()) {
                if (!player.getBase().isOnline() && sender.isPlayer() && !this.ess.getUser(sender.getPlayer()).isAuthorized("essentials.togglejail.offline")) {
                    sender.sendTl("mayNotJailOffline", new Object[0]);
                    return;
                }
                if (player.isAuthorized("essentials.jail.exempt")) {
                    sender.sendTl("mayNotJail", new Object[0]);
                    return;
                }
                String jailName;
                if (args.length > 1) {
                    jailName = args[1];
                }
                else {
                    if (this.ess.getJails().getCount() != 1) {
                        break Label_0383;
                    }
                    jailName = (String)Iterables.get((Iterable)this.ess.getJails().getList(), 0);
                }
                this.ess.getJails().getJail(jailName);
                final JailStatusChangeEvent event = new JailStatusChangeEvent(player, sender.isPlayer() ? this.ess.getUser(sender.getPlayer()) : null, true);
                this.ess.getServer().getPluginManager().callEvent((Event)event);
                if (!event.isCancelled()) {
                    long displayTime = 0L;
                    long preTimeDiff = 0L;
                    if (args.length > 2) {
                        final String time = EssentialsCommand.getFinalArg(args, 2);
                        displayTime = DateUtil.parseDateDiff(time, true);
                        preTimeDiff = DateUtil.parseDateDiff(time, true, this.ess.getSettings().isJailOnlineTime());
                    }
                    final long timeDiff = preTimeDiff;
                    final long finalDisplayTime = displayTime;
                    final CompletableFuture<Boolean> future = this.getNewExceptionFuture(sender, commandLabel);
                    future.thenAccept(success -> {
                        if (success) {
                            player.setJailed(true);
                            player.sendTl("userJailed", new Object[0]);
                            player.setJail(null);
                            player.setJail(jailName);
                            if (args.length > 2) {
                                player.setJailTimeout(timeDiff);
                                player.setOnlineJailedTime(this.ess.getSettings().isJailOnlineTime() ? (player.getOffline().getStatistic(Commandtogglejail.PLAY_ONE_TICK) + timeDiff / 50L) : 0L);
                            }
                            String tlKey2;
                            Object[] objects2;
                            if (timeDiff > 0L) {
                                tlKey2 = "jailNotifyJailedFor";
                                objects2 = new Object[] { player.getName(), DateUtil.formatDateDiff(finalDisplayTime), sender.getSender().getName() };
                                sender.sendTl("playerJailedFor", player.getName(), DateUtil.formatDateDiff(finalDisplayTime));
                            }
                            else {
                                tlKey2 = "jailNotifyJailed";
                                objects2 = new Object[] { player.getName(), sender.getSender().getName(), sender.getSender().getName() };
                                sender.sendTl("playerJailed", player.getName());
                            }
                            this.ess.getLogger().log(Level.INFO, AdventureUtil.miniToLegacy(I18n.tlLiteral(tlKey2, objects2)));
                            this.ess.broadcastTl(null, "essentials.jail.notify", tlKey2, objects2);
                        }
                        return;
                    });
                    if (player.getBase().isOnline()) {
                        this.ess.getJails().sendToJail(player, jailName, future);
                    }
                    else {
                        future.complete(true);
                    }
                }
                return;
            }
        }
        if (args.length >= 2 && player.isJailed() && !args[1].equalsIgnoreCase(player.getJail())) {
            sender.sendTl("jailAlreadyIncarcerated", player.getJail());
            return;
        }
        if (args.length >= 2 && player.isJailed() && args[1].equalsIgnoreCase(player.getJail())) {
            final String unparsedTime = EssentialsCommand.getFinalArg(args, 2);
            final long displayTimeDiff = DateUtil.parseDateDiff(unparsedTime, true);
            final long timeDiff2 = DateUtil.parseDateDiff(unparsedTime, true, this.ess.getSettings().isJailOnlineTime());
            player.setJailTimeout(timeDiff2);
            player.setOnlineJailedTime(this.ess.getSettings().isJailOnlineTime() ? (player.getOffline().getStatistic(Commandtogglejail.PLAY_ONE_TICK) + timeDiff2 / 50L) : 0L);
            sender.sendTl("jailSentenceExtended", DateUtil.formatDateDiff(displayTimeDiff));
            final String tlKey = "jailNotifySentenceExtended";
            final Object[] objects = { player.getName(), DateUtil.formatDateDiff(displayTimeDiff), sender.getSender().getName() };
            this.ess.getLogger().log(Level.INFO, AdventureUtil.miniToLegacy(I18n.tlLiteral("jailNotifySentenceExtended", objects)));
            this.ess.broadcastTl(null, "essentials.jail.notify", "jailNotifySentenceExtended", objects);
            return;
        }
        if (args.length == 1 || (args.length == 2 && args[1].equalsIgnoreCase(player.getJail()))) {
            if (!player.isJailed()) {
                throw new NotEnoughArgumentsException();
            }
            final JailStatusChangeEvent event2 = new JailStatusChangeEvent(player, sender.isPlayer() ? this.ess.getUser(sender.getPlayer()) : null, false);
            this.ess.getServer().getPluginManager().callEvent((Event)event2);
            if (!event2.isCancelled()) {
                player.setJailed(false);
                player.setJailTimeout(0L);
                player.sendTl("jailReleasedPlayerNotify", new Object[0]);
                player.setJail(null);
                if (player.getBase().isOnline()) {
                    final CompletableFuture<Boolean> future2 = this.getNewExceptionFuture(sender, commandLabel);
                    future2.thenAccept(success -> {
                        if (success) {
                            sender.sendTl("jailReleased", player.getName());
                        }
                        return;
                    });
                    if (this.ess.getSettings().getTeleportWhenFreePolicy() == ISettings.TeleportWhenFreePolicy.BACK) {
                        player.getAsyncTeleport().back(future2);
                        future2.exceptionally(e -> {
                            player.getAsyncTeleport().respawn(null, PlayerTeleportEvent.TeleportCause.PLUGIN, new CompletableFuture<Boolean>());
                            sender.sendTl("jailReleased", player.getName());
                            return Boolean.valueOf(false);
                        });
                    }
                    else if (this.ess.getSettings().getTeleportWhenFreePolicy() == ISettings.TeleportWhenFreePolicy.SPAWN) {
                        player.getAsyncTeleport().respawn(null, PlayerTeleportEvent.TeleportCause.PLUGIN, future2);
                    }
                    return;
                }
                sender.sendTl("jailReleased", player.getName());
            }
        }
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return this.getPlayers(server, sender);
        }
        if (args.length == 2) {
            try {
                return new ArrayList<String>(this.ess.getJails().getList());
            }
            catch (final Exception e) {
                return Collections.emptyList();
            }
        }
        return Commandtogglejail.COMMON_DATE_DIFFS;
    }
    
    static {
        PLAY_ONE_TICK = EnumUtil.getStatistic("PLAY_ONE_MINUTE", "PLAY_ONE_TICK");
    }
}
