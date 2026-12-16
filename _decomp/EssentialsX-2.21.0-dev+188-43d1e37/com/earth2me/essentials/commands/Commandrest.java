// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import org.bukkit.Statistic;
import com.earth2me.essentials.User;
import com.earth2me.essentials.IUser;
import com.earth2me.essentials.utils.VersionUtil;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandrest extends EssentialsLoopCommand
{
    public Commandrest() {
        super("rest");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (VersionUtil.PRE_FLATTENING) {
            sender.sendTl("unsupportedFeature", new Object[0]);
            return;
        }
        if (args.length == 0 && !sender.isPlayer()) {
            throw new NotEnoughArgumentsException();
        }
        if (args.length > 0 && sender.isAuthorized("essentials.rest.others")) {
            this.loopOnlinePlayers(server, sender, false, true, args[0], null);
            return;
        }
        this.restPlayer(sender.getUser());
    }
    
    @Override
    protected void updatePlayer(final Server server, final CommandSource sender, final User player, final String[] args) throws PlayerExemptException {
        this.restPlayer(player);
        sender.sendTl("restOther", player.getDisplayName());
    }
    
    private void restPlayer(final IUser user) {
        user.getBase().setStatistic(Statistic.TIME_SINCE_REST, 0);
        user.sendTl("rest", new Object[0]);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1 && sender.isAuthorized("essentials.rest.others")) {
            return this.getPlayers(server, sender);
        }
        return Collections.emptyList();
    }
}
