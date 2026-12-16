// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Iterator;
import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.List;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.CommandSource;
import org.bukkit.World;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandweather extends EssentialsCommand
{
    public Commandweather() {
        super("weather");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        boolean isStorm;
        if (args.length == 0) {
            if (commandLabel.endsWith("sun")) {
                isStorm = false;
            }
            else {
                if (!commandLabel.endsWith("storm") && !commandLabel.endsWith("rain")) {
                    throw new NotEnoughArgumentsException();
                }
                isStorm = true;
            }
        }
        else {
            isStorm = args[0].equalsIgnoreCase("storm");
        }
        final World world = user.getWorld();
        if (args.length > 1) {
            world.setStorm(isStorm);
            world.setWeatherDuration(Integer.parseInt(args[1]) * 20);
            user.sendTl(isStorm ? "weatherStormFor" : "weatherSunFor", world.getName(), args[1]);
            return;
        }
        world.setStorm(isStorm);
        user.sendTl(isStorm ? "weatherStorm" : "weatherSun", world.getName());
    }
    
    @Override
    protected void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 2) {
            throw new Exception("When running from console, usage is: /" + commandLabel + " <world> <storm/sun> [duration]");
        }
        final boolean isStorm = args[1].equalsIgnoreCase("storm");
        final World world = server.getWorld(args[0]);
        if (world == null) {
            throw new TranslatableException("weatherInvalidWorld", new Object[] { args[0] });
        }
        if (args.length > 2) {
            world.setStorm(isStorm);
            world.setWeatherDuration(Integer.parseInt(args[2]) * 20);
            sender.sendTl(isStorm ? "weatherStormFor" : "weatherSunFor", world.getName(), args[2]);
            return;
        }
        world.setStorm(isStorm);
        sender.sendTl(isStorm ? "weatherStorm" : "weatherSun", world.getName());
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return Lists.newArrayList((Object[])new String[] { "storm", "sun" });
        }
        if (args.length == 2) {
            return Commandweather.COMMON_DURATIONS;
        }
        return Collections.emptyList();
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            final List<String> worlds = Lists.newArrayList();
            for (final World world : server.getWorlds()) {
                worlds.add(world.getName());
            }
            return worlds;
        }
        if (args.length == 2) {
            return Lists.newArrayList((Object[])new String[] { "storm", "sun" });
        }
        if (args.length == 3) {
            return Commandweather.COMMON_DURATIONS;
        }
        return Collections.emptyList();
    }
}
