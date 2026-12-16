// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.User;
import com.earth2me.essentials.messaging.IMessageRecipient;
import com.earth2me.essentials.Console;
import net.ess3.api.IUser;
import com.earth2me.essentials.utils.FormatUtil;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.utils.DateUtil;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandr extends EssentialsCommand
{
    public Commandr() {
        super("r");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 1) {
            throw new NotEnoughArgumentsException();
        }
        String message = EssentialsCommand.getFinalArg(args, 0);
        IMessageRecipient messageSender;
        if (sender.isPlayer()) {
            final User user = this.ess.getUser(sender.getPlayer());
            if (user.isMuted()) {
                final String dateDiff = (user.getMuteTimeout() > 0L) ? DateUtil.formatDateDiff(user.getMuteTimeout()) : null;
                if (dateDiff == null) {
                    throw new TranslatableException(user.hasMuteReason() ? "voiceSilencedReason" : "voiceSilenced", new Object[] { user.getMuteReason() });
                }
                throw new TranslatableException(user.hasMuteReason() ? "voiceSilencedReasonTime" : "voiceSilencedTime", new Object[] { dateDiff, user.getMuteReason() });
            }
            else {
                message = FormatUtil.formatMessage(user, "essentials.msg", message);
                messageSender = user;
            }
        }
        else {
            message = FormatUtil.replaceFormat(message);
            messageSender = Console.getInstance();
        }
        final IMessageRecipient target = messageSender.getReplyRecipient();
        if (target == null || (!this.ess.getSettings().isReplyToVanished() && sender.isPlayer() && target.isHiddenFrom(sender.getPlayer()))) {
            messageSender.setReplyRecipient(null);
            throw new TranslatableException("foreverAlone", new Object[0]);
        }
        messageSender.sendMessage(target, message);
    }
}
