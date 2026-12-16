// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import com.earth2me.essentials.User;
import com.earth2me.essentials.messaging.IMessageRecipient;
import com.earth2me.essentials.Console;
import net.ess3.api.IUser;
import com.earth2me.essentials.utils.FormatUtil;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.utils.DateUtil;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandmsg extends EssentialsLoopCommand
{
    public Commandmsg() {
        super("msg");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 2) {
            throw new NotEnoughArgumentsException();
        }
        String message = EssentialsCommand.getFinalArg(args, 1);
        final boolean canWildcard = sender.isAuthorized("essentials.msg.multiple");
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
            }
        }
        else {
            message = FormatUtil.replaceFormat(message);
        }
        if (args[0].equalsIgnoreCase("Console") || args[0].equalsIgnoreCase(Console.DISPLAY_NAME)) {
            final IMessageRecipient messageSender = sender.isPlayer() ? this.ess.getUser(sender.getPlayer()) : Console.getInstance();
            messageSender.sendMessage(Console.getInstance(), message);
            return;
        }
        this.loopOnlinePlayers(server, sender, false, canWildcard, args[0], new String[] { message });
    }
    
    @Override
    protected void updatePlayer(final Server server, final CommandSource sender, final User messageReceiver, final String[] args) {
        final IMessageRecipient messageSender = sender.isPlayer() ? this.ess.getUser(sender.getPlayer()) : Console.getInstance();
        messageSender.sendMessage(messageReceiver, args[0]);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return this.getPlayers(server, sender);
        }
        return Collections.emptyList();
    }
}
