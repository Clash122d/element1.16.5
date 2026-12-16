// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Arrays;
import net.ess3.api.TranslatableException;
import java.util.Collections;
import com.google.common.collect.Lists;
import org.bukkit.World;
import java.util.Iterator;
import com.earth2me.essentials.utils.AdventureUtil;
import java.util.StringJoiner;
import com.earth2me.essentials.utils.DescParseTickFormat;
import com.earth2me.essentials.User;
import com.earth2me.essentials.IUser;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;
import java.util.List;

public class Commandptime extends EssentialsLoopCommand
{
    private static final List<String> getAliases;
    
    public Commandptime() {
        super("ptime");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        User player = null;
        if (args.length == 0 || Commandptime.getAliases.contains(args[0].toLowerCase())) {
            if (args.length > 1) {
                if (args[1].equals("*") || args[1].equals("**")) {
                    sender.sendTl("pTimePlayers", new Object[0]);
                }
                this.loopOnlinePlayersConsumer(server, sender, false, true, args[1], player -> this.getUserTime(sender, player));
                return;
            }
            if (args.length == 1 || sender.isPlayer()) {
                if (sender.isPlayer()) {
                    this.getUserTime(sender, sender.getUser());
                    return;
                }
                throw new NotEnoughArgumentsException();
            }
            else {
                if (this.ess.getOnlinePlayers().size() > 1) {
                    sender.sendTl("pTimePlayers", new Object[0]);
                }
                final Iterator<User> iterator = this.ess.getOnlineUsers().iterator();
                while (iterator.hasNext()) {
                    player = iterator.next();
                    this.getUserTime(sender, player);
                }
            }
        }
        if (args.length > 1 && !sender.isAuthorized("essentials.ptime.others") && !args[1].equalsIgnoreCase(sender.getSelfSelector())) {
            sender.sendTl("pTimeOthersPermission", new Object[0]);
            return;
        }
        String time = args[0];
        final boolean fixed = time.startsWith("@");
        if (fixed) {
            time = time.substring(1);
        }
        Long ticks;
        if (DescParseTickFormat.meansReset(time)) {
            ticks = null;
        }
        else {
            try {
                ticks = DescParseTickFormat.parse(time);
            }
            catch (final NumberFormatException e) {
                throw new NotEnoughArgumentsException(e);
            }
        }
        final StringJoiner joiner = new StringJoiner(", ");
        this.loopOnlinePlayersConsumer(server, sender, false, true, (args.length > 1) ? args[1] : sender.getSelfSelector(), player -> {
            this.setUserTime(player, ticks, !fixed);
            joiner.add(player.getName());
            return;
        });
        if (ticks == null) {
            sender.sendTl("pTimeReset", joiner.toString());
            return;
        }
        final String formattedTime = DescParseTickFormat.format(ticks);
        sender.sendTl(fixed ? "pTimeSetFixed" : "pTimeSet", AdventureUtil.parsed(formattedTime), joiner.toString());
    }
    
    public void getUserTime(final CommandSource sender, final IUser user) {
        if (user == null) {
            return;
        }
        if (user.getBase().getPlayerTimeOffset() == 0L) {
            sender.sendTl("pTimeNormal", user.getName());
            return;
        }
        final String time = DescParseTickFormat.format(user.getBase().getPlayerTime());
        sender.sendTl(user.getBase().isPlayerTimeRelative() ? "pTimeCurrent" : "pTimeCurrentFixed", user.getName(), AdventureUtil.parsed(time));
    }
    
    private void setUserTime(final User user, final Long ticks, final Boolean relative) {
        if (ticks == null) {
            user.getBase().resetPlayerTime();
        }
        else {
            final World world = user.getWorld();
            long time = user.getBase().getPlayerTime();
            time -= time % 24000L;
            time += 24000L + ticks;
            if (relative) {
                time -= world.getTime();
            }
            user.getBase().setPlayerTime(time, (boolean)relative);
        }
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        final User user = this.ess.getUser(sender.getPlayer());
        if (args.length == 1) {
            return Lists.newArrayList((Object[])new String[] { "get", "reset", "sunrise", "day", "morning", "noon", "afternoon", "sunset", "night", "midnight" });
        }
        if (args.length == 2 && (Commandptime.getAliases.contains(args[0]) || user == null || user.isAuthorized("essentials.ptime.others"))) {
            return this.getPlayers(server, sender);
        }
        return Collections.emptyList();
    }
    
    @Override
    protected void updatePlayer(final Server server, final CommandSource sender, final User user, final String[] args) {
    }
    
    static {
        getAliases = Arrays.asList("get", "list", "show", "display");
    }
}
