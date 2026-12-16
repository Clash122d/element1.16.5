// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandpowertooltoggle extends EssentialsCommand
{
    public Commandpowertooltoggle() {
        super("powertooltoggle");
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (!user.hasPowerTools()) {
            user.sendTl("noPowerTools", new Object[0]);
            return;
        }
        user.sendTl(user.togglePowerToolsEnabled() ? "powerToolsEnabled" : "powerToolsDisabled", new Object[0]);
    }
}
