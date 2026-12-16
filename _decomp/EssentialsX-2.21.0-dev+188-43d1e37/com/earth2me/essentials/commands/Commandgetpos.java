// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Location;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandgetpos extends EssentialsCommand
{
    public Commandgetpos() {
        super("getpos");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length > 0 && user.isAuthorized("essentials.getpos.others")) {
            final User otherUser = this.getPlayer(server, user, args, 0);
            this.outputPosition(user.getSource(), otherUser.getLocation(), user.getLocation());
            return;
        }
        this.outputPosition(user.getSource(), user.getLocation(), null);
    }
    
    @Override
    protected void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 1) {
            throw new NotEnoughArgumentsException();
        }
        final User user = this.getPlayer(server, args, 0, true, false);
        this.outputPosition(sender, user.getLocation(), null);
    }
    
    private void outputPosition(final CommandSource sender, final Location coords, final Location distance) {
        sender.sendTl("currentWorld", coords.getWorld().getName());
        sender.sendTl("posX", coords.getBlockX());
        sender.sendTl("posY", coords.getBlockY());
        sender.sendTl("posZ", coords.getBlockZ());
        sender.sendTl("posYaw", (coords.getYaw() + 360.0f) % 360.0f);
        sender.sendTl("posPitch", coords.getPitch());
        if (distance != null && coords.getWorld().equals((Object)distance.getWorld())) {
            sender.sendTl("distance", coords.distance(distance));
        }
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1 && sender.isAuthorized("essentials.getpos.others")) {
            return this.getPlayers(server, sender);
        }
        return Collections.emptyList();
    }
}
