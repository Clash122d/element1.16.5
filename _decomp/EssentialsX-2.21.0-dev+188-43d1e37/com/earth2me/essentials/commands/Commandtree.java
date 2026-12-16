// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.Locale;
import com.google.common.collect.Lists;
import java.util.List;
import org.bukkit.Location;
import net.ess3.api.TranslatableException;
import org.bukkit.entity.LivingEntity;
import com.earth2me.essentials.utils.LocationUtil;
import org.bukkit.TreeType;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandtree extends EssentialsCommand
{
    public Commandtree() {
        super("tree");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        TreeType tree = null;
        if (args.length < 1) {
            throw new NotEnoughArgumentsException();
        }
        for (final TreeType type : TreeType.values()) {
            if (type.name().replace("_", "").equalsIgnoreCase(args[0])) {
                tree = type;
                break;
            }
        }
        if (args[0].equalsIgnoreCase("jungle")) {
            tree = TreeType.SMALL_JUNGLE;
        }
        if (tree == null) {
            throw new NotEnoughArgumentsException();
        }
        final Location loc = LocationUtil.getTarget((LivingEntity)user.getBase(), this.ess.getSettings().getMaxTreeCommandRange()).add(0.0, 1.0, 0.0);
        if (loc.getBlock().getType().isSolid()) {
            throw new TranslatableException("treeFailure", new Object[0]);
        }
        if (user.getWorld().generateTree(loc, tree)) {
            user.sendTl("treeSpawned", new Object[0]);
            return;
        }
        user.sendTl("treeFailure", new Object[0]);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            final List<String> options = Lists.newArrayList();
            for (final TreeType type : TreeType.values()) {
                options.add(type.name().toLowerCase(Locale.ENGLISH).replace("_", ""));
            }
            return options;
        }
        return Collections.emptyList();
    }
}
