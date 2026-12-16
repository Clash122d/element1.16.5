// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import org.bukkit.entity.Player;
import com.earth2me.essentials.User;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandext extends EssentialsLoopCommand
{
    public Commandext() {
        super("ext");
    }
    
    @Override
    protected void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length == 0) {
            throw new NotEnoughArgumentsException();
        }
        this.loopOnlinePlayers(server, sender, true, true, args[0], null);
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length > 0 && user.isAuthorized("essentials.ext.others")) {
            this.loopOnlinePlayers(server, user.getSource(), true, true, args[0], null);
            return;
        }
        this.extPlayer(user.getBase());
        user.sendTl("extinguish", new Object[0]);
    }
    
    @Override
    protected void updatePlayer(final Server server, final CommandSource sender, final User player, final String[] args) {
        this.extPlayer(player.getBase());
        sender.sendTl("extinguishOthers", player.getDisplayName());
    }
    
    private void extPlayer(final Player player) {
        player.setFireTicks(0);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return this.getPlayers(server, sender);
        }
        return Collections.emptyList();
    }
}
