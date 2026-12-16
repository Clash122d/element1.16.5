// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.libs.kyori.adventure.text.Component;
import com.earth2me.essentials.libs.kyori.adventure.text.serializer.ComponentSerializer;
import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.Comparator;
import java.util.TreeSet;
import com.earth2me.essentials.utils.AdventureUtil;
import java.util.Iterator;
import java.util.Set;
import java.util.StringJoiner;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.utils.NumberUtil;
import com.earth2me.essentials.utils.DescParseTickFormat;
import java.util.Locale;
import org.bukkit.World;
import java.util.Collection;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;
import java.util.Arrays;
import java.util.List;

public class Commandtime extends EssentialsCommand
{
    private final List<String> subCommands;
    private final List<String> timeNames;
    private final List<String> timeNumbers;
    
    public Commandtime() {
        super("time");
        this.subCommands = Arrays.asList("add", "set");
        this.timeNames = Arrays.asList("sunrise", "day", "morning", "noon", "afternoon", "sunset", "night", "midnight");
        this.timeNumbers = Arrays.asList("1000", "2000", "3000", "4000", "5000");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        boolean add = false;
        Set<World> worlds = null;
        long timeTick = 0L;
        Label_0329: {
            if (args.length == 0) {
                worlds = this.getWorlds(server, sender, null);
                if (!commandLabel.endsWith("day") && !commandLabel.endsWith("night")) {
                    this.getWorldsTime(sender, worlds);
                    return;
                }
                timeTick = DescParseTickFormat.parse(commandLabel.toLowerCase(Locale.ENGLISH).replace("e", ""));
            }
            else {
                if (args.length == 1) {
                    worlds = this.getWorlds(server, sender, null);
                    try {
                        timeTick = DescParseTickFormat.parse(NumberUtil.isInt(args[0]) ? (args[0] + "t") : args[0]);
                        break Label_0329;
                    }
                    catch (final NumberFormatException e) {
                        throw new NotEnoughArgumentsException(e);
                    }
                }
                Label_0258: {
                    if (!args[0].equalsIgnoreCase("set")) {
                        if (!args[0].equalsIgnoreCase("add")) {
                            break Label_0258;
                        }
                    }
                    try {
                        add = args[0].equalsIgnoreCase("add");
                        timeTick = DescParseTickFormat.parse(NumberUtil.isInt(args[1]) ? (args[1] + "t") : args[1]);
                        worlds = this.getWorlds(server, sender, (args.length > 2) ? args[2] : null);
                        break Label_0329;
                    }
                    catch (final NumberFormatException e) {
                        throw new NotEnoughArgumentsException(e);
                    }
                    try {
                        timeTick = DescParseTickFormat.parse(NumberUtil.isInt(args[0]) ? (args[0] + "t") : args[0]);
                        worlds = this.getWorlds(server, sender, args[1]);
                    }
                    catch (final NumberFormatException e) {
                        throw new NotEnoughArgumentsException(e);
                    }
                }
            }
        }
        if (!sender.isAuthorized("essentials.time.set")) {
            throw new TranslatableException("timeSetPermission", new Object[0]);
        }
        for (final World world : worlds) {
            if (!this.canUpdateWorld(sender, world)) {
                throw new TranslatableException("timeSetWorldPermission", new Object[] { sender.getUser().getBase().getWorld().getName() });
            }
        }
        final StringJoiner joiner = new StringJoiner(", ");
        for (final World world2 : worlds) {
            long time = world2.getTime();
            if (!add) {
                time -= time % 24000L;
            }
            world2.setTime(time + (add ? 0 : 24000) + timeTick);
            joiner.add(world2.getName());
        }
        sender.sendTl(add ? "timeWorldAdd" : "timeWorldSet", DescParseTickFormat.formatTicks(timeTick), joiner.toString());
    }
    
    private void getWorldsTime(final CommandSource sender, final Collection<World> worlds) {
        if (worlds.size() == 1) {
            final Iterator<World> iter = worlds.iterator();
            sender.sendComponent(((ComponentSerializer<I, Component, String>)AdventureUtil.miniMessage()).deserialize(DescParseTickFormat.format(iter.next().getTime())));
            return;
        }
        for (final World world : worlds) {
            sender.sendTl("timeWorldCurrent", world.getName(), AdventureUtil.parsed(DescParseTickFormat.format(world.getTime())));
        }
    }
    
    private Set<World> getWorlds(final Server server, final CommandSource sender, final String selector) throws Exception {
        final Set<World> worlds = new TreeSet<World>(new WorldNameComparator());
        if (selector == null) {
            if (sender.isPlayer()) {
                worlds.add(sender.getPlayer().getWorld());
            }
            else {
                worlds.addAll(server.getWorlds());
            }
            return worlds;
        }
        final World world = server.getWorld(selector);
        if (world != null) {
            worlds.add(world);
        }
        else {
            if (!selector.equalsIgnoreCase("*") && !selector.equalsIgnoreCase("all")) {
                throw new TranslatableException("invalidWorld", new Object[0]);
            }
            worlds.addAll(server.getWorlds());
        }
        return worlds;
    }
    
    private boolean canUpdateAll(final CommandSource sender) {
        return !this.ess.getSettings().isWorldTimePermissions() || sender.isAuthorized("essentials.time.world.all");
    }
    
    private boolean canUpdateWorld(final CommandSource sender, final World world) {
        return this.canUpdateAll(sender) || sender.isAuthorized("essentials.time.world." + this.normalizeWorldName(world));
    }
    
    private String normalizeWorldName(final World world) {
        return world.getName().toLowerCase().replaceAll("\\s+", "_");
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            if (sender.isAuthorized("essentials.time.set")) {
                return this.subCommands;
            }
            return Collections.emptyList();
        }
        else if (args.length == 2) {
            if (args[0].equalsIgnoreCase("set")) {
                return this.timeNames;
            }
            if (args[0].equalsIgnoreCase("add")) {
                return this.timeNumbers;
            }
            return Collections.emptyList();
        }
        else {
            if (args.length == 3 && (args[0].equalsIgnoreCase("set") || args[0].equalsIgnoreCase("add"))) {
                final List<String> worlds = Lists.newArrayList();
                for (final World world : server.getWorlds()) {
                    if (sender.isAuthorized("essentials.time.world." + this.normalizeWorldName(world))) {
                        worlds.add(world.getName());
                    }
                }
                if (sender.isAuthorized("essentials.time.world.all")) {
                    worlds.add("*");
                }
                return worlds;
            }
            return Collections.emptyList();
        }
    }
}
