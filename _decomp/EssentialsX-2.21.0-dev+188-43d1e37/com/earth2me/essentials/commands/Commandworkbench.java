// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import org.bukkit.Location;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandworkbench extends EssentialsCommand
{
    public Commandworkbench() {
        super("workbench");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        user.getBase().openWorkbench((Location)null, true);
    }
}
