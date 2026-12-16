// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.List;
import org.bukkit.World;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandthunder extends EssentialsCommand
{
    public Commandthunder() {
        super("thunder");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length == 0) {
            throw new NotEnoughArgumentsException();
        }
        final World world = user.getWorld();
        final boolean setThunder = args[0].equalsIgnoreCase("true");
        if (args.length == 1) {
            world.setThundering(setThunder);
            user.sendTl("thunder", setThunder ? user.playerTl("enabled", new Object[0]) : user.playerTl("disabled", new Object[0]));
            return;
        }
        world.setThundering(setThunder);
        world.setThunderDuration(Integer.parseInt(args[1]) * 20);
        user.sendTl("thunderDuration", setThunder ? user.playerTl("enabled", new Object[0]) : user.playerTl("disabled", new Object[0]), Integer.parseInt(args[1]));
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return Lists.newArrayList((Object[])new String[] { "true", "false" });
        }
        if (args.length == 2) {
            return Commandthunder.COMMON_DATE_DIFFS;
        }
        return Collections.emptyList();
    }
}
