// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.HashMap;
import java.util.Arrays;
import net.ess3.api.TranslatableException;
import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.Locale;
import java.util.Iterator;
import java.util.StringJoiner;
import com.earth2me.essentials.User;
import com.earth2me.essentials.IUser;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;
import org.bukkit.WeatherType;
import java.util.Map;
import java.util.List;

public class Commandpweather extends EssentialsLoopCommand
{
    private static final List<String> getAliases;
    private static final Map<String, WeatherType> weatherAliases;
    
    public Commandpweather() {
        super("pweather");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        User player = null;
        if (args.length == 0 || Commandpweather.getAliases.contains(args[0].toLowerCase())) {
            if (args.length > 1) {
                if (args[1].equals("*") || args[1].equals("**")) {
                    sender.sendTl("pWeatherPlayers", new Object[0]);
                }
                this.loopOnlinePlayersConsumer(server, sender, false, true, args[1], player -> this.getUserWeather(sender, player));
                return;
            }
            if (args.length == 1 || sender.isPlayer()) {
                if (sender.isPlayer()) {
                    this.getUserWeather(sender, sender.getUser());
                    return;
                }
                throw new NotEnoughArgumentsException();
            }
            else {
                if (this.ess.getOnlinePlayers().size() > 1) {
                    sender.sendTl("pWeatherPlayers", new Object[0]);
                }
                final Iterator<User> iterator = this.ess.getOnlineUsers().iterator();
                while (iterator.hasNext()) {
                    player = iterator.next();
                    this.getUserWeather(sender, player);
                }
            }
        }
        if (args.length > 1 && !sender.isAuthorized("essentials.pweather.others") && !args[1].equalsIgnoreCase(sender.getSelfSelector())) {
            sender.sendTl("pWeatherOthersPermission", new Object[0]);
            return;
        }
        final String weather = args[0].toLowerCase();
        if (!Commandpweather.weatherAliases.containsKey(weather) && !weather.equalsIgnoreCase("reset")) {
            throw new NotEnoughArgumentsException(sender.tl("pWeatherInvalidAlias", new Object[0]));
        }
        final StringJoiner joiner = new StringJoiner(", ");
        this.loopOnlinePlayersConsumer(server, sender, false, true, (args.length > 1) ? args[1] : sender.getSelfSelector(), player -> {
            this.setUserWeather(player, weather);
            joiner.add(player.getName());
            return;
        });
        if (weather.equalsIgnoreCase("reset")) {
            sender.sendTl("pWeatherReset", joiner.toString());
            return;
        }
        sender.sendTl("pWeatherSet", weather, joiner.toString());
    }
    
    private void getUserWeather(final CommandSource sender, final IUser user) {
        if (user == null) {
            return;
        }
        if (user.getBase().getPlayerWeather() == null) {
            sender.sendTl("pWeatherNormal", user.getName());
            return;
        }
        sender.sendTl("pWeatherCurrent", user.getName(), user.getBase().getPlayerWeather().toString().toLowerCase(Locale.ENGLISH));
    }
    
    private void setUserWeather(final User user, final String weatherType) {
        if (weatherType.equalsIgnoreCase("reset")) {
            user.getBase().resetPlayerWeather();
            return;
        }
        user.getBase().setPlayerWeather((WeatherType)Commandpweather.weatherAliases.get(weatherType));
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return Lists.newArrayList((Object[])new String[] { "get", "reset", "storm", "sun" });
        }
        if (args.length == 2 && (Commandpweather.getAliases.contains(args[0]) || user == null || user.isAuthorized("essentials.pweather.others"))) {
            return this.getPlayers(server, user);
        }
        return Collections.emptyList();
    }
    
    @Override
    protected void updatePlayer(final Server server, final CommandSource sender, final User user, final String[] args) {
    }
    
    static {
        getAliases = Arrays.asList("get", "list", "show", "display");
        (weatherAliases = new HashMap<String, WeatherType>()).put("sun", WeatherType.CLEAR);
        Commandpweather.weatherAliases.put("clear", WeatherType.CLEAR);
        Commandpweather.weatherAliases.put("storm", WeatherType.DOWNFALL);
        Commandpweather.weatherAliases.put("thunder", WeatherType.DOWNFALL);
    }
}
