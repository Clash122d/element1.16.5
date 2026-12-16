// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.Arrays;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.bukkit.generator.WorldInfo;
import java.util.List;
import com.earth2me.essentials.RandomTeleport;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandsettpr extends EssentialsCommand
{
    public Commandsettpr() {
        super("settpr");
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 2) {
            throw new NotEnoughArgumentsException();
        }
        final RandomTeleport randomTeleport = this.ess.getRandomTeleport();
        if ("center".equalsIgnoreCase(args[1])) {
            randomTeleport.setCenter(args[0], user.getLocation());
            user.sendTl("settpr", new Object[0]);
        }
        else {
            if (args.length <= 2) {
                throw new NotEnoughArgumentsException();
            }
            if ("minrange".equalsIgnoreCase(args[1])) {
                randomTeleport.setMinRange(args[0], Double.parseDouble(args[2]));
            }
            else if ("maxrange".equalsIgnoreCase(args[1])) {
                randomTeleport.setMaxRange(args[0], Double.parseDouble(args[2]));
            }
            user.sendTl("settprValue", args[1].toLowerCase(), args[2].toLowerCase());
        }
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return (List)user.getServer().getWorlds().stream().map(WorldInfo::getName).collect(Collectors.toList());
        }
        if (args.length == 2) {
            return Arrays.asList("center", "minrange", "maxrange");
        }
        return Collections.emptyList();
    }
}
