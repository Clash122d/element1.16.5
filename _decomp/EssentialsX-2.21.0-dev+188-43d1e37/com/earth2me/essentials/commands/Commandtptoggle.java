// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.User;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandtptoggle extends EssentialsToggleCommand
{
    public Commandtptoggle() {
        super("tptoggle", "essentials.tptoggle.others");
    }
    
    @Override
    protected void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        this.toggleOtherPlayers(server, sender, args);
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        this.handleToggleWithArgs(server, user, args);
    }
    
    @Override
    protected void togglePlayer(final CommandSource sender, final User user, Boolean enabled) {
        if (enabled == null) {
            enabled = !user.isTeleportEnabled();
        }
        user.setTeleportEnabled(enabled);
        user.sendTl(((boolean)enabled) ? "teleportationEnabled" : "teleportationDisabled", new Object[0]);
        if (!sender.isPlayer() || !user.getBase().equals((Object)sender.getPlayer())) {
            sender.sendTl(((boolean)enabled) ? "teleportationEnabledFor" : "teleportationDisabledFor", user.getDisplayName());
        }
    }
}
