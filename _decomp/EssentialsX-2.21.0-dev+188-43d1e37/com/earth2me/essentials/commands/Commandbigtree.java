// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.List;
import org.bukkit.Location;
import net.ess3.api.TranslatableException;
import org.bukkit.entity.LivingEntity;
import com.earth2me.essentials.utils.LocationUtil;
import org.bukkit.TreeType;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandbigtree extends EssentialsCommand
{
    public Commandbigtree() {
        super("bigtree");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        TreeType tree;
        if (args.length > 0 && args[0].equalsIgnoreCase("redwood")) {
            tree = TreeType.TALL_REDWOOD;
        }
        else if (args.length > 0 && args[0].equalsIgnoreCase("tree")) {
            tree = TreeType.BIG_TREE;
        }
        else if (args.length > 0 && args[0].equalsIgnoreCase("jungle")) {
            tree = TreeType.JUNGLE;
        }
        else {
            if (args.length <= 0 || !args[0].equalsIgnoreCase("darkoak")) {
                throw new NotEnoughArgumentsException();
            }
            tree = TreeType.DARK_OAK;
        }
        final Location loc = LocationUtil.getTarget((LivingEntity)user.getBase(), this.ess.getSettings().getMaxTreeCommandRange()).add(0.0, 1.0, 0.0);
        if (loc.getBlock().getType().isSolid()) {
            throw new TranslatableException("bigTreeFailure", new Object[0]);
        }
        final boolean success = user.getWorld().generateTree(loc, tree);
        if (success) {
            user.sendTl("bigTreeSuccess", new Object[0]);
            return;
        }
        throw new TranslatableException("bigTreeFailure", new Object[0]);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return Lists.newArrayList((Object[])new String[] { "redwood", "tree", "jungle", "darkoak" });
        }
        return Collections.emptyList();
    }
}
