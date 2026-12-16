// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import com.earth2me.essentials.IUser;
import net.ess3.api.events.AfkStatusChangeEvent;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.utils.DateUtil;
import com.earth2me.essentials.CommandSource;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandafk extends EssentialsCommand
{
    public Commandafk() {
        super("afk");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length > 0 && user.isAuthorized("essentials.afk.others")) {
            User afkUser = user;
            String message;
            try {
                afkUser = this.getPlayer(server, user, args, 0);
                message = ((args.length > 1) ? EssentialsCommand.getFinalArg(args, 1) : null);
            }
            catch (final PlayerNotFoundException e) {
                message = EssentialsCommand.getFinalArg(args, 0);
            }
            this.toggleAfk(user, afkUser, message);
        }
        else {
            final String message2 = (args.length > 0) ? EssentialsCommand.getFinalArg(args, 0) : null;
            this.toggleAfk(user, user, message2);
        }
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length > 0) {
            final User afkUser = this.getPlayer(server, args, 0, true, false);
            final String message = (args.length > 1) ? EssentialsCommand.getFinalArg(args, 1) : null;
            this.toggleAfk(null, afkUser, message);
            return;
        }
        throw new NotEnoughArgumentsException();
    }
    
    private void toggleAfk(final User sender, final User user, final String message) throws Exception {
        if (message != null && sender != null) {
            if (sender.isMuted()) {
                final String dateDiff = (sender.getMuteTimeout() > 0L) ? DateUtil.formatDateDiff(sender.getMuteTimeout()) : null;
                if (dateDiff == null) {
                    if (sender.hasMuteReason()) {
                        throw new TranslatableException("voiceSilencedReason", new Object[] { sender.getMuteReason() });
                    }
                    throw new TranslatableException("voiceSilenced", new Object[0]);
                }
                else {
                    if (sender.hasMuteReason()) {
                        throw new TranslatableException("voiceSilencedReasonTime", new Object[] { dateDiff, sender.getMuteReason() });
                    }
                    throw new TranslatableException("voiceSilencedTime", new Object[] { dateDiff });
                }
            }
            else if (!sender.isAuthorized("essentials.afk.message")) {
                throw new TranslatableException("noPermToAFKMessage", new Object[0]);
            }
        }
        user.setDisplayNick();
        final boolean currentStatus = user.isAfk();
        final boolean afterStatus = user.toggleAfk(AfkStatusChangeEvent.Cause.COMMAND);
        if (currentStatus == afterStatus) {
            return;
        }
        String tlKey = "";
        String selfTlKey = "";
        if (!afterStatus) {
            if (!user.isHidden()) {
                tlKey = "userIsNotAway";
                selfTlKey = "userIsNotAwaySelf";
            }
            user.updateActivity(false, AfkStatusChangeEvent.Cause.COMMAND);
        }
        else {
            if (!user.isHidden()) {
                if (message != null) {
                    tlKey = "userIsAwayWithMessage";
                    selfTlKey = "userIsAwaySelfWithMessage";
                }
                else {
                    tlKey = "userIsAway";
                    selfTlKey = "userIsAwaySelf";
                }
            }
            user.setAfkMessage(message);
        }
        if (!tlKey.isEmpty() && this.ess.getSettings().broadcastAfkMessage()) {
            this.ess.broadcastTl(user, u -> u == user, tlKey, user.getDisplayName(), message);
        }
        if (!selfTlKey.isEmpty()) {
            user.sendTl(selfTlKey, user.getDisplayName(), message);
        }
        user.setDisplayNick();
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1 && sender.isAuthorized("essentials.afk.others")) {
            return this.getPlayers(server, sender);
        }
        return Collections.emptyList();
    }
}
