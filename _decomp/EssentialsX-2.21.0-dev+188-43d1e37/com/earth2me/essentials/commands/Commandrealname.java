// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Iterator;
import com.earth2me.essentials.utils.FormatUtil;
import com.earth2me.essentials.User;
import java.util.Locale;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandrealname extends EssentialsCommand
{
    public Commandrealname() {
        super("realname");
    }
    
    @Override
    protected void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length == 0) {
            throw new NotEnoughArgumentsException();
        }
        final String lookup = args[0].toLowerCase(Locale.ENGLISH);
        final boolean skipHidden = sender.isPlayer() && !this.ess.getUser(sender.getPlayer()).canInteractVanished();
        boolean foundUser = false;
        for (final User u : this.ess.getOnlineUsers()) {
            if (skipHidden && u.isHidden(sender.getPlayer()) && u.isHiddenFrom(sender.getPlayer())) {
                continue;
            }
            u.setDisplayNick();
            if (!FormatUtil.stripFormat(u.getDisplayName()).toLowerCase(Locale.ENGLISH).contains(lookup)) {
                continue;
            }
            foundUser = true;
            sender.sendTl("realName", u.getDisplayName(), u.getName());
        }
        if (!foundUser) {
            throw new PlayerNotFoundException();
        }
    }
}
