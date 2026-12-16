// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.User;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandpaytoggle extends EssentialsToggleCommand
{
    public Commandpaytoggle() {
        super("paytoggle", "essentials.paytoggle.others");
    }
    
    @Override
    protected void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        this.toggleOtherPlayers(server, sender, args);
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (commandLabel.contains("payon")) {
            this.togglePlayer(user.getSource(), user, true);
        }
        else if (commandLabel.contains("payoff")) {
            this.togglePlayer(user.getSource(), user, false);
        }
        else {
            this.handleToggleWithArgs(server, user, args);
        }
    }
    
    @Override
    protected void togglePlayer(final CommandSource sender, final User user, Boolean enabled) {
        if (enabled == null) {
            enabled = !user.isAcceptingPay();
        }
        user.setAcceptingPay(enabled);
        user.sendTl(((boolean)enabled) ? "payToggleOn" : "payToggleOff", new Object[0]);
        if (!sender.isPlayer() || !user.getBase().equals((Object)sender.getPlayer())) {
            sender.sendTl(((boolean)enabled) ? "payEnabledFor" : "payDisabledFor", user.getDisplayName());
        }
    }
}
