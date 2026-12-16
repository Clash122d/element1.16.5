// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.utils.FormatUtil;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandping extends EssentialsCommand
{
    public Commandping() {
        super("ping");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length == 0) {
            sender.sendTl("pong", new Object[0]);
        }
        else {
            sender.sendMessage(FormatUtil.replaceFormat(EssentialsCommand.getFinalArg(args, 0)));
        }
    }
}
