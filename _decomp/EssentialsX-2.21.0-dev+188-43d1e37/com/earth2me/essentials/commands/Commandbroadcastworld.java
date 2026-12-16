// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Iterator;
import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.List;
import com.earth2me.essentials.IUser;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.utils.FormatUtil;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.CommandSource;
import org.bukkit.World;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandbroadcastworld extends EssentialsCommand
{
    public Commandbroadcastworld() {
        super("broadcastworld");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 2) {
            throw new NotEnoughArgumentsException();
        }
        World world = user.getWorld();
        String message = EssentialsCommand.getFinalArg(args, 0);
        if (this.ess.getSettings().isAllowWorldInBroadcastworld()) {
            final World argWorld = this.ess.getWorld(args[0]);
            if (argWorld != null) {
                world = argWorld;
                message = EssentialsCommand.getFinalArg(args, 1);
            }
        }
        this.sendBroadcast(world, user.getDisplayName(), message);
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 2) {
            throw new NotEnoughArgumentsException();
        }
        final World world = this.ess.getWorld(args[0]);
        if (world == null) {
            throw new TranslatableException("invalidWorld", new Object[0]);
        }
        this.sendBroadcast(world, sender.getSender().getName(), EssentialsCommand.getFinalArg(args, 1));
    }
    
    private void sendBroadcast(final World world, final String name, final String message) throws Exception {
        if (message.isEmpty()) {
            throw new NotEnoughArgumentsException();
        }
        this.ess.broadcastTl(null, u -> !u.getBase().getWorld().equals((Object)world), true, "broadcast", FormatUtil.replaceFormat(message).replace("\\n", "\n"), AdventureUtil.parsed(AdventureUtil.legacyToMini(name)));
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1 && (!sender.isPlayer() || this.ess.getSettings().isAllowWorldInBroadcastworld())) {
            final List<String> worlds = Lists.newArrayList();
            for (final World world : server.getWorlds()) {
                worlds.add(world.getName());
            }
            return worlds;
        }
        return Collections.emptyList();
    }
}
