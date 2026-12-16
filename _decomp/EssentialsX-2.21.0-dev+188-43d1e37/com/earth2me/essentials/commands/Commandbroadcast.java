// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.utils.FormatUtil;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandbroadcast extends EssentialsCommand
{
    public Commandbroadcast() {
        super("broadcast");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 1) {
            throw new NotEnoughArgumentsException();
        }
        this.ess.broadcastTl("broadcast", FormatUtil.replaceFormat(EssentialsCommand.getFinalArg(args, 0)).replace("\\n", "\n"), sender.getDisplayName());
    }
}
