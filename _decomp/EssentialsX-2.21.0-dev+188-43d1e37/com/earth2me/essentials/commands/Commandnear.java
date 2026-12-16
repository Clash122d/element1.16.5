// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.List;
import java.util.Iterator;
import java.util.Queue;
import org.bukkit.World;
import org.bukkit.Location;
import java.util.PriorityQueue;
import com.earth2me.essentials.CommandSource;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandnear extends EssentialsCommand
{
    public Commandnear() {
        super("near");
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        long maxRadius = this.ess.getSettings().getNearRadius();
        if (maxRadius == 0L) {
            maxRadius = 200L;
        }
        long radius = maxRadius;
        User otherUser = null;
        if (args.length > 0) {
            try {
                radius = Long.parseLong(args[0]);
            }
            catch (final NumberFormatException e) {
                try {
                    otherUser = this.getPlayer(server, user, args, 0);
                }
                catch (final Exception ex) {}
            }
            if (args.length > 1 && otherUser != null) {
                try {
                    radius = Long.parseLong(args[1]);
                }
                catch (final NumberFormatException ex2) {}
            }
        }
        radius = Math.abs(radius);
        if (radius > maxRadius && !user.isAuthorized("essentials.near.maxexempt")) {
            user.sendTl("radiusTooBig", maxRadius);
            radius = maxRadius;
        }
        if (otherUser == null || !user.isAuthorized("essentials.near.others")) {
            otherUser = user;
        }
        user.sendTl("nearbyPlayers", AdventureUtil.parsed(this.getLocal(user.getSource(), otherUser, radius)));
    }
    
    @Override
    protected void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length == 0) {
            throw new NotEnoughArgumentsException();
        }
        final User otherUser = this.getPlayer(server, args, 0, true, false);
        long radius = 200L;
        if (args.length > 1) {
            try {
                radius = Long.parseLong(args[1]);
            }
            catch (final NumberFormatException ex) {}
        }
        sender.sendTl("nearbyPlayers", AdventureUtil.parsed(this.getLocal(sender, otherUser, radius)));
    }
    
    private String getLocal(final CommandSource source, final User user, final long radius) {
        final Location loc = user.getLocation();
        final World world = loc.getWorld();
        final StringBuilder output = new StringBuilder();
        final long radiusSquared = radius * radius;
        final boolean showHidden = user.canInteractVanished();
        final Queue<User> nearbyPlayers = new PriorityQueue<User>((o1, o2) -> (int)(o1.getLocation().distanceSquared(loc) - o2.getLocation().distanceSquared(loc)));
        for (final User player : this.ess.getOnlineUsers()) {
            if (!player.equals(user) && !player.isAuthorized("essentials.near.exclude") && (!player.isHidden(user.getBase()) || showHidden || !player.isHiddenFrom(user.getBase()))) {
                final Location playerLoc = player.getLocation();
                if (playerLoc.getWorld() != world) {
                    continue;
                }
                final long delta = (long)playerLoc.distanceSquared(loc);
                if (delta >= radiusSquared) {
                    continue;
                }
                nearbyPlayers.offer(player);
            }
        }
        while (!nearbyPlayers.isEmpty()) {
            if (output.length() > 0) {
                output.append(", ");
            }
            final User nearbyPlayer = nearbyPlayers.poll();
            if (nearbyPlayer == null) {
                continue;
            }
            output.append(user.playerTl("nearbyPlayersList", nearbyPlayer.getDisplayName(), (long)nearbyPlayer.getLocation().distance(loc)));
        }
        return (output.length() > 1) ? output.toString() : source.tl("none", new Object[0]);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (user.isAuthorized("essentials.near.others")) {
            if (args.length == 1) {
                return this.getPlayers(server, user);
            }
            if (args.length == 2) {
                return Lists.newArrayList((Object[])new String[] { Integer.toString(this.ess.getSettings().getNearRadius()) });
            }
            return Collections.emptyList();
        }
        else {
            if (args.length == 1) {
                return Lists.newArrayList((Object[])new String[] { Integer.toString(this.ess.getSettings().getNearRadius()) });
            }
            return Collections.emptyList();
        }
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return this.getPlayers(server, sender);
        }
        if (args.length == 2) {
            return Lists.newArrayList((Object[])new String[] { Integer.toString(this.ess.getSettings().getNearRadius()) });
        }
        return Collections.emptyList();
    }
}
