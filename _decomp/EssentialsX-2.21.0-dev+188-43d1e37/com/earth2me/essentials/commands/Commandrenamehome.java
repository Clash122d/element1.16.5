// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import com.earth2me.essentials.CommandSource;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import net.ess3.api.IUser;
import net.essentialsx.api.v2.events.HomeModifyEvent;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.utils.NumberUtil;
import java.util.Locale;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandrenamehome extends EssentialsCommand
{
    public Commandrenamehome() {
        super("renamehome");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        User usersHome = user;
        String newName;
        String oldName;
        if (args.length == 2) {
            final String[] nameParts = args[0].split(":", 2);
            newName = args[1].toLowerCase(Locale.ENGLISH);
            if (nameParts.length == 2) {
                oldName = nameParts[1].toLowerCase(Locale.ENGLISH);
                if (user.isAuthorized("essentials.renamehome.others")) {
                    usersHome = this.getPlayer(server, nameParts[0], true, true);
                    if (usersHome == null) {
                        throw new PlayerNotFoundException();
                    }
                }
            }
            else {
                oldName = args[0].toLowerCase(Locale.ENGLISH);
            }
        }
        else {
            if (args.length != 3) {
                throw new NotEnoughArgumentsException();
            }
            if (!user.isAuthorized("essentials.renamehome.others")) {
                throw new NotEnoughArgumentsException();
            }
            usersHome = this.getPlayer(server, args[0], true, true);
            if (usersHome == null) {
                throw new PlayerNotFoundException();
            }
            oldName = args[1].toLowerCase(Locale.ENGLISH);
            newName = args[2].toLowerCase(Locale.ENGLISH);
        }
        if ("bed".equals(newName) || NumberUtil.isInt(newName) || "bed".equals(oldName) || NumberUtil.isInt(oldName)) {
            throw new TranslatableException("invalidHomeName", new Object[0]);
        }
        final HomeModifyEvent event = new HomeModifyEvent(user, usersHome, oldName, newName, usersHome.getHome(oldName));
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            if (this.ess.getSettings().isDebug()) {
                this.ess.getLogger().info("HomeModifyEvent canceled for /renamehome execution by " + user.getDisplayName());
            }
            return;
        }
        usersHome.renameHome(oldName, newName);
        user.sendTl("homeRenamed", oldName, newName);
        usersHome.setLastHomeConfirmation(null);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        final IUser user = sender.getUser();
        if (args.length != 1) {
            return Collections.emptyList();
        }
        final List<String> homes = (user == null) ? new ArrayList<String>() : user.getHomes();
        final boolean canRenameOthers = sender.isAuthorized("essentials.renamehome.others");
        if (canRenameOthers) {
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
            }
        }
        return homes;
    }
}
