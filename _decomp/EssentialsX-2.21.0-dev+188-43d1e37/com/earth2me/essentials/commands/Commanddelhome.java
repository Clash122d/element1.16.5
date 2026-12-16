// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ess3.api.TranslatableException;
import java.util.Locale;
import org.bukkit.Server;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import net.ess3.api.IUser;
import net.essentialsx.api.v2.events.HomeModifyEvent;
import com.earth2me.essentials.User;
import com.earth2me.essentials.CommandSource;

public class Commanddelhome extends EssentialsCommand
{
    public Commanddelhome() {
        super("delhome");
    }
    
    private void deleteHome(final CommandSource sender, final User user, final String home) {
        final HomeModifyEvent event = new HomeModifyEvent(sender.getUser(), user, home, user.getHome(home), false);
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            if (this.ess.getSettings().isDebug()) {
                this.ess.getLogger().info("HomeModifyEvent canceled for /delhome execution by " + sender.getDisplayName());
            }
            return;
        }
        try {
            user.delHome(home);
        }
        catch (final Exception e) {
            sender.sendTl("invalidHome", home);
        }
        sender.sendTl("deleteHome", home);
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 1) {
            throw new NotEnoughArgumentsException();
        }
        User user = this.ess.getUser(sender.getPlayer());
        final String[] nameParts = args[0].split(":");
        String[] expandedArg;
        if (nameParts[0].length() != args[0].length()) {
            expandedArg = nameParts;
        }
        else {
            expandedArg = args;
        }
        String name;
        if (expandedArg.length > 1 && (user == null || user.isAuthorized("essentials.delhome.others"))) {
            user = this.getPlayer(server, expandedArg, 0, true, true);
            name = expandedArg[1].toLowerCase(Locale.ENGLISH);
        }
        else {
            if (user == null) {
                throw new NotEnoughArgumentsException();
            }
            name = expandedArg[0].toLowerCase(Locale.ENGLISH);
        }
        final String s = name;
        switch (s) {
            case "bed": {
                throw new TranslatableException("invalidHomeName", new Object[0]);
            }
            case "*": {
                final List<String> homes = user.getHomes();
                for (final String home : homes) {
                    this.deleteHome(sender, user, home);
                }
                break;
            }
            default: {
                this.deleteHome(sender, user, name);
                break;
            }
        }
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        final com.earth2me.essentials.IUser user = sender.getUser();
        final boolean canDelOthers = sender.isAuthorized("essentials.delhome.others");
        if (args.length == 1) {
            final List<String> homes = (user == null) ? new ArrayList<String>() : user.getHomes();
            if (canDelOthers) {
                final int sepIndex = args[0].indexOf(58);
                if (sepIndex < 0) {
                    this.getPlayers(server, sender).forEach(player -> homes.add(player + ":"));
                }
                else {
                    final String namePart = args[0].substring(0, sepIndex);
                    User otherUser;
                    try {
                        otherUser = this.getPlayer(server, new String[] { namePart }, 0, true, true);
                    }
                    catch (final Exception ex) {
                        return homes;
                    }
                    otherUser.getHomes().forEach(home -> homes.add(namePart + ":" + home));
                    homes.add(namePart + ":*");
                }
            }
            return homes;
        }
        return Collections.emptyList();
    }
}
