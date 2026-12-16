// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import net.ess3.api.MaxMoneyException;
import com.earth2me.essentials.ChargeException;
import net.ess3.api.IUser;
import com.earth2me.essentials.User;
import com.earth2me.essentials.utils.VersionUtil;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandice extends EssentialsLoopCommand
{
    public Commandice() {
        super("ice");
    }
    
    @Override
    protected void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (VersionUtil.getServerBukkitVersion().isLowerThan(VersionUtil.v1_17_R01)) {
            sender.sendTl("unsupportedFeature", new Object[0]);
            return;
        }
        if (args.length == 0 && !sender.isPlayer()) {
            throw new NotEnoughArgumentsException();
        }
        if (args.length > 0 && sender.isAuthorized("essentials.ice.others")) {
            this.loopOnlinePlayers(server, sender, false, true, args[0], null);
            return;
        }
        this.freezePlayer(sender.getUser());
    }
    
    @Override
    protected void updatePlayer(final Server server, final CommandSource sender, final User user, final String[] args) throws NotEnoughArgumentsException, PlayerExemptException, ChargeException, MaxMoneyException {
        this.freezePlayer(user);
        sender.sendTl("iceOther", user.getDisplayName());
    }
    
    private void freezePlayer(final IUser user) {
        user.getBase().setFreezeTicks(user.getBase().getMaxFreezeTicks());
        user.sendTl("ice", new Object[0]);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1 && sender.isAuthorized("essentials.ice.others")) {
            return this.getPlayers(server, sender);
        }
        return Collections.emptyList();
    }
}
