// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.CommandSource;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandrtoggle extends EssentialsToggleCommand
{
    public Commandrtoggle() {
        super("rtoggle", "essentials.rtoggle.others");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        this.handleToggleWithArgs(server, user, args);
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        this.toggleOtherPlayers(server, sender, args);
    }
    
    @Override
    protected void togglePlayer(final CommandSource sender, final User user, Boolean enabled) {
        if (enabled == null) {
            enabled = !user.isLastMessageReplyRecipient();
        }
        user.setLastMessageReplyRecipient(enabled);
        user.sendTl(((boolean)enabled) ? "replyLastRecipientEnabled" : "replyLastRecipientDisabled", new Object[0]);
        if (!sender.isPlayer() || !user.getBase().equals((Object)sender.getPlayer())) {
            sender.sendTl(((boolean)enabled) ? "replyLastRecipientEnabledFor" : "replyLastRecipientDisabledFor", user.getDisplayName());
        }
    }
}
