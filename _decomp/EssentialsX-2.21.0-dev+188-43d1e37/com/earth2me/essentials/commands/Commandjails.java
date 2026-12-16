// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.utils.StringUtil;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandjails extends EssentialsCommand
{
    public Commandjails() {
        super("jails");
    }
    
    @Override
    protected void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (this.ess.getJails().getCount() == 0) {
            sender.sendTl("noJailsDefined", new Object[0]);
        }
        else {
            sender.sendTl("jailList", StringUtil.joinList(" ", this.ess.getJails().getList()));
        }
    }
}
