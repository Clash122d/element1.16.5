// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import java.util.Iterator;
import com.earth2me.essentials.IUser;
import java.util.UUID;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandignore extends EssentialsCommand
{
    public Commandignore() {
        super("ignore");
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length == 0) {
            final StringBuilder sb = new StringBuilder();
            for (final UUID uuid : user._getIgnoredPlayers()) {
                final User curUser = this.ess.getUser(uuid);
                if (curUser != null && curUser.getName() != null && !curUser.getName().trim().isEmpty()) {
                    sb.append(curUser.getName()).append(" ");
                }
            }
            final String ignoredList = sb.toString().trim();
            user.sendTl((ignoredList.length() > 0) ? "ignoredList" : "noIgnored", ignoredList);
            return;
        }
        User player;
        try {
            player = this.getPlayer(server, args, 0, true, true);
        }
        catch (final PlayerNotFoundException ex) {
            player = this.ess.getOfflineUser(args[0]);
        }
        if (player == null) {
            throw new PlayerNotFoundException();
        }
        if (player.isIgnoreExempt()) {
            user.sendTl("ignoreExempt", new Object[0]);
        }
        else if (user.isIgnoredPlayer(player)) {
            user.setIgnoredPlayer(player, false);
            user.sendTl("unignorePlayer", player.getName());
        }
        else if (user.getUUID().equals(player.getUUID())) {
            user.sendTl("ignoreYourself", new Object[0]);
        }
        else {
            user.setIgnoredPlayer(player, true);
            user.sendTl("ignorePlayer", player.getName());
        }
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return this.getPlayers(server, user);
        }
        return Collections.emptyList();
    }
}
