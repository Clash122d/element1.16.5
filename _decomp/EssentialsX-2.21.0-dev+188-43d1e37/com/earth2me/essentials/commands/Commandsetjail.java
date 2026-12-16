// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.utils.StringUtil;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandsetjail extends EssentialsCommand
{
    public Commandsetjail() {
        super("setjail");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 1) {
            throw new NotEnoughArgumentsException();
        }
        this.ess.getJails().setJail(args[0], user.getLocation());
        user.sendTl("jailSet", StringUtil.sanitizeString(args[0]));
    }
}
