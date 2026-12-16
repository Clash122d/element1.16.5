// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import org.bukkit.World;
import java.util.Iterator;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.Location;
import org.bukkit.entity.TNTPrimed;
import com.earth2me.essentials.User;
import java.util.ArrayList;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandnuke extends EssentialsCommand
{
    public static final String NUKE_META_KEY = "ess_tnt_proj";
    
    public Commandnuke() {
        super("nuke");
    }
    
    @Override
    protected void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws NotEnoughArgumentsException, PlayerNotFoundException {
        Iterable<User> targets;
        if (args.length > 0) {
            targets = new ArrayList<User>();
            for (int i = 0; i < args.length; ++i) {
                ((ArrayList)targets).add(this.getPlayer(server, sender, args, i));
            }
        }
        else {
            targets = this.ess.getOnlineUsers();
        }
        for (final User user : targets) {
            if (user == null) {
                continue;
            }
            user.sendTl("nuke", new Object[0]);
            final Location loc = user.getLocation();
            final World world = loc.getWorld();
            if (world == null) {
                continue;
            }
            for (int x = -10; x <= 10; x += 5) {
                for (int z = -10; z <= 10; z += 5) {
                    final TNTPrimed entity = (TNTPrimed)world.spawn(new Location(world, (double)(loc.getBlockX() + x), (double)(world.getHighestBlockYAt(loc) + 64), (double)(loc.getBlockZ() + z)), (Class)TNTPrimed.class);
                    entity.setMetadata("ess_tnt_proj", (MetadataValue)new FixedMetadataValue((Plugin)this.ess, (Object)true));
                }
            }
        }
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return this.getPlayers(server, sender);
        }
        return Collections.emptyList();
    }
}
