// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import net.ess3.api.TranslatableException;
import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;
import com.earth2me.essentials.User;
import org.bukkit.entity.LightningStrike;
import org.bukkit.entity.Entity;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandlightning extends EssentialsLoopCommand
{
    public Commandlightning() {
        super("lightning");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length != 0 && sender.isAuthorized("essentials.lightning.others")) {
            int power = 5;
            if (args.length > 1) {
                try {
                    power = Integer.parseInt(args[1]);
                }
                catch (final NumberFormatException ex) {}
            }
            final int finalPower = power;
            this.loopOnlinePlayersConsumer(server, sender, false, true, args[0], player -> {
                sender.sendTl("lightningUse", player.getDisplayName());
                final LightningStrike strike = player.getBase().getWorld().strikeLightningEffect(player.getBase().getLocation());
                if (!player.isGodModeEnabled()) {
                    player.getBase().damage((double)finalPower, (Entity)strike);
                }
                if (this.ess.getSettings().warnOnSmite()) {
                    player.sendTl("lightningSmited", new Object[0]);
                }
                return;
            });
            this.loopOnlinePlayers(server, sender, true, true, args[0], null);
            return;
        }
        if (sender.isPlayer()) {
            sender.getPlayer().getWorld().strikeLightning(sender.getUser().getTargetBlock(600).getLocation());
            return;
        }
        throw new NotEnoughArgumentsException();
    }
    
    @Override
    protected void updatePlayer(final Server server, final CommandSource sender, final User matchUser, final String[] args) {
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (!user.isAuthorized("essentials.lightning.others")) {
            return Collections.emptyList();
        }
        return super.getTabCompleteOptions(server, user, commandLabel, args);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return this.getPlayers(server, sender);
        }
        if (args.length == 2) {
            return Lists.newArrayList((Object[])new String[] { "5" });
        }
        return Collections.emptyList();
    }
}
