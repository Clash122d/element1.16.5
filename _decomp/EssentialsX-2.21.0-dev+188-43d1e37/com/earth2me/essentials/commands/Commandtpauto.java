// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.User;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandtpauto extends EssentialsToggleCommand
{
    public Commandtpauto() {
        super("tpauto", "essentials.tpauto.others");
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
            enabled = !user.isAutoTeleportEnabled();
        }
        user.setAutoTeleportEnabled(enabled);
        user.sendTl(((boolean)enabled) ? "autoTeleportEnabled" : "autoTeleportDisabled", new Object[0]);
        if (enabled && !user.isTeleportEnabled()) {
            user.sendTl("teleportationDisabledWarning", new Object[0]);
        }
        if (!sender.isPlayer() || !user.getBase().equals((Object)sender.getPlayer())) {
            sender.sendTl(((boolean)enabled) ? "autoTeleportEnabledFor" : "autoTeleportDisabledFor", user.getDisplayName());
        }
    }
}
