// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.bukkit.event.Event;
import net.essentialsx.api.v2.events.HelpopMessageSendEvent;
import net.ess3.api.IUser;
import java.util.ArrayList;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.I18n;
import java.util.logging.Level;
import com.earth2me.essentials.utils.FormatUtil;
import com.earth2me.essentials.Console;
import com.earth2me.essentials.CommandSource;
import com.earth2me.essentials.messaging.IMessageRecipient;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandhelpop extends EssentialsCommand
{
    public Commandhelpop() {
        super("helpop");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        user.setDisplayNick();
        this.sendMessage(user, args);
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        this.sendMessage(Console.getInstance(), args);
    }
    
    private void sendMessage(final IMessageRecipient from, final String[] args) throws Exception {
        if (args.length < 1) {
            throw new NotEnoughArgumentsException();
        }
        final String message = FormatUtil.stripFormat(EssentialsCommand.getFinalArg(args, 0));
        this.ess.getLogger().log(Level.INFO, AdventureUtil.miniToLegacy(I18n.tlLiteral("helpOp", from.getDisplayName(), message)));
        final List<IUser> recipients = new ArrayList<IUser>();
        for (final IUser user : this.ess.getOnlineUsers()) {
            if (user.getBase().hasPermission("essentials.helpop.receive")) {
                recipients.add(user);
            }
        }
        final HelpopMessageSendEvent sendEvent = new HelpopMessageSendEvent(from, recipients, message);
        this.ess.getServer().getPluginManager().callEvent((Event)sendEvent);
        final IUser sender = (IUser)from;
        if (!recipients.contains(sender)) {
            from.sendTl("helpOp", from.getDisplayName(), message);
        }
        for (final IUser recipient : sendEvent.getRecipients()) {
            recipient.sendTl("helpOp", from.getDisplayName(), message);
        }
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        return Collections.emptyList();
    }
}
