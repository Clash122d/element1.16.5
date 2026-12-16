// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Location;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import net.essentialsx.api.v2.events.HomeModifyEvent;
import java.util.concurrent.TimeUnit;
import net.ess3.api.IUser;
import com.earth2me.essentials.IEssentials;
import com.earth2me.essentials.utils.LocationUtil;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.utils.NumberUtil;
import java.util.Locale;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandsethome extends EssentialsCommand
{
    public Commandsethome() {
        super("sethome");
    }
    
    public void run(final Server server, final User user, final String commandLabel, String[] args) throws Exception {
        User usersHome = user;
        String name = "home";
        if (args.length > 0) {
            final String[] nameParts = args[0].split(":");
            if (nameParts[0].length() != args[0].length()) {
                args = nameParts;
            }
            if (args.length < 2) {
                name = args[0].toLowerCase(Locale.ENGLISH);
            }
            else {
                name = args[1].toLowerCase(Locale.ENGLISH);
                if (user.isAuthorized("essentials.sethome.others")) {
                    usersHome = this.getPlayer(server, args[0], true, true);
                    if (usersHome == null) {
                        throw new PlayerNotFoundException();
                    }
                }
            }
        }
        if (this.checkHomeLimit(user, usersHome, name)) {
            name = "home";
        }
        if ("bed".equals(name) || NumberUtil.isInt(name)) {
            throw new TranslatableException("invalidHomeName", new Object[0]);
        }
        final Location location = user.getLocation();
        if ((!this.ess.getSettings().isTeleportSafetyEnabled() || !this.ess.getSettings().isForceDisableTeleportSafety()) && LocationUtil.isBlockUnsafeForUser(this.ess, usersHome, location.getWorld(), location.getBlockX(), location.getBlockY(), location.getBlockZ())) {
            throw new TranslatableException("unsafeTeleportDestination", new Object[] { location.getWorld().getName(), location.getBlockX(), location.getBlockY(), location.getBlockZ() });
        }
        if (this.ess.getSettings().isConfirmHomeOverwrite() && usersHome.hasHome(name) && (!name.equals(usersHome.getLastHomeConfirmation()) || (name.equals(usersHome.getLastHomeConfirmation()) && System.currentTimeMillis() - usersHome.getLastHomeConfirmationTimestamp() > TimeUnit.MINUTES.toMillis(2L)))) {
            usersHome.setLastHomeConfirmation(name);
            usersHome.setLastHomeConfirmationTimestamp();
            user.sendTl("homeConfirmation", name);
            return;
        }
        final Location prevHomeLoc = usersHome.getHome(name);
        HomeModifyEvent event;
        if (prevHomeLoc == null) {
            event = new HomeModifyEvent(user, usersHome, name, location, true);
        }
        else {
            event = new HomeModifyEvent(user, usersHome, name, prevHomeLoc, location);
        }
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            if (this.ess.getSettings().isDebug()) {
                this.ess.getLogger().info("HomeModifyEvent canceled for /sethome execution by " + user.getDisplayName());
            }
            return;
        }
        usersHome.setHome(name, location);
        user.sendTl("homeSet", location.getWorld().getName(), location.getBlockX(), location.getBlockY(), location.getBlockZ(), name);
        usersHome.setLastHomeConfirmation(null);
    }
    
    private boolean checkHomeLimit(final User user, final User usersHome, final String name) throws Exception {
        if (user.isAuthorized("essentials.sethome.multiple.unlimited")) {
            return false;
        }
        final int limit = this.ess.getSettings().getHomeLimit(user);
        if (usersHome.getHomes().size() < limit) {
            return limit == 1;
        }
        if (usersHome.getHomes().contains(name)) {
            return false;
        }
        throw new TranslatableException("maxHomes", new Object[] { this.ess.getSettings().getHomeLimit(user) });
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        return Collections.emptyList();
    }
}
