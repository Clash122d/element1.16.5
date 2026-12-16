// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.List;
import com.earth2me.essentials.User;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.I18n;
import java.util.logging.Level;
import org.bukkit.event.Event;
import net.ess3.api.IUser;
import net.ess3.api.events.MuteStatusChangeEvent;
import java.util.Calendar;
import com.earth2me.essentials.utils.DateUtil;
import net.ess3.api.TranslatableException;
import org.bukkit.entity.Player;
import com.earth2me.essentials.OfflinePlayerStub;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandmute extends EssentialsCommand
{
    public Commandmute() {
        super("mute");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        boolean nomatch = false;
        if (args.length < 1) {
            throw new NotEnoughArgumentsException();
        }
        User user;
        try {
            user = this.getPlayer(server, args, 0, true, true);
        }
        catch (final PlayerNotFoundException e) {
            nomatch = true;
            user = this.ess.getUser((Player)new OfflinePlayerStub(args[0], this.ess.getServer()));
        }
        if (!user.getBase().isOnline() && sender.isPlayer()) {
            if (!sender.isAuthorized("essentials.mute.offline")) {
                throw new TranslatableException("muteExemptOffline", new Object[0]);
            }
        }
        else if (user.isAuthorized("essentials.mute.exempt")) {
            throw new TranslatableException("muteExempt", new Object[0]);
        }
        long muteTimestamp = 0L;
        String muteReason = null;
        if (args.length > 1) {
            final String time = args[1];
            try {
                muteTimestamp = DateUtil.parseDateDiff(time, true);
                muteReason = EssentialsCommand.getFinalArg(args, 2);
            }
            catch (final Exception e2) {
                muteReason = EssentialsCommand.getFinalArg(args, 1);
            }
            final long maxMuteLength = this.ess.getSettings().getMaxMute() * 1000L;
            if (maxMuteLength > 0L && muteTimestamp - Calendar.getInstance().getTimeInMillis() > maxMuteLength && sender.isPlayer() && !this.ess.getUser(sender.getPlayer()).isAuthorized("essentials.mute.unlimited")) {
                sender.sendTl("oversizedMute", new Object[0]);
                throw new NoChargeException();
            }
        }
        final boolean willMute = args.length > 1 || !user.getMuted();
        final User controller = sender.isPlayer() ? this.ess.getUser(sender.getPlayer()) : null;
        final MuteStatusChangeEvent event = new MuteStatusChangeEvent(user, controller, willMute, muteTimestamp, muteReason);
        this.ess.getServer().getPluginManager().callEvent((Event)event);
        if (!event.isCancelled()) {
            if (muteReason != null) {
                user.setMuteReason(muteReason.isEmpty() ? null : muteReason);
                user.setMuted(true);
            }
            else {
                user.setMuted(!user.getMuted());
                if (!user.getMuted()) {
                    user.setMuteReason(null);
                }
            }
            user.setMuteTimeout(muteTimestamp);
            final boolean muted = user.getMuted();
            final String muteTime = DateUtil.formatDateDiff(muteTimestamp);
            if (nomatch) {
                sender.sendTl("userUnknown", user.getName());
            }
            if (muted) {
                if (muteTimestamp > 0L) {
                    if (!user.hasMuteReason()) {
                        sender.sendTl("mutedPlayerFor", user.getDisplayName(), muteTime);
                        user.sendTl("playerMutedFor", muteTime);
                    }
                    else {
                        sender.sendTl("mutedPlayerForReason", user.getDisplayName(), muteTime, user.getMuteReason());
                        user.sendTl("playerMutedForReason", muteTime, user.getMuteReason());
                    }
                }
                else if (!user.hasMuteReason()) {
                    sender.sendTl("mutedPlayer", user.getDisplayName());
                    user.sendTl("playerMuted", new Object[0]);
                }
                else {
                    sender.sendTl("mutedPlayerReason", user.getDisplayName(), user.getMuteReason());
                    user.sendTl("playerMutedReason", user.getMuteReason());
                }
                String tlKey;
                Object[] objects;
                if (user.hasMuteReason()) {
                    if (muteTimestamp > 0L) {
                        tlKey = "muteNotifyForReason";
                        objects = new Object[] { sender.getSender().getName(), user.getName(), muteTime, user.getMuteReason() };
                    }
                    else {
                        tlKey = "muteNotify";
                        objects = new Object[] { sender.getSender().getName(), user.getName(), user.getMuteReason() };
                    }
                }
                else {
                    tlKey = ((muteTimestamp > 0L) ? "muteNotifyFor" : "muteNotify");
                    objects = new Object[] { sender.getSender().getName(), user.getName(), muteTime };
                }
                this.ess.getLogger().log(Level.INFO, AdventureUtil.miniToLegacy(I18n.tlLiteral(tlKey, objects)));
                this.ess.broadcastTl(null, "essentials.mute.notify", tlKey, objects);
            }
            else {
                sender.sendTl("unmutedPlayer", user.getDisplayName());
                user.sendTl("playerUnmuted", new Object[0]);
            }
        }
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return this.getPlayers(server, sender);
        }
        return Commandmute.COMMON_DATE_DIFFS;
    }
}
