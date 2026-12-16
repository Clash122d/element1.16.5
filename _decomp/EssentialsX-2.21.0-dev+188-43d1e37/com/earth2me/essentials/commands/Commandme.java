// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.List;
import com.earth2me.essentials.CommandSource;
import java.util.Iterator;
import java.util.Set;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.Bukkit;
import java.util.HashSet;
import org.bukkit.event.Event;
import net.essentialsx.api.v2.events.UserActionEvent;
import org.bukkit.entity.Player;
import java.util.Collection;
import java.util.Collections;
import net.ess3.api.IUser;
import com.earth2me.essentials.utils.FormatUtil;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.utils.DateUtil;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandme extends EssentialsCommand
{
    public Commandme() {
        super("me");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (user.isMuted()) {
            final String dateDiff = (user.getMuteTimeout() > 0L) ? DateUtil.formatDateDiff(user.getMuteTimeout()) : null;
            if (dateDiff == null) {
                throw new TranslatableException(user.hasMuteReason() ? "voiceSilencedReason" : "voiceSilenced", new Object[] { user.getMuteReason() });
            }
            throw new TranslatableException(user.hasMuteReason() ? "voiceSilencedReasonTime" : "voiceSilencedTime", new Object[] { dateDiff, user.getMuteReason() });
        }
        else {
            if (args.length < 1) {
                throw new NotEnoughArgumentsException();
            }
            String message = EssentialsCommand.getFinalArg(args, 0);
            message = FormatUtil.formatMessage(user, "essentials.chat", message);
            user.setDisplayNick();
            long radius = this.ess.getSettings().getChatRadius();
            if (radius < 1L) {
                this.ess.broadcastTl("action", user.getDisplayName(), message);
                this.ess.getServer().getPluginManager().callEvent((Event)new UserActionEvent(user, message, Collections.unmodifiableCollection((Collection<? extends Player>)this.ess.getServer().getOnlinePlayers())));
                return;
            }
            radius *= radius;
            final World world = user.getWorld();
            final Location loc = user.getLocation();
            final Set<User> outList = new HashSet<User>();
            for (final Player player : Bukkit.getOnlinePlayers()) {
                final User onlineUser = this.ess.getUser(player);
                if (!onlineUser.equals(user)) {
                    boolean abort = false;
                    final Location playerLoc = onlineUser.getLocation();
                    if (playerLoc.getWorld() != world) {
                        abort = true;
                    }
                    else if (onlineUser.isIgnoredPlayer(user)) {
                        abort = true;
                    }
                    else {
                        final double delta = playerLoc.distanceSquared(loc);
                        if (delta > radius) {
                            abort = true;
                        }
                    }
                    if (abort) {
                        if (!onlineUser.isAuthorized("essentials.chat.spy")) {
                            continue;
                        }
                        outList.add(onlineUser);
                    }
                    else {
                        outList.add(onlineUser);
                    }
                }
                else {
                    outList.add(onlineUser);
                }
            }
            if (outList.size() < 2) {
                user.sendTl("localNoOne", new Object[0]);
            }
            for (final User onlineUser2 : outList) {
                onlineUser2.sendTl("action", user.getDisplayName(), message);
            }
            if (UserActionEvent.getHandlerList().getRegisteredListeners().length > 0) {
                final Set<Player> outListPlayers = new HashSet<Player>();
                for (final User onlineUser : outList) {
                    outListPlayers.add(onlineUser.getBase());
                }
                this.ess.getServer().getPluginManager().callEvent((Event)new UserActionEvent(user, message, Collections.unmodifiableCollection((Collection<? extends Player>)outListPlayers)));
            }
        }
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 1) {
            throw new NotEnoughArgumentsException();
        }
        String message = EssentialsCommand.getFinalArg(args, 0);
        message = FormatUtil.replaceFormat(message);
        this.ess.broadcastTl("action", "@", message);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        return Collections.emptyList();
    }
}
