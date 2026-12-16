// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.utils.CommonPlaceholders;
import org.bukkit.event.Event;
import net.ess3.api.IUser;
import net.ess3.api.events.FlyStatusChangeEvent;
import com.earth2me.essentials.User;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandfly extends EssentialsToggleCommand
{
    public Commandfly() {
        super("fly", "essentials.fly.others");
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
            enabled = !user.getBase().getAllowFlight();
        }
        final FlyStatusChangeEvent event = new FlyStatusChangeEvent(user, sender.isPlayer() ? this.ess.getUser(sender.getPlayer()) : null, enabled);
        this.ess.getServer().getPluginManager().callEvent((Event)event);
        if (!event.isCancelled()) {
            user.getBase().setFallDistance(0.0f);
            user.getBase().setAllowFlight((boolean)enabled);
            if (!user.getBase().getAllowFlight()) {
                user.getBase().setFlying(false);
            }
            user.sendTl("flyMode", CommonPlaceholders.enableDisable(user.getSource(), enabled), user.getDisplayName());
            if (!sender.isPlayer() || !sender.getPlayer().equals((Object)user.getBase())) {
                sender.sendTl("flyMode", CommonPlaceholders.enableDisable(user.getSource(), enabled), user.getDisplayName());
            }
        }
    }
}
